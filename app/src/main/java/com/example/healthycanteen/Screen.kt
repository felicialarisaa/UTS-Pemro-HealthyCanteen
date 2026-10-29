package com.example.healthycanteen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Locale

@Composable
fun HealthyCanteenScreen() {
    val daftarMenu = remember {
        mutableStateListOf<MenuKantin>()
    }

    val jumlahKelompokPangan = daftarMenu
        .flatMap { it.kelompokPangan }
        .toSet()
        .size

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7FAF6)),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            // HEADER
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF218566),
                ),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(
                        modifier = Modifier.weight(1f),
                    ) {
                        Text(
                            text = "HealthyCanteen",
                            color = Color.White,
                            fontSize = 25.sp,
                            fontWeight = FontWeight.Bold,
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "Kenali Menu, Pilih Lebih Bijak!",
                            color = Color(0xFFE4F6EA),
                            fontSize = 13.sp,
                        )
                    }

                    Text(
                        text = "🥗",
                        fontSize = 38.sp,
                    )
                }
            }
        }

        item {
            Text(
                text = "Halo! Yuk, kenali menu kantin 🌱",
                color = Color(0xFF214D3B),
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold,
            )
        }

        item {
            // RINGKASAN OTOMATIS
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Card(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFDDF3E7),
                    ),
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Text("🍱", fontSize = 25.sp)

                        Text(
                            text = daftarMenu.size.toString(),
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF214D3B),
                        )

                        Text(
                            text = "Menu tercatat",
                            fontSize = 13.sp,
                            color = Color(0xFF214D3B),
                        )
                    }
                }

                Card(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFFFF3D6),
                    ),
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Text("🥦", fontSize = 25.sp)

                        Text(
                            text = "$jumlahKelompokPangan/3",
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF214D3B),
                        )

                        Text(
                            text = "Kelompok pangan",
                            fontSize = 13.sp,
                            color = Color(0xFF214D3B),
                        )
                    }
                }
            }
        }

        item {
            // FORMULIR MENU
            MenuForm { nama, kategori, kelompok, metode, harga, catatan ->
                daftarMenu.add(
                    MenuKantin(
                        nama = nama,
                        kategori = kategori,
                        kelompokPangan = kelompok,
                        metodeMemasak = metode,
                        harga = harga,
                        catatan = catatan,
                    ),
                )
            }
        }

        item {
            Text(
                text = "Daftar Menu 🍽️",
                color = Color(0xFF214D3B),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
            )
        }

        if (daftarMenu.isEmpty()) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White,
                    ),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text("🥗", fontSize = 36.sp)

                        Text(
                            text = "Belum ada menu",
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF214D3B),
                        )

                        Text(
                            text = "Tambahkan menu melalui formulir di atas.",
                            color = Color.Gray,
                            fontSize = 13.sp,
                        )
                    }
                }
            }
        } else {
            items(daftarMenu) { menu ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White,
                    ),
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = menu.nama,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF214D3B),
                                )

                                Text(
                                    text = "${menu.kategori} • ${menu.metodeMemasak}",
                                    fontSize = 12.sp,
                                    color = Color.Gray,
                                )
                            }

                            Text(
                                text = "Rp${"%,d".format(Locale.forLanguageTag("id-ID"), menu.harga)}",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF218566),
                            )
                        }

                        Text(
                            text = "Kelompok pangan",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFF214D3B),
                        )

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            menu.kelompokPangan.forEach { kelompok ->
                                Card(
                                    shape = RoundedCornerShape(12.dp),
                                    colors = CardDefaults.cardColors(
                                        containerColor = when (kelompok) {
                                            "Karbohidrat" -> Color(0xFFFFF3D6)
                                            "Protein" -> Color(0xFFFFE2D6)
                                            else -> Color(0xFFDDF3E7)
                                        },
                                    ),
                                ) {
                                    Text(
                                        text = kelompok,
                                        modifier = Modifier.padding(
                                            horizontal = 10.dp,
                                            vertical = 6.dp,
                                        ),
                                        fontSize = 11.sp,
                                        color = Color(0xFF214D3B),
                                    )
                                }
                            }
                        }

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    Color(0xFFF7FAF6),
                                    RoundedCornerShape(12.dp),
                                )
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Column {
                                Text(
                                    text = "Skor edukatif",
                                    fontSize = 12.sp,
                                    color = Color.Gray,
                                )

                                Text(
                                    text = "${menu.skorEdukatif}/3",
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF218566),
                                )
                            }

                            Text(
                                text = when (menu.skorEdukatif) {
                                    3 -> "🌟 Lengkap"
                                    2 -> "🌱 Cukup beragam"
                                    else -> "🥗 Perlu variasi"
                                },
                                fontSize = 12.sp,
                                color = Color(0xFF214D3B),
                            )
                        }

                        if (menu.catatan.isNotBlank()) {
                            Text(
                                text = "Catatan: ${menu.catatan}",
                                fontSize = 12.sp,
                                color = Color.Gray,
                            )
                        }
                    }
                }
            }
        }
    }
}
