package com.example.healthycanteen

import androidx.room.Entity
import androidx.room.PrimaryKey

@Suppress("unused")
@Entity(tableName = "canteen_menus")
data class CanteenMenuEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nama: String,
    val kategori: String,
    val sumberKarbohidrat: String,
    val sumberProtein: String,
    val sayurAtauBuah: String,
    val jenisPengolahan: String,
    val harga: Int,
    val catatan: String,
)
