package com.example.ui.screens


import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items as lazyRowItems
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R

@Composable
fun CategoryDetailScreen(
    categoryName: String,
    onNavigateBack: () -> Unit,
    onNavigateToSearch: () -> Unit = {},
    onNavigateToProduct: (String) -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .statusBarsPadding()
    ) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onNavigateBack,
                modifier = Modifier.size(24.dp).padding(0.dp)
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.Black)
            }
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = categoryName.ifEmpty { "Category" },
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = Color.Black,
                modifier = Modifier.weight(1f)
            )
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Outlined.Search, contentDescription = "Search", tint = Color.Black, modifier = Modifier.cleanClickable { onNavigateToSearch() })
                Icon(Icons.Outlined.FavoriteBorder, contentDescription = "Wishlist", tint = Color.Black)
                Box(contentAlignment = Alignment.TopEnd) {
                    Icon(Icons.Outlined.ShoppingCart, contentDescription = "Cart", tint = Color.Black)
                    Box(
                        modifier = Modifier
                            .offset(x = 4.dp, y = (-4).dp)
                            .size(16.dp)
                            .background(Color(0xFF1B8036), CircleShape),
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
                .height(44.dp)
                .border(1.dp, Color.LightGray.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
                .background(Color(0xFFF9FAFB), RoundedCornerShape(8.dp))
                .padding(horizontal = 12.dp)
                .cleanClickable { onNavigateToSearch() },
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Outlined.Search, contentDescription = "Search", tint = Color.Gray, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Search in $categoryName...",
                modifier = Modifier.weight(1f),
                color = Color.Gray,
                fontSize = 14.sp
            )
        }
        
        // Filter
        val filters = listOf("Sort", "Brand", "Price", "Rating", "Discount", "Stock", "Delivery")
        LazyRow(
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            lazyRowItems(filters) { filter ->
                Box(
                    modifier = Modifier
                        .border(1.dp, Color.LightGray.copy(alpha = 0.5f), RoundedCornerShape(16.dp))
                        .background(Color.White, RoundedCornerShape(16.dp))
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text(text = filter, fontSize = 12.sp, color = Color.Black)
                }
            }
        }
        
        // Products Grid
        val products = remember {
            List(20) { index ->
                JFYProduct(
                    id = "cat_$index",
                    title = "Premium Quality Product ${index + 1} for $categoryName",
                    imageRes = if (index % 2 == 0) R.drawable.img_product_shoes else R.drawable.img_product_headphones,
                    price = "৳${1000 + index * 50}",
                    oldPrice = "৳${1500 + index * 50}",
                    discount = "-${20 + index}%",
                    rating = 4.0f + (index % 10) / 10f,
                    soldCount = 100 + index * 10
                )
            }
        }
        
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
                    hasFreeShipping = product.hasFreeShipping,
                    onNavigateToProduct = onNavigateToProduct,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

