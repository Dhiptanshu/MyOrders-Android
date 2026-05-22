package com.example.myordersapp

data class Order(
    val id: String,
    val vehicleName: String,
    val date: String,
    val time: String,
    val price: Double,
    val pickupAddress: String,
    val dropAddress: String,
    val status: OrderStatus
)

enum class OrderStatus(val text: String) {
    COMPLETED("COMPLETED"),
    CANCELLED("CANCELLED")
}
