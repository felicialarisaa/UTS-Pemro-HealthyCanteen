package com.example.healthycanteen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val PrimaryGreen = Color(0xFF10B981)
private val DarkEmerald = Color(0xFF047857)
private val LightMint = Color(0xFFD1FAE5)
private val BackgroundLight = Color(0xFFF8FAFC)
private val CoralRed = Color(0xFFEF4444)

@Composable
fun MenuFormScreen(
    menuViewModel: MenuViewModel,
    menuId: Int?,
    onNavigateBack: () -> Unit
) {
    var nama by rememberSaveable(menuId) { mutableStateOf("") }
    var kategori by rememberSaveable(menuId) { mutableStateOf("") }
    var karbo by rememberSaveable(menuId) { mutableStateOf("") }
    var protein by rememberSaveable(menuId) { mutableStateOf("") }
    var sayur by rememberSaveable(menuId) { mutableStateOf("") }
    var pengolahan by rememberSaveable(menuId) { mutableStateOf("") }
    var harga by rememberSaveable(menuId) { mutableStateOf("") }
    var catatan by rememberSaveable(menuId) { mutableStateOf("") }

    var error by remember { mutableStateOf("") }
    var loading by remember { mutableStateOf(menuId != null) }

    LaunchedEffect(menuId) {
        if (menuId != null) {
            val old = menuViewModel.getMenuById(menuId)

            if (old != null) {
                nama = old.nama
                kategori = old.kategori
                karbo = old.sumberKarbohidrat
                protein = old.sumberProtein
                sayur = old.sayurAtauBuah
                pengolahan = old.jenisPengolahan
                harga = old.harga.toString()
                catatan = old.catatan
            } else {
                error = "Data menu tidak ditemukan."
            }
        }
        loading = false
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundLight)
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    if (menuId == null) "Tambah Menu✨" else "Ubah Menu ✏️",
                    style = MaterialTheme.typography.headlineMedium,
                    color = DarkEmerald,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Lengkapi informasi komponen gizi menu kantin",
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
                    Text("📝", fontSize = 24.sp)
                }
            }
        }

        Spacer(Modifier.height(4.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                InputField("Nama Menu *", nama, "🍽️") { nama = it }
                InputField("Kategori (Contoh: Makanan Utama, Minuman) *", kategori, "🏷️") { kategori = it }
                InputField("Sumber Karbohidrat (Contoh: Nasi Merah, Kentang) *", karbo, "🌾") { karbo = it }
                InputField("Sumber Protein (Contoh: Ayam, Tahu, Telur) *", protein, "🥩") { protein = it }
                InputField("Sayur atau Buah (Contoh: Bayam, Jeruk) *", sayur, "🥦") { sayur = it }
                InputField("Jenis Pengolahan (Contoh: Rebus, Kukus, Tumis) *", pengolahan, "🍳") { pengolahan = it }

                // Harga
                OutlinedTextField(
                    value = harga,
                    onValueChange = {
                        if (it.all(Char::isDigit)) harga = it
                    },
                    label = { Text("Harga (Rupiah) *") },
                    leadingIcon = { Text("💰", fontSize = 18.sp) },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    ),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = PrimaryGreen,
                        unfocusedBorderColor = Color.LightGray,
                        focusedContainerColor = BackgroundLight,
                        unfocusedContainerColor = BackgroundLight
                    )
                )

                // Catatan
                OutlinedTextField(
                    value = catatan,
                    onValueChange = { catatan = it },
                    label = { Text("Catatan Tambahan (Opsional)") },
                    leadingIcon = { Text("📝", fontSize = 18.sp) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    minLines = 3,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = PrimaryGreen,
                        unfocusedBorderColor = Color.LightGray,
                        focusedContainerColor = BackgroundLight,
                        unfocusedContainerColor = BackgroundLight
                    )
                )
            }
        }

        if (error.isNotBlank()) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFEE2E2))
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("⚠️", fontSize = 20.sp)
                    Text(
                        error,
                        color = CoralRed,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
            }
        }

        Spacer(Modifier.height(8.dp))

        Button(
            onClick = {
                val nominal = harga.toIntOrNull()

                error = when {
                    nama.isBlank() -> "Nama menu wajib diisi."
                    kategori.isBlank() -> "Kategori wajib diisi."
                    karbo.isBlank() -> "Sumber karbohidrat wajib diisi."
                    protein.isBlank() -> "Sumber protein wajib diisi."
                    sayur.isBlank() -> "Sayur atau buah wajib diisi."
                    pengolahan.isBlank() -> "Jenis pengolahan wajib diisi."
                    nominal == null -> "Harga harus berupa angka yang valid."
                    nominal <= 0 -> "Harga harus lebih dari nol (0)."
                    else -> ""
                }

                if (error.isEmpty() && nominal != null) {
                    val data = CanteenMenuEntity(
                        id = menuId ?: 0,
                        nama = nama.trim(),
                        kategori = kategori.trim(),
                        sumberKarbohidrat = karbo.trim(),
                        sumberProtein = protein.trim(),
                        sayurAtauBuah = sayur.trim(),
                        jenisPengolahan = pengolahan.trim(),
                        harga = nominal,
                        catatan = catatan.trim()
                    )

                    if (menuId == null) {
                        menuViewModel.insertMenu(data)
                    } else {
                        menuViewModel.updateMenu(data)
                    }

                    onNavigateBack()
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = PrimaryGreen),
            enabled = !loading
        ) {
            Text(if (menuId == null) "💾 Simpan Menu" else "💾 Simpan Perubahan", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }

        OutlinedButton(
            onClick = onNavigateBack,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = DarkEmerald)
        ) {
            Text("⬅️ Batal", fontSize = 15.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun InputField(
    label: String,
    value: String,
    icon: String = "📌",
    onChange: (String) -> Unit
) {
    OutlinedTextField(
        value = value,
        onValueChange = onChange,
        label = { Text(label) },
        leadingIcon = { Text(icon, fontSize = 18.sp) },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        singleLine = true,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = PrimaryGreen,
            unfocusedBorderColor = Color.LightGray,
            focusedContainerColor = BackgroundLight,
            unfocusedContainerColor = BackgroundLight
        )
    )
}
