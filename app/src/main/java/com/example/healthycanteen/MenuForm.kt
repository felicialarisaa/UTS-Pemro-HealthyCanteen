package com.example.healthycanteen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuForm(
    onSave: (
        String,
        String,
        Set<String>,
        String,
        Int,
        String,
    ) -> Unit,
) {
    var namaMenu by remember { mutableStateOf("") }
    var kategori by remember { mutableStateOf("") }
    var metodeMemasak by remember { mutableStateOf("") }
    var harga by remember { mutableStateOf("") }
    var catatan by remember { mutableStateOf("") }

    var karbohidrat by remember { mutableStateOf(value = false) }
    var protein by remember { mutableStateOf(value = false) }
    var sayurBuah by remember { mutableStateOf(value = false) }

    var kategoriTerbuka by remember { mutableStateOf(value = false) }
    var metodeTerbuka by remember { mutableStateOf(value = false) }
    var daftarError by remember { mutableStateOf(listOf<String>()) }

    val pilihanKategori = listOf(
        "Makanan utama",
        "Camilan",
        "Minuman",
        "Lainnya",
    )

    val pilihanMetode = listOf(
        "Rebus",
        "Kukus",
        "Panggang",
        "Tumis",
        "Goreng",
        "Lainnya",
    )

    fun resetForm() {
        namaMenu = ""
        kategori = ""
        metodeMemasak = ""
        harga = ""
        catatan = ""
        karbohidrat = false
        protein = false
        sayurBuah = false
        daftarError = emptyList()
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color.White,
        ),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(
                text = "Tambah Menu 🍽️",
                color = Color(0xFF214D3B),
            )

            OutlinedTextField(
                value = namaMenu,
                onValueChange = { namaMenu = it },
                label = { Text("Nama menu *") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
            )

            // Dropdown kategori
            ExposedDropdownMenuBox(
                expanded = kategoriTerbuka,
                onExpandedChange = {
                    kategoriTerbuka = !kategoriTerbuka
                },
            ) {
                OutlinedTextField(
                    value = kategori,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Kategori *") },
                    placeholder = { Text("Pilih kategori") },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(
                            expanded = kategoriTerbuka,
                        )
                    },
                    modifier = Modifier
                        .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                        .fillMaxWidth(),
                    singleLine = true,
                )

                ExposedDropdownMenu(
                    expanded = kategoriTerbuka,
                    onDismissRequest = {
                        kategoriTerbuka = false
                    },
                ) {
                    pilihanKategori.forEach { pilihan ->
                        DropdownMenuItem(
                            text = { Text(pilihan) },
                            onClick = {
                                kategori = pilihan
                                kategoriTerbuka = false
                            },
                        )
                    }
                }
            }

            Text("Kelompok pangan *")

            Row {
                Checkbox(
                    checked = karbohidrat,
                    onCheckedChange = { karbohidrat = it },
                )
                Text(
                    text = "Karbohidrat",
                    modifier = Modifier.padding(top = 12.dp),
                )
            }

            Row {
                Checkbox(
                    checked = protein,
                    onCheckedChange = { protein = it },
                )
                Text(
                    text = "Protein",
                    modifier = Modifier.padding(top = 12.dp),
                )
            }

            Row {
                Checkbox(
                    checked = sayurBuah,
                    onCheckedChange = { sayurBuah = it },
                )
                Text(
                    text = "Sayur/buah",
                    modifier = Modifier.padding(top = 12.dp),
                )
            }

            // Dropdown metode memasak
            ExposedDropdownMenuBox(
                expanded = metodeTerbuka,
                onExpandedChange = {
                    metodeTerbuka = !metodeTerbuka
                },
            ) {
                OutlinedTextField(
                    value = metodeMemasak,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Metode memasak *") },
                    placeholder = { Text("Pilih metode memasak") },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(
                            expanded = metodeTerbuka,
                        )
                    },
                    modifier = Modifier
                        .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                        .fillMaxWidth(),
                    singleLine = true,
                )

                ExposedDropdownMenu(
                    expanded = metodeTerbuka,
                    onDismissRequest = {
                        metodeTerbuka = false
                    },
                ) {
                    pilihanMetode.forEach { pilihan ->
                        DropdownMenuItem(
                            text = { Text(pilihan) },
                            onClick = {
                                metodeMemasak = pilihan
                                metodeTerbuka = false
                            },
                        )
                    }
                }
            }

            OutlinedTextField(
                value = harga,
                onValueChange = { harga = it },
                label = { Text("Harga (Rp) *") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
            )

            OutlinedTextField(
                value = catatan,
                onValueChange = { catatan = it },
                label = { Text("Catatan (opsional)") },
                modifier = Modifier.fillMaxWidth(),
            )

            // Menampilkan semua pesan error sekaligus
            if (daftarError.isNotEmpty()) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    daftarError.forEach { error ->
                        Text(
                            text = "• $error",
                            color = Color.Red,
                        )
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Button(
                    onClick = {
                        val hargaAngka = harga.toIntOrNull()

                        val kelompok = buildSet {
                            if (karbohidrat) add("Karbohidrat")
                            if (protein) add("Protein")
                            if (sayurBuah) add("Sayur/buah")
                        }

                        val errorBaru = mutableListOf<String>()

                        if (namaMenu.isBlank()) {
                            errorBaru.add("Nama menu wajib diisi.")
                        }

                        if (kategori.isBlank()) {
                            errorBaru.add("Pilih kategori menu.")
                        }

                        if (kelompok.isEmpty()) {
                            errorBaru.add(
                                "Pilih minimal satu kelompok pangan.",
                            )
                        }

                        if (metodeMemasak.isBlank()) {
                            errorBaru.add("Pilih metode memasak.")
                        }

                        if (harga.isBlank()) {
                            errorBaru.add("Harga wajib diisi.")
                        } else if (hargaAngka == null) {
                            errorBaru.add(
                                "Harga harus berupa angka bulat.",
                            )
                        } else if (hargaAngka <= 0) {
                            errorBaru.add(
                                "Harga harus lebih dari 0.",
                            )
                        }

                        daftarError = errorBaru

                        if ((errorBaru.isEmpty()) && (hargaAngka != null)) {
                            onSave(
                                namaMenu.trim(),
                                kategori,
                                kelompok,
                                metodeMemasak,
                                hargaAngka,
                                catatan.trim(),
                            )

                            resetForm()
                        }
                    },
                    modifier = Modifier.weight(1f),
                ) {
                    Text("Simpan Menu")
                }

                TextButton(
                    onClick = {
                        resetForm()
                    },
                    modifier = Modifier.weight(1f),
                ) {
                    Text("Reset")
                }
            }
        }
    }
}
