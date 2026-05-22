package com.example.data.db

import androidx.room.*
import com.example.data.model.Order
import com.example.data.model.StockAlert
import kotlinx.coroutines.flow.Flow

@Dao
interface OrderDao {
    // Orders Queries
    @Query("SELECT * FROM orders ORDER BY dateMillis DESC")
    fun getAllOrders(): Flow<List<Order>>

    @Query("SELECT * FROM orders WHERE trackingNumber = :trackingNum LIMIT 1")
    suspend fun getOrderByTracking(trackingNum: String): Order?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrder(order: Order): Long

    @Update
    suspend fun updateOrder(order: Order)

    @Query("DELETE FROM orders WHERE id = :orderId")
    suspend fun deleteOrderById(orderId: Int)

    // Stock Alerts Queries
    @Query("SELECT * FROM stock_alerts WHERE isDismissed = 0 ORDER BY dateMillis DESC")
    fun getActiveAlerts(): Flow<List<StockAlert>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAlert(alert: StockAlert)

    @Query("UPDATE stock_alerts SET isDismissed = 1 WHERE id = :alertId")
    suspend fun dismissAlert(alertId: Int)
}
