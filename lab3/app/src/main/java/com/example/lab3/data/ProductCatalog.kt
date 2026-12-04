package com.example.lab3.data

import com.example.lab3.model.Product

object ProductCatalog {

    val products = listOf(
        Product(
            id = 1,
            name = "Ноутбук",
            price = 50000,
            description = "Лёгкий ноутбук для работы и учёбы, 16 ГБ памяти"
        ),
        Product(
            id = 2,
            name = "Смартфон",
            price = 30000,
            description = "Смартфон с ярким экраном и хорошей камерой"
        ),
        Product(
            id = 3,
            name = "Наушники",
            price = 5000,
            description = "Беспроводные наушники с шумоподавлением"
        )
    )

    fun findById(id: Int): Product? = products.find { it.id == id }
}
