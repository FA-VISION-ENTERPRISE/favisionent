package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.model.CatalogProvider
import com.example.data.model.FurnitureCategory
import com.example.data.model.FurnitureItem
import com.example.ui.theme.CharcoalGray
import com.example.ui.theme.DeepAmber
import com.example.ui.theme.GoldenOak
import com.example.ui.theme.TeakBrown

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ShowroomScreen(
    selectedCategory: FurnitureCategory?,
    onCategoryChange: (FurnitureCategory?) -> Unit,
    selectedItemId: String?,
    onSelectItem: (String?) -> Unit,
    onAddToCart: (String, String, String?) -> Unit
) {
    var searchInput by remember { mutableStateOf("") }

    val filteredList = remember(selectedCategory, searchInput) {
        CatalogProvider.items.filter { item ->
            val matchCategory = selectedCategory == null || item.category == selectedCategory
            val matchSearch = searchInput.isEmpty() || item.name.contains(searchInput, ignoreCase = true) || item.description.contains(searchInput, ignoreCase = true)
            matchCategory && matchSearch
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            // Header Search Bar
            OutlinedTextField(
                value = searchInput,
                onValueChange = { searchInput = it },
                label = { Text("Search furniture items or materials...") },
                placeholder = { Text("e.g. Bed, Teak, Chair") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                trailingIcon = {
                    if (searchInput.isNotEmpty()) {
                        IconButton(onClick = { searchInput = "" }) {
                            Icon(Icons.Default.Clear, contentDescription = null)
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp)
                    .testTag("showroom_search_input"),
                shape = RoundedCornerShape(12.dp),
                singleLine = true
            )

            // Category Horizontal Filter Pills
            FlowRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // "All Items" Pill
                FilterChip(
                    selected = selectedCategory == null,
                    onClick = { onCategoryChange(null) },
                    label = { Text("All Showroom") },
                    leadingIcon = if (selectedCategory == null) {
                        { Icon(Icons.Default.Done, contentDescription = null, modifier = Modifier.size(16.dp)) }
                    } else null,
                    modifier = Modifier.testTag("filter_chip_all")
                )

                FurnitureCategory.values().forEach { cat ->
                    val isSelected = selectedCategory == cat
                    FilterChip(
                        selected = isSelected,
                        onClick = { onCategoryChange(cat) },
                        label = { Text(cat.displayName) },
                        leadingIcon = if (isSelected) {
                            { Icon(Icons.Default.Done, contentDescription = null, modifier = Modifier.size(16.dp)) }
                        } else null,
                        modifier = Modifier.testTag("filter_chip_${cat.name}")
                    )
                }
            }

            // Products Grid
            if (filteredList.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            imageVector = Icons.Default.FilterList,
                            contentDescription = null,
                            tint = Color.Gray,
                            modifier = Modifier.size(56.dp)
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "No furniture matches your criteria.",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.Gray
                        )
                        Text(
                            text = "Try clearing search or choosing another category.",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.Gray
                        )
                    }
                }
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Adaptive(minSize = 160.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .testTag("showroom_grid"),
                    contentPadding = PaddingValues(vertical = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(filteredList) { fItem ->
                        ProductCard(item = fItem, onSelect = { onSelectItem(fItem.id) })
                    }
                }
            }
        }

        // Details Configuration Pop-Up Dialogue
        if (selectedItemId != null) {
            val detailsItem = CatalogProvider.items.find { it.id == selectedItemId }
            if (detailsItem != null) {
                ConfigureFurnitureDialog(
                    item = detailsItem,
                    onDismiss = { onSelectItem(null) },
                    onConfirmAdd = { wood, color ->
                        onAddToCart(detailsItem.id, wood, color)
                        onSelectItem(null)
                    }
                )
            }
        }
    }
}

