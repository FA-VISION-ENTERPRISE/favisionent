package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.model.FurnitureCategory
import com.example.ui.viewmodel.MainViewModel
import com.example.ui.viewmodel.ScreenTab
import com.example.ui.theme.TeakBrown
import com.example.ui.theme.CharcoalGray
import kotlinx.coroutines.flow.collectLatest

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainAppContainer(viewModel: MainViewModel) {
    val activeTab by viewModel.activeTab.collectAsStateWithLifecycle()
    val cartItems by viewModel.cart.collectAsStateWithLifecycle()
    val activeAlerts by viewModel.activeAlerts.collectAsStateWithLifecycle()
    val trackedOrder by viewModel.trackedOrder.collectAsStateWithLifecycle()
    val toastMessage by viewModel.orderNotificationToast.collectAsStateWithLifecycle()

    var selectedCategoryFilter by remember { mutableStateOf<FurnitureCategory?>(null) }
    val selectedFurnitureId by viewModel.selectedFurnitureId.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }

    // Collect toasted notifications
    LaunchedEffect(toastMessage) {
        toastMessage?.let { msg ->
            snackbarHostState.showSnackbar(msg)
            viewModel.orderNotificationToast.value = null
        }
    }

    // Determine if wide-screen (acts as website portal) vs compact mobile app view
    val configuration = LocalConfiguration.current
    val isWebsiteLayout = configuration.screenWidthDp > 600

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            if (isWebsiteLayout) {
                // Large Top Navigation Bar representing physical Web Storefront Header
                TopWebHeader(
                    activeTab = activeTab,
                    cartCount = cartItems.sumOf { it.quantity },
                    onTabSelected = { tab ->
                        viewModel.setTab(tab)
                    }
                )
            } else {
                // Mobile Centered App Bar
                CenterAlignedTopAppBar(
                    title = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Weekend,
                                contentDescription = null,
                                tint = TeakBrown,
                                modifier = Modifier.size(22.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "FA VISION",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Black,
                                letterSpacing = 2.sp,
                                color = TeakBrown
                            )
                        }
                    },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                        containerColor = MaterialTheme.colorScheme.background
                    )
                )
            }
        },
        bottomBar = {
            if (!isWebsiteLayout) {
                // Mobile App Bottom Navigation Bar using beautiful pills and active icons
                MobileBottomNavigationBar(
                    activeTab = activeTab,
                    cartCount = cartItems.sumOf { it.quantity },
                    onTabSelected = { viewModel.setTab(it) }
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background)
        ) {
            // Main content layout with max bound restriction on wide-screens
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = if (isWebsiteLayout) 1000.dp else Float.MAX_VALUE.dp)
                    .align(Alignment.TopCenter)
            ) {
                // Page Transition animations
                AnimatedContent(
                    targetState = activeTab,
                    transitionSpec = {
                        (fadeIn() + scaleIn(initialScale = 0.98f)) togetherWith (fadeOut() + scaleOut(targetScale = 0.98f))
                    },
                    label = "tab_transition"
                ) { tab ->
                    when (tab) {
                        ScreenTab.HOME -> HomeScreen(
                            activeAlerts = activeAlerts,
                            onDismissAlert = { viewModel.dismissAlert(it) },
                            onSimulateArrival = { viewModel.simulateNewContainerArrival() },
                            onNavigateToCategory = { cat ->
                                selectedCategoryFilter = cat
                                viewModel.setTab(ScreenTab.SHOWROOM)
                            },
                            onNavigateToTab = { tabStr ->
                                try {
                                    viewModel.setTab(ScreenTab.valueOf(tabStr.uppercase()))
                                } catch (e: Exception) {}
                            }
                        )
                        ScreenTab.SHOWROOM -> ShowroomScreen(
                            selectedCategory = selectedCategoryFilter,
                            onCategoryChange = { selectedCategoryFilter = it },
                            selectedItemId = selectedFurnitureId,
                            onSelectItem = { viewModel.selectedFurnitureId.value = it },
                            onAddToCart = { pid, wood, color ->
                                viewModel.addToCart(pid, wood, color)
                            }
                        )
                        ScreenTab.CART -> CartScreen(
                            cartItems = cartItems,
                            onUpdateQuantity = { pid, wood, qty, color ->
                                viewModel.updateCartQuantity(pid, wood, qty, color)
                            },
                            onRemoveItem = { pid, wood, color ->
                                viewModel.removeFromCart(pid, wood, color)
                            },
                            onCheckout = { name, phone, addr, type ->
                                viewModel.checkout(name, phone, addr, type)
                            },
                            onNavigateToShowroom = {
                                viewModel.setTab(ScreenTab.SHOWROOM)
                            }
                        )
                        ScreenTab.TRACKER -> TrackerScreen(
                            searchInput = viewModel.searchTrackingInput.collectAsStateWithLifecycle().value,
                            onSearchInputChange = { viewModel.searchTrackingInput.value = it },
                            trackedOrder = trackedOrder,
                            onSearchTrigger = { viewModel.searchAndTrackOrder(it) },
                            onAdvanceStatus = { viewModel.advanceOrderStatus(it) }
                        )
                        ScreenTab.CONTACT -> ContactScreen()
                    }
                }
            }
        }
    }
}

