package com.example.ui.screens

import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.TextButton
import androidx.compose.material3.OutlinedTextField

import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.*
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import coil.compose.SubcomposeAsyncImage
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun Modifier.cleanClickable(onClick: () -> Unit): Modifier {
    return this.clickable(
        interactionSource = remember { MutableInteractionSource() },
        indication = null,
        onClick = onClick
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    modifier: Modifier = Modifier, 
    unreadNotificationCount: Int = 0,
    onNavigateToSearch: () -> Unit, 
    onNavigateToProduct: (String) -> Unit, 
    onNavigateToCategory: (String) -> Unit = {},
    onNavigateToCircleDeals: (String?) -> Unit = {},
    onNavigateToNotification: () -> Unit = {},
    onNavigateToCameraSearch: () -> Unit = {},
    onNavigateToVoiceSearch: () -> Unit = {},
    onNavigateToRecommendation: () -> Unit = {}
) {
    Scaffold(
        topBar = {
            HomeHeader(
                onNavigateToSearch = onNavigateToSearch,
                onNavigateToNotification = onNavigateToNotification,
                onNavigateToCameraSearch = onNavigateToCameraSearch,
                onNavigateToVoiceSearch = onNavigateToVoiceSearch,
                unreadNotificationCount = unreadNotificationCount
            )
        },
        containerColor = Color.White,
        modifier = modifier
    ) { innerPadding ->
        var isRefreshing by remember { mutableStateOf(false) }
        val coroutineScope = rememberCoroutineScope()
        
        var isLoading by remember { mutableStateOf(true) }
        LaunchedEffect(Unit) {
            delay(1200)
            isLoading = false
        }
        
        val onRefresh: () -> Unit = {
            isRefreshing = true
            coroutineScope.launch {
                delay(1500)
                isRefreshing = false
            }
        }

        androidx.compose.material3.pulltorefresh.PullToRefreshBox(
            isRefreshing = isRefreshing,
            onRefresh = onRefresh,
            modifier = Modifier.padding(innerPadding).fillMaxSize()
        ) {
            if (isLoading) {
                HomeSkeletonLoader()
            } else {
                androidx.compose.foundation.lazy.LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(bottom = 24.dp)
                ) {
                    item {
                        HeroBanner(onBannerClick = { link -> onNavigateToCircleDeals(link) })
                    }
                    item {
                        CircleCoinsCard()
                    }
                    item {
                        CircleDealsSection(onNavigateToProduct = onNavigateToProduct, onNavigateToCircleDeals = onNavigateToCircleDeals)
                    }
                    item {
                        CategorySection(onNavigateToCategory = onNavigateToCategory)
                    }
                    item {
                        JustForYouSection(onNavigateToProduct = onNavigateToProduct, onNavigateToRecommendation = onNavigateToRecommendation)
                    }
                }
            }
        }
    }
}

