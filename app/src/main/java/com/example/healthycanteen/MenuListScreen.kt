package com.example.healthycanteen

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.NumberFormat
import java.util.Locale

private val PrimaryGreen = Color(0xFF10B981)
private val DarkEmerald = Color(0xFF047857)
private val LightMint = Color(0xFFD1FAE5)
private val BackgroundLight = Color(0xFFF8FAFC)
private val KarboColor = Color(0xFFFEF3C7)
private val ProteinColor = Color(0xFFFFEDD5)
private val SayurColor = Color(0xFFD1FAE5)

@Composable
fun MenuListScreen(
    menuViewModel: MenuViewModel,
    onNavigateToForm: () -> Unit,
    onNavigateToDetail: (Int) -> Unit
) {
    val menus by menuViewModel.allMenus.collectAsState()

    var search by rememberSaveable { mutableStateOf("") }
    var category by rememberSaveable { mutableStateOf("Semua") }
    var sortAscending by rememberSaveable { mutableStateOf(true) }

    val categories = menus.map { it.kategori }.distinct().sorted()

    val filteredMenus = menus
        .filter {
            it.nama.contains(search, ignoreCase = true) &&
                    (category == "Semua" || it.kategori == category)
        }
        .let {
            if (sortAscending) it.sortedBy { menu -> menu.harga }
            else it.sortedByDescending { menu -> menu.harga }
        }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundLight)
            .padding(20.dp)
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    "Daftar Menu 🍽️",
                    style = MaterialTheme.typography.headlineMedium,
                    color = DarkEmerald,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Kelola dan temukan menu sehat kantin",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )
            }
            Surface(
                shape = CircleShape,
                color = LightMint,
                modifier = Modifier.size(48.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text("🥗", fontSize = 24.sp)
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        // Interactive Search Bar
        OutlinedTextField(
            value = search,
            onValueChange = { search = it },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            leadingIcon = {
                Icon(Icons.Default.Search, contentDescription = "Cari", tint = PrimaryGreen)
            },
            trailingIcon = {
                if (search.isNotEmpty()) {
                    IconButton(onClick = { search = "" }) {
                        Icon(Icons.Default.Clear, contentDescription = "Hapus", tint = Color.Gray)
                    }
                }
            },
            placeholder = { Text("Cari nama menu...") },
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = PrimaryGreen,
                unfocusedBorderColor = Color.LightGray,
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White
            )
        )

        Spacer(Modifier.height(14.dp))

        Text("Filter Kategori", style = MaterialTheme.typography.titleMedium, color = DarkEmerald, fontWeight = FontWeight.Bold)

        Spacer(Modifier.height(6.dp))

        // Horizontal Category Filter Chips
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            InteractiveFilterChip(
                label = "Semua",
                selected = category == "Semua",
                onClick = { category = "Semua" }
            )

            categories.forEach { cat ->
                InteractiveFilterChip(
                    label = cat,
                    selected = category == cat,
                    onClick = { category = cat }
                )
            }
        }

        Spacer(Modifier.height(12.dp))

        // Sorting & Count Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(
                onClick = { sortAscending = !sortAscending },
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    if (sortAscending) "📈 Harga: Rendah ke Tinggi" else "📉 Harga: Tinggi ke Rendah",
                    color = DarkEmerald,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Surface(
                shape = RoundedCornerShape(8.dp),
                color = LightMint
            ) {
                Text(
                    "${filteredMenus.size} menu",
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    color = DarkEmerald,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp
                )
            }
        }

        Spacer(Modifier.height(10.dp))

        // Menu List / Empty State
        if (menus.isEmpty()) {
            ColorfulEmptyState("Belum ada menu di kantin.\nYuk, tambahkan menu sehat pertama!")
        } else if (filteredMenus.isEmpty()) {
            ColorfulEmptyState("Menu tidak ditemukan dengan kata kunci atau kategori tersebut.")
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(vertical = 4.dp)
            ) {
                items(filteredMenus, key = { it.id }) { menu ->
                    ColorfulMenuCard(menu) {
                        onNavigateToDetail(menu.id)
                    }
                }
            }
        }

        Spacer(Modifier.height(12.dp))

        // Add Menu Button
        Button(
            onClick = onNavigateToForm,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = PrimaryGreen)
        ) {
            Text("✨ + Tambah Menu Baru", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun InteractiveFilterChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    val backgroundColor by animateColorAsState(
        targetValue = if (selected) PrimaryGreen else Color.White,
        animationSpec = spring(stiffness = Spring.StiffnessMedium)
    )
    val contentColor by animateColorAsState(
        targetValue = if (selected) Color.White else DarkEmerald,
        animationSpec = spring(stiffness = Spring.StiffnessMedium)
    )

    Surface(
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        color = backgroundColor,
        shadowElevation = if (selected) 4.dp else 1.dp
    ) {
        Text(
            text = label,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
            color = contentColor,
            fontWeight = FontWeight.Bold,
            fontSize = 13.sp
        )
    }
}

@Composable
private fun ColorfulMenuCard(
    menu: CanteenMenuEntity,
    onClick: () -> Unit
) {
    val rupiah = NumberFormat.getCurrencyInstance(
        Locale("id", "ID")
    ).apply {
        maximumFractionDigits = 0
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        menu.nama,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = DarkEmerald
                    )
                    Spacer(Modifier.height(2.dp))
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = LightMint
                    ) {
                        Text(
                            text = "${menu.kategori} • ${menu.jenisPengolahan}",
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                            fontSize = 11.sp,
                            color = DarkEmerald,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }

                Text(
                    rupiah.format(menu.harga),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryGreen
                )
            }

            // Food components / nutrition tags
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                if (menu.sumberKarbohidrat.isNotBlank()) {
                    NutritionBadge("🌾 ${menu.sumberKarbohidrat}", KarboColor)
                }
                if (menu.sumberProtein.isNotBlank()) {
                    NutritionBadge("🥩 ${menu.sumberProtein}", ProteinColor)
                }
                if (menu.sayurAtauBuah.isNotBlank()) {
                    NutritionBadge("🥦 ${menu.sayurAtauBuah}", SayurColor)
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Ketuk untuk detail lengkap 🔍",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.Gray
                )
                Text(
                    "Lihat ➡️",
                    style = MaterialTheme.typography.labelMedium,
                    color = PrimaryGreen,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun NutritionBadge(
    text: String,
    backgroundColor: Color
) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = backgroundColor
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            fontSize = 11.sp,
            color = Color.DarkGray,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
private fun ColorfulEmptyState(message: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text("🥗", fontSize = 48.sp)
            Text(
                text = "Informasi",
                fontWeight = FontWeight.Bold,
                color = DarkEmerald,
                fontSize = 16.sp
            )
            Text(
                text = message,
                color = Color.Gray,
                fontSize = 13.sp,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
        }
    }
}
