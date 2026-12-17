
package com.example.healthycanteen

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Suppress("unused")
@Dao
interface CanteenMenuDao {

    // Menampilkan seluruh data menu
    @Query("SELECT * FROM canteen_menus ORDER BY id DESC")
    fun getAllMenus(): Flow<List<CanteenMenuEntity>>

    // Mengambil satu menu berdasarkan ID
    @Query("SELECT * FROM canteen_menus WHERE id = :menuId")
    suspend fun getMenuById(menuId: Int): CanteenMenuEntity?

    // Menambahkan menu baru
    @Insert
    suspend fun insertMenu(menu: CanteenMenuEntity)

    // Mengubah data menu
    @Update
    suspend fun updateMenu(menu: CanteenMenuEntity)

    // Menghapus data menu
    @Delete
    suspend fun deleteMenu(menu: CanteenMenuEntity)
}
