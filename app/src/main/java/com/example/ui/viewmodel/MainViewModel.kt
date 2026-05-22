package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.model.CartItem
import com.example.data.model.CatalogProvider
import com.example.data.model.FurnitureItem
import com.example.data.model.Order
import com.example.data.model.StockAlert
import com.example.data.repository.OrderRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlin.random.Random

enum class ScreenTab {
    HOME,
    SHOWROOM,
    CART,
    TRACKER,
    CONTACT
}

class MainViewModel(private val repository: OrderRepository) : ViewModel() {

    // Active screen navigation
    private val _activeTab = MutableStateFlow(ScreenTab.HOME)
    val activeTab: StateFlow<ScreenTab> = _activeTab.asStateFlow()

    // Shopping Cart state
    private val _cart = MutableStateFlow<List<CartItem>>(emptyList())
    val cart: StateFlow<List<CartItem>> = _cart.asStateFlow()

    // Screen interaction states
    val selectedFurnitureId = MutableStateFlow<String?>(null)
    val orderNotificationToast = MutableStateFlow<String?>(null)

    // Order Tracking search state
    val searchTrackingInput = MutableStateFlow("")
    private val _trackedOrder = MutableStateFlow<Order?>(null)
    val trackedOrder: StateFlow<Order?> = _trackedOrder.asStateFlow()

    // Room Database Flows
    val allOrders: StateFlow<List<Order>> = repository.allOrders
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val activeAlerts: StateFlow<List<StockAlert>> = repository.activeAlerts
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    init {
        // Pre-populate some playful initial stock alerts on very first launch
        viewModelScope.launch {
            repository.activeAlerts.first().let { currentAlerts ->
                if (currentAlerts.isEmpty()) {
                    repository.insertAlert(
                        StockAlert(
                            title = "Bulk School Steel Containers Unloading",
                            description = "Over 200 adjustable student double desks of Premium Maple laminate just unloaded at Omanjor workshop.",
                            containerCode = "CON-ACC-883",
                            arrivalTime = "Just Now",
                            iconType = "CONTAINER"
                        )
                    )
                    repository.insertAlert(
                        StockAlert(
                            title = "High Mature Mahogany Shipment Gained",
                            description = "Grade-A Solid Mahogany planks received from Ashanti regional suppliers fully seasoned. Ideal for custom bed orders.",
                            containerCode = "MHO-ASH-402",
                            arrivalTime = "2 hours ago",
                            iconType = "WORKSHOP"
                        )
                    )
                }
            }
        }
    }

    fun setTab(tab: ScreenTab) {
        _activeTab.value = tab
    }

    // Cart Management
    fun addToCart(productId: String, wood: String, color: String? = null) {
        val currentList = _cart.value.toMutableList()
        val existingIndex = currentList.indexOfFirst {
            it.furnitureItemId == productId && it.selectedWood == wood && it.selectedColor == color
        }

        if (existingIndex != -1) {
            val existing = currentList[existingIndex]
            currentList[existingIndex] = existing.copy(quantity = existing.quantity + 1)
        } else {
            currentList.add(CartItem(productId, 1, wood, color))
        }
        _cart.value = currentList
        orderNotificationToast.value = "Added to Showroom Cart!"
    }

    fun updateCartQuantity(productId: String, wood: String, quantity: Int, color: String? = null) {
        if (quantity <= 0) {
            removeFromCart(productId, wood, color)
            return
        }
        val currentList = _cart.value.toMutableList()
        val index = currentList.indexOfFirst {
            it.furnitureItemId == productId && it.selectedWood == wood && it.selectedColor == color
        }
        if (index != -1) {
            currentList[index] = currentList[index].copy(quantity = quantity)
            _cart.value = currentList
        }
    }

    fun removeFromCart(productId: String, wood: String, color: String? = null) {
        val currentList = _cart.value.toMutableList()
        currentList.removeAll {
            it.furnitureItemId == productId && it.selectedWood == wood && it.selectedColor == color
        }
        _cart.value = currentList
        orderNotificationToast.value = "Item removed from Cart."
    }

    fun clearCart() {
        _cart.value = emptyList()
    }

