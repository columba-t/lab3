package com.example.lab3.ui.screens.product

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.lab3.data.ProductCatalog
import com.example.lab3.model.Product

class ProductViewModel(
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val productId: Int = savedStateHandle.get<Int>("productId") ?: -1

    val product: Product? = ProductCatalog.findById(productId)

    var quantity by mutableIntStateOf(1)
        private set

    var isFavorite by mutableStateOf(false)
        private set

    val totalPrice: Int
        get() = (product?.price ?: 0) * quantity

    fun increaseQuantity() {
        quantity++
    }

    fun decreaseQuantity() {
        if (quantity > 1) quantity--
    }

    fun toggleFavorite() {
        isFavorite = !isFavorite
    }
}
