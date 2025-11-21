package com.edu.uptc.ejerciciosdidacticos.venta.data

data class VentaDTO(
    var id: Int,
    var bikeCode: String,
    var customerName: String,
    var quantity: Int,
    var totalAmount: Double,
    var saleDate: String
)