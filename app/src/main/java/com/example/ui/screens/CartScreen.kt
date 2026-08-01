package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R

data class CartItemData(
    val id: String,
    val title: String,
    val seller: String,
    val color: String,
    val size: String,
    val price: String,
    val oldPrice: String,
    val discount: String,
    val stockStatus: String,
    val imageRes: Int,
    var quantity: Int = 1,
    var isSavedForLater: Boolean = false
)

@Composable
fun CartScreen(modifier: Modifier = Modifier, onNavigateBack: () -> Unit = {}, onNavigateToSearch: () -> Unit = {}, onNavigateToCheckout: () -> Unit = {}) {
    var cartItems by remember { 
        mutableStateOf(
            listOf(
                CartItemData("1", "Haylou Solar Lite Smart Watch", "Gadget & Gear", "Black", "Free Size", "৳2,450", "৳4,450", "45% OFF", "In Stock", R.drawable.img_product_watch),
                CartItemData("2", "Pro Wireless Earbuds", "Audio Store", "White", "Standard", "৳1,250", "৳2,000", "37% OFF", "Only 2 left", R.drawable.img_product_headphones),
                CartItemData("3", "Men's Running Shoes", "Sports World", "Blue", "42", "৳2,590", "৳3,700", "30% OFF", "In Stock", R.drawable.img_product_shoes)
            )
        )
    }

    val activeItems = cartItems.filter { !it.isSavedForLater }
    val savedItems = cartItems.filter { it.isSavedForLater }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    Icons.AutoMirrored.Filled.ArrowBack, 
                    contentDescription = "Back",
                    modifier = Modifier
                        .size(24.dp)
                        .clickable { onNavigateBack() }
                )
                Spacer(modifier = Modifier.width(16.dp))
                Text("My Cart", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = Color.Black)
            }
            Icon(
                Icons.Default.Search, 
                contentDescription = "Search",
                modifier = Modifier
                    .size(24.dp)
                    .clickable { onNavigateToSearch() }
            )
        }

        HorizontalDivider(color = Color.LightGray.copy(alpha = 0.3f), thickness = 1.dp)

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (activeItems.isNotEmpty()) {
                items(activeItems) { item ->
                    CartItemCard(
                        item = item,
                        onIncrease = { 
                            cartItems = cartItems.map { if (it.id == item.id) it.copy(quantity = it.quantity + 1) else it }
                        },
                        onDecrease = {
                            if (item.quantity > 1) {
                                cartItems = cartItems.map { if (it.id == item.id) it.copy(quantity = it.quantity - 1) else it }
                            }
                        },
                        onRemove = {
                            cartItems = cartItems.filter { it.id != item.id }
                        },
                        onSaveForLater = {
                            cartItems = cartItems.map { if (it.id == item.id) it.copy(isSavedForLater = true) else it }
                        }
                    )
                }

                item {
                    Spacer(modifier = Modifier.height(8.dp))
                    OrderSummaryCard(activeItems)
                }
            } else {
                item {
                    Box(modifier = Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
                        Text("Your cart is empty", color = Color.Gray, fontSize = 16.sp)
                    }
                }
            }

            if (savedItems.isNotEmpty()) {
                item {
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Saved for Later (${savedItems.size})", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
                    Spacer(modifier = Modifier.height(8.dp))
                }
                
                items(savedItems) { item ->
                    CartItemCard(
                        item = item,
                        onIncrease = {},
                        onDecrease = {},
                        onRemove = {
                            cartItems = cartItems.filter { it.id != item.id }
                        },
                        onSaveForLater = {
                            cartItems = cartItems.map { if (it.id == item.id) it.copy(isSavedForLater = false) else it }
                        },
                        isSaved = true
                    )
                }
            }
        }

        // Bottom Sticky Button
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shadowElevation = 8.dp,
            color = Color.White
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Button(
                    onClick = onNavigateToCheckout,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1B8036))
                ) {
                    Text("Proceed To Checkout", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.White)
                }
            }
        }
    }
}

