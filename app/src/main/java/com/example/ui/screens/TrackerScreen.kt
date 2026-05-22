package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.Order
import com.example.ui.theme.CharcoalGray
import com.example.ui.theme.DeepAmber
import com.example.ui.theme.GoldenOak
import com.example.ui.theme.TeakBrown
import com.example.ui.theme.WarmCreamsicle

@Composable
fun TrackerScreen(
    searchInput: String,
    onSearchInputChange: (String) -> Unit,
    trackedOrder: Order?,
    onSearchTrigger: (String) -> Unit,
    onAdvanceStatus: (Order) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("tracker_scroll"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Page Title & Header info (Panel 3 & 4 Instant Order Tracking)
        item {
            Text(
                text = "📍 Instant Order Tracking",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Black,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = "Track your order instantly from our Accra workshop straight to your doorstep across Ghana.",
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray,
                modifier = Modifier.padding(top = 4.dp)
            )
        }

        // Search Input Card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Enter Order Tracking Code",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = CharcoalGray,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedTextField(
                            value = searchInput,
                            onValueChange = onSearchInputChange,
                            placeholder = { Text("e.g. FAV-2026-3841") },
                            leadingIcon = { Icon(Icons.Default.QrCode, contentDescription = null) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("tracker_search_field"),
                            shape = RoundedCornerShape(10.dp),
                            singleLine = true
                        )

                        Button(
                            onClick = { onSearchTrigger(searchInput) },
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                            modifier = Modifier
                                .height(56.dp)
                                .testTag("tracker_search_btn"),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Icon(Icons.Default.Search, contentDescription = "Search Order")
                        }
                    }

                    Text(
                        text = "Tip: When checking out in our App, a unique code is automatically registered here for you.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
            }
        }

        // Search Result Content
        if (trackedOrder == null) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 40.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            imageVector = Icons.Default.Inventory2,
                            contentDescription = null,
                            tint = Color.LightGray,
                            modifier = Modifier.size(64.dp)
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "No Shipment Tracked Currently",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.Gray,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = "Enter your 'FAV-2026-####' identifier above, or add products to cart and checkout to generate a live simulated track!",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.Gray.copy(alpha = 0.8f),
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(horizontal = 24.dp).padding(top = 4.dp)
                        )
                    }
                }
            }
        } else {
            // Display Order Info and Workshop Steppers
            item {
                OrderProgressOverviewCard(order = trackedOrder)
            }

            // Interactive Stepper Map
            item {
                WorkflowStepperCard(order = trackedOrder)
            }

            // Demo Controls Panel (Let users advance stages to see system react!)
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = WarmCreamsicle),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Build, contentDescription = null, tint = TeakBrown, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Admin Simulation Driver",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Black,
                                color = TeakBrown
                            )
                        }
                        Text(
                            text = "Since this is FA Vision's digital storefront demonstration, click below to simulate advancing the physical workshop and logistics stages in real-time!",
                            fontSize = 11.sp,
                            color = CharcoalGray,
                            modifier = Modifier.padding(vertical = 6.dp)
                        )
                        Button(
                            onClick = { onAdvanceStatus(trackedOrder) },
                            colors = ButtonDefaults.buttonColors(containerColor = TeakBrown),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("btn_advance_shipment_status")
                        ) {
                            Icon(Icons.Default.AirportShuttle, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Advance Ghana Shipment Phase", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun OrderProgressOverviewCard(order: Order) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.25f))
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(text = "TRACKING CODE", fontSize = 10.sp, color = Color.Gray, fontWeight = FontWeight.Bold)
                    Text(
                        text = order.trackingNumber,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Black,
                        color = TeakBrown
                    )
                }

                val (badgeBg, badgeText) = when (order.deliveryStatus) {
                    "Workshop Assembly" -> Pair(Color(0xFFFCE8E6), Color(0xFFC5221F)) // Soft Google Red, Dark Google Red text
                    "Processing" -> Pair(Color(0xFFFEF7E0), Color(0xFFB06000))        // Soft Google Yellow, Dark Yellow text
                    "In Transit" -> Pair(Color(0xFFE8F0FE), Color(0xFF1A73E8))        // Soft Google Blue, Google Blue text
                    "Out for Delivery" -> Pair(Color(0xFFF3E8FD), Color(0xFF681DA8))  // Soft Purple, Dark purple text
                    "Delivered" -> Pair(Color(0xFFE6F4EA), Color(0xFF137333))         // Soft Google Green, Dark Google Green text
                    else -> Pair(Color.Gray.copy(alpha = 0.15f), CharcoalGray)
                }
                Surface(
                    color = badgeBg,
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = order.deliveryStatus.uppercase(),
                        fontWeight = FontWeight.Bold,
                        color = badgeText,
                        fontSize = 11.sp,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            HorizontalDivider(color = Color.LightGray.copy(alpha = 0.4f))
            Spacer(modifier = Modifier.height(12.dp))

            // Customer and Items details
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row {
                    Text("Customer: ", fontSize = 11.sp, color = Color.Gray, modifier = Modifier.width(80.dp))
                    Text(order.customerName, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = CharcoalGray)
                }
                Row {
                    Text("Helpline: ", fontSize = 11.sp, color = Color.Gray, modifier = Modifier.width(80.dp))
                    Text(order.customerPhone, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = CharcoalGray)
                }
                Row {
                    Text("Address: ", fontSize = 11.sp, color = Color.Gray, modifier = Modifier.width(80.dp))
                    Text(order.deliveryAddress, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = CharcoalGray)
                }
                Row {
                    Text("Logistics: ", fontSize = 11.sp, color = Color.Gray, modifier = Modifier.width(80.dp))
                    Text(order.deliveryType, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = CharcoalGray)
                }
                Row {
                    Text("Items Summary: ", fontSize = 11.sp, color = Color.Gray, modifier = Modifier.width(80.dp))
                    Text(order.itemsSummary, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = CharcoalGray, maxLines = 2, overflow = TextOverflow.Ellipsis)
                }
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Payment on Delivery Due:", fontSize = 11.sp, color = Color.Gray)
                    Text("₵ ${String.format("%,.2f", order.totalAmountGHS)}", fontSize = 16.sp, fontWeight = FontWeight.Black, color = TeakBrown)
                }
            }
        }
    }
}

