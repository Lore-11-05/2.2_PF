package com.example.smartinventoryanalyzer

data class Producto(
    val nombre: String,
    val categoria: String?,
    val precio: Double,
    val existencia: Int
)