    // Checkout and placing orders
    fun checkout(name: String, phone: String, address: String, deliveryType: String) {
        if (_cart.value.isEmpty()) return

        val itemsList = _cart.value
        val summaryItems = itemsList.mapNotNull { cartItem ->
            val product = cartItem.getProduct()
            if (product != null) {
                "${cartItem.quantity}x ${product.name} (${cartItem.selectedWood}${cartItem.selectedColor?.let { ", $it" } ?: ""})"
            } else null
        }.joinToString(", ")

        val grandTotal = itemsList.sumOf { cartItem ->
            val product = cartItem.getProduct()
            (product?.priceGHS ?: 0.0) * cartItem.quantity
        }

        // Generate a GHS tracking number (e.g. FAV-2026-X839)
        val randCode = (1000..9999).random()
        val trackingNum = "FAV-2026-$randCode"

        val newOrder = Order(
            trackingNumber = trackingNum,
            customerName = name,
            customerPhone = phone,
            deliveryAddress = address,
            deliveryType = deliveryType,
            itemsSummary = summaryItems,
            totalAmountGHS = grandTotal,
            deliveryStatus = "Workshop Assembly" // Starts at Ghana assembly
        )

        viewModelScope.launch {
            repository.insertOrder(newOrder)
            // Auto search the newly created tracking number
            searchTrackingInput.value = trackingNum
            _trackedOrder.value = newOrder
            clearCart()
            _activeTab.value = ScreenTab.TRACKER
            orderNotificationToast.value = "Order Placed! Track your shipment."
        }
    }

    // Track order lookup
    fun searchAndTrackOrder(trackingNum: String) {
        viewModelScope.launch {
            val result = repository.getOrderByTracking(trackingNum.trim().uppercase())
            _trackedOrder.value = result
            if (result == null) {
                orderNotificationToast.value = "Tracking number not found in Accra."
            }
        }
    }

    // Simulate "Flash Stock Container Arrival"
    fun simulateNewContainerArrival() {
        val titles = listOf(
            "Port Cargo Cleared: High Steel Desk Stands",
            "Timber Log Truck Arrived at Odorkor Workshop",
            "Import Container Docked: Ergonomic Mesh Spindles"
        )
        val details = listOf(
            "Direct shipment of heavy adjustable steel desk legs has successfully been transported. Place bulk custom orders now for quick delivery.",
            "Fresh solid oak logs loaded and delivered from Volta region. Fully ready for custom dining set carvings.",
            "Containers with 500 sets of dual tension mesh backing just arrived to replenish our high-demand task chairs."
        )
        val codes = listOf("CON-TEM-403", "LOG-VOL-902", "SPL-ACC-718")
        val types = listOf("CONTAINER", "WORKSHOP", "CONTAINER")

        val randomIndex = Random.nextInt(titles.size)

        val sampleAlert = StockAlert(
            title = titles[randomIndex],
            description = details[randomIndex],
            containerCode = codes[randomIndex],
            arrivalTime = "Just Now",
            iconType = types[randomIndex]
        )

        viewModelScope.launch {
            repository.insertAlert(sampleAlert)
            orderNotificationToast.value = "🔔 App Notification: New furniture container arrived!"
        }
    }

    fun dismissAlert(alertId: Int) {
        viewModelScope.launch {
            repository.dismissAlert(alertId)
        }
    }

    // Progress Order Status (Helper for local simulation/demo purposes)
    fun advanceOrderStatus(order: Order) {
        val nextStatus = when (order.deliveryStatus) {
            "Workshop Assembly" -> "Processing"
            "Processing" -> "In Transit"
            "In Transit" -> "Out for Delivery"
            "Out for Delivery" -> "Delivered"
            else -> "Workshop Assembly"
        }
        val updatedOrder = order.copy(deliveryStatus = nextStatus)
        viewModelScope.launch {
            repository.updateOrder(updatedOrder)
            _trackedOrder.value = updatedOrder
            orderNotificationToast.value = "Ghana Shipment status advanced to $nextStatus"
        }
    }

    // Factory Provider
    class Factory(private val repository: OrderRepository) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
                @Suppress("UNCHECKED_CAST")
                return MainViewModel(repository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
