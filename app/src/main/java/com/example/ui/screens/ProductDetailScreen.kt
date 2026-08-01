package com.example.ui.screens








import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.PlayCircleOutline
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.Policy
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.GreenPrimary

@Composable
fun ProductDetailScreen(productId: String, onNavigateBack: () -> Unit) {
    val scrollState = rememberScrollState()

    Scaffold(
        containerColor = Color.White,
        bottomBar = {
            ProductBottomBar()
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(Color.White)
                .verticalScroll(scrollState)
        ) {
            ProductImageGallery(onNavigateBack = onNavigateBack)
            
            Column(modifier = Modifier.padding(16.dp)) {
                ProductHeaderSection()
                Spacer(modifier = Modifier.height(16.dp))
                HorizontalDivider(color = Color(0xFFF3F4F6))
                Spacer(modifier = Modifier.height(16.dp))
                
                ProductVariantsSection()
                Spacer(modifier = Modifier.height(16.dp))
                HorizontalDivider(color = Color(0xFFF3F4F6))
                Spacer(modifier = Modifier.height(16.dp))
                
                DeliveryAndServicesSection()
                Spacer(modifier = Modifier.height(16.dp))
                HorizontalDivider(color = Color(0xFFF3F4F6))
                Spacer(modifier = Modifier.height(16.dp))
                
                ProductDetailsSection()
                Spacer(modifier = Modifier.height(16.dp))
                HorizontalDivider(color = Color(0xFFF3F4F6))
                Spacer(modifier = Modifier.height(16.dp))
                
                ReviewsAndQASection()
                Spacer(modifier = Modifier.height(24.dp))
                
                Text("Related Products", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color.Black, modifier = Modifier.padding(bottom = 12.dp))
                ProductsCarousel(prefix = "related")
                
                Spacer(modifier = Modifier.height(24.dp))
                
                Text("Recommended Products", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color.Black, modifier = Modifier.padding(bottom = 12.dp))
                ProductsCarousel(prefix = "recommended")
                
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Composable
fun ProductHeaderSection() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top
    ) {
        Column(modifier = Modifier.weight(1f).padding(end = 16.dp)) {
            Text(
                text = "Premium Minimal Sneakers - breathable mesh, comfortable running shoes",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Brand: Nike", color = Color.Gray, fontSize = 13.sp)
                Text(" | ", color = Color.Gray, fontSize = 13.sp)
                Text("Seller: Circle Bazar Official", color = GreenPrimary, fontSize = 13.sp, fontWeight = FontWeight.Medium)
            }
        }
        Icon(Icons.Default.FavoriteBorder, contentDescription = "Wishlist", tint = Color.Gray)
    }
    
    Spacer(modifier = Modifier.height(8.dp))
    
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFFFC107), modifier = Modifier.size(18.dp))
        Spacer(modifier = Modifier.width(4.dp))
        Text("4.9", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color.Black)
        Spacer(modifier = Modifier.width(8.dp))
        Text("(1.2k Reviews)", color = Color.Gray, fontSize = 14.sp)
        Spacer(modifier = Modifier.width(16.dp))
        Text("4.5k Sold", color = GreenPrimary, fontSize = 14.sp, fontWeight = FontWeight.Medium)
    }
    
    Spacer(modifier = Modifier.height(16.dp))
    
    Row(verticalAlignment = Alignment.Bottom) {
        Text(
            text = "$129.99",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = GreenPrimary
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = "$199.99",
            fontSize = 16.sp,
            color = Color.Gray,
            textDecoration = TextDecoration.LineThrough,
            modifier = Modifier.padding(bottom = 4.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Surface(
            color = Color(0xFFFFEBEE),
            shape = RoundedCornerShape(4.dp),
            modifier = Modifier.padding(bottom = 6.dp)
        ) {
            Text(
                text = "-35%",
                color = Color(0xFFD32F2F),
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
            )
        }
    }
    
    Spacer(modifier = Modifier.height(12.dp))
    
    // Coupons
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text("Coupons:", fontWeight = FontWeight.Medium, fontSize = 14.sp, color = Color.Black)
        Spacer(modifier = Modifier.width(8.dp))
        Surface(
            color = GreenPrimary.copy(alpha = 0.1f),
            shape = RoundedCornerShape(4.dp),
            border = androidx.compose.foundation.BorderStroke(1.dp, GreenPrimary)
        ) {
            Text(
                text = "SAVE20",
                color = GreenPrimary,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
            )
        }
    }
}

