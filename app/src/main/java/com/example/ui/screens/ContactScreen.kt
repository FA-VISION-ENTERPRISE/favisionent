package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.CharcoalGray
import com.example.ui.theme.DeepAmber
import com.example.ui.theme.GoldenOak
import com.example.ui.theme.TeakBrown
import com.example.ui.theme.WarmCreamsicle

@Composable
fun ContactScreen() {
    val context = LocalContext.current

    val odorkorPhone = "+233572646176"
    val omanjorPhone = "+233207473267"

    fun launchCall(phone: String) {
        val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phone"))
        context.startActivity(intent)
    }

    fun launchWeb(url: String) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        context.startActivity(intent)
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("contact_scroll"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // Main Headline banner (Panel 6 back cover)
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Surface(
                    color = TeakBrown.copy(alpha = 0.12f),
                    shape = RoundedCornerShape(50),
                    modifier = Modifier.padding(bottom = 8.dp)
                ) {
                    Text(
                        text = "GET IN TOUCH",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Black,
                        color = TeakBrown,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                    )
                }

                Text(
                    text = "Tap Into Modern Living Today",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Black,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Text(
                    text = "Visit our web portal at favisionenterprise.com or connect with our customer specialists below.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(start = 12.dp, top = 4.dp, end = 12.dp)
                )
            }
        }

        // Showroom Locations Header
        item {
            Text(
                text = "📍 Showroom Locations (Walk-ins & Pickups)",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = CharcoalGray,
                modifier = Modifier.padding(bottom = 4.dp)
            )
        }

        // Odorkor Branch card
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("odorkor_branch_card"),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = ButtonDefaults.outlinedButtonBorder
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Odorkor Branch",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = TeakBrown
                        )
                        Surface(
                            color = TeakBrown.copy(alpha = 0.1f),
                            shape = RoundedCornerShape(4.dp)
                        ) {
                            Text(
                                text = "ACCRA WEST",
                                fontSize = 8.sp,
                                fontWeight = FontWeight.Bold,
                                color = TeakBrown,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Tarazzo Road, opposite Pacific Filling Station (Same building as ANAC Ventures).",
                        style = MaterialTheme.typography.bodyMedium,
                        color = CharcoalGray.copy(alpha = 0.8f)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Button(
                            onClick = { launchCall(odorkorPhone) },
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(40.dp)
                        ) {
                            Icon(Icons.Default.Phone, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Call Branch", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }

                        OutlinedButton(
                            onClick = { launchWeb("https://www.google.com/maps/search/Odorkor+Tarazzo+Road+Accra") },
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(40.dp)
                        ) {
                            Icon(Icons.Default.Map, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Map View", fontSize = 12.sp)
                        }
                    }
                }
            }
        }

        // Omanjor Branch card
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("omanjor_branch_card"),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = ButtonDefaults.outlinedButtonBorder
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Omanjor Branch",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = TeakBrown
                        )
                        Surface(
                            color = DeepAmber.copy(alpha = 0.1f),
                            shape = RoundedCornerShape(4.dp)
                        ) {
                            Text(
                                text = "ABLEKUMA OUTLET",
                                fontSize = 8.sp,
                                fontWeight = FontWeight.Bold,
                                color = DeepAmber,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Ablekuma Fan-Milk, Sowutuom Omanjor, opposite School Junction.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = CharcoalGray.copy(alpha = 0.8f)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Button(
                            onClick = { launchCall(omanjorPhone) },
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(40.dp)
                        ) {
                            Icon(Icons.Default.Phone, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Call Branch", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }

                        OutlinedButton(
                            onClick = { launchWeb("https://www.google.com/search?kgmid=%2Fg%2F11n6ttl5gw") },
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(40.dp)
                        ) {
                            Icon(Icons.Default.OpenInNew, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Search Info", fontSize = 12.sp)
                        }
                    }
                }
            }
        }

        // Direct Helplines & Socials Section (Panel 6)
        item {
            Text(
                text = "📞 Direct Helpline Support Operations",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = CharcoalGray
            )
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = CharcoalGray)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text(
                        text = "Live support desk open 8am - 6pm Monday to Saturday.",
                        fontSize = 11.sp,
                        color = Color.White.copy(alpha = 0.6f),
                        modifier = Modifier.padding(bottom = 12.dp)
                    )

                    // Whatsapp / Phone helpline row 1
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { launchCall(odorkorPhone) }
                            .padding(vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .background(Color.White.copy(alpha = 0.1f), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.Forum, contentDescription = "WhatsApp", tint = Color(0xFF2ECC71), modifier = Modifier.size(18.dp))
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text("Line 1 (WhatsApp / Call)", fontSize = 11.sp, color = Color.White.copy(alpha = 0.6f))
                            Text("+233 (0) 57 264 6176", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color.White)
                        }
                    }

                    HorizontalDivider(color = Color.White.copy(alpha = 0.1f))

                    // Whatsapp / Phone helpline row 2
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { launchCall(omanjorPhone) }
                            .padding(vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .background(Color.White.copy(alpha = 0.1f), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.PhoneCallback, contentDescription = "Direct support call", tint = GoldenOak, modifier = Modifier.size(18.dp))
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text("Line 2 (General Assistance)", fontSize = 11.sp, color = Color.White.copy(alpha = 0.6f))
                            Text("+233 (0) 20 747 3267", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color.White)
                        }
                    }

                    HorizontalDivider(color = Color.White.copy(alpha = 0.1f))

                    // Facebook connection row
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { launchWeb("https://www.facebook.com/FaVisionEnterprise/") }
                            .padding(vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .background(Color.White.copy(alpha = 0.1f), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.ThumbUp, contentDescription = "Reviews", tint = Color(0xFF3498DB), modifier = Modifier.size(16.dp))
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text("Official Facebook (Recent deliveries & reviews)", fontSize = 11.sp, color = Color.White.copy(alpha = 0.6f))
                            Text("@FaVisionEnterprise", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color.White)
                        }
                    }
                }
            }
        }

        // Little vector custom map decoration of Accra outline
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(WarmCreamsicle.copy(alpha = 0.6f)),
                contentAlignment = Alignment.Center
            ) {
                AccraMapDecor()
            }
        }

        // Slogan footer
        item {
            Text(
                text = "FA Vision Enterprise © 2026\nSowutuom - Accra, Ghana",
                fontSize = 11.sp,
                color = Color.Gray,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp)
            )
        }
    }
}

