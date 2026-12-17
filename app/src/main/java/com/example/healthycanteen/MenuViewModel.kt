package com.example.healthycanteen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@Suppress("unused")
class MenuViewModel(
    private val repository: MenuRepository,
) : ViewModel() {

    // Mengambil seluruh data menu dari database
    val allMenus = repository.allMenus.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList(),
    )

    // Mengambil menu berdasarkan ID
    suspend fun getMenuById(id: Int): CanteenMenuEntity? {
        return repository.getMenuById(id)
    }

    // Menambahkan menu baru
    fun insertMenu(menu: CanteenMenuEntity) {
        viewModelScope.launch {
            repository.insertMenu(menu)
        }
    }

    // Mengubah data menu
    fun updateMenu(menu: CanteenMenuEntity) {
        viewModelScope.launch {
            repository.updateMenu(menu)
        }
    }

    // Menghapus data menu
    fun deleteMenu(menu: CanteenMenuEntity) {
        viewModelScope.launch {
            repository.deleteMenu(menu)
        }
    }
}