@Composable
fun ProductVariantsSection() {
    var selectedColor by remember { mutableIntStateOf(0) }
    var selectedSize by remember { mutableIntStateOf(1) }

    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Available Color", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.CheckCircle, contentDescription = null, tint = GreenPrimary, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("In Stock", color = GreenPrimary, fontSize = 14.sp, fontWeight = FontWeight.Medium)
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            val colors = listOf(Color.White, Color.Black, Color(0xFF1B8036))
            colors.forEachIndexed { index, color ->
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(color)
                        .shadow(if (color == Color.White) 2.dp else 0.dp, CircleShape)
                        .clickable { selectedColor = index },
                    contentAlignment = Alignment.Center
                ) {
                    if (selectedColor == index) {
                        Box(modifier = Modifier.size(32.dp).clip(CircleShape).background(Color.Transparent, CircleShape)) {
                            Box(modifier = Modifier.fillMaxSize().background(Color.Transparent).padding(2.dp))
                        }
                    }
                }
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Text("Available Size", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black, modifier = Modifier.padding(bottom = 12.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            val sizes = listOf("40", "41", "42", "43", "44")
            sizes.forEachIndexed { index, size ->
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (selectedSize == index) GreenPrimary else Color(0xFFF3F4F6))
                        .clickable { selectedSize = index },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = size,
                        color = if (selectedSize == index) Color.White else Color.Black,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun DeliveryAndServicesSection() {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        ServiceRow(icon = Icons.Default.LocalShipping, title = "Delivery Information", subtitle = "Standard Delivery - $5.00")
        ServiceRow(icon = Icons.Default.CheckCircle, title = "Estimated Delivery", subtitle = "Oct 25 - Oct 28")
        ServiceRow(icon = Icons.Default.Policy, title = "Return Policy", subtitle = "14 Days Free Return")
        ServiceRow(icon = Icons.Default.VerifiedUser, title = "Warranty", subtitle = "1 Year Brand Warranty")
    }
}

@Composable
fun ServiceRow(icon: ImageVector, title: String, subtitle: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(24.dp))
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(title, color = Color.Black, fontWeight = FontWeight.Medium, fontSize = 14.sp)
            Text(subtitle, color = Color.Gray, fontSize = 13.sp)
        }
    }
}

@Composable
fun ProductDetailsSection() {
    Column {
        Text("Specifications", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black, modifier = Modifier.padding(bottom = 12.dp))
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            SpecRow("Material", "Breathable Mesh")
            SpecRow("Sole", "Rubber")
            SpecRow("Closure Type", "Lace-Up")
            SpecRow("Weight", "250g")
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Text("Description", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black, modifier = Modifier.padding(bottom = 12.dp))
        Text(
            text = "Experience ultimate comfort and style with our premium minimal sneakers. Designed for everyday wear, they feature a breathable mesh upper, responsive cushioning, and a durable rubber outsole. Perfect for any casual outfit.",
            color = Color.DarkGray,
            lineHeight = 22.sp,
            fontSize = 14.sp
        )
    }
}

@Composable
fun SpecRow(key: String, value: String) {
    Row(modifier = Modifier.fillMaxWidth()) {
        Text(key, color = Color.Gray, fontSize = 14.sp, modifier = Modifier.weight(1f))
        Text(value, color = Color.Black, fontSize = 14.sp, fontWeight = FontWeight.Medium, modifier = Modifier.weight(2f))
    }
}

@Composable
fun ReviewsAndQASection() {
    Column {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Text("Customer Reviews", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
            Text("See All", color = GreenPrimary, fontSize = 14.sp, fontWeight = FontWeight.Medium)
        }
        Spacer(modifier = Modifier.height(12.dp))
        ReviewItem("John Doe", 5, "Amazing quality! Exactly as described.")
        Spacer(modifier = Modifier.height(12.dp))
        ReviewItem("Jane Smith", 4, "Very comfortable, but shipping was a bit slow.")
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Text("Questions & Answers", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
            Text("See All", color = GreenPrimary, fontSize = 14.sp, fontWeight = FontWeight.Medium)
        }
        Spacer(modifier = Modifier.height(12.dp))
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Q: Are these shoes waterproof?", color = Color.Black, fontWeight = FontWeight.Medium, fontSize = 14.sp)
            Text("A: No, they are made of breathable mesh.", color = Color.DarkGray, fontSize = 14.sp)
        }
    }
}

