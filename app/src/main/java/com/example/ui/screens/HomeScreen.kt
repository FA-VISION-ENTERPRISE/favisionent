package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.FurnitureCategory
import com.example.data.model.StockAlert
import com.example.ui.theme.CharcoalGray
import com.example.ui.theme.DeepAmber
import com.example.ui.theme.GoldenOak
import com.example.ui.theme.TeakBrown
import com.example.ui.theme.WarmCreamsicle
import com.example.ui.theme.SleekSageBG
import com.example.ui.theme.SleekSageText

@Composable
fun HomeScreen(
    activeAlerts: List<StockAlert>,
    onDismissAlert: (Int) -> Unit,
    onSimulateArrival: () -> Unit,
    onNavigateToCategory: (FurnitureCategory) -> Unit,
    onNavigateToTab: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("home_screen_scroll"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // Hero Section & Graphic Banner (Combining Panel 1 & 2)
        item {
            HeroBanner()
        }

        // Live Stock Alert Board (Panel 3: Flash Stock Alerts)
        item {
            LiveStockBoard(
                alerts = activeAlerts,
                onDismiss = onDismissAlert,
                onTriggerSimulate = onSimulateArrival
            )
        }

        // About Block (Panel 2: Our Story Goes Digital)
        item {
            OurStorySection()
        }

        // Quick Category Showcase (Panels 3 & 4)
        item {
            CategoryShowcaseSection(onSelect = onNavigateToCategory)
        }

        // App badging footer (Panel 1 Badges placeholders)
        item {
            AppDownloadBadges()
        }
    }
}

@Composable
fun HeroBanner() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("hero_banner_card"),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1A73E8) // Bright Google Blue container
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(
                color = Color.White,
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.padding(bottom = 12.dp)
            ) {
                Text(
                    text = "NEW APP LAUNCH",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 1.sp
                    ),
                    color = Color(0xFF1A73E8),
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }

            Text(
                text = "Bringing Love to Your Space",
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontWeight = FontWeight.Black,
                    lineHeight = 36.sp,
                    letterSpacing = (-0.5).sp
                ),
                color = Color.White,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Text(
                text = "Modern Furniture. Direct to your doorstep.",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.9f),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 20.dp)
            )

            // Custom Drawn Cozy Furniture Canvas representing modern living room switching to a shopping cart tablet
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(
                        Brush.linearGradient(
                            colors = listOf(
                                Color(0xFFE8F0FE), // Google soft blue
                                Color(0xFFE6F4EA)  // Google soft green
                            )
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                FurnitureArtworkCanvas()
            }
        }
    }
}

