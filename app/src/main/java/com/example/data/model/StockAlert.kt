package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "stock_alerts")
data class StockAlert(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val description: String,
    val containerCode: String,
    val arrivalTime: String,
    val isDismissed: Boolean = false,
    val iconType: String = "CONTAINER", // "CONTAINER", "SALE", "WORKSHOP"
    val dateMillis: Long = System.currentTimeMillis()
)
