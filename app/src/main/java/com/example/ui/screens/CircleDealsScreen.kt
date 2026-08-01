package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Sort
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import coil.compose.SubcomposeAsyncImage
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CircleDealsScreen(onNavigateBack: () -> Unit, onNavigateToProduct: (String) -> Unit, selectedDealTitle: String? = null) {
    Scaffold(
        topBar = {
            Column(modifier = Modifier.background(Color.White)) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        modifier = Modifier.clickable { onNavigateBack() }.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text("Circle Deals", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = Color.Black)
                    Spacer(modifier = Modifier.width(16.dp))
                    
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(36.dp)
                            .background(Color(0xFFF5F5F5), RoundedCornerShape(18.dp))
                            .border(1.dp, Color.LightGray.copy(alpha = 0.3f), RoundedCornerShape(18.dp))
                            .padding(horizontal = 12.dp),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Outlined.Search, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Search in Circle Deals...", color = Color.Gray, fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                    }
                    
                    Spacer(modifier = Modifier.width(12.dp))
                    Icon(Icons.Outlined.Share, contentDescription = "Share", tint = Color.Black, modifier = Modifier.size(24.dp))
                    Spacer(modifier = Modifier.width(12.dp))
                    BadgedBox(
                        badge = {
                            Badge(containerColor = Color(0xFF4CAF50), contentColor = Color.White) { Text("3") }
                        }
                    ) {
                        Icon(Icons.Outlined.ShoppingCart, contentDescription = "Cart", tint = Color.Black, modifier = Modifier.size(24.dp))
                    }
                }
            }
        },
        containerColor = Color.White
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding).fillMaxSize()) {
            
            // Hero Banner
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
                    .height(180.dp)
                    .clip(RoundedCornerShape(16.dp))
            ) {
                ShimmerImage(
                    model = R.drawable.img_hero_banner_new,
                    contentDescription = "Hero Banner",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }
            
            // Categories Row
            val categories = listOf(
                CircleCategory("All", Icons.Outlined.GridView, true),
                CircleCategory("Electronics", Icons.Outlined.Headset, false),
                CircleCategory("Fashion", Icons.Outlined.Checkroom, false),
                CircleCategory("Home", Icons.Outlined.Weekend, false),
                CircleCategory("Beauty", Icons.Outlined.Face, false),
                CircleCategory("Sports", Icons.Outlined.SportsSoccer, false),
                CircleCategory("Kitchen", Icons.Outlined.CoffeeMaker, false)
            )
            
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.padding(vertical = 12.dp)
            ) {
                items(categories) { category ->
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.clickable { }
                    ) {
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .background(Color(0xFFF5F5F5), CircleShape)
                                .border(
                                    width = if (category.isSelected) 2.dp else 0.dp,
                                    color = if (category.isSelected) Color(0xFF4CAF50) else Color.Transparent,
                                    shape = CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = category.icon,
                                contentDescription = category.title,
                                tint = if (category.isSelected) Color(0xFF4CAF50) else Color.Black,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = category.title,
                            fontSize = 11.sp,
                            fontWeight = if (category.isSelected) FontWeight.Bold else FontWeight.Medium,
                            color = if (category.isSelected) Color(0xFF4CAF50) else Color.Black
                        )
                    }
                }
            }
            
            // Sort & Filter
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
                    .background(Color.White, RoundedCornerShape(8.dp))
                    .border(1.dp, Color.LightGray.copy(alpha = 0.3f), RoundedCornerShape(8.dp))
                    .padding(horizontal = 12.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.AutoMirrored.Filled.Sort, contentDescription = null, tint = Color.Black, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Sort By", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = Color.Black)
                    Icon(Icons.Outlined.KeyboardArrowDown, contentDescription = null, tint = Color.Black, modifier = Modifier.size(16.dp))
                }
                
                VerticalDivider(modifier = Modifier.height(16.dp), color = Color.LightGray)
                
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.LocalFireDepartment, contentDescription = null, tint = Color.Black, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Popularity", fontSize = 12.sp, color = Color.Black)
                }
                
                VerticalDivider(modifier = Modifier.height(16.dp), color = Color.LightGray)
                
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.LocalOffer, contentDescription = null, tint = Color.Black, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Discount", fontSize = 12.sp, color = Color.Black)
                }
                
                VerticalDivider(modifier = Modifier.height(16.dp), color = Color.LightGray)
                
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.FilterAlt, contentDescription = null, tint = Color.Black, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Filter", fontSize = 12.sp, color = Color.Black)
                }
            }

            // Products Grid
            val deals = listOf(
                CircleDealData("Haylou Solar Lite Smart Watch", "৳2,450", "৳4,450", R.drawable.img_product_watch, "-45%", 0.1f, "Only 10 Left"),
                CircleDealData("Pro Wireless Earbuds", "৳1,250", "৳2,000", R.drawable.img_product_headphones, "-38%", 0.05f, "Only 9 Left"),
                CircleDealData("Women's Premium Hand Bag", "৳1,290", "৳3,150", R.drawable.img_product_shoes, "-40%", 0.08f, "Only 7 Left"),
                CircleDealData("Luxury Perfume For Women", "৳1,450", "৳2,900", R.drawable.img_product_watch, "-50%", 0.15f, "Only 8 Left"),
                CircleDealData("Men's Running Shoes", "৳2,590", "৳3,990", R.drawable.img_product_shoes, "-35%", 0.12f, "Only 6 Left"),
                CircleDealData("Apple iPhone 14 128GB", "৳89,990", "৳112,000", R.drawable.img_product_watch, "-20%", 0.03f, "Only 5 Left"),
                CircleDealData("Stylish Women's Long Dress", "৳1,690", "৳2,600", R.drawable.img_product_shoes, "-30%", 0.09f, "Only 9 Left"),
                CircleDealData("JBL Portable Bluetooth Speaker", "৳2,990", "৳3,990", R.drawable.img_product_headphones, "-25%", 0.10f, "Only 10 Left")
            )

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(deals) { deal ->
                    CircleDealItemCard(deal = deal) {
                        onNavigateToProduct("deal_id")
                    }
                }
            }
        }
    }
}

