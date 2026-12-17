package com.example.healthycanteen

import kotlinx.coroutines.flow.Flow

class MenuRepository(
    private val menuDao: CanteenMenuDao,
) {

    // Mengambil seluruh data menu
    val allMenus: Flow<List<CanteenMenuEntity>>
        get() = menuDao.getAllMenus()

    // Mengambil menu berdasarkan ID
    suspend fun getMenuById(id: Int): CanteenMenuEntity? {
        return menuDao.getMenuById(id)
    }

    // Menambahkan menu baru
    suspend fun insertMenu(menu: CanteenMenuEntity) {
        menuDao.insertMenu(menu)
    }

    // Mengubah data menu
    suspend fun updateMenu(menu: CanteenMenuEntity) {
        menuDao.updateMenu(menu)
    }

    // Menghapus data menu
    suspend fun deleteMenu(menu: CanteenMenuEntity) {
        menuDao.deleteMenu(menu)
    }
}
