package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.LocalShipping
import androidx.compose.material.icons.outlined.ConfirmationNumber
import androidx.compose.material.icons.outlined.Notes
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.SubcomposeAsyncImage
import com.example.R

@Composable
fun CheckoutScreen(onNavigateBack: () -> Unit, onPlaceOrder: () -> Unit = {}, onNavigateToCoupons: () -> Unit = {}) {
    var selectedPaymentMethod by remember { mutableStateOf("Cash On Delivery") }
    var orderNotes by remember { mutableStateOf("") }
    val appliedCoupon by CouponRepository.appliedCoupon.collectAsState()

    val paymentMethods = listOf("Cash On Delivery", "bKash", "Nagad", "Rocket")

    Scaffold(
        topBar = {
            Surface(shadowElevation = 2.dp, color = Color.White) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        modifier = Modifier
                            .size(24.dp)
                            .clickable { onNavigateBack() }
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Text("Checkout", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = Color.Black)
                }
            }
        },
        bottomBar = {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shadowElevation = 8.dp,
                color = Color.White
            ) {
                Column(modifier = Modifier.padding(16.dp).navigationBarsPadding()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text("Final Amount", color = Color.Gray, fontSize = 12.sp)
                            Text(if (appliedCoupon != null) "৳5,410" else "৳5,610", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = Color(0xFF1B8036))
                        }
                        Button(
                            onClick = onPlaceOrder,
                            modifier = Modifier
                                .width(180.dp)
                                .height(48.dp),
                            shape = RoundedCornerShape(8.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1B8036))
                        ) {
                            Text("Place Order", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.White)
                        }
                    }
                }
            }
        },
        containerColor = Color(0xFFF5F5F5)
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Delivery Address
            item {
                CheckoutSection(title = "Delivery Address") {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .background(Color(0xFFE8F5E9), RoundedCornerShape(8.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.LocationOn, contentDescription = null, tint = Color(0xFF1B8036))
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("John Doe", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color.Black)
                                Spacer(modifier = Modifier.width(8.dp))
                                Box(
                                    modifier = Modifier
                                        .background(Color(0xFFE8F5E9), RoundedCornerShape(4.dp))
                                        .padding(horizontal = 6.dp, vertical = 2.dp)
                                ) {
                                    Text("Home", color = Color(0xFF1B8036), fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text("+880 1712 345678", color = Color.DarkGray, fontSize = 12.sp)
                            Text("House 12, Road 5, Dhanmondi, Dhaka", color = Color.Gray, fontSize = 12.sp)
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedButton(
                            onClick = { /* Change Address */ },
                            modifier = Modifier
                                .weight(1f)
                                .height(36.dp),
                            shape = RoundedCornerShape(8.dp),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Black),
                            border = androidx.compose.foundation.BorderStroke(1.dp, Color.LightGray)
                        ) {
                            Text("Change", fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                        }
                        OutlinedButton(
                            onClick = { /* Add New */ },
                            modifier = Modifier
                                .weight(1f)
                                .height(36.dp),
                            shape = RoundedCornerShape(8.dp),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFF1B8036)),
                            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF1B8036))
                        ) {
                            Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(14.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Add New", fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
            }

            // Product Summary
            item {
                CheckoutSection(title = "Product Summary") {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.Top
                    ) {
                        Box(
                            modifier = Modifier
                                .size(60.dp)
                                .background(Color(0xFFF5F5F5), RoundedCornerShape(8.dp))
                                .clip(RoundedCornerShape(8.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            ShimmerImage(
                                model = R.drawable.img_product_watch,
                                contentDescription = null,
                                modifier = Modifier.fillMaxSize().padding(4.dp),
                                contentScale = ContentScale.Fit
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Haylou Solar Lite Smart Watch", fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = Color.Black, maxLines = 1)
                            Spacer(modifier = Modifier.height(2.dp))
                            Text("Black • Free Size", color = Color.Gray, fontSize = 11.sp)
                            Spacer(modifier = Modifier.height(4.dp))
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("৳2,450", fontWeight = FontWeight.Bold, color = Color(0xFF1B8036), fontSize = 14.sp)
                                Text("x1", color = Color.Gray, fontSize = 12.sp)
                            }
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.Top
                    ) {
                        Box(
                            modifier = Modifier
                                .size(60.dp)
                                .background(Color(0xFFF5F5F5), RoundedCornerShape(8.dp))
                                .clip(RoundedCornerShape(8.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            ShimmerImage(
                                model = R.drawable.img_product_headphones,
                                contentDescription = null,
                                modifier = Modifier.fillMaxSize().padding(4.dp),
                                contentScale = ContentScale.Fit
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Pro Wireless Earbuds", fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = Color.Black, maxLines = 1)
                            Spacer(modifier = Modifier.height(2.dp))
                            Text("White • Standard", color = Color.Gray, fontSize = 11.sp)
                            Spacer(modifier = Modifier.height(4.dp))
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("৳1,250", fontWeight = FontWeight.Bold, color = Color(0xFF1B8036), fontSize = 14.sp)
                                Text("x1", color = Color.Gray, fontSize = 12.sp)
                            }
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                        Text("View all 3 items", color = Color(0xFF1B8036), fontSize = 12.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.clickable { })
                    }
                }
            }

            // Shipping Method
            item {
                CheckoutSection(title = "Shipping Method") {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, Color(0xFF1B8036), RoundedCornerShape(8.dp))
                            .background(Color(0xFFE8F5E9).copy(alpha = 0.5f), RoundedCornerShape(8.dp))
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Outlined.LocalShipping, contentDescription = null, tint = Color(0xFF1B8036), modifier = Modifier.size(24.dp))
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Standard Delivery", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color.Black)
                            Spacer(modifier = Modifier.height(2.dp))
                            Text("Est. Delivery: 12 - 15 Aug", color = Color.Gray, fontSize = 12.sp)
                        }
                        Text("৳120", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color(0xFF1B8036))
                    }
                }
            }

            // Coupon & Promo Code
            item {
                CheckoutSection(title = "Coupon & Promo") {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(if (appliedCoupon != null) Color(0xFFE8F5E9) else Color(0xFFF5F5F5), RoundedCornerShape(8.dp))
                            .clickable { onNavigateToCoupons() }
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Outlined.ConfirmationNumber, contentDescription = null, tint = if (appliedCoupon != null) Color(0xFF1B8036) else Color.Gray, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                if (appliedCoupon != null) "Code Applied: ${appliedCoupon!!.code}" else "Select or Enter Promo Code",
                                color = if (appliedCoupon != null) Color.Black else Color.Gray,
                                fontSize = 13.sp,
                                fontWeight = if (appliedCoupon != null) FontWeight.Bold else FontWeight.Normal
                            )
                            if (appliedCoupon != null) {
                                Text(appliedCoupon!!.discount, color = Color(0xFF1B8036), fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                            }
                        }
                        Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(20.dp))
                    }
                }
            }

            // Order Notes
            item {
                CheckoutSection(title = "Order Notes") {
                    OutlinedTextField(
                        value = orderNotes,
                        onValueChange = { orderNotes = it },
                        placeholder = { Text("Leave a message for the seller...", fontSize = 13.sp, color = Color.Gray) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(80.dp),
                        textStyle = LocalTextStyle.current.copy(fontSize = 13.sp),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            focusedIndicatorColor = Color(0xFF1B8036),
                            unfocusedIndicatorColor = Color.LightGray
                        ),
                        shape = RoundedCornerShape(8.dp),
                        maxLines = 3
                    )
                }
            }

            // Payment Method
            item {
                CheckoutSection(title = "Payment Method") {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        paymentMethods.forEach { method ->
                            val isSelected = selectedPaymentMethod == method
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .border(
                                        1.dp,
                                        if (isSelected) Color(0xFF1B8036) else Color.LightGray,
                                        RoundedCornerShape(8.dp)
                                    )
                                    .background(
                                        if (isSelected) Color(0xFFE8F5E9).copy(alpha = 0.3f) else Color.White,
                                        RoundedCornerShape(8.dp)
                                    )
                                    .clickable { selectedPaymentMethod = method }
                                    .padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                // Usually we'd put icons here based on the method
                                val iconRes = when (method) {
                                    "bKash" -> R.drawable.ic_launcher_foreground // placeholder
                                    "Nagad" -> R.drawable.ic_launcher_foreground
                                    "Rocket" -> R.drawable.ic_launcher_foreground
                                    "SSLCommerz" -> R.drawable.ic_launcher_foreground
                                    "Stripe" -> R.drawable.ic_launcher_foreground
                                    "PayPal" -> R.drawable.ic_launcher_foreground
                                    else -> 0 // Cash On Delivery
                                }
                                
                                if (iconRes != 0) {
                                    Box(
                                        modifier = Modifier.size(24.dp).background(Color.LightGray, CircleShape),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        // Fake icon for payment method
                                    }
                                    Spacer(modifier = Modifier.width(12.dp))
                                } else {
                                    // COD Icon
                                    Icon(Icons.Outlined.Notes, contentDescription = null, tint = Color(0xFF1B8036), modifier = Modifier.size(24.dp))
                                    Spacer(modifier = Modifier.width(12.dp))
                                }
                                
                                Text(method, fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal, fontSize = 14.sp, color = Color.Black, modifier = Modifier.weight(1f))
                                
                                Icon(
                                    if (isSelected) Icons.Filled.CheckCircle else Icons.Outlined.CheckCircle,
                                    contentDescription = null,
                                    tint = if (isSelected) Color(0xFF1B8036) else Color.LightGray,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Summary
            item {
                CheckoutSection(title = "Order Summary") {
                    SummaryRowCheckout("Subtotal (3 Items)", "৳6,290")
                    Spacer(modifier = Modifier.height(8.dp))
                    SummaryRowCheckout("Shipping Fee", "৳120")
                    Spacer(modifier = Modifier.height(8.dp))
                    SummaryRowCheckout("Discount", "-৳800", color = Color(0xFF1B8036))
                    if (appliedCoupon != null) {
                        Spacer(modifier = Modifier.height(8.dp))
                        SummaryRowCheckout("Coupon Discount (${appliedCoupon!!.code})", "-৳200", color = Color(0xFF1B8036))
                    }
                }
            }
            
            item {
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Filled.Shield, contentDescription = "Secure", tint = Color(0xFF1B8036), modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Secure Checkout", color = Color(0xFF1B8036), fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                    Spacer(modifier = Modifier.width(16.dp))
                    Icon(Icons.Filled.Lock, contentDescription = "Encrypted", tint = Color(0xFF1B8036), modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Encrypted Payment", color = Color(0xFF1B8036), fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                }
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Composable
fun CheckoutSection(title: String, content: @Composable () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(elevation = 1.dp, shape = RoundedCornerShape(12.dp), spotColor = Color.Gray.copy(alpha = 0.2f)),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
            Spacer(modifier = Modifier.height(16.dp))
            content()
        }
    }
}

@Composable
fun SummaryRowCheckout(label: String, value: String, color: Color = Color.Black) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, color = Color.DarkGray, fontSize = 13.sp)
        Text(value, fontWeight = FontWeight.SemiBold, color = color, fontSize = 13.sp)
    }
}