data class CircleCategory(val title: String, val icon: ImageVector, val isSelected: Boolean = false)

data class CircleDealData(
    val title: String,
    val price: String,
    val oldPrice: String,
    val imageRes: Int,
    val discount: String,
    val progress: Float,
    val leftText: String
)

@Composable
fun CircleDealItemCard(
    deal: CircleDealData,
    onNavigateToProduct: () -> Unit
) {
    var isFavorite by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, Color.LightGray.copy(alpha = 0.2f), RoundedCornerShape(12.dp))
            .shadow(elevation = 1.dp, shape = RoundedCornerShape(12.dp), spotColor = Color.Gray.copy(alpha = 0.1f))
            .clip(RoundedCornerShape(12.dp))
            .clickable { onNavigateToProduct() },
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .background(Color.White)
            ) {
                ShimmerImage(
                    model = deal.imageRes,
                    contentDescription = deal.title,
                    modifier = Modifier.fillMaxSize().padding(16.dp),
                    contentScale = ContentScale.Fit
                )
                
                // Discount Badge
                Box(
                    modifier = Modifier
                        .background(Color(0xFFE53935), RoundedCornerShape(topStart = 12.dp, topEnd = 4.dp, bottomEnd = 4.dp, bottomStart = 0.dp))
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                        .align(Alignment.TopStart)
                ) {
                    Text(deal.discount, color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }

                // Favorite Icon
                Icon(
                    imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                    contentDescription = "Favorite",
                    tint = if (isFavorite) Color(0xFFE53935) else Color.Gray,
                    modifier = Modifier
                        .padding(8.dp)
                        .size(20.dp)
                        .align(Alignment.TopEnd)
                        .clickable { isFavorite = !isFavorite }
                )
            }

            Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)) {
                // Circle Deals Label
                Box(
                    modifier = Modifier
                        .background(Color(0xFF4CAF50), RoundedCornerShape(4.dp))
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text("CIRCLE DEALS", color = Color.White, fontSize = 8.sp, fontWeight = FontWeight.Bold)
                }
                
                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = deal.title,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.Black,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    lineHeight = 18.sp
                )

                Spacer(modifier = Modifier.height(4.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.Star, contentDescription = null, tint = Color(0xFFFFC107), modifier = Modifier.size(12.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = "4.6 (230)", fontSize = 11.sp, color = Color.Gray)
                }

                Spacer(modifier = Modifier.height(6.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = deal.price, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1B8036))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(text = deal.oldPrice, fontSize = 12.sp, color = Color.Gray, textDecoration = TextDecoration.LineThrough)
                }

                Spacer(modifier = Modifier.height(2.dp))
                
                Text(text = "125 Sold", fontSize = 11.sp, color = Color.Gray)

                Spacer(modifier = Modifier.height(8.dp))

                // Progress Bar
                LinearProgressIndicator(
                    progress = { deal.progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(3.dp)),
                    color = Color(0xFF4CAF50),
                    trackColor = Color(0xFFE0E0E0),
                    strokeCap = StrokeCap.Round
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = deal.leftText,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFE53935),
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
            }
        }
    }
}