data class TrackerStep(
    val title: String,
    val description: String,
    val identifierStatus: String
)

@Composable
fun WorkflowStepperCard(order: Order) {
    val steps = listOf(
        TrackerStep(
            title = "Accra Workshop Assembly",
            description = "Logs are cut, framing joinery assembled, and double-support framework set.",
            identifierStatus = "Workshop Assembly"
        ),
        TrackerStep(
            title = "Processing & Finishing QC",
            description = "Wood is sanded down and coated in premium matte seal or fabrics treated.",
            identifierStatus = "Processing"
        ),
        TrackerStep(
            title = "In Transit Logistcs",
            description = "Secured cargo driving down Accra expressways or dispatch nationwide.",
            identifierStatus = "In Transit"
        ),
        TrackerStep(
            title = "Out for Delivery & Assembly",
            description = "Our mobile experts carry raw panels to your room for installation.",
            identifierStatus = "Out for Delivery"
        ),
        TrackerStep(
            title = "Delivered & Inspected",
            description = "Physical verification completed. Zero risk checkout successfully settled.",
            identifierStatus = "Delivered"
        )
    )

    val currentActiveIndex = steps.indexOfFirst { it.identifierStatus == order.deliveryStatus }.coerceAtLeast(0)

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Text(
                text = "Shipment Workflow Timeline",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = CharcoalGray,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                steps.forEachIndexed { idx, step ->
                    val isDone = idx <= currentActiveIndex
                    val isActive = idx == currentActiveIndex

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        // Drawing vertical line connectors
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.width(36.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(24.dp)
                                    .clip(CircleShape)
                                    .background(
                                        if (isActive) TeakBrown 
                                        else if (isDone) MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
                                        else Color.LightGray.copy(alpha = 0.5f)
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = if (idx < currentActiveIndex) Icons.Default.CheckCircle 
                                                  else if (isActive) Icons.Default.Circle
                                                  else Icons.Default.HourglassEmpty,
                                    contentDescription = null,
                                    tint = if (isActive) Color.White 
                                           else if (isDone) MaterialTheme.colorScheme.primary 
                                           else Color.Gray,
                                    modifier = Modifier.size(if (isActive) 12.dp else 16.dp)
                                )
                            }
                            // Line connector
                            if (idx < steps.size - 1) {
                                Box(
                                    modifier = Modifier
                                        .width(2.dp)
                                        .height(36.dp)
                                        .background(if (idx < currentActiveIndex) MaterialTheme.colorScheme.primary else Color.LightGray.copy(alpha = 0.5f))
                                )
                            }
                        }

                        // Text content
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .padding(start = 8.dp)
                        ) {
                            Text(
                                text = step.title,
                                fontSize = 13.sp,
                                fontWeight = if (isActive) FontWeight.ExtraBold else FontWeight.Bold,
                                color = if (isActive) TeakBrown else if (isDone) CharcoalGray else Color.Gray
                            )
                            Text(
                                text = step.description,
                                fontSize = 11.sp,
                                color = if (isActive) CharcoalGray.copy(alpha = 0.85f) else Color.Gray,
                                modifier = Modifier.padding(top = 2.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
