package com.example.data.model

data class CartItem(
    val furnitureItemId: String,
    val quantity: Int,
    val selectedWood: String,
    val selectedColor: String? = null
) {
    fun getProduct(catalog: List<FurnitureItem> = CatalogProvider.items): FurnitureItem? {
        return catalog.find { it.id == furnitureItemId }
    }
}