@Composable
fun TopWebHeader(
    activeTab: ScreenTab,
    cartCount: Int,
    onTabSelected: (ScreenTab) -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 6.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Enterprise branding
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.clickable { onTabSelected(ScreenTab.HOME) }
            ) {
                Icon(
                    imageVector = Icons.Default.Weekend,
                    contentDescription = null,
                    tint = TeakBrown,
                    modifier = Modifier.size(28.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(
                        text = "FA VISION ENTERPRISE",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Black,
                        color = TeakBrown,
                        letterSpacing = 1.sp
                    )
                    Text(
                        text = "Ghana Furniture Storefront Portal",
                        fontSize = 9.sp,
                        color = Color.LightGray
                    )
                }
            }

            // Tabs actions list mimicking a real desktop header menu
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                val menuItems = listOf(
                    Triple(ScreenTab.HOME, "HOME COVER", Icons.Default.Home),
                    Triple(ScreenTab.SHOWROOM, "VIRTUAL SHOWROOM", Icons.Default.Storefront),
                    Triple(ScreenTab.TRACKER, "SHIPMENT TRACKER", Icons.Default.Explore),
                    Triple(ScreenTab.CONTACT, "SHOWROOMS & CONTACT", Icons.Default.LocationOn)
                )

                menuItems.forEach { (tab, label, icon) ->
                    val isSelected = activeTab == tab
                    TextButton(
                        onClick = { onTabSelected(tab) },
                        colors = ButtonDefaults.textButtonColors(
                            contentColor = if (isSelected) TeakBrown else Color.Gray
                        ),
                        modifier = Modifier.testTag("web_tab_${tab.name}")
                    ) {
                        Icon(icon, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(label, fontSize = 11.sp, fontWeight = if (isSelected) FontWeight.Black else FontWeight.Bold)
                    }
                }

                Spacer(modifier = Modifier.width(8.dp))

                // Cart active icon with badges container
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(
                            if (activeTab == ScreenTab.CART) TeakBrown.copy(alpha = 0.15f)
                            else MaterialTheme.colorScheme.surfaceVariant
                        )
                        .clickable { onTabSelected(ScreenTab.CART) }
                        .padding(horizontal = 14.dp, vertical = 8.dp)
                        .testTag("web_tab_cart"),
                    contentAlignment = Alignment.Center
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.ShoppingCart,
                            contentDescription = "Furniture Cart",
                            tint = if (activeTab == ScreenTab.CART) TeakBrown else CharcoalGray,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "CART",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (activeTab == ScreenTab.CART) TeakBrown else CharcoalGray
                        )
                        if (cartCount > 0) {
                            Spacer(modifier = Modifier.width(6.dp))
                            Box(
                                modifier = Modifier
                                    .size(18.dp)
                                    .background(TeakBrown, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = cartCount.toString(),
                                    color = Color.White,
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

data class MobileTabItem(
    val tab: ScreenTab,
    val label: String,
    val activeIcon: androidx.compose.ui.graphics.vector.ImageVector,
    val inactiveIcon: androidx.compose.ui.graphics.vector.ImageVector
)

@Composable
fun MobileBottomNavigationBar(
    activeTab: ScreenTab,
    cartCount: Int,
    onTabSelected: (ScreenTab) -> Unit
) {
    NavigationBar(
        tonalElevation = 8.dp,
        modifier = Modifier.testTag("mobile_bottom_nav_bar")
    ) {
        val navItems = listOf(
            MobileTabItem(ScreenTab.HOME, "Home", Icons.Default.Home, Icons.Outlined.Home),
            MobileTabItem(ScreenTab.SHOWROOM, "Showroom", Icons.Default.Storefront, Icons.Outlined.Storefront),
            MobileTabItem(ScreenTab.CART, "Cart", Icons.Default.ShoppingCart, Icons.Outlined.ShoppingCart),
            MobileTabItem(ScreenTab.TRACKER, "Track", Icons.Default.Explore, Icons.Outlined.Explore),
            MobileTabItem(ScreenTab.CONTACT, "Contact", Icons.Default.ContactSupport, Icons.Outlined.ContactSupport)
        )

        navItems.forEach { item ->
            val isSelected = activeTab == item.tab
            NavigationBarItem(
                selected = isSelected,
                onClick = { onTabSelected(item.tab) },
                icon = {
                    Box {
                        Icon(
                            imageVector = if (isSelected) item.activeIcon else item.inactiveIcon,
                            contentDescription = item.label,
                            tint = if (isSelected) TeakBrown else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        if (item.tab == ScreenTab.CART && cartCount > 0) {
                            Box(
                                modifier = Modifier
                                    .size(16.dp)
                                    .background(TeakBrown, CircleShape)
                                    .align(Alignment.TopEnd)
                                    .offset(x = 10.dp, y = (-8).dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = cartCount.toString(),
                                    color = Color.White,
                                    fontSize = 8.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                },
                label = { Text(item.label, fontSize = 10.sp, fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal) },
                modifier = Modifier.testTag("mobile_tab_${item.tab.name}")
            )
        }
    }
}
