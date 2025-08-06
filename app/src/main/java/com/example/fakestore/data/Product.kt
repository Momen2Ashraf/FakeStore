package com.example.fakestore.data

data class Product(
    val id: Int = 1,
    val title: String = "",
    val price: Int = 0,
    val description: String = "" ,
    val images: List<String> = emptyList(),
    val createdAt : String = "",
    val updatedAt : String = "",
)
