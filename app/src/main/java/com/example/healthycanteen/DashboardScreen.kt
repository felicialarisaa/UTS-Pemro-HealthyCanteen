package com.example.healthycanteen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.NumberFormat
import java.util.Locale

private val PrimaryGreen = Color(0xFF10B981)
private val DarkEmerald = Color(0xFF047857)
private val LightMint = Color(0xFFD1FAE5)
private val SunnyYellow = Color(0xFFFBBF24)
private val CoralOrange = Color(0xFFFB923C)
private val SoftPurple = Color(0xFF8B5CF6)
private val BackgroundLight = Color(0xFFF8FAFC)

@Composable
fun DashboardScreen(
    menuViewModel: MenuViewModel,
    onNavigateToMenuList: () -> Unit,
    onNavigateToForm: () -> Unit
) {
    val menus by menuViewModel.allMenus.collectAsState()

    val totalMenu = menus.size
    val totalKategori = menus.map { it.kategori }.distinct().size

    val rataHarga = if (menus.isEmpty()) 0 else {
        menus.map { it.harga }.average().toInt()
    }

    val menuLengkap = menus.count {
        it.sumberKarbohidrat.isNotBlank() &&
                it.sumberProtein.isNotBlank() &&
                it.sayurAtauBuah.isNotBlank()
    }

    val rupiah = NumberFormat.getCurrencyInstance(
        Locale("id", "ID")
    ).apply {
        maximumFractionDigits = 0
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundLight)
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Colorful Header Banner with Gradient
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        brush = Brush.linearGradient(
                            colors = listOf(DarkEmerald, PrimaryGreen, Color(0xFF34D399))
                        )
                    )
                    .padding(24.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = Color.White.copy(alpha = 0.2f)
                        ) {
                            Text(
                                "🥗 Kantin Sehat & Interaktif",
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                color = Color.White,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(Modifier.height(10.dp))
                        Text(
                            "HealthyCanteen",
                            style = MaterialTheme.typography.headlineMedium,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            "Kenali Menu, Pilih Lebih Bijak Setiap Hari!",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White.copy(alpha = 0.9f)
                        )
                    }
                    Box(
                        modifier = Modifier
                            .size(60.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.25f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("🏫", fontSize = 30.sp)
                    }
                }
            }
        }

        // Greeting & Quick Action Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    "Halo, Sobat Sehat! 👋",
                    style = MaterialTheme.typography.titleLarge,
                    color = DarkEmerald,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Berikut ringkasan menu hari ini",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
            }
        }

        // Summary Cards Grid / List with vibrant colors
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ColorfulSummaryCard(
                modifier = Modifier.weight(1f),
                title = "Total Menu",
                value = totalMenu.toString(),
                icon = "🍱",
                containerColor = LightMint,
                textColor = DarkEmerald
            )
            ColorfulSummaryCard(
                modifier = Modifier.weight(1f),
                title = "Kategori",
                value = totalKategori.toString(),
                icon = "🏷️",
                containerColor = Color(0xFFFEF3C7),
                textColor = Color(0xFFB45309)
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ColorfulSummaryCard(
                modifier = Modifier.weight(1f),
                title = "Rata-rata Harga",
                value = rupiah.format(rataHarga),
                icon = "💰",
                containerColor = Color(0xFFFFEDD5),
                textColor = Color(0xFFC2410C)
            )
            ColorfulSummaryCard(
                modifier = Modifier.weight(1f),
                title = "Komplit 3+ Gizi",
                value = menuLengkap.toString(),
                icon = "🌟",
                containerColor = Color(0xFFEDE9FE),
                textColor = Color(0xFF6D28D9)
            )
        }

        Spacer(Modifier.height(8.dp))

        // Action Buttons with rich styling & icons
        Button(
            onClick = onNavigateToMenuList,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = PrimaryGreen)
        ) {
            Text("🍽️  Lihat & Kelola Daftar Menu", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }

        OutlinedButton(
            onClick = onNavigateToForm,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = DarkEmerald)
        ) {
            Text("✨  + Tambah Menu Baru", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(Modifier.height(12.dp))

        // Educational Info Footer Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("💡", fontSize = 28.sp)
                Column {
                    Text(
                        "Tips Gizi Seimbang",
                        fontWeight = FontWeight.Bold,
                        color = DarkEmerald,
                        fontSize = 14.sp
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                        "Informasi edukatif berdasarkan komponen menu. Pilih karbohidrat kompleks, protein berkualitas, dan sayur/buah segar!",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.DarkGray
                    )
                }
            }
        }
    }
}

@Composable
private fun ColorfulSummaryCard(
    modifier: Modifier = Modifier,
    title: String,
    value: String,
    icon: String,
    containerColor: Color,
    textColor: Color
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = containerColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(icon, fontSize = 26.sp)
                Surface(
                    shape = CircleShape,
                    color = Color.White.copy(alpha = 0.6f)
                ) {
                    Box(modifier = Modifier.size(8.dp))
                }
            }
            Text(
                text = value,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = textColor,
                maxLines = 1
            )
            Text(
                text = title,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                color = textColor.copy(alpha = 0.8f)
            )
        }
    }
}
