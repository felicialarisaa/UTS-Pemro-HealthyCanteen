package com.example.healthycanteen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
private val CoralRed = Color(0xFFEF4444)

@Composable
fun DetailMenuScreen(
    menuViewModel: MenuViewModel,
    menuId: Int,
    onNavigateBack: () -> Unit,
    onNavigateToEdit: (Int) -> Unit
) {
    var menu by remember { mutableStateOf<CanteenMenuEntity?>(null) }
    var isLoading by remember { mutableStateOf(true) }
    var showDeleteDialog by remember { mutableStateOf(false) }

    LaunchedEffect(menuId) {
        menu = menuViewModel.getMenuById(menuId)
        isLoading = false
    }

    val rupiahFormat = NumberFormat.getCurrencyInstance(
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
        // Top Header Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Detail Menu 📋",
                    style = MaterialTheme.typography.headlineMedium,
                    color = DarkEmerald,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Informasi lengkap komponen menu sehat",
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
                    Text("✨", fontSize = 24.sp)
                }
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        when {
            isLoading -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(50.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = PrimaryGreen)
                }
            }

            menu == null -> {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text("⚠️", fontSize = 40.sp)
                        Text("Data menu tidak ditemukan.", fontWeight = FontWeight.Bold, color = DarkEmerald)
                        Button(
                            onClick = onNavigateBack,
                            colors = ButtonDefaults.buttonColors(containerColor = PrimaryGreen)
                        ) {
                            Text("Kembali")
                        }
                    }
                }
            }

            else -> {
                val data = menu!!

                // Main Title Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = LightMint
                            ) {
                                Text(
                                    text = data.kategori,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                    color = DarkEmerald,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp
                                )
                            }
                            Text(
                                text = rupiahFormat.format(data.harga),
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = PrimaryGreen
                            )
                        }

                        Text(
                            text = data.nama,
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = DarkEmerald
                        )
                    }
                }

                // Details Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        DetailItem("Sumber Karbohidrat", data.sumberKarbohidrat.ifBlank { "Tidak ada" }, "🌾")
                        HorizontalDivider(color = Color.LightGray.copy(alpha = 0.3f))
                        DetailItem("Sumber Protein", data.sumberProtein.ifBlank { "Tidak ada" }, "🥩")
                        HorizontalDivider(color = Color.LightGray.copy(alpha = 0.3f))
                        DetailItem("Sayur atau Buah", data.sayurAtauBuah.ifBlank { "Tidak ada" }, "🥦")
                        HorizontalDivider(color = Color.LightGray.copy(alpha = 0.3f))
                        DetailItem("Jenis Pengolahan", data.jenisPengolahan.ifBlank { "Tidak ada" }, "🍳")
                        HorizontalDivider(color = Color.LightGray.copy(alpha = 0.3f))
                        DetailItem("Catatan", data.catatan.ifBlank { "Tidak ada catatan khusus" }, "📝")
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Action Buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedButton(
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp),
                        onClick = { onNavigateToEdit(data.id) },
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = DarkEmerald)
                    ) {
                        Text("✏️ Ubah Menu", fontWeight = FontWeight.Bold)
                    }

                    Button(
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp),
                        onClick = { showDeleteDialog = true },
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = CoralRed)
                    ) {
                        Text("🗑️ Hapus Menu", fontWeight = FontWeight.Bold, color = Color.White)
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                TextButton(
                    onClick = onNavigateBack,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("⬅️ Kembali ke Daftar Menu", color = DarkEmerald, fontWeight = FontWeight.Bold)
                }

                if (showDeleteDialog) {
                    AlertDialog(
                        onDismissRequest = {
                            showDeleteDialog = false
                        },
                        shape = RoundedCornerShape(24.dp),
                        title = {
                            Text("Hapus Menu ⚠️", fontWeight = FontWeight.Bold, color = DarkEmerald)
                        },
                        text = {
                            Text(
                                "Apakah kamu yakin ingin menghapus menu '${data.nama}'? Tindakan ini tidak dapat dibatalkan."
                            )
                        },
                        confirmButton = {
                            Button(
                                onClick = {
                                    menuViewModel.deleteMenu(data)
                                    showDeleteDialog = false
                                    onNavigateBack()
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = CoralRed),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text("Hapus", color = Color.White)
                            }
                        },
                        dismissButton = {
                            OutlinedButton(
                                onClick = {
                                    showDeleteDialog = false
                                },
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text("Batal")
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun DetailItem(
    label: String,
    value: String,
    icon: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            shape = RoundedCornerShape(12.dp),
            color = LightMint,
            modifier = Modifier.size(40.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(icon, fontSize = 18.sp)
            }
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = Color.Gray
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.SemiBold,
                color = DarkEmerald
            )
        }
    }
}