@Composable
fun FurnitureArtworkCanvas() {
    Canvas(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp)
    ) {
        val w = size.width
        val h = size.height

        // Draw elegant Google Green floor panels
        drawRoundRect(
            color = Color(0xFF34A853).copy(alpha = 0.7f),
            topLeft = Offset(w * 0.15f, h * 0.72f),
            size = Size(w * 0.7f, h * 0.04f),
            cornerRadius = CornerRadius(4f, 4f)
        )

        // Draw cozy wall rug background lines with Google Blue
        drawArc(
            color = Color(0xFF4285F4).copy(alpha = 0.2f),
            startAngle = 180f,
            sweepAngle = 180f,
            useCenter = false,
            topLeft = Offset(w * 0.3f, h * 0.2f),
            size = Size(w * 0.4f, h * 0.5f),
            style = Stroke(2.dp.toPx())
        )

        // Draw a minimalistic flat screen TV/Console (Dark charcoal)
        drawRect(
            color = CharcoalGray,
            topLeft = Offset(w * 0.18f, h * 0.32f),
            size = Size(w * 0.22f, h * 0.18f)
        )
        // TV stand legs
        drawRect(
            color = Color(0xFF1A73E8),
            topLeft = Offset(w * 0.27f, h * 0.50f),
            size = Size(w * 0.04f, h * 0.15f)
        )
        // TV console cabinet base
        drawRoundRect(
            color = Color(0xFF1A73E8),
            topLeft = Offset(w * 0.15f, h * 0.60f),
            size = Size(w * 0.28f, h * 0.12f),
            cornerRadius = CornerRadius(8f, 8f)
        )

        // Draw comfortable armchair on the right
        // Legs
        drawLine(
            color = CharcoalGray,
            start = Offset(w * 0.62f, h * 0.72f),
            end = Offset(w * 0.59f, h * 0.85f),
            strokeWidth = 3.dp.toPx()
        )
        drawLine(
            color = CharcoalGray,
            start = Offset(w * 0.74f, h * 0.72f),
            end = Offset(w * 0.77f, h * 0.85f),
            strokeWidth = 3.dp.toPx()
        )

        // Armchair Base / Seater cushion - Google Yellow
        drawRoundRect(
            color = Color(0xFFFBBC05),
            topLeft = Offset(w * 0.57f, h * 0.58f),
            size = Size(w * 0.22f, h * 0.14f),
            cornerRadius = CornerRadius(12f, 12f)
        )
        // Armchair backrest curve - Google Red
        drawRoundRect(
            color = Color(0xFFEA4335),
            topLeft = Offset(w * 0.64f, h * 0.36f),
            size = Size(w * 0.13f, h * 0.24f),
            cornerRadius = CornerRadius(16f, 16f)
        )

        // Draw the Overlaying Modern Tablet screen showing a shopping cart icon!
        drawRoundRect(
            color = Color.White,
            topLeft = Offset(w * 0.42f, h * 0.46f),
            size = Size(w * 0.16f, h * 0.25f),
            cornerRadius = CornerRadius(8f, 8f),
            style = Stroke(3.dp.toPx())
        )
        drawRoundRect(
            color = Color(0xAAFFFFFF),
            topLeft = Offset(w * 0.43f, h * 0.47f),
            size = Size(w * 0.14f, h * 0.23f),
            cornerRadius = CornerRadius(6f, 6f)
        )
        // Green shopping bag inside the tablet screen representing store transition
        drawCircle(
            color = Color(0xFF34A853),
            radius = h * 0.04f,
            center = Offset(w * 0.5f, h * 0.58f)
        )
        // Tick mark / bag handle inside tablet
        drawLine(
            color = Color.White,
            start = Offset(w * 0.48f, h * 0.58f),
            end = Offset(w * 0.5f, h * 0.60f),
            strokeWidth = 2.dp.toPx()
        )
        drawLine(
            color = Color.White,
            start = Offset(w * 0.5f, h * 0.60f),
            end = Offset(w * 0.53f, h * 0.55f),
            strokeWidth = 2.dp.toPx()
        )
    }
}

@Composable
fun LiveStockBoard(
    alerts: List<StockAlert>,
    onDismiss: (Int) -> Unit,
    onTriggerSimulate: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("live_stock_board"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = CharcoalGray
        )
    ) {
        Column(
            modifier = Modifier.padding(18.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageIcon = Icons.Default.NotificationsActive,
                        contentDescription = "Notification Bell",
                        tint = DeepAmber,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Flash Stock Alerts",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }

                Button(
                    onClick = onTriggerSimulate,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = Color.White
                    ),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                    modifier = Modifier
                        .height(32.dp)
                        .testTag("simulate_cargo_btn")
                ) {
                    Icon(
                        imageVector = Icons.Default.AddLocation,
                        contentDescription = "Simulate",
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Trigger Cargo", fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                }
            }

            Text(
                text = "Live container drop status from our Tema Port shipments directly arriving at our Accra showrooms.",
                style = MaterialTheme.typography.bodySmall,
                color = Color.White.copy(alpha = 0.7f),
                modifier = Modifier.padding(top = 4.dp, bottom = 12.dp)
            )

            AnimatedVisibility(
                visible = alerts.isEmpty(),
                enter = fadeIn() + expandVertically(),
                exit = fadeOut() + shrinkVertically()
            ) {
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.05f)),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "All containers processed. Tap 'Trigger Cargo' above to simulate a new container arrival alert!",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.5f),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                alerts.take(3).forEach { alert ->
                    AlertRowItem(alert = alert, onDismiss = { onDismiss(alert.id) })
                }
            }
        }
    }
}