@Composable
fun HomeHeader(
    onNavigateToSearch: () -> Unit,
    onNavigateToNotification: () -> Unit = {},
    onNavigateToCameraSearch: () -> Unit = {},
    onNavigateToVoiceSearch: () -> Unit = {},
    unreadNotificationCount: Int = 0
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(4.dp)
            .background(Color.White)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Logo
        Row(
            modifier = Modifier.padding(end = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Filled.ShoppingBag,
                contentDescription = "Logo",
                tint = Color(0xFF1B8036),
                modifier = Modifier.size(28.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Column {
                Text(
                    text = "CIRCLE",
                    color = Color(0xFF1B8036),
                    fontWeight = FontWeight.Black,
                    fontSize = 11.sp,
                    lineHeight = 11.sp
                )
                Text(
                    text = "BAZAR",
                    color = Color.Black,
                    fontWeight = FontWeight.Black,
                    fontSize = 11.sp,
                    lineHeight = 11.sp
                )
            }
        }

        Box(
            modifier = Modifier
                .weight(1f)
                .height(42.dp)
                .clip(RoundedCornerShape(21.dp))
                .background(Color(0xFFF5F6F8))
                .border(1.dp, Color(0xFF1B8036).copy(alpha = 0.3f), RoundedCornerShape(21.dp))
                .clickable { onNavigateToSearch() },
            contentAlignment = Alignment.CenterStart
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    Icons.Outlined.Search,
                    contentDescription = "Search",
                    tint = Color(0xFF1B8036),
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Search for products, brands...",
                    color = Color.Gray,
                    fontSize = 13.sp,
                    modifier = Modifier.weight(1f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                IconButton(
                    onClick = onNavigateToCameraSearch,
                    modifier = Modifier.size(24.dp)
                ) {
                    Icon(
                        Icons.Default.CameraAlt,
                        contentDescription = "Camera Search",
                        tint = Color.Gray,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                IconButton(
                    onClick = onNavigateToVoiceSearch,
                    modifier = Modifier.size(24.dp)
                ) {
                    Icon(
                        Icons.Default.Mic,
                        contentDescription = "Voice Search",
                        tint = Color.Gray,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.width(12.dp))

        IconButton(onClick = onNavigateToNotification, modifier = Modifier.size(32.dp)) {
            BadgedBox(
                badge = {
                    if (unreadNotificationCount > 0) {
                        Badge(
                            containerColor = Color(0xFFE53935),
                            contentColor = Color.White,
                            modifier = Modifier.offset(x = (-4).dp, y = 4.dp).size(16.dp)
                        ) {
                            Text(unreadNotificationCount.toString(), color = Color.White, fontSize = 8.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            ) {
                Icon(
                    Icons.Outlined.Notifications,
                    contentDescription = "Notifications",
                    tint = Color.Black,
                    modifier = Modifier.size(26.dp)
                )
            }
        }
    }
}

data class HeroBannerItem(
    val imageRes: Int,
    val title: String,
    val subtitle: String,
    val link: String
)

@Composable
fun HeroBanner(onBannerClick: (String) -> Unit = {}) {
    val banners = listOf(
        HeroBannerItem(R.drawable.img_hero_banner_new, "MEGA SALE", "Special Offer", "sale"),
        HeroBannerItem(R.drawable.img_hero_banner, "TRENDING NOW", "New Arrival", "trending"),
        HeroBannerItem(R.drawable.img_hero_banner_new, "FLASH DEAL", "Limited Time", "flash"),
        HeroBannerItem(R.drawable.img_hero_banner, "NEW COLLECTION", "Exclusive", "collection")
    )
    val pagerState = rememberPagerState(pageCount = { banners.size })
    
    LaunchedEffect(Unit) {
        while(true) {
            delay(3000)
            val nextPage = (pagerState.currentPage + 1) % banners.size
            pagerState.animateScrollToPage(nextPage)
        }
    }
    Box(modifier = Modifier.fillMaxWidth().height(220.dp).padding(16.dp)) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize().clip(RoundedCornerShape(12.dp))
        ) { page ->
            val banner = banners[page]
            AnimatedCard(
                modifier = Modifier
                    .fillMaxSize()
                    .clickable { onBannerClick(banner.link) }
            ) {
                ShimmerImage(
                    model = banner.imageRes,
                    contentDescription = "Promo Banner",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(start = 20.dp, end = 20.dp, bottom = 16.dp, top = 20.dp),
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = banner.subtitle,
                        color = Color.White,
                        fontWeight = FontWeight.Medium,
                        fontSize = 14.sp
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = banner.title,
                        color = Color.White,
                        fontWeight = FontWeight.Black,
                        fontSize = 24.sp
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    
                    Button(
                        onClick = { onBannerClick(banner.link) },
                        colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = Color.Black),
                        shape = RoundedCornerShape(8.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                        modifier = Modifier.height(32.dp)
                    ) {
                        Text("Shop Now", fontWeight = FontWeight.Bold, fontSize = 11.sp)
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(Icons.Default.ArrowForward, contentDescription = null, modifier = Modifier.size(14.dp))
                    }
                }
            }
        }
        
        // Indicator Dots
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            repeat(banners.size) { index ->
                Box(
                    modifier = Modifier
                        .size(if (pagerState.currentPage == index) 20.dp else 6.dp, 6.dp)
                        .clip(RoundedCornerShape(3.dp))
                        .background(if (pagerState.currentPage == index) Color.White else Color.White.copy(alpha = 0.5f))
                )
            }
        }
    }
}

@Composable
fun CircleCoinsCard() {
    var totalCoins by remember { mutableIntStateOf(1250) }
    var walletBalance by remember { mutableDoubleStateOf(0.0) }
    var showConvertDialog by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .border(1.dp, Color.LightGray.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
            .shadow(elevation = 2.dp, shape = RoundedCornerShape(12.dp), spotColor = Color.Gray.copy(alpha = 0.1f)),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .background(Color(0xFFE8F5E9), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.MonetizationOn,
                            contentDescription = "Circle Coins",
                            tint = Color(0xFF1B8036),
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Circle Coins",
                        fontWeight = FontWeight.Black,
                        fontSize = 15.sp,
                        color = Color.Black
                    )
                }
                
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.cleanClickable { /* History */ }
                ) {
                    Text("Coin History", color = Color(0xFF1B8036), fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = Color(0xFF1B8036), modifier = Modifier.size(14.dp))
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Total Coins",
                        color = Color.Gray,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "%,d".format(totalCoins),
                        color = Color.Black,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Black
                    )
                    if (walletBalance > 0) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Wallet Balance: ৳%.2f".format(walletBalance),
                            color = Color(0xFF1B8036),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
                
                Column(horizontalAlignment = Alignment.End) {
                    Box(
                        modifier = Modifier
                            .background(Color(0xFFE8F5E9), RoundedCornerShape(8.dp))
                            .padding(horizontal = 12.dp, vertical = 8.dp)
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "Coin Value",
                                color = Color(0xFF1B8036),
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "৳%.2f".format(totalCoins / 100.0),
                                color = Color(0xFF1B8036),
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Black
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(
                        onClick = { showConvertDialog = true },
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
                        shape = RoundedCornerShape(8.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                        modifier = Modifier.height(32.dp)
                    ) {
                        Text("Convert Coins", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(14.dp))
            HorizontalDivider(color = Color.LightGray.copy(alpha = 0.2f), thickness = 1.dp)
            Spacer(modifier = Modifier.height(12.dp))

            Row(verticalAlignment = Alignment.Top) {
                Icon(
                    imageVector = Icons.Outlined.Info,
                    contentDescription = "Info",
                    tint = Color.Gray,
                    modifier = Modifier.size(14.dp).padding(top = 1.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "Coins cannot be transferred or withdrawn. Converted balance can only be used for shopping and cannot be withdrawn, transferred, or added manually.",
                    color = Color.Gray,
                    fontSize = 10.sp,
                    lineHeight = 14.sp
                )
            }
        }
    }
    
    if (showConvertDialog) {
        var coinsToConvertStr by remember { mutableStateOf("") }
        var isError by remember { mutableStateOf(false) }
        
        AlertDialog(
            onDismissRequest = { showConvertDialog = false },
            title = {
                Text(
                    text = "Convert Coins",
                    fontWeight = FontWeight.Black,
                    fontSize = 18.sp,
                    color = Color.Black
                )
            },
            text = {
                Column {
                    Text(
                        text = "100 Coins = ৳1.00",
                        color = Color(0xFF1B8036),
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    OutlinedTextField(
                        value = coinsToConvertStr,
                        onValueChange = { 
                            coinsToConvertStr = it
                            isError = false
                        },
                        label = { Text("Coins to convert") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        isError = isError,
                        modifier = Modifier.fillMaxWidth()
                    )
                    if (isError) {
                        Text(
                            text = "Invalid amount or insufficient coins",
                            color = Color.Red,
                            fontSize = 12.sp,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    } else if (coinsToConvertStr.toIntOrNull() != null) {
                        val amount = coinsToConvertStr.toInt()
                        Text(
                            text = "You will get: ৳%.2f".format(amount / 100.0),
                            color = Color.Gray,
                            fontSize = 12.sp,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val amount = coinsToConvertStr.toIntOrNull()
                        if (amount != null && amount > 0 && amount <= totalCoins) {
                            totalCoins -= amount
                            walletBalance += amount / 100.0
                            showConvertDialog = false
                        } else {
                            isError = true
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1B8036))
                ) {
                    Text("Convert")
                }
            },
            dismissButton = {
                TextButton(onClick = { showConvertDialog = false }) {
                    Text("Cancel", color = Color.Gray)
                }
            },
            containerColor = Color.White
        )
    }
}

@Composable
fun CircleDealsSection(onNavigateToProduct: (String) -> Unit, onNavigateToCircleDeals: (String?) -> Unit = {}) {
    val listState = androidx.compose.foundation.lazy.rememberLazyListState()
    LaunchedEffect(Unit) {
        while(true) {
            delay(4000)
            if (listState.layoutInfo.totalItemsCount > 0) {
                val nextIndex = (listState.firstVisibleItemIndex + 1) % listState.layoutInfo.totalItemsCount
                listState.animateScrollToItem(nextIndex)
            }
        }
    }

    Column(modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Column {
                Text(
                    text = "Circle Deals",
                    fontWeight = FontWeight.Black,
                    fontSize = 18.sp,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    TimeBox("12", "HRS")
                    TimeBox("48", "MINS")
                    TimeBox("36", "SECS")
                }
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(top = 4.dp).cleanClickable { onNavigateToCircleDeals(null) }
            ) {
                Text("Shop More", color = Color(0xFF1B8036), fontWeight = FontWeight.Bold, fontSize = 13.sp)
                Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = Color(0xFF1B8036), modifier = Modifier.size(16.dp))
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        val deals = remember {
            listOf(
                HomeDeal("c1", "Haylou Solar Lite Smart Watch", "৳2,450", "৳4,450", R.drawable.img_product_watch, "-45%", 0.1f, "Only 10 Left"),
                HomeDeal("c2", "Pro Wireless Earbuds", "৳1,250", "৳2,000", R.drawable.img_product_headphones, "-38%", 0.05f, "Only 5 Left"),
                HomeDeal("c3", "Women's Premium Hand Bag", "৳1,290", "৳3,150", R.drawable.img_product_shoes, "-40%", 0.08f, "Only 8 Left"),
                HomeDeal("c4", "Luxury Perfume For Women", "৳1,450", "৳2,900", R.drawable.img_product_watch, "-50%", 0.15f, "Only 7 Left"),
                HomeDeal("c5", "Men's Premium Sneaker", "৳2,100", "৳4,000", R.drawable.img_product_shoes, "-47%", 0.02f, "Only 2 Left"),
                HomeDeal("c6", "Gaming Headset", "৳1,800", "৳3,000", R.drawable.img_product_headphones, "-40%", 0.12f, "Only 15 Left")
            ).shuffled().take(4)
        }
        
        LazyRow(
            state = listState,
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(deals) { deal ->
                CircleDealProductCard(
                    title = deal.title,
                    price = deal.price,
                    oldPrice = deal.oldPrice,
                    imageRes = deal.imageRes,
                    discount = deal.discount,
                    progress = deal.progress,
                    leftText = deal.leftText,
                    onNavigateToProduct = { onNavigateToProduct(deal.id) },
                    modifier = Modifier.width(160.dp)
                )
            }
        }
    }
}

// Reuse Deal class
data class HomeDeal(
    val id: String, val title: String, val price: String, val oldPrice: String,
    val imageRes: Int, val discount: String, val progress: Float, val leftText: String
)

@Composable
fun TimeBox(number: String, label: String) {
    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(4.dp))
            .background(Color(0xFFFFD700))
            .padding(horizontal = 6.dp, vertical = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = number, color = Color.Black, fontWeight = FontWeight.Black, fontSize = 14.sp, lineHeight = 14.sp)
        Spacer(modifier = Modifier.height(2.dp))
        Text(text = label, color = Color.Black, fontSize = 8.sp, fontWeight = FontWeight.Bold, lineHeight = 8.sp)
    }
}

@Composable
fun CircleDealProductCard(
    title: String,
    price: String,
    oldPrice: String,
    imageRes: Int,
    discount: String,
    progress: Float,
    leftText: String,
    onNavigateToProduct: () -> Unit,
    modifier: Modifier = Modifier
) {
    var isFavorite by remember { mutableStateOf(false) }

    AnimatedCard(
        modifier = modifier
            .border(1.dp, Color.LightGray.copy(alpha = 0.2f), RoundedCornerShape(12.dp))
            .shadow(elevation = 1.dp, shape = RoundedCornerShape(12.dp), spotColor = Color.Gray.copy(alpha = 0.1f))
            .clip(RoundedCornerShape(12.dp))
            .clickable { onNavigateToProduct() }
    ) {
        Card(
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
                        model = imageRes,
                        contentDescription = title,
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
                    Text(discount, color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }

                // Wishlist Icon
                Icon(
                    imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = "Wishlist",
                    tint = if (isFavorite) Color(0xFFE53935) else Color.Gray,
                    modifier = Modifier
                        .padding(8.dp)
                        .size(20.dp)
                        .align(Alignment.TopEnd)
                        .cleanClickable { isFavorite = !isFavorite }
                )
            }

            Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp)) {
                // Circle Deals Label
                Box(
                    modifier = Modifier
                        .background(Color(0xFF1B8036), RoundedCornerShape(4.dp))
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text("CIRCLE DEALS", color = Color.White, fontSize = 8.sp, fontWeight = FontWeight.Bold)
                }
                
                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = title,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.Black,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    lineHeight = 16.sp
                )

                Spacer(modifier = Modifier.height(6.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = price, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1B8036))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(text = oldPrice, fontSize = 11.sp, color = Color.Gray, textDecoration = TextDecoration.LineThrough)
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Progress Bar
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(3.dp)),
                    color = Color(0xFF1B8036),
                    trackColor = Color(0xFFE0E0E0),
                    strokeCap = StrokeCap.Round
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = leftText,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFE53935),
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
            }
        }
    }
}
}



@Composable
fun CategorySection(onNavigateToCategory: (String) -> Unit = {}) {
    val categories = listOf<Triple<String, ImageVector, Color>>(
        Triple("Electronics", Icons.Outlined.Headphones, Color(0xFF1976D2)),
        Triple("Fashion", Icons.Outlined.Checkroom, Color(0xFF43A047)),
        Triple("Home & Living", Icons.Outlined.Weekend, Color(0xFFF57C00)),
        Triple("Beauty", Icons.Outlined.Face, Color(0xFFD81B60)),
        Triple("Groceries", Icons.Outlined.ShoppingBasket, Color(0xFF7CB342)),
        Triple("Mobiles", Icons.Outlined.PhoneIphone, Color(0xFF1E88E5)),
        Triple("Appliances", Icons.Outlined.LocalLaundryService, Color(0xFF546E7A)),
        Triple("Baby & Kids", Icons.Outlined.ChildCare, Color(0xFF8D6E63)),
        Triple("Sports", Icons.Outlined.SportsSoccer, Color(0xFF212121)),
        Triple("Automotive", Icons.Outlined.DirectionsCar, Color(0xFF455A64)),
        Triple("Books", Icons.Outlined.MenuBook, Color(0xFF5E35B1)),
        Triple("More", Icons.Outlined.GridView, Color(0xFF1B8036))
    )
    
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .border(1.dp, Color.LightGray.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
            .background(Color.White, RoundedCornerShape(12.dp))
            .padding(vertical = 16.dp, horizontal = 4.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            categories.chunked(6).forEach { rowCategories ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    rowCategories.forEach { (name, icon, color) ->
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .weight(1f)
                                .cleanClickable { onNavigateToCategory(if (name == "More") "" else name) }
                        ) {
                            Box(
                                modifier = Modifier.size(52.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(if (name == "More") 36.dp else 52.dp)
                                        .border(1.dp, if (name == "More") Color.Transparent else color.copy(alpha = 0.2f), CircleShape)
                                        .shadow(elevation = if (name == "More") 1.dp else 0.dp, shape = CircleShape, spotColor = Color.Red.copy(alpha = 0.05f))
                                        .clip(CircleShape)
                                        .background(if (name == "More") color else color.copy(alpha = 0.1f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = icon,
                                        contentDescription = name.replace("\n", " "),
                                        tint = if (name == "More") Color.White else color,
                                        modifier = Modifier.size(if (name == "More") 18.dp else 28.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = name,
                                fontSize = 10.sp,
                                color = Color.Black,
                                fontWeight = FontWeight.SemiBold,
                                maxLines = 1,
                                softWrap = false,
                                overflow = TextOverflow.Clip,
                                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                                lineHeight = 11.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

data class JFYProduct(
    val id: String,
    val title: String,
    val imageRes: Int,
    val price: String,
    val oldPrice: String?,
    val discount: String?,
    val rating: Float,
    val soldCount: Int,
    val isCircleDeal: Boolean = false,
    val hasFreeShipping: Boolean = false
)

@Composable
fun JustForYouSection(onNavigateToProduct: (String) -> Unit, onNavigateToRecommendation: () -> Unit = {}) {
    Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp, top = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Just For You",
                fontWeight = FontWeight.Black,
                fontSize = 18.sp,
                color = Color.Black
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.cleanClickable { onNavigateToRecommendation() }
            ) {
                Text("View All", color = Color(0xFF1B8036), fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = Color(0xFF1B8036), modifier = Modifier.size(16.dp))
            }
        }
        
        val products = listOf(
            JFYProduct("j1", "Apple iPhone 14 128GB", R.drawable.img_product_watch, "৳89,990", "৳112,000", "-20%", 4.8f, 120, isCircleDeal = true, hasFreeShipping = true),
            JFYProduct("j2", "Men's Running Shoes", R.drawable.img_product_shoes, "৳2,590", "৳3,700", "-30%", 4.6f, 85, hasFreeShipping = false),
            JFYProduct("j3", "NAVIFORCE Men's Chronograph Watch", R.drawable.img_product_watch, "৳2,990", "৳3,990", "-25%", 4.7f, 65, hasFreeShipping = true),
            JFYProduct("j4", "Stylish Women's Long Dress", R.drawable.img_product_headphones, "৳1,690", "৳2,600", "-35%", 4.5f, 43, hasFreeShipping = false)
        )
        
        products.chunked(2).forEach { rowProducts ->
            Row(
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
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
                        isCircleDeal = product.isCircleDeal,
                        hasFreeShipping = product.hasFreeShipping,
                        onNavigateToProduct = onNavigateToProduct,
                        modifier = Modifier.weight(1f)
                    )
                }
                if (rowProducts.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
fun ProductCard(
    id: String,
    title: String,
    price: String,
    oldPrice: String?,
    imageRes: Int,
    discount: String?,
    rating: Float,
    soldCount: Int,
    onNavigateToProduct: (String) -> Unit,
    modifier: Modifier = Modifier,
    isCircleDeal: Boolean = false,
    progress: Float? = null,
    leftText: String? = null,
    ratingCount: Int = 120,
    hasFreeShipping: Boolean = false
) {
    var isFavorite by remember { mutableStateOf(false) }

    AnimatedCard(
        modifier = modifier
            .border(1.dp, Color.LightGray.copy(alpha = 0.2f), RoundedCornerShape(12.dp))
            .shadow(elevation = 1.dp, shape = RoundedCornerShape(12.dp), spotColor = Color.Gray.copy(alpha = 0.1f))
            .clip(RoundedCornerShape(12.dp))
            .cleanClickable { onNavigateToProduct(id) }
    ) {
        Card(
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
                        model = imageRes,
                        contentDescription = title,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop,
                        alignment = Alignment.Center
                    )

                    // Box closed here?

                
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(6.dp)
                        .size(28.dp)
                        .shadow(2.dp, CircleShape)
                        .clip(CircleShape)
                        .background(if (isFavorite) Color(0xFFE53935) else Color.White.copy(alpha = 0.95f))
                        .cleanClickable { isFavorite = !isFavorite },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = "Wishlist",
                        tint = if (isFavorite) Color.White else Color(0xFF757575),
                        modifier = Modifier.size(16.dp)
                    )
                }
                
                if (discount != null) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(top = 8.dp)
                            .background(Color(0xFFF44336), RoundedCornerShape(topEnd = 4.dp, bottomEnd = 4.dp))
                            .padding(horizontal = 4.dp, vertical = 0.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = discount,
                            color = Color.White, 
                            fontSize = 8.sp, 
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
                
                if (isCircleDeal) {
                    Row(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(6.dp)
                            .background(Color(0xFFE53935), RoundedCornerShape(4.dp))
                            .padding(horizontal = 6.dp, vertical = 2.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.FlashOn,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(11.dp)
                        )
                        Spacer(modifier = Modifier.width(2.dp))
                        Text(
                            text = "Circle Deals",
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }
            
            Column(modifier = Modifier.padding(12.dp).fillMaxWidth()) {
                Text(
                    text = title,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.Black,
                    maxLines = 2,
                    minLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    lineHeight = 16.sp
                )
                Spacer(modifier = Modifier.height(2.dp))
                
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(top = 4.dp)) {
                    Icon(Icons.Default.Star, contentDescription = "Rating", tint = Color(0xFFFFC107), modifier = Modifier.size(12.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = "$rating ($ratingCount)", fontSize = 11.sp, color = Color.Gray, fontWeight = FontWeight.Medium)
                }
                Spacer(modifier = Modifier.height(4.dp))
                
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = price,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1B8036)
                    )
                    if (oldPrice != null) {
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = oldPrice,
                            fontSize = 12.sp,
                            color = Color.Gray,
                            textDecoration = TextDecoration.LineThrough
                        )
                    }
                }
                Text(text = "$soldCount Sold", fontSize = 11.sp, color = Color.Gray, modifier = Modifier.padding(top = 2.dp))
                
                if (hasFreeShipping) {
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Free Shipping",
                        fontSize = 10.sp,
                        color = Color(0xFF1B8036),
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier
                            .background(Color(0xFFE8F5E9), RoundedCornerShape(4.dp))
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))
                
                Button(
                    onClick = { /* Add to Cart */ },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1B8036)),
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = PaddingValues(0.dp),
                    modifier = Modifier.fillMaxWidth().height(32.dp)
                ) {
                    Icon(Icons.Outlined.ShoppingCart, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Add To Cart", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.White)
                }
            }
        }
    }
}
}