@Composable
fun CartItemCard(
    item: CartItemData,
    onIncrease: () -> Unit,
    onDecrease: () -> Unit,
    onRemove: () -> Unit,
    onSaveForLater: () -> Unit,
    isSaved: Boolean = false
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(elevation = 2.dp, shape = RoundedCornerShape(12.dp), spotColor = Color.Gray.copy(alpha = 0.2f)),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.Top) {
                // Product Image
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .background(Color(0xFFF5F5F5), RoundedCornerShape(8.dp))
                        .clip(RoundedCornerShape(8.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    ShimmerImage(
                        model = item.imageRes,
                        contentDescription = item.title,
                        modifier = Modifier.fillMaxSize().padding(4.dp),
                        contentScale = ContentScale.Fit
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                // Details
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = item.title, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = Color.Black, maxLines = 2)
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(text = "Seller: ${item.seller}", color = Color.Gray, fontSize = 11.sp)
                    Spacer(modifier = Modifier.height(4.dp))
                    Row {
                        Text(text = "Color: ${item.color}", color = Color.DarkGray, fontSize = 11.sp)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = "Size: ${item.size}", color = Color.DarkGray, fontSize = 11.sp)
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = item.price, fontWeight = FontWeight.Bold, color = Color(0xFF1B8036), fontSize = 16.sp)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(text = item.oldPrice, color = Color.Gray, fontSize = 12.sp, textDecoration = TextDecoration.LineThrough)
                        Spacer(modifier = Modifier.width(6.dp))
                        Box(
                            modifier = Modifier
                                .background(Color(0xFFFFEBEE), RoundedCornerShape(4.dp))
                                .padding(horizontal = 4.dp, vertical = 2.dp)
                        ) {
                            Text(text = item.discount, color = Color(0xFFD32F2F), fontSize = 10.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = item.stockStatus, color = if (item.stockStatus.contains("In Stock")) Color(0xFF1B8036) else Color(0xFFD32F2F), fontSize = 11.sp)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            HorizontalDivider(color = Color.LightGray.copy(alpha = 0.2f), thickness = 1.dp)
            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Actions (Save for later, Remove)
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.clickable { onSaveForLater() }
                    ) {
                        Icon(
                            if (isSaved) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder, 
                            contentDescription = "Save", 
                            tint = if (isSaved) Color(0xFFE53935) else Color.Gray, 
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(if (isSaved) "Move to Cart" else "Save for Later", color = Color.DarkGray, fontSize = 12.sp)
                    }
                    
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.clickable { onRemove() }
                    ) {
                        Icon(Icons.Outlined.Delete, contentDescription = "Remove", tint = Color.Gray, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Remove", color = Color.DarkGray, fontSize = 12.sp)
                    }
                }

                // Quantity Selector
                if (!isSaved) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .border(1.dp, Color.LightGray, RoundedCornerShape(6.dp))
                            .height(28.dp)
                    ) {
                        Box(
                            modifier = Modifier.width(32.dp).fillMaxHeight().clickable { onDecrease() },
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.Remove, contentDescription = "Decrease", modifier = Modifier.size(14.dp), tint = Color.Black)
                        }
                        Box(
                            modifier = Modifier.width(32.dp).fillMaxHeight().background(Color(0xFFF5F5F5)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(item.quantity.toString(), fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = Color.Black)
                        }
                        Box(
                            modifier = Modifier.width(32.dp).fillMaxHeight().clickable { onIncrease() },
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.Add, contentDescription = "Increase", modifier = Modifier.size(14.dp), tint = Color.Black)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun OrderSummaryCard(items: List<CartItemData>) {
    val appliedCoupon by CouponRepository.appliedCoupon.collectAsState()
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(elevation = 2.dp, shape = RoundedCornerShape(12.dp), spotColor = Color.Gray.copy(alpha = 0.2f)),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text("Order Summary", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
            Spacer(modifier = Modifier.height(16.dp))
            
            val totalItems = items.sumOf { it.quantity }
            
            SummaryRow("Subtotal ($totalItems Items)", "৳6,290")
            Spacer(modifier = Modifier.height(8.dp))
            SummaryRow("Discount", "-৳800", color = Color(0xFF1B8036))
            Spacer(modifier = Modifier.height(8.dp))
            SummaryRow("Shipping Fee", "৳120")
            if (appliedCoupon != null) {
                Spacer(modifier = Modifier.height(8.dp))
                SummaryRow("Coupon Discount (${appliedCoupon!!.code})", "-৳200", color = Color(0xFF1B8036))
            }
            
            HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), color = Color.LightGray.copy(alpha = 0.3f), thickness = 1.dp)
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Total Price", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
                Text(if (appliedCoupon != null) "৳5,410" else "৳5,610", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF1B8036))
            }
        }
    }
}

@Composable
fun SummaryRow(label: String, value: String, color: Color = Color.Black) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, color = Color.DarkGray, fontSize = 13.sp)
        Text(value, fontWeight = FontWeight.SemiBold, color = color, fontSize = 13.sp)
    }
}
