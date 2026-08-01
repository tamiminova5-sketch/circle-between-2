package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Camera
import androidx.compose.material.icons.filled.Image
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
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CameraSearchScreen(onNavigateBack: () -> Unit, onNavigateToProduct: (String) -> Unit) {
    var searchState by remember { mutableIntStateOf(0) } // 0: initial, 1: loading, 2: results
    val coroutineScope = rememberCoroutineScope()
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .statusBarsPadding()
    ) {
        // Top Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onNavigateBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
            }
            Text(
                text = "Google Lens Search",
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f)
            )
        }
        
        if (searchState == 0) {
            // Viewfinder Mockup
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                // Focus bracket
                Box(
                    modifier = Modifier
                        .size(250.dp)
                        .border(2.dp, Color(0xFF1B8036).copy(alpha = 0.8f), RoundedCornerShape(24.dp))
                )
                Text("Point at a product to search", color = Color.White.copy(alpha = 0.8f))
            }
            
            // Bottom controls
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 48.dp, start = 32.dp, end = 32.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.clickable {
                    searchState = 1
                    coroutineScope.launch {
                        delay(2000)
                        searchState = 2
                    }
                }) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .background(Color.White.copy(alpha = 0.2f), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Image, contentDescription = "Gallery", tint = Color.White)
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Gallery", color = Color.White, fontSize = 12.sp)
                }
                
                // Capture button
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .border(4.dp, Color.White, CircleShape)
                        .padding(4.dp)
                        .background(Color.White, CircleShape)
                        .clickable {
                            searchState = 1
                            coroutineScope.launch {
                                delay(2000)
                                searchState = 2
                            }
                        }
                )
                
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .background(Color.Transparent, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Camera, contentDescription = "Flash", tint = Color.White)
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Flash", color = Color.White, fontSize = 12.sp)
                }
            }
        } else if (searchState == 1) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    CircularProgressIndicator(color = Color(0xFF1B8036))
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("AI is analyzing...", color = Color.White, fontSize = 16.sp)
                }
            }
        } else {
            // Results
            val products = listOf(
                JFYProduct("c1", "Premium Sneakers", R.drawable.img_product_shoes, "৳2,500", "৳3,000", "-16%", 4.5f, 1200),
                JFYProduct("c2", "Smart Watch Series 7", R.drawable.img_product_watch, "৳3,200", "৳4,500", "-28%", 4.9f, 3400)
            )
            
            Box(modifier = Modifier.weight(1f).fillMaxWidth().background(Color.White, RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))) {
                Column(modifier = Modifier.padding(top = 16.dp)) {
                    Text("Matching Products", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.Black, modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp))
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        contentPadding = PaddingValues(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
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
                }
            }
        }
    }
}