@Composable
fun AlertRowItem(alert: StockAlert, onDismiss: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.08f)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(
                        if (alert.iconType == "CONTAINER") DeepAmber.copy(alpha = 0.2f)
                        else TeakBrown.copy(alpha = 0.2f)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (alert.iconType == "CONTAINER") Icons.Default.LocalShipping 
                                  else Icons.Default.Warehouse,
                    contentDescription = null,
                    tint = if (alert.iconType == "CONTAINER") DeepAmber else GoldenOak,
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = alert.title,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Surface(
                        color = Color.White.copy(alpha = 0.15f),
                        shape = RoundedCornerShape(4.dp)
                    ) {
                        Text(
                            text = alert.containerCode,
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                        )
                    }
                }
                Text(
                    text = alert.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.8f)
                )
                Text(
                    text = "Arrived: ${alert.arrivalTime}",
                    fontSize = 10.sp,
                    color = Color.White.copy(alpha = 0.5f),
                    modifier = Modifier.padding(top = 2.dp)
                )
            }

            IconButton(
                onClick = onDismiss,
                modifier = Modifier
                    .size(28.dp)
                    .testTag("dismiss_alert_${alert.id}")
            ) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Dismiss Alert",
                    tint = Color.White.copy(alpha = 0.6f),
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}

@Composable
fun OurStorySection() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = WarmCreamsicle
        )
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(bottom = 8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = null,
                    tint = TeakBrown,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Our Story Goes Digital",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Black,
                    color = TeakBrown
                )
            }

            Text(
                text = "Affordable Luxury for Homes, Offices & Schools",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = CharcoalGray,
                modifier = Modifier.padding(bottom = 6.dp)
            )

            Text(
                text = "For years, FA Vision Enterprise has provided the best local selection of modern, comfortable furniture at unbeatable prices across Ghana. To serve you better, we are expanding beyond our physical showrooms!\n\nWe are proud to launch our official website and mobile app storefront, bringing hundreds of specialized furniture items directly to your fingertips—anytime, anywhere. Build your custom layout, place your order safely, and enjoy trusted assembly in the comfort of your room.",
                style = MaterialTheme.typography.bodyMedium,
                color = CharcoalGray.copy(alpha = 0.85f),
                lineHeight = 22.sp
            )
        }
    }
}

@Composable
fun CategoryShowcaseSection(onSelect: (FurnitureCategory) -> Unit) {
    Column {
        Text(
            text = "🌟 Shop by Category On Our App",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FurnitureCategory.values().forEach { category ->
                val cardColor = when (category) {
                    FurnitureCategory.HOME_COMFORT -> Color(0xFFFAF2EC)
                    FurnitureCategory.OFFICE_SOLUTIONS -> Color(0xFFEEF5EE)
                    FurnitureCategory.SCHOOL_WHOLESALE -> Color(0xFFEBF3F8)
                }

                val icon = when (category) {
                    FurnitureCategory.HOME_COMFORT -> Icons.Default.Weekend
                    FurnitureCategory.OFFICE_SOLUTIONS -> Icons.Default.HomeWork
                    FurnitureCategory.SCHOOL_WHOLESALE -> Icons.Default.School
                }

                Card(
                    modifier = Modifier
                        .weight(1f)
                        .height(130.dp)
                        .clickable { onSelect(category) }
                        .testTag("cat_card_${category.name}"),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = cardColor)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(12.dp),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = TeakBrown,
                            modifier = Modifier.size(32.dp)
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = category.displayName,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = CharcoalGray,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun AppDownloadBadges() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // App Store Badge Simulator
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.Black),
                shape = RoundedCornerShape(8.dp)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = "App Store",
                        tint = Color.White,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Column {
                        Text("Download on the", fontSize = 7.sp, color = Color.White.copy(alpha = 0.7f))
                        Text("App Store", fontSize = 10.sp, color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            }

            // Google Play Badge Simulator
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.Black),
                shape = RoundedCornerShape(8.dp)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.PlayArrow,
                        contentDescription = "Google Play Store",
                        tint = Color.White,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Column {
                        Text("GET IT ON", fontSize = 7.sp, color = Color.White.copy(alpha = 0.7f))
                        Text("Google Play", fontSize = 10.sp, color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

// Inline helper for Backwards Compatibility
@Composable
fun Icon(
    imageIcon: androidx.compose.ui.graphics.vector.ImageVector,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    tint: Color = LocalContentColor.current
) {
    Icon(
        imageVector = imageIcon,
        contentDescription = contentDescription,
        modifier = modifier,
        tint = tint
    )
}
