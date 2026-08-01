package com.example.ui.screens








import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.horizontalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CategoryScreen(modifier: Modifier = Modifier, initialCategory: String? = null) {
    val scrollState = rememberScrollState()
    var showAllCategories by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .verticalScroll(scrollState)
    ) {
        // Top App Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Box(modifier = Modifier.size(24.dp)) // Spacer for alignment
            Text(
                "Categories",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = Color.Black
            )
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Outlined.Search, contentDescription = "Search", tint = Color.Black)
                Box(contentAlignment = Alignment.TopEnd) {
                    Icon(Icons.Outlined.ShoppingCart, contentDescription = "Cart", tint = Color.Black)
                    Box(
                        modifier = Modifier
                            .offset(x = 4.dp, y = (-4).dp)
                            .size(16.dp)
                            .background(Color(0xFF388E3C), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("3", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        // Search Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .height(48.dp)
                .border(1.dp, Color.LightGray.copy(alpha = 0.4f), RoundedCornerShape(24.dp))
                .background(Color.White, RoundedCornerShape(24.dp))
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Outlined.Search, contentDescription = "Search", tint = Color.Gray, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Search category or product...",
                modifier = Modifier.weight(1f),
                color = Color.Gray,
                fontSize = 14.sp
            )
            Icon(Icons.Outlined.PhotoCamera, contentDescription = "Camera", tint = Color.Gray, modifier = Modifier.size(20.dp))
        }

        // Hero Banner
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp)
                .height(180.dp)
                .background(Color(0xFF2E7D32), RoundedCornerShape(16.dp))
                .clip(RoundedCornerShape(16.dp))
        ) {
            Row(modifier = Modifier.fillMaxSize()) {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 20.dp, top = 20.dp, bottom = 20.dp),
                    verticalArrangement = Arrangement.Center
                ) {
                    Text("Shop From Top", color = Color.White, fontSize = 14.sp)
                    Text("Categories", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "Find the best products\nfrom trusted sellers",
                        color = Color.White.copy(alpha = 0.9f),
                        fontSize = 12.sp,
                        lineHeight = 16.sp
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Box(
                        modifier = Modifier
                            .background(Color.White, RoundedCornerShape(24.dp))
                            .clickable { }
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("Shop Now", color = Color.Black, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(Icons.Outlined.ArrowForward, contentDescription = null, tint = Color.Black, modifier = Modifier.size(14.dp))
                        }
                    }
                }
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("🛒", fontSize = 80.sp)
                }
            }
            
            // Pager Dots
            Row(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Box(modifier = Modifier.width(16.dp).height(6.dp).background(Color.White, CircleShape))
                Box(modifier = Modifier.size(6.dp).border(1.dp, Color.White, CircleShape))
                Box(modifier = Modifier.size(6.dp).border(1.dp, Color.White, CircleShape))
                Box(modifier = Modifier.size(6.dp).border(1.dp, Color.White, CircleShape))
            }
        }

        // Main Categories Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Main Categories", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
            Text(
                text = if (showAllCategories) "View Less" else "View All", 
                fontWeight = FontWeight.SemiBold, 
                fontSize = 14.sp, 
                color = Color(0xFF2E7D32),
                modifier = Modifier.clickable { showAllCategories = !showAllCategories }.padding(4.dp)
            )
        }

        // Main Categories Grid
        val mainCategories = listOf(
            "Electronics" to "🎧", "Fashion" to "👕", "Home & Living" to "🛋️", "Beauty & Health" to "💄", "Groceries" to "🛒",
            "Phones & Tablets" to "📱", "Computers" to "💻", "Home Appliances" to "📺", "Baby & Kids" to "🧸", "Sports & Outdoors" to "⚽",
            "Books & Media" to "📚", "Automotive" to "🚗", "Jewelry & Watches" to "💍", "Toys & Games" to "🎮", "Pet Supplies" to "🐶"
        )
        
        val displayCategories = if (showAllCategories) mainCategories else mainCategories.take(10)
        
        var selectedCategory by remember(initialCategory) { mutableStateOf<String?>(initialCategory) }
        val subcategories = listOf("All Items", "New Arrivals", "Best Sellers", "Sale", "Premium", "Budget", "Trending")

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            displayCategories.chunked(5).forEach { row ->
                Row(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    row.forEach { (name, emoji) ->
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.width(68.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(64.dp)
                                    .shadow(elevation = 2.dp, shape = RoundedCornerShape(16.dp), spotColor = Color.Gray.copy(alpha = 0.2f))
                                    .background(if (selectedCategory == name) Color(0xFFE8F5E9) else Color.White, RoundedCornerShape(16.dp))
                                    .border(if (selectedCategory == name) 1.dp else 1.dp, if (selectedCategory == name) Color(0xFF4CAF50) else Color.LightGray.copy(alpha = 0.3f), RoundedCornerShape(16.dp))
                                    .clickable { 
                                        if (selectedCategory == name) selectedCategory = null else selectedCategory = name 
                                    },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(emoji, fontSize = 32.sp)
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = name,
                                fontSize = 10.sp,
                                color = if (selectedCategory == name) Color(0xFF2E7D32) else Color.Black,
                                fontWeight = if (selectedCategory == name) FontWeight.Bold else FontWeight.Medium,
                                textAlign = TextAlign.Center,
                                lineHeight = 12.sp,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                    // Fill remaining space if row has less than 5 items
                    repeat(5 - row.size) {
                        Spacer(modifier = Modifier.width(68.dp))
                    }
                }
                
                if (row.any { it.first == selectedCategory }) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp)
                            .background(Color(0xFFF1F8E9), RoundedCornerShape(12.dp))
                            .padding(12.dp)
                    ) {
                        Text("Explore $selectedCategory", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF2E7D32))
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            subcategories.forEach { sub ->
                                Box(
                                    modifier = Modifier
                                        .background(Color.White, RoundedCornerShape(16.dp))
                                        .border(1.dp, Color(0xFF81C784), RoundedCornerShape(16.dp))
                                        .clickable { }
                                        .padding(horizontal = 12.dp, vertical = 6.dp)
                                ) {
                                    Text(sub, fontSize = 10.sp, color = Color(0xFF2E7D32), fontWeight = FontWeight.Medium)
                                }
                            }
                        }
                    }
                }
            }
        }

        // Features Banner
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .background(Color(0xFFF1F8E9), RoundedCornerShape(8.dp))
                .padding(vertical = 12.dp, horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            FeatureItem(Icons.Outlined.VerifiedUser, "Top Brands", "Official store")
            FeatureItem(Icons.Outlined.LocalOffer, "Best Prices", "Unbeatable deals")
            FeatureItem(Icons.Outlined.LocalShipping, "Fast Delivery", "Quick & safe")
            FeatureItem(Icons.Outlined.Autorenew, "Easy Returns", "Hassle free")
        }

        // Popular Products Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Popular Products", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
            Text("View All", fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = Color(0xFF2E7D32))
        }

        val allProducts = listOf(
            JFYProduct("p1", "Apple iPhone 14 128GB", com.example.R.drawable.img_product_headphones, "৳89,990", "৳112,000", "Top Sale", 4.9f, 2500, hasFreeShipping = true),
            JFYProduct("p2", "Men's Running Shoes", com.example.R.drawable.img_product_shoes, "৳2,590", "৳3,700", "Top Sale", 4.8f, 1800, hasFreeShipping = false),
            JFYProduct("p3", "NAVIFORCE Men's Chronograph Watch", com.example.R.drawable.img_product_watch, "৳2,990", "৳3,990", "Top Sale", 4.7f, 1500, hasFreeShipping = true),
            JFYProduct("p4", "Stylish Women's Long Dress", com.example.R.drawable.img_product_headphones, "৳1,690", "৳2,600", "Top Sale", 4.6f, 1200, hasFreeShipping = false)
        )

        val popularProducts = if (selectedCategory.isNullOrEmpty()) allProducts else allProducts.shuffled().take(3)

        popularProducts.chunked(2).forEach { rowProducts ->
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                rowProducts.forEach { product ->
                    ProductCard(
                        id = product.id,
                        title = product.title,
                        price = product.price,
                        oldPrice = product.oldPrice,
                        imageRes = product.imageRes,
                        discount = product.discount,
                        rating = product.rating,
                        soldCount = product.soldCount,
                        hasFreeShipping = product.hasFreeShipping,
                        onNavigateToProduct = {},
                        modifier = Modifier.weight(1f)
                    )
                }
                if (rowProducts.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
fun FeatureItem(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, subtitle: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, contentDescription = null, tint = Color(0xFF2E7D32), modifier = Modifier.size(16.dp))
        Spacer(modifier = Modifier.width(4.dp))
        Column {
            Text(title, fontSize = 9.sp, fontWeight = FontWeight.Bold, color = Color(0xFF2E7D32))
            Text(subtitle, fontSize = 8.sp, color = Color.Gray)
        }
    }
}