@Composable
fun AccraMapDecor() {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height

        // Symmetrical clean dotted grid representing coordinates
        for (x in 20..(w.toInt() - 20) step 40) {
            for (y in 20..(h.toInt() - 20) step 30) {
                drawCircle(color = Color.LightGray.copy(alpha = 0.3f), radius = 1.5f, center = Offset(x.toFloat(), y.toFloat()))
            }
        }

        // Major Highway represent lines (Accra Mall highway, Sowutuom ring road, Tarazzo road)
        drawLine(
            color = Color.LightGray.copy(alpha = 0.8f),
            start = Offset(w * 0.1f, h * 0.3f),
            end = Offset(w * 0.9f, h * 0.5f),
            strokeWidth = 4f
        )
        drawLine(
            color = Color.LightGray.copy(alpha = 0.6f),
            start = Offset(w * 0.3f, h * 0.1f),
            end = Offset(w * 0.4f, h * 0.9f),
            strokeWidth = 2.5f
        )
        drawLine(
            color = Color.LightGray.copy(alpha = 0.6f),
            start = Offset(w * 0.65f, h * 0.1f),
            end = Offset(w * 0.72f, h * 0.9f),
            strokeWidth = 2.5f
        )

        // Dotted road accents
        drawLine(
            color = TeakBrown.copy(alpha = 0.5f),
            start = Offset(w * 0.2f, h * 0.7f),
            end = Offset(w * 0.8f, h * 0.7f),
            strokeWidth = 1.5f,
            pathEffect = androidx.compose.ui.graphics.PathEffect.dashPathEffect(floatArrayOf(10f, 10f), 0f)
        )

        // Location PIN 1: Odorkor Branch
        val p1_x = w * 0.33f
        val p1_y = h * 0.4f
        drawCircle(color = TeakBrown.copy(alpha = 0.2f), radius = 18f, center = Offset(p1_x, p1_y))
        drawCircle(color = TeakBrown, radius = 6f, center = Offset(p1_x, p1_y))

        // Location PIN 2: Omanjor Branch
        val p2_x = w * 0.68f
        val p2_y = h * 0.53f
        drawCircle(color = DeepAmber.copy(alpha = 0.2f), radius = 18f, center = Offset(p2_x, p2_y))
        drawCircle(color = DeepAmber, radius = 6f, center = Offset(p2_x, p2_y))
    }
}
