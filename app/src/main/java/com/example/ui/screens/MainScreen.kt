package com.example.ui.screens

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.outlined.Category
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.automirrored.outlined.List
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.animation.Crossfade

import androidx.compose.material3.NavigationBarItemDefaults

@Composable
fun MainScreen(
    startTab: Int = 0,
    unreadNotificationCount: Int = 0,
    onNavigateToSearch: () -> Unit, 
    onNavigateToProduct: (String) -> Unit, 
    onNavigateToCircleDeals: (String?) -> Unit,
    onNavigateToCategory: (String) -> Unit,
    onNavigateToNotification: () -> Unit,
    onNavigateToCameraSearch: () -> Unit,
    onNavigateToVoiceSearch: () -> Unit,
    onNavigateToRecommendation: () -> Unit,
    onNavigateToCheckout: () -> Unit = {},
    onNavigateToOrderDetails: (String) -> Unit = {},
    onNavigateToTracking: (String) -> Unit = {},
    onNavigateToCoupons: () -> Unit = {},
    onNavigateToLogin: () -> Unit = {},
    onNavigateToWallet: () -> Unit = {},
    onNavigateToSettings: () -> Unit = {},
    onNavigateToHelpCenter: () -> Unit = {}
) {
    var selectedItem by remember { mutableIntStateOf(startTab) }
    var selectedCategoryFromHome by remember { mutableStateOf<String?>(null) }
    
    val items = listOf("Home", "Categories", "Cart", "Orders", "Profile")
    val selectedIcons = listOf(Icons.Filled.Home, Icons.Filled.Category, Icons.Filled.ShoppingCart, Icons.Filled.ShoppingBag, Icons.Filled.Person)
    val unselectedIcons = listOf(Icons.Outlined.Home, Icons.Outlined.Category, Icons.Outlined.ShoppingCart, Icons.Outlined.ShoppingBag, Icons.Outlined.Person)

    Scaffold(
        containerColor = Color.White,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
                NavigationBar(
                    containerColor = Color.White
                ) {
                    items.forEachIndexed { index, item ->
                        NavigationBarItem(
                            icon = {
                                Icon(
                                    if (selectedItem == index) selectedIcons[index] else unselectedIcons[index],
                                    contentDescription = item
                                )
                            },
                            label = { Text(item) },
                            selected = selectedItem == index,
                            onClick = { selectedItem = index },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Color(0xFF1B8036),
                                selectedTextColor = Color(0xFF1B8036),
                                indicatorColor = Color(0xFF1B8036).copy(alpha = 0.1f),
                                unselectedIconColor = Color.Black,
                                unselectedTextColor = Color.Black
                            )
                        )
                    }
                }
            }
        ) { innerPadding ->
            Crossfade(targetState = selectedItem, label = "BottomNav") { targetTab ->
                when (targetTab) {
                    0 -> HomeScreen(
                    modifier = Modifier.padding(bottom = innerPadding.calculateBottomPadding()), 
                    unreadNotificationCount = unreadNotificationCount,
                    onNavigateToSearch = onNavigateToSearch, 
                    onNavigateToProduct = onNavigateToProduct,
                    onNavigateToCategory = onNavigateToCategory,
                    onNavigateToCircleDeals = onNavigateToCircleDeals,
                    onNavigateToNotification = onNavigateToNotification,
                    onNavigateToCameraSearch = onNavigateToCameraSearch,
                    onNavigateToVoiceSearch = onNavigateToVoiceSearch,
                    onNavigateToRecommendation = onNavigateToRecommendation
                )
                1 -> CategoryScreen(modifier = Modifier.padding(bottom = innerPadding.calculateBottomPadding()).statusBarsPadding(), initialCategory = selectedCategoryFromHome)
                2 -> CartScreen(modifier = Modifier.padding(bottom = innerPadding.calculateBottomPadding()).statusBarsPadding(), onNavigateToSearch = onNavigateToSearch, onNavigateToCheckout = onNavigateToCheckout)
                3 -> OrdersScreen(modifier = Modifier.padding(bottom = innerPadding.calculateBottomPadding()).statusBarsPadding(), onNavigateToOrderDetails = onNavigateToOrderDetails, onNavigateToTracking = onNavigateToTracking)
                4 -> ProfileScreen(modifier = Modifier.padding(bottom = innerPadding.calculateBottomPadding()).statusBarsPadding(), onNavigateToCoupons = onNavigateToCoupons, onNavigateToLogin = onNavigateToLogin, onNavigateToWallet = onNavigateToWallet, onNavigateToSettings = onNavigateToSettings, onNavigateToHelpCenter = onNavigateToHelpCenter)
                }
            }
        }
}
