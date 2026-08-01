package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.DirectionsBike
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrderTrackingScreen(
    orderId: String,
    onNavigateBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Track Order", fontWeight = FontWeight.SemiBold, fontSize = 18.sp) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = Color(0xFFF5F5F5)
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
        ) {
            // Simulated Live Map View
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(280.dp)
                    .background(Color(0xFFE0E0E0)) // Fallback color
            ) {
                // Here we would ideally have a GoogleMap composable.
                // For now, we simulate a map background.
                Image(
                    painter = painterResource(id = R.drawable.img_hero_banner), // Or a map placeholder if we had one.
                    contentDescription = "Map",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize(),
                    alpha = 0.3f // Dimmed to act as map background
                )
                
                // Simulated route line and pins
                androidx.compose.foundation.Canvas(modifier = Modifier.fillMaxSize()) {
                    val center = Offset(size.width / 2, size.height / 2)
                    
                    // Radar ping effect
                    drawCircle(
                        color = Color(0xFF1B8036).copy(alpha = 0.15f),
                        radius = 200f,
                        center = center
                    )
                    drawCircle(
                        color = Color(0xFF1B8036).copy(alpha = 0.3f),
                        radius = 100f,
                        center = center
                    )
                    
                    // Center pin (Rider location)
                    drawCircle(
                        color = Color.White,
                        radius = 24f,
                        center = center
                    )
                    drawCircle(
                        color = Color(0xFF1B8036),
                        radius = 16f,
                        center = center
                    )
                }

                // ETA Card on map
                Card(
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .padding(top = 16.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Filled.MyLocation, contentDescription = null, tint = Color(0xFF1B8036), modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Estimated Arrival: 15 mins", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    }
                }
            }

            // Rider Info
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .offset(y = (-24).dp), // Overlap map
                shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Box(
                            modifier = Modifier
                                .size(50.dp)
                                .clip(CircleShape)
                                .background(Color(0xFFE8F5E9)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.AutoMirrored.Outlined.DirectionsBike, contentDescription = "Rider", tint = Color(0xFF1B8036))
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Delivery Rider", color = Color.Gray, fontSize = 12.sp)
                            Text("Abdul Rahim", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        }
                        Row {
                            IconButton(
                                onClick = { /* Call */ },
                                modifier = Modifier
                                    .size(40.dp)
                                    .background(Color(0xFFE8F5E9), CircleShape)
                            ) {
                                Icon(Icons.Filled.Call, contentDescription = "Call", tint = Color(0xFF1B8036), modifier = Modifier.size(20.dp))
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            IconButton(
                                onClick = { /* Chat */ },
                                modifier = Modifier
                                    .size(40.dp)
                                    .background(Color(0xFFE8F5E9), CircleShape)
                            ) {
                                Icon(Icons.Filled.Chat, contentDescription = "Chat", tint = Color(0xFF1B8036), modifier = Modifier.size(20.dp))
                            }
                        }
                    }
                }
            }

            // Tracking Status
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .offset(y = (-10).dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Order Status ($orderId)", fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    TrackingTimelineItem(title = "Order Confirmed", time = "10:30 AM", isCompleted = true)
                    TrackingTimelineItem(title = "Packed", time = "11:15 AM", isCompleted = true)
                    TrackingTimelineItem(title = "Shipped", time = "12:00 PM", isCompleted = true)
                    TrackingTimelineItem(title = "Out For Delivery", time = "01:30 PM", isCompleted = true)
                    TrackingTimelineItem(title = "Delivered", time = "Estimated 02:00 PM", isCompleted = false, isLast = true)
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
fun TrackingTimelineItem(title: String, time: String, isCompleted: Boolean, isLast: Boolean = false) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.width(30.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(20.dp)
                    .clip(CircleShape)
                    .background(if (isCompleted) Color(0xFF1B8036) else Color.LightGray),
                contentAlignment = Alignment.Center
            ) {
                if (isCompleted) {
                    Icon(Icons.Filled.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(12.dp))
                }
            }
            if (!isLast) {
                Box(
                    modifier = Modifier
                        .width(2.dp)
                        .height(40.dp)
                        .background(if (isCompleted) Color(0xFF1B8036) else Color.LightGray)
                )
            }
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, fontWeight = if (isCompleted) FontWeight.SemiBold else FontWeight.Normal, fontSize = 14.sp, color = if (isCompleted) Color.Black else Color.Gray)
            Text(time, fontSize = 12.sp, color = Color.Gray)
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}
