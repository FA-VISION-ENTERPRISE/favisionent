package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "orders")
data class Order(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val trackingNumber: String,
    val customerName: String,
    val customerPhone: String,
    val deliveryAddress: String,
    val deliveryType: String,
    val itemsSummary: String,
    val totalAmountGHS: Double,
    val deliveryStatus: String, // "Workshop Assembly", "Processing", "In Transit", "Out for Delivery", "Delivered"
    val dateMillis: Long = System.currentTimeMillis()
)
