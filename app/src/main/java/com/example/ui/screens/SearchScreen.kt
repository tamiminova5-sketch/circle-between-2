package com.example.ui.screens








import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.LocalFireDepartment
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    onNavigateBack: () -> Unit, 
    onNavigateToProduct: (String) -> Unit, 
    onNavigateToCameraSearch: () -> Unit = {},
    onNavigateToVoiceSearch: () -> Unit = {},
    initialQuery: String? = null
) {
    var searchQuery by remember { mutableStateOf(initialQuery ?: "") }
    val isSearching = searchQuery.isNotEmpty()
    var searchHistory by remember { mutableStateOf(listOf("Premium Sneakers", "Wireless Headphones", "Men's Watch")) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .statusBarsPadding()
    ) {
        // Search Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onNavigateBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.Black)
            }
            
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(42.dp)
                    .padding(end = 12.dp)
                    .clip(RoundedCornerShape(21.dp))
                    .background(Color(0xFFF5F6F8))
                    .border(1.dp, Color(0xFF1B8036).copy(alpha = 0.3f), RoundedCornerShape(21.dp)),
                contentAlignment = Alignment.CenterStart
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Default.Search,
                        contentDescription = "Search",
                        tint = Color(0xFF1B8036),
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    
                    Box(modifier = Modifier.weight(1f)) {
                        if (searchQuery.isEmpty()) {
                            Text(
                                text = "Search for products, brands...",
                                color = Color.Gray,
                                fontSize = 13.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        BasicTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            textStyle = LocalTextStyle.current.copy(color = Color.Black, fontSize = 13.sp)
                        )
                    }
                    
                    if (searchQuery.isNotEmpty()) {
                        IconButton(
                            onClick = { searchQuery = "" },
                            modifier = Modifier.size(24.dp)
                        ) {
                            Icon(Icons.Default.Close, contentDescription = "Clear", tint = Color.Gray, modifier = Modifier.size(16.dp))
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                    }
                    
                    IconButton(
                        onClick = onNavigateToCameraSearch,
                        modifier = Modifier.size(24.dp)
                    ) {
                        Icon(Icons.Default.CameraAlt, contentDescription = "Camera Search", tint = Color.Gray, modifier = Modifier.size(20.dp))
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    IconButton(
                        onClick = onNavigateToVoiceSearch,
                        modifier = Modifier.size(24.dp)
                    ) {
                        Icon(Icons.Default.Mic, contentDescription = "Voice Search", tint = Color.Gray, modifier = Modifier.size(20.dp))
                    }
                }
            }
        }
        
        HorizontalDivider(color = Color(0xFFF5F6F8))
        
        if (isSearching) {
            val products = listOf(
                JFYProduct("s2", "Pro Wireless Earbuds", R.drawable.img_product_headphones, "৳1,250", "৳2,000", "-38%", 4.8f, 850)
            )
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(products) { product ->
                    ProductCard(
                        id = product.id,
                        title = product.title,
                        price = product.price,
                        oldPrice = product.oldPrice,
                        imageRes = product.imageRes,
                        discount = product.discount,
                        rating = product.rating,
                        soldCount = product.soldCount,
                        isCircleDeal = product.isCircleDeal,
                        onNavigateToProduct = onNavigateToProduct,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        } else {
            // Search Content
            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(16.dp)
            ) {
                if (searchHistory.isNotEmpty()) {
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Recent Searches", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
                            TextButton(onClick = { searchHistory = emptyList() }) { 
                                Text("Clear All", color = Color(0xFF1B8036), fontSize = 13.sp) 
                            }
                        }
                    }
                    
                    items(searchHistory) { query ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { searchQuery = query }
                                .padding(vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Outlined.History, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(20.dp))
                            Spacer(modifier = Modifier.width(16.dp))
                            Text(query, modifier = Modifier.weight(1f), color = Color.DarkGray, fontSize = 14.sp)
                            IconButton(
                                onClick = { searchHistory = searchHistory.filter { it != query } },
                                modifier = Modifier.size(24.dp)
                            ) {
                                Icon(Icons.Outlined.Close, contentDescription = "Remove", tint = Color.Gray, modifier = Modifier.size(16.dp))
                            }
                        }
                    }
                    
                    item {
                        Spacer(modifier = Modifier.height(24.dp))
                    }
                }
                
                item {
                    Text("Trending Searches", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black, modifier = Modifier.padding(bottom = 12.dp))
                }
                
                val trending = listOf("Smart Watches", "Running Shoes", "Winter Jackets", "Gaming Laptops")
                items(trending) { query ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { searchQuery = query }
                            .padding(vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Outlined.LocalFireDepartment, contentDescription = null, tint = Color(0xFF1B8036), modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(16.dp))
                        Text(query, modifier = Modifier.weight(1f), color = Color.DarkGray, fontSize = 14.sp)
                    }
                }
                
                item {
                    Spacer(modifier = Modifier.height(24.dp))
                    Text("Popular Products", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black, modifier = Modifier.padding(bottom = 16.dp))
                }
                
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        // We can just show a couple of ProductCards or a smaller horizontal list. 
                        // To keep it simple, we use a basic layout for popular products.
                        val popularProducts = listOf(
                            JFYProduct("p1", "Premium Sneakers", R.drawable.img_product_shoes, "৳2,500", "৳3,000", "-16%", 4.5f, 1200),
                            JFYProduct("p2", "Smart Watch Series 7", R.drawable.img_product_watch, "৳3,200", "৳4,500", "-28%", 4.9f, 3400)
                        )
                        popularProducts.forEach { product ->
                            Box(modifier = Modifier.weight(1f)) {
                                ProductCard(
                                    id = product.id,
                                    title = product.title,
                                    price = product.price,
                                    oldPrice = product.oldPrice,
                                    imageRes = product.imageRes,
                                    discount = product.discount,
                                    rating = product.rating,
                                    soldCount = product.soldCount,
                                    isCircleDeal = product.isCircleDeal,
                                    onNavigateToProduct = onNavigateToProduct,
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
