package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.CartItem
import com.example.ui.theme.CharcoalGray
import com.example.ui.theme.DeepAmber
import com.example.ui.theme.TeakBrown
import com.example.ui.theme.WarmCreamsicle

@Composable
fun CartScreen(
    cartItems: List<CartItem>,
    onUpdateQuantity: (String, String, Int, String?) -> Unit,
    onRemoveItem: (String, String, String?) -> Unit,
    onCheckout: (name: String, phone: String, address: String, deliveryType: String) -> Unit,
    onNavigateToShowroom: () -> Unit
) {
    var nameInput by remember { mutableStateOf("") }
    var phoneInput by remember { mutableStateOf("") }
    var addressInput by remember { mutableStateOf("") }
    var selectedDeliveryType by remember { mutableStateOf("Free Accra Delivery & Assembly") }

    val subtotal = remember(cartItems) {
        cartItems.sumOf { cartItem ->
            val product = cartItem.getProduct()
            (product?.priceGHS ?: 0.0) * cartItem.quantity
        }
    }

    val shippingFee = remember(selectedDeliveryType, cartItems) {
        if (cartItems.isEmpty()) 0.0
        else if (selectedDeliveryType.contains("Accra", ignoreCase = true)) 0.0
        else 350.0 // Flat rate logistics across Ghana for bulk school/home pieces
    }

    val grandTotal = subtotal + shippingFee

    if (cartItems.isEmpty()) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.Default.ShoppingCart,
                    contentDescription = null,
                    tint = Color.LightGray,
                    modifier = Modifier.size(80.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Your Showroom Cart is Empty",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = CharcoalGray
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Explore FA Vision's virtual showroom to find customized beds, luxury sofas, and durable student desks.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 24.dp)
                )
                Spacer(modifier = Modifier.height(24.dp))
                Button(
                    onClick = onNavigateToShowroom,
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Browse Catalog Now", fontWeight = FontWeight.Bold)
                }
            }
        }
    } else {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .testTag("cart_scroll"),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header Page Title
            item {
                Text(
                    text = "🛒 Review Your Customized Order",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Black,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            // Products list
            items(cartItems, key = { "${it.furnitureItemId}_${it.selectedWood}_${it.selectedColor}" }) { cartItem ->
                val fItem = cartItem.getProduct()
                if (fItem != null) {
                    CartRowCard(
                        cartItem = cartItem,
                        product = fItem,
                        onUpdateQty = { qty -> onUpdateQuantity(fItem.id, cartItem.selectedWood, qty, cartItem.selectedColor) },
                        onRemove = { onRemoveItem(fItem.id, cartItem.selectedWood, cartItem.selectedColor) }
                    )
                }
            }

            // Sourcing & Delivery Terms banner (Panel 5 info)
            item {
                GhanaSourcingTermsCard()
            }

            // Billing Grand totals Summary
            item {
                BillingSummaryCard(
                    subtotal = subtotal,
                    shippingFee = shippingFee,
                    grandTotal = grandTotal,
                    selectedDeliveryType = selectedDeliveryType
                )
            }

            // Checkout Form
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.background),
                    border = ButtonDefaults.outlinedButtonBorder
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Text(
                            text = "✍️ Complete Delivery Details",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = TeakBrown,
                            modifier = Modifier.padding(bottom = 12.dp)
                        )

                        Text(
                            text = "Enter your delivery specifics. FA Vision handles physical delivery, unloading, and full on-site setup.",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.Gray,
                            modifier = Modifier.padding(bottom = 16.dp)
                        )

                        // Customer Name field
                        OutlinedTextField(
                            value = nameInput,
                            onValueChange = { nameInput = it },
                            label = { Text("Contact Full Name") },
                            placeholder = { Text("e.g. Nana Oteng Donkor") },
                            leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 12.dp)
                                .testTag("checkout_name_input"),
                            shape = RoundedCornerShape(10.dp),
                            singleLine = true
                        )

                        // Phone field
                        OutlinedTextField(
                            value = phoneInput,
                            onValueChange = { phoneInput = it },
                            label = { Text("Direct Ghana Helpline / WhatsApp") },
                            placeholder = { Text("e.g. +233 57 264 6176") },
                            leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null) },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 12.dp)
                                .testTag("checkout_phone_input"),
                            shape = RoundedCornerShape(10.dp),
                            singleLine = true
                        )

                        // Address field
                        OutlinedTextField(
                            value = addressInput,
                            onValueChange = { addressInput = it },
                            label = { Text("Delivery Address") },
                            placeholder = { Text("e.g. Odorkor Tarazzo Road, Accra") },
                            leadingIcon = { Icon(Icons.Default.Home, contentDescription = null) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 16.dp)
                                .testTag("checkout_address_input"),
                            shape = RoundedCornerShape(10.dp),
                            singleLine = true
                        )

                        // Delivery Zone segmented selectors
                        Text(
                            text = "Secure Ghana Shipment Zone:",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = CharcoalGray,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )

                        SegmentedDeliverySelector(
                            selectedType = selectedDeliveryType,
                            onSelect = { selectedDeliveryType = it }
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        // Trigger Checkout Submit button
                        val isValid = nameInput.isNotBlank() && phoneInput.isNotBlank() && addressInput.isNotBlank()
                        Button(
                            onClick = {
                                if (isValid) {
                                    onCheckout(nameInput, phoneInput, addressInput, selectedDeliveryType)
                                }
                            },
                            enabled = isValid,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(54.dp)
                                .testTag("checkout_submit_btn"),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.primary
                            )
                        ) {
                            Icon(Icons.Default.AssignmentTurnedIn, contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Confirm Payment on Delivery Order",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CartRowCard(
    cartItem: CartItem,
    product: com.example.data.model.FurnitureItem,
    onUpdateQty: (Int) -> Unit,
    onRemove: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("cart_row_${product.id}"),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Large Category Icon
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .background(Color.White, shape = RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = when (product.category) {
                        com.example.data.model.FurnitureCategory.HOME_COMFORT -> Icons.Default.Weekend
                        com.example.data.model.FurnitureCategory.OFFICE_SOLUTIONS -> Icons.Default.WorkOutline
                        com.example.data.model.FurnitureCategory.SCHOOL_WHOLESALE -> Icons.Default.School
                    },
                    contentDescription = null,
                    tint = TeakBrown,
                    modifier = Modifier.size(28.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Body text
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = product.name,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.ExtraBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                // Selected specifications
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(top = 2.dp)) {
                    Surface(
                        color = TeakBrown.copy(alpha = 0.12f),
                        shape = RoundedCornerShape(4.dp)
                    ) {
                        Text(
                            text = cartItem.selectedWood,
                            fontSize = 9.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = TeakBrown,
                            modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                        )
                    }

                    if (cartItem.selectedColor != null) {
                        Spacer(modifier = Modifier.width(6.dp))
                        Surface(
                            color = DeepAmber.copy(alpha = 0.12f),
                            shape = RoundedCornerShape(4.dp)
                        ) {
                            Text(
                                text = cartItem.selectedColor,
                                fontSize = 9.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = DeepAmber,
                                modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                            )
                        }
                    }
                }

                // Retail Cedi Subtotal for this item
                Text(
                    text = "₵ ${String.format("%,.0f", product.priceGHS)} x ${cartItem.quantity}",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Controls
            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Delete button
                IconButton(
                    onClick = onRemove,
                    modifier = Modifier
                        .size(24.dp)
                        .testTag("remove_item_${product.id}")
                ) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Remove Item",
                        tint = Color.Red.copy(alpha = 0.7f),
                        modifier = Modifier.size(16.dp)
                    )
                }

                // Increments
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.background(
                        color = Color.White.copy(alpha = 0.7f),
                        shape = RoundedCornerShape(16.dp)
                    ).padding(horizontal = 4.dp, vertical = 2.dp)
                ) {
                    IconButton(
                        onClick = { onUpdateQty(cartItem.quantity - 1) },
                        modifier = Modifier
                            .size(24.dp)
                            .testTag("qty_minus_${product.id}")
                    ) {
                        Icon(Icons.Default.Remove, contentDescription = "Decrement", modifier = Modifier.size(12.dp))
                    }

                    Text(
                        text = cartItem.quantity.toString(),
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        color = CharcoalGray
                    )

                    IconButton(
                        onClick = { onUpdateQty(cartItem.quantity + 1) },
                        modifier = Modifier
                            .size(24.dp)
                            .testTag("qty_plus_${product.id}")
                    ) {
                        Icon(Icons.Default.Add, contentDescription = "Increment", modifier = Modifier.size(12.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun GhanaSourcingTermsCard() {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = WarmCreamsicle)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.VerifiedUser, contentDescription = null, tint = TeakBrown, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "Zero Risk, Trusted service terms",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    color = TeakBrown
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "• Payment on Delivery: Pay only after successful delivery, full unpacking, and manual workshop assembly inspection.\n• Free Accra Assembly: Zero-cost transport and physical woodwork assembly inside any Accra address.\n• Ghana Sourced: Handcrafted with sustainably harvested mature logs.",
                fontSize = 11.sp,
                color = CharcoalGray.copy(alpha = 0.85f),
                lineHeight = 18.sp
            )
        }
    }
}

@Composable
fun BillingSummaryCard(
    subtotal: Double,
    shippingFee: Double,
    grandTotal: Double,
    selectedDeliveryType: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Text(
                text = "Order Sourcing Summary",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = CharcoalGray,
                modifier = Modifier.padding(bottom = 12.dp)
            )

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Furniture Subtotal:", style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
                Text("₵ ${String.format("%,.2f", subtotal)}", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(6.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Transport & Workshop Assembly Logistics:", style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
                Text(
                    text = if (shippingFee == 0.0) "FREE" else "₵ ${String.format("%,.2f", shippingFee)}",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (shippingFee == 0.0) Color(0xFF2E7D32) else CharcoalGray
                )
            }

            Spacer(modifier = Modifier.height(12.dp))
            HorizontalDivider(color = Color.LightGray.copy(alpha = 0.5f))
            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Total Payment Due on Delivery:", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold, color = CharcoalGray)
                Text(
                    text = "₵ ${String.format("%,.2f", grandTotal)}",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Black,
                    color = TeakBrown
                )
            }
        }
    }
}

@Composable
fun SegmentedDeliverySelector(
    selectedType: String,
    onSelect: (String) -> Unit
) {
    val options = listOf("Free Accra Delivery & Assembly", "Ghana Nationwide Shipping")

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        options.forEach { opt ->
            val isSelected = opt == selectedType
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onSelect(opt) },
                shape = RoundedCornerShape(10.dp),
                color = if (isSelected) MaterialTheme.colorScheme.primary.copy(alpha = 0.08f) else Color.Transparent,
                border = ButtonDefaults.outlinedButtonBorder.copy(
                    brush = if (isSelected) Brush.linearGradient(colors = listOf(TeakBrown, TeakBrown)) else Brush.linearGradient(colors = listOf(Color.LightGray, Color.LightGray))
                )
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = isSelected,
                        onClick = { onSelect(opt) }
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = opt,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = CharcoalGray
                        )
                        Text(
                            text = if (opt.contains("Accra")) "Enjoy zero-cost delivery and professional workshop cabinet assembly in Accra."
                                   else "Secure nationwide transport of large bulk office or university desk loads across Ghana (₵350).",
                            fontSize = 10.sp,
                            color = Color.Gray
                        )
                    }
                }
            }
        }
    }
}