@Composable
fun ProductCard(item: FurnitureItem, onSelect: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onSelect() }
            .testTag("product_card_${item.id}"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f)
        )
    ) {
        Column {
            // Visual top badge area representing type of wood and Accra delivery
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .background(
                        when (item.category) {
                            FurnitureCategory.HOME_COMFORT -> Color(0xFFFBF4EB)
                            FurnitureCategory.OFFICE_SOLUTIONS -> Color(0xFFF0F5F2)
                            FurnitureCategory.SCHOOL_WHOLESALE -> Color(0xFFEFF4F8)
                        }
                    ),
                contentAlignment = Alignment.Center
            ) {
                // Standard Icon with stylized circular backdrop
                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .clip(CircleShape)
                        .background(Color.White),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = when (item.category) {
                            FurnitureCategory.HOME_COMFORT -> Icons.Default.Weekend
                            FurnitureCategory.OFFICE_SOLUTIONS -> Icons.Default.WorkOutline
                            FurnitureCategory.SCHOOL_WHOLESALE -> Icons.Default.School
                        },
                        contentDescription = null,
                        tint = TeakBrown,
                        modifier = Modifier.size(24.dp)
                    )
                }

                // Accra Free Assembly status pill
                Surface(
                    color = MaterialTheme.colorScheme.primary,
                    shape = RoundedCornerShape(topEnd = 8.dp, bottomStart = 8.dp),
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                ) {
                    Text(
                        text = if (item.category == FurnitureCategory.SCHOOL_WHOLESALE) "BULK CAP" else "ACCRA DELIV",
                        color = Color.White,
                        fontSize = 8.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
                    )
                }
            }

            // Content Area
            Column(
                modifier = Modifier.padding(12.dp)
            ) {
                Text(
                    text = item.name,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Text(
                    text = item.material,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                // Rating & Reviews row
                Row(
                    modifier = Modifier.padding(vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = "Rating Star",
                        tint = GoldenOak,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = item.rating.toString(),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = CharcoalGray
                    )
                    Text(
                        text = " (${item.reviewsCount})",
                        fontSize = 10.sp,
                        color = Color.Gray
                    )
                }

                // Price display in Ghanaian Cedi
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "₵ ${String.format("%,.0f", item.priceGHS)}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Black,
                        color = TeakBrown
                    )

                    Surface(
                        modifier = Modifier.size(28.dp),
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.Add,
                                contentDescription = "Configure item",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ConfigureFurnitureDialog(
    item: FurnitureItem,
    onDismiss: () -> Unit,
    onConfirmAdd: (wood: String, color: String?) -> Unit
) {
    var selectedWood by remember { mutableStateOf(item.woodOptions.first()) }
    var selectedColor by remember { mutableStateOf(item.colorOptions.firstOrNull()) }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.92f)
                .wrapContentHeight()
                .padding(16.dp)
                .testTag("configure_dialog"),
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.background,
            tonalElevation = 4.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                // Header View
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.testTag("close_config_btn")
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Close detailed panel")
                    }

                    Text(
                        text = "Customize Sourcing",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = TeakBrown
                    )

                    // Tag indicator for category
                    Surface(
                        color = when (item.category) {
                            FurnitureCategory.HOME_COMFORT -> Color(0xFFC47A46).copy(alpha = 0.15f)
                            FurnitureCategory.OFFICE_SOLUTIONS -> Color(0xFF5A7265).copy(alpha = 0.15f)
                            FurnitureCategory.SCHOOL_WHOLESALE -> Color(0xFF2980B9).copy(alpha = 0.15f)
                        },
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = item.category.displayName,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = TeakBrown,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Title and basic info
                Text(
                    text = item.name,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Black,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Text(
                    text = "Crafted to standard specifications at our Accra workshops.",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                // Divider line
                HorizontalDivider(color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.1f))

                // Scrollable details parameters
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // Description
                    Text(
                        text = item.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.8f),
                        lineHeight = 20.sp
                    )

                    // Specs grid
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                            modifier = Modifier.weight(1f)
                        ) {
                            Column(modifier = Modifier.padding(8.dp)) {
                                Text("Dimensions", fontSize = 9.sp, color = Color.Gray, fontWeight = FontWeight.SemiBold)
                                Text(item.dimensions, fontSize = 11.sp, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }
                        }

                        Card(
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                            modifier = Modifier.weight(1f)
                        ) {
                            Column(modifier = Modifier.padding(8.dp)) {
                                Text("Primary Sourcing", fontSize = 9.sp, color = Color.Gray, fontWeight = FontWeight.SemiBold)
                                Text(item.material, fontSize = 11.sp, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }
                        }
                    }

                    // Key workshop features
                    Text(
                        text = "Sourcing Standard Elements:",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    item.features.forEach { feat ->
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.SquareFoot, contentDescription = null, tint = TeakBrown, modifier = Modifier.size(12.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(feat, fontSize = 11.sp, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.8f))
                        }
                    }

                    // Wood Wood Selection options (Panel 2: Story Selectors)
                    Text(
                        text = "Choose Wood Sourcing Style:",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.padding(top = 4.dp)
                    )

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        item.woodOptions.forEach { opt ->
                            val isSelected = opt == selectedWood
                            OutlinedButton(
                                onClick = { selectedWood = opt },
                                colors = ButtonDefaults.outlinedButtonColors(
                                    containerColor = if (isSelected) MaterialTheme.colorScheme.primary.copy(alpha = 0.1f) else Color.Transparent,
                                    contentColor = if (isSelected) MaterialTheme.colorScheme.primary else Color.Gray
                                ),
                                shape = RoundedCornerShape(8.dp),
                                border = if (isSelected) ButtonDefaults.outlinedButtonBorder.copy(brush = Brush.linearGradient(colors = listOf(TeakBrown, TeakBrown))) else ButtonDefaults.outlinedButtonBorder,
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("wood_option_$opt")
                            ) {
                                Text(opt, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }

                    // Fabric color picker (if couch/sectional)
                    if (item.colorOptions.isNotEmpty() && selectedColor != null) {
                        Text(
                            text = "Choose Fabric Style Cover:",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier.padding(top = 4.dp)
                        )

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            item.colorOptions.forEach { colorStr ->
                                val isSelected = colorStr == selectedColor
                                OutlinedButton(
                                    onClick = { selectedColor = colorStr },
                                    colors = ButtonDefaults.outlinedButtonColors(
                                        containerColor = if (isSelected) DeepAmber.copy(alpha = 0.1f) else Color.Transparent,
                                        contentColor = if (isSelected) DeepAmber else Color.Gray
                                    ),
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text(colorStr, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }

                // Call to actions - Price and Add Button
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("Ghana Cedi Retail Rate:", fontSize = 10.sp, color = Color.Gray)
                        Text(
                            text = "₵ ${String.format("%,.2f", item.priceGHS)}",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Black,
                            color = TeakBrown
                        )
                    }

                    Button(
                        onClick = { onConfirmAdd(selectedWood, selectedColor) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("confirm_add_to_cart_btn")
                    ) {
                        Icon(Icons.Default.ShoppingCart, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Add to Cart", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
