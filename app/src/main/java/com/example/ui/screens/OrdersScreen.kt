package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import coil.compose.SubcomposeAsyncImage
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R

@Composable
fun OrdersScreen(modifier: Modifier = Modifier, onNavigateToOrderDetails: (String) -> Unit = {}, onNavigateToTracking: (String) -> Unit = {}) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF9F9F9))
    ) {
        // Header
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("My Orders", fontWeight = FontWeight.Bold, fontSize = 24.sp, color = Color.Black)
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Icon(Icons.Outlined.Search, contentDescription = "Search", tint = Color.Black, modifier = Modifier.size(24.dp))
                    Icon(Icons.Outlined.FilterAlt, contentDescription = "Filter", tint = Color.Black, modifier = Modifier.size(24.dp))
                }
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text("Track, return or buy items again", color = Color.Gray, fontSize = 13.sp)
        }
        
        // Tabs
        var selectedTabIndex by remember { mutableStateOf(0) }
        val tabs = listOf(
            Triple("All", Icons.Outlined.ShoppingBag, true),
            Triple("Pending", Icons.Outlined.HourglassEmpty, false),
            Triple("Confirmed", Icons.Outlined.CheckCircleOutline, false),
            Triple("Processing", Icons.Outlined.Autorenew, false),
            Triple("Packed", Icons.Outlined.Inventory2, false),
            Triple("Shipped", Icons.Outlined.LocalShipping, false),
            Triple("Out For Delivery", Icons.Outlined.DirectionsBike, false),
            Triple("Delivered", Icons.Outlined.CheckCircleOutline, false),
            Triple("Cancelled", Icons.Outlined.HighlightOff, false),
            Triple("Returned", Icons.Outlined.KeyboardReturn, false),
            Triple("Refunded", Icons.Outlined.AttachMoney, false)
        )
        
        ScrollableTabRow(
            selectedTabIndex = selectedTabIndex,
            edgePadding = 0.dp,
            containerColor = Color.White,
            contentColor = Color(0xFF1B8036),
            indicator = { tabPositions ->
                if (selectedTabIndex < tabPositions.size) {
                    TabRowDefaults.SecondaryIndicator(
                        Modifier.tabIndicatorOffset(tabPositions[selectedTabIndex]),
                        color = Color(0xFF1B8036),
                        height = 3.dp
                    )
                }
            },
            divider = { HorizontalDivider(color = Color.LightGray.copy(alpha = 0.2f)) }
        ) {
            tabs.forEachIndexed { index, tab ->
                Tab(
                    selected = selectedTabIndex == index,
                    onClick = { selectedTabIndex = index },
                    modifier = Modifier.height(56.dp)
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier.padding(horizontal = 6.dp)
                    ) {
                        Icon(
                            imageVector = tab.second,
                            contentDescription = tab.first,
                            tint = if (selectedTabIndex == index) Color(0xFF1B8036) else Color.Gray,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = tab.first,
                            fontSize = 10.sp, maxLines = 1,
                            fontWeight = if (selectedTabIndex == index) FontWeight.Bold else FontWeight.Medium,
                            color = if (selectedTabIndex == index) Color(0xFF1B8036) else Color.Gray
                        )
                    }
                }
            }
        }
        
        // Order List
        val orders = listOf(
            OrderData(
                orderId = "#CBZ125487",
                placedDate = "20 May 2024, 10:30 AM",
                status = "Processing",
                statusColor = Color(0xFFF57C00),
                statusIcon = Icons.Outlined.Autorenew,
                imageRes = R.drawable.img_product_watch,
                title = "Haylou Solar Lite Smart Watch",
                seller = "Tech Store Bd",
                variant = "Black",
                hasCircleDeal = true,
                price = "৳2,450",
                qty = 1,
                totalAmount = "৳2,580",
                totalItems = 1,
                buttons = listOf(OrderButton.VIEW_DETAILS, OrderButton.TRACK_ORDER, OrderButton.CANCEL_ORDER),
                expectedDelivery = "22 May 2024"
            ),
            OrderData(
                orderId = "#CBZ125486",
                placedDate = "18 May 2024, 08:15 PM",
                status = "Shipped",
                statusColor = Color(0xFF1976D2),
                statusIcon = Icons.Outlined.LocalShipping,
                imageRes = R.drawable.img_product_headphones,
                title = "Pro Wireless Earbuds",
                seller = "Gadget World",
                variant = "White",
                hasCircleDeal = true,
                price = "৳1,250",
                qty = 1,
                totalAmount = "৳1,350",
                totalItems = 1,
                buttons = listOf(OrderButton.VIEW_DETAILS, OrderButton.TRACK_ORDER),
                expectedDelivery = "23 May 2024",
                trackingMessage = "Your order is on the way",
                trackingDate = "Estimated delivery: 23 May 2024"
            ),
            OrderData(
                orderId = "#CBZ125485",
                placedDate = "16 May 2024, 11:45 AM",
                status = "Delivered",
                statusColor = Color(0xFF1B8036),
                statusIcon = Icons.Outlined.CheckCircleOutline,
                statusDate = "Delivered on 18 May 2024",
                imageRes = R.drawable.img_product_watch, // Using watch as fallback for bag
                title = "Women's Premium Hand Bag",
                seller = "Fashion Hub",
                variant = "Green",
                hasCircleDeal = false,
                price = "৳1,290",
                qty = 1,
                totalAmount = "৳1,390",
                totalItems = 1,
                buttons = listOf(OrderButton.BUY_AGAIN, OrderButton.VIEW_DETAILS, OrderButton.REVIEW_PRODUCT)
            ),
            OrderData(
                orderId = "#CBZ125484",
                placedDate = "15 May 2024, 07:20 PM",
                status = "Cancelled",
                statusColor = Color(0xFFD32F2F),
                statusIcon = Icons.Outlined.Cancel,
                statusDate = "Cancelled on 16 May 2024",
                imageRes = R.drawable.img_product_headphones, // Fallback for perfume
                title = "Luxury Perfume For Women",
                seller = "Aroma Center",
                variant = "50ml",
                hasCircleDeal = false,
                price = "৳1,450",
                qty = 1,
                totalAmount = "৳1,500",
                totalItems = 1,
                buttons = listOf(OrderButton.VIEW_DETAILS, OrderButton.BUY_AGAIN)
            )
        )

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(orders) { order ->
                OrderCard(order, onNavigateToOrderDetails = onNavigateToOrderDetails, onNavigateToTracking = onNavigateToTracking)
            }
            
            item {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .background(Color.White, RoundedCornerShape(8.dp))
                            .border(1.dp, Color.LightGray.copy(alpha = 0.4f), RoundedCornerShape(8.dp))
                            .clickable { }
                            .padding(horizontal = 24.dp, vertical = 12.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("Load More Orders", color = Color(0xFF1B8036), fontWeight = FontWeight.Bold, fontSize = 13.sp)
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(Icons.Default.KeyboardArrowDown, contentDescription = null, tint = Color(0xFF1B8036), modifier = Modifier.size(16.dp))
                        }
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

enum class OrderButton {
    VIEW_DETAILS, TRACK_ORDER, BUY_AGAIN, CANCEL_ORDER, REVIEW_PRODUCT
}

data class OrderData(
    val orderId: String,
    val placedDate: String,
    val status: String,
    val statusColor: Color,
    val statusIcon: ImageVector,
    val statusDate: String? = null,
    val imageRes: Int,
    val title: String,
    val seller: String,
    val variant: String,
    val hasCircleDeal: Boolean,
    val price: String,
    val qty: Int,
    val totalAmount: String,
    val totalItems: Int,
    val buttons: List<OrderButton>,
    val expectedDelivery: String? = null,
    val trackingMessage: String? = null,
    val trackingDate: String? = null
)

@Composable
fun OrderCard(order: OrderData, onNavigateToOrderDetails: (String) -> Unit = {}, onNavigateToTracking: (String) -> Unit = {}) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(elevation = 1.dp, shape = RoundedCornerShape(12.dp), spotColor = Color.Gray.copy(alpha = 0.1f)),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 16.dp, top = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column {
                    Text("Order ID: ${order.orderId}", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color.Black)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("Placed on ${order.placedDate}", color = Color.Gray, fontSize = 12.sp)
                }
                Column(horizontalAlignment = Alignment.End) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(order.status, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = order.statusColor)
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(order.statusIcon, contentDescription = order.status, tint = order.statusColor, modifier = Modifier.size(16.dp))
                    }
                    if (order.statusDate != null) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(order.statusDate, color = Color.Gray, fontSize = 11.sp)
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            // Product Info
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                // Product Image
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .background(Color(0xFFF5F5F5), RoundedCornerShape(8.dp))
                        .clip(RoundedCornerShape(8.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    ShimmerImage(model = order.imageRes, 
                        
                        contentDescription = order.title,
                        modifier = Modifier.fillMaxSize().padding(4.dp),
                        contentScale = ContentScale.Fit
                    )
                }
                
                Spacer(modifier = Modifier.width(12.dp))
                
                // Product Details
                Column(modifier = Modifier.weight(1f)) {
                    Text(order.title, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = Color.Black, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    Spacer(modifier = Modifier.height(2.dp))
                    Text("Seller: ${order.seller}", color = Color.DarkGray, fontSize = 12.sp)
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(order.variant, color = Color.Gray, fontSize = 12.sp)
                    
                    if (order.hasCircleDeal) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Box(
                            modifier = Modifier
                                .background(Color.White, RoundedCornerShape(12.dp))
                                .border(1.dp, Color(0xFF4CAF50), RoundedCornerShape(12.dp))
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text("Circle Deals", color = Color(0xFF4CAF50), fontSize = 9.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(6.dp))
                    
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Bottom) {
                        Column {
                            Text(order.price, fontWeight = FontWeight.Bold, color = Color(0xFF1B8036), fontSize = 16.sp)
                            Spacer(modifier = Modifier.height(2.dp))
                            Text("Qty: ${order.qty}", color = Color.Gray, fontSize = 12.sp)
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text("Total Amount", color = Color.Black, fontSize = 10.sp, maxLines = 1, fontWeight = FontWeight.Medium)
                            Text(order.totalAmount, fontWeight = FontWeight.Bold, color = Color(0xFF1B8036), fontSize = 16.sp)
                            Text("${order.totalItems} Item", color = Color.Gray, fontSize = 11.sp)
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            if (order.expectedDelivery != null) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.End
                ) {
                    Text("Expected Delivery: ${order.expectedDelivery}", color = Color(0xFF1B8036), fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                }
                Spacer(modifier = Modifier.height(8.dp))
            }
            
            // Buttons
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.End
            ) {
                order.buttons.forEachIndexed { index, button ->
                    when (button) {
                        OrderButton.VIEW_DETAILS -> {
                            Box(
                                modifier = Modifier
                                    .background(Color.White, RoundedCornerShape(8.dp))
                                    .border(1.dp, Color.LightGray.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
                                    .clickable { onNavigateToOrderDetails(order.orderId) }
                                    .padding(horizontal = 16.dp, vertical = 8.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("View Details", color = Color.Black, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                            }
                        }
                        OrderButton.TRACK_ORDER -> {
                            Box(
                                modifier = Modifier
                                    .background(Color(0xFF1B8036), RoundedCornerShape(8.dp))
                                    .clickable { onNavigateToTracking(order.orderId) }
                                    .padding(horizontal = 16.dp, vertical = 8.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text("Track Order", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Icon(Icons.Default.LocationOn, contentDescription = null, tint = Color.White, modifier = Modifier.size(14.dp))
                                }
                            }
                        }
                        OrderButton.BUY_AGAIN -> {
                            Box(
                                modifier = Modifier
                                    .background(Color.White, RoundedCornerShape(8.dp))
                                    .border(1.dp, Color(0xFF4CAF50), RoundedCornerShape(8.dp))
                                    .clickable { }
                                    .padding(horizontal = 16.dp, vertical = 8.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Outlined.ShoppingCart, contentDescription = null, tint = Color(0xFF1B8036), modifier = Modifier.size(14.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Buy Again", color = Color(0xFF1B8036), fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                                }
                            }
                        }
                        OrderButton.CANCEL_ORDER -> {
                            Box(
                                modifier = Modifier
                                    .background(Color.White, RoundedCornerShape(8.dp))
                                    .border(1.dp, Color.Red.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
                                    .clickable { }
                                    .padding(horizontal = 16.dp, vertical = 8.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("Cancel Order", color = Color.Red, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                            }
                        }
                        OrderButton.REVIEW_PRODUCT -> {
                            Box(
                                modifier = Modifier
                                    .background(Color.White, RoundedCornerShape(8.dp))
                                    .border(1.dp, Color(0xFF1B8036), RoundedCornerShape(8.dp))
                                    .clickable { }
                                    .padding(horizontal = 16.dp, vertical = 8.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("Review Product", color = Color(0xFF1B8036), fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                            }
                        }
                    }
                    if (index < order.buttons.size - 1) {
                        Spacer(modifier = Modifier.width(12.dp))
                    }
                }
            }
            
            // Tracking Banner (if any)
            if (order.trackingMessage != null) {
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFF0F8FF))
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Outlined.LocalShipping, contentDescription = null, tint = Color(0xFF1976D2), modifier = Modifier.size(24.dp))
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(order.trackingMessage, color = Color(0xFF1976D2), fontSize = 13.sp, fontWeight = FontWeight.Medium)
                            if (order.trackingDate != null) {
                                Text(order.trackingDate, color = Color(0xFF1976D2).copy(alpha = 0.8f), fontSize = 11.sp)
                            }
                        }
                    }
                    Icon(Icons.Default.ArrowForwardIos, contentDescription = null, tint = Color(0xFF1976D2), modifier = Modifier.size(14.dp))
                }
            } else {
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}
