package com.example.data.repository

import com.example.data.db.OrderDao
import com.example.data.model.Order
import com.example.data.model.StockAlert
import kotlinx.coroutines.flow.Flow

class OrderRepository(private val orderDao: OrderDao) {

    val allOrders: Flow<List<Order>> = orderDao.getAllOrders()
    val activeAlerts: Flow<List<StockAlert>> = orderDao.getActiveAlerts()

    suspend fun getOrderByTracking(trackingNum: String): Order? {
        return orderDao.getOrderByTracking(trackingNum)
    }

    suspend fun insertOrder(order: Order): Long {
        return orderDao.insertOrder(order)
    }

    suspend fun updateOrder(order: Order) {
        orderDao.updateOrder(order)
    }

    suspend fun deleteOrder(orderId: Int) {
        orderDao.deleteOrderById(orderId)
    }

    suspend fun insertAlert(alert: StockAlert) {
        orderDao.insertAlert(alert)
    }

    suspend fun dismissAlert(alertId: Int) {
        orderDao.dismissAlert(alertId)
    }
}
