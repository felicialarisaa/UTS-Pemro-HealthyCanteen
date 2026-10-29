package com.example.healthycanteen

data class MenuKantin(
    val nama: String,
    val kategori: String,
    val kelompokPangan: Set<String>,
    val metodeMemasak: String,
    val harga: Int,
    val catatan: String,
) {
    val skorEdukatif: Int
        get() = kelompokPangan.size.coerceIn(1, 3)
}
