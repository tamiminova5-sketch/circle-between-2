package com.example.ui.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.NotificationRepository
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ui.theme.MyApplicationTheme

@Composable
fun CircleBazarApp() {
    MyApplicationTheme {
        Surface(modifier = Modifier.fillMaxSize(), color = androidx.compose.ui.graphics.Color.White) {
            val navController = rememberNavController()
            val notifications by NotificationRepository.notifications.collectAsStateWithLifecycle()
            val unreadCount = notifications.count { !it.isRead }
            
            NavHost(navController = navController, startDestination = "main") {
                composable(
                    route = "main?tab={tab}",
                    arguments = listOf(androidx.navigation.navArgument("tab") { 
                        type = androidx.navigation.NavType.IntType
                        defaultValue = 0 
                    })
                ) { backStackEntry ->
                    val tab = backStackEntry.arguments?.getInt("tab") ?: 0
                    MainScreen(
                        startTab = tab,
                        unreadNotificationCount = unreadCount,
                        onNavigateToSearch = { navController.navigate("search") }, 
                        onNavigateToProduct = { navController.navigate("product/$it") },
                        onNavigateToCircleDeals = { selectedDeal ->
                            if (selectedDeal != null) {
                                val encodedTitle = java.net.URLEncoder.encode(selectedDeal, "UTF-8")
                                navController.navigate("circle_deals?selectedDeal=$encodedTitle")
                            } else {
                                navController.navigate("circle_deals")
                            }
                        },
                        onNavigateToCategory = { cat ->
                            val encodedCat = java.net.URLEncoder.encode(cat, "UTF-8")
                            navController.navigate("category_detail/$encodedCat")
                        },
                        onNavigateToNotification = {
                            
                            navController.navigate("notifications")
                        },
                        onNavigateToCameraSearch = { navController.navigate("camera_search") },
                        onNavigateToVoiceSearch = { navController.navigate("voice_search") },
                        onNavigateToRecommendation = { navController.navigate("recommendation") },
                        onNavigateToCheckout = { navController.navigate("checkout") },
                        onNavigateToOrderDetails = { orderId ->
                            val encodedId = java.net.URLEncoder.encode(orderId, "UTF-8")
                            navController.navigate("order_details/$encodedId")
                        },
                        onNavigateToTracking = { orderId ->
                            val encodedId = java.net.URLEncoder.encode(orderId, "UTF-8")
                            navController.navigate("tracking/$encodedId")
                        },
                        onNavigateToCoupons = { navController.navigate("coupons_screen") },
                        onNavigateToLogin = { navController.navigate("login") },
                        onNavigateToWallet = { navController.navigate("wallet") },
                        onNavigateToSettings = { navController.navigate("settings") },
                        onNavigateToHelpCenter = { navController.navigate("help_center") }
                    )
                }
                composable("checkout") {
                    CheckoutScreen(
                        onNavigateBack = { navController.popBackStack() },
                        onPlaceOrder = { navController.navigate("order_success") },
                        onNavigateToCoupons = { navController.navigate("coupon_selection") }
                    )
                }
                composable("order_success") {
                    OrderSuccessScreen(
                        onTrackOrder = { 
                            navController.navigate("main?tab=3") {
                                popUpTo("main") { inclusive = true }
                            } 
                        },
                        onContinueShopping = { 
                            navController.navigate("main?tab=0") {
                                popUpTo("main") { inclusive = true }
                            }
                        }
                    )
                }
                composable("order_details/{orderId}") { backStackEntry ->
                    val encodedId = backStackEntry.arguments?.getString("orderId") ?: ""
                    val orderId = java.net.URLDecoder.decode(encodedId, "UTF-8")
                    OrderDetailsScreen(
                        orderId = orderId,
                        onNavigateBack = { navController.popBackStack() }
                    )
                }
                composable("tracking/{orderId}") { backStackEntry ->
                    val encodedId = backStackEntry.arguments?.getString("orderId") ?: ""
                    val orderId = java.net.URLDecoder.decode(encodedId, "UTF-8")
                    OrderTrackingScreen(
                        orderId = orderId,
                        onNavigateBack = { navController.popBackStack() }
                    )
                }
                composable("recommendation") {
                    RecommendationScreen(
                        onNavigateBack = { navController.popBackStack() },
                        onNavigateToProduct = { navController.navigate("product/$it") }
                    )
                }
                composable("notifications") {
                    NotificationScreen(onNavigateBack = { navController.popBackStack() })
                }
                composable("settings") {
                    SettingsScreen(onNavigateBack = { navController.popBackStack() })
                }
                composable("help_center") {
                    HelpCenterScreen(onNavigateBack = { navController.popBackStack() })
                }
                composable("wallet") {
                    WalletScreen(onNavigateBack = { navController.popBackStack() })
                }
                composable("login") {
                    LoginScreen(
                        onNavigateBack = { navController.popBackStack() },
                        onNavigateToOtp = { phone -> navController.navigate("otp/$phone") }
                    )
                }
                composable("otp/{phone}") { backStackEntry ->
                    val phone = backStackEntry.arguments?.getString("phone") ?: ""
                    OtpVerificationScreen(
                        phoneNumber = phone,
                        onNavigateBack = { navController.popBackStack() },
                        onVerificationSuccess = { 
                            // In a real app, save session/token here
                            navController.navigate("main") {
                                popUpTo("main") { inclusive = true }
                            }
                        }
                    )
                }
                composable("coupons_screen") {
                    CouponsScreen(onNavigateBack = { navController.popBackStack() }, isSelectionMode = false)
                }
                composable("coupon_selection") {
                    CouponsScreen(onNavigateBack = { navController.popBackStack() }, isSelectionMode = true)
                }
                composable("camera_search") {
                    CameraSearchScreen(
                        onNavigateBack = { navController.popBackStack() },
                        onNavigateToProduct = { navController.navigate("product/$it") }
                    )
                }
                composable(
                    route = "circle_deals?selectedDeal={selectedDeal}",
                    arguments = listOf(androidx.navigation.navArgument("selectedDeal") { 
                        type = androidx.navigation.NavType.StringType
                        nullable = true 
                    })
                ) { backStackEntry ->
                    val selectedDeal = backStackEntry.arguments?.getString("selectedDeal")
                    CircleDealsScreen(
                        onNavigateBack = { navController.popBackStack() }, 
                        onNavigateToProduct = { navController.navigate("product/$it") },
                        selectedDealTitle = selectedDeal
                    )
                }
                composable(
                    route = "search?query={query}",
                    arguments = listOf(androidx.navigation.navArgument("query") { nullable = true })
                ) { backStackEntry ->
                    val query = backStackEntry.arguments?.getString("query")
                    SearchScreen(
                        onNavigateBack = { navController.popBackStack() }, 
                        onNavigateToProduct = { navController.navigate("product/$it") },
                        onNavigateToCameraSearch = { navController.navigate("camera_search") },
                        onNavigateToVoiceSearch = { navController.navigate("voice_search") },
                        initialQuery = query
                    )
                }
                composable("voice_search") {
                    VoiceSearchScreen(
                        onNavigateBack = { navController.popBackStack() },
                        onSearchQuery = { query -> 
                            navController.navigate("search?query=$query") {
                                popUpTo("voice_search") { inclusive = true }
                            }
                        }
                    )
                }
                composable("product/{productId}") { backStackEntry ->
                    val productId = backStackEntry.arguments?.getString("productId") ?: "1"
                    ProductDetailScreen(productId = productId, onNavigateBack = { navController.popBackStack() })
                }
                composable("category_detail/{categoryId}") { backStackEntry ->
                    val categoryId = backStackEntry.arguments?.getString("categoryId") ?: ""
                    CategoryDetailScreen(
                        categoryName = categoryId,
                        onNavigateBack = { navController.popBackStack() },
                        onNavigateToSearch = { navController.navigate("search") },
                        onNavigateToProduct = { navController.navigate("product/$it") }
                    )
                }
            }
        }
    }
}