@Composable
fun ReviewItem(name: String, rating: Int, comment: String) {
    Column {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.size(32.dp).clip(CircleShape).background(Color(0xFFE0E0E0)), contentAlignment = Alignment.Center) {
                Text(name.first().toString(), fontWeight = FontWeight.Bold, color = Color.Gray)
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(name, fontWeight = FontWeight.Medium, fontSize = 14.sp, color = Color.Black)
                Row {
                    repeat(5) {
                        Icon(
                            Icons.Default.Star,
                            contentDescription = null,
                            tint = if (it < rating) Color(0xFFFFC107) else Color(0xFFE0E0E0),
                            modifier = Modifier.size(12.dp)
                        )
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(comment, color = Color.DarkGray, fontSize = 14.sp)
    }
}

@Composable
fun ProductsCarousel(prefix: String) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(5) { index ->
            val imageRes = if (index % 2 == 0) R.drawable.img_product_shoes else R.drawable.img_product_watch
            ProductCard(
                id = "${prefix}_$index",
                title = "Awesome Product $index",
                price = "$99.99",
                oldPrice = "$149.99",
                imageRes = imageRes,
                discount = "-30%",
                rating = 4.7f,
                soldCount = 300,
                onNavigateToProduct = {},
                modifier = Modifier.width(160.dp)
            )
        }
    }
}

@Composable
fun ProductImageGallery(onNavigateBack: () -> Unit) {
    val pagerState = androidx.compose.foundation.pager.rememberPagerState(pageCount = { 4 })
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f)
            .background(Color(0xFFF9FAFB))
    ) {
        androidx.compose.foundation.pager.HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize()
        ) { page ->
            val imageRes = when (page) {
                0 -> R.drawable.img_product_shoes
                1 -> R.drawable.img_product_headphones
                2 -> R.drawable.img_product_watch
                else -> R.drawable.img_product_shoes
            }
            Box(modifier = Modifier.fillMaxSize()) {
                ShimmerImage(
                    model = imageRes,
                    contentDescription = "Product Image",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Fit
                )
                if (page == 0) { // Simulating a video on the first slide
                    Icon(
                        Icons.Default.PlayCircleOutline,
                        contentDescription = "Play Video",
                        tint = Color.Black.copy(alpha = 0.6f),
                        modifier = Modifier.size(64.dp).align(Alignment.Center)
                    )
                }
            }
        }
        
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .align(Alignment.TopCenter),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(
                onClick = onNavigateBack,
                modifier = Modifier
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.9f))
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.Black)
            }
            
            IconButton(
                onClick = { /* Share */ },
                modifier = Modifier
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.9f))
            ) {
                Icon(Icons.Default.Share, contentDescription = "Share", tint = Color.Black)
            }
        }
        
        // Gallery Dots
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            repeat(4) { index ->
                Box(
                    modifier = Modifier
                        .size(if (pagerState.currentPage == index) 10.dp else 8.dp)
                        .clip(CircleShape)
                        .background(if (pagerState.currentPage == index) GreenPrimary else Color.LightGray)
                )
            }
        }
    }
}

@Composable
fun ProductBottomBar() {
    Surface(
        modifier = Modifier.fillMaxWidth().shadow(16.dp),
        color = Color.White
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedButton(
                onClick = { /* Add to cart */ },
                modifier = Modifier.weight(1f).height(50.dp),
                shape = RoundedCornerShape(25.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = GreenPrimary),
                border = androidx.compose.foundation.BorderStroke(1.dp, GreenPrimary)
            ) {
                Text("Add to Cart", fontWeight = FontWeight.Bold)
            }
            
            Button(
                onClick = { /* Buy Now */ },
                modifier = Modifier.weight(1f).height(50.dp),
                shape = RoundedCornerShape(25.dp),
                colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary)
            ) {
                Text("Buy Now", fontWeight = FontWeight.Bold, color = Color.White)
            }
        }
    }
}
