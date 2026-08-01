package com.example.ui.screens








import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R

@Composable
fun RecommendationScreen(
    onNavigateBack: () -> Unit,
    onNavigateToProduct: (String) -> Unit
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
                text = "Just For You",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = Color.Black,
                modifier = Modifier.weight(1f)
            )
        }

        val products = remember {
            List(20) { index ->
                JFYProduct(
                    id = "rec_$index",
                    title = "Personalized Recommendation ${index + 1}",
                    imageRes = if (index % 2 == 0) R.drawable.img_product_shoes else R.drawable.img_product_headphones,
                    price = "৳${1200 + index * 40}",
                    oldPrice = "৳${1800 + index * 40}",
                    discount = "-${15 + index}%",
                    rating = 4.2f + (index % 8) / 10f,
                    soldCount = 80 + index * 15,
                    isCircleDeal = false,
                    hasFreeShipping = index % 3 == 0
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
                    isCircleDeal = product.isCircleDeal,
                    hasFreeShipping = product.hasFreeShipping,
                    onNavigateToProduct = onNavigateToProduct,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}
