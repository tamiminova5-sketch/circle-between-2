package com.example.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.SubcomposeAsyncImage

@Composable
fun ShimmerImage(
    model: Any?,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop,
    alignment: Alignment = Alignment.Center
) {
    SubcomposeAsyncImage(
        model = model,
        contentDescription = contentDescription,
        modifier = modifier,
        contentScale = contentScale,
        alignment = alignment,
        loading = {
            ShimmerBox()
        },
        error = {
            Box(modifier = Modifier.fillMaxSize().background(Color.LightGray))
        }
    )
}

@Composable
fun ShimmerBox(modifier: Modifier = Modifier) {
    val transition = rememberInfiniteTransition(label = "shimmer")
    val translateAnim by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1000f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 1000,
                easing = FastOutSlowInEasing
            ),
            repeatMode = RepeatMode.Restart
        ), label = "shimmer_anim"
    )

    val brush = Brush.linearGradient(
        colors = listOf(
            Color.LightGray.copy(alpha = 0.2f),
            Color.LightGray.copy(alpha = 0.5f),
            Color.LightGray.copy(alpha = 0.2f)
        ),
        start = Offset(10f, 10f),
        end = Offset(translateAnim, translateAnim)
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(brush)
    )
}

@Composable
fun AnimatedCard(modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    var isVisible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        isVisible = true
    }
    
    val alpha by animateFloatAsState(
        targetValue = if (isVisible) 1f else 0f,
        animationSpec = tween(500),
        label = "alpha"
    )
    val scale by animateFloatAsState(
        targetValue = if (isVisible) 1f else 0.9f,
        animationSpec = tween(500, easing = FastOutSlowInEasing),
        label = "scale"
    )

    Box(modifier = modifier.graphicsLayer {
        this.alpha = alpha
        this.scaleX = scale
        this.scaleY = scale
    }) {
        content()
    }
}

@Composable
fun HomeSkeletonLoader() {
    Column(modifier = Modifier.fillMaxSize()) {
        // Banner Skeleton
        ShimmerBox(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .padding(16.dp)
                .clip(RoundedCornerShape(12.dp))
        )
        
        // Deals Header Skeleton
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            ShimmerBox(modifier = Modifier.width(120.dp).height(20.dp).clip(RoundedCornerShape(4.dp)))
            ShimmerBox(modifier = Modifier.width(60.dp).height(20.dp).clip(RoundedCornerShape(4.dp)))
        }
        
        // Deals Items Skeleton
        Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)) {
            repeat(3) {
                ShimmerBox(
                    modifier = Modifier
                        .weight(1f)
                        .aspectRatio(0.7f)
                        .padding(end = 8.dp)
                        .clip(RoundedCornerShape(8.dp))
                )
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Categories Header Skeleton
        ShimmerBox(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp).width(100.dp).height(20.dp).clip(RoundedCornerShape(4.dp)))
        
        // Categories Items Skeleton
        Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)) {
            repeat(4) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.weight(1f)) {
                    ShimmerBox(modifier = Modifier.size(56.dp).clip(CircleShape))
                    Spacer(modifier = Modifier.height(8.dp))
                    ShimmerBox(modifier = Modifier.width(40.dp).height(12.dp).clip(RoundedCornerShape(4.dp)))
                }
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Just For You Header Skeleton
        ShimmerBox(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp).width(120.dp).height(20.dp).clip(RoundedCornerShape(4.dp)))
        
        // Just For You Grid Skeleton
        Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)) {
            ShimmerBox(modifier = Modifier.weight(1f).aspectRatio(0.6f).clip(RoundedCornerShape(8.dp)))
            Spacer(modifier = Modifier.width(8.dp))
            ShimmerBox(modifier = Modifier.weight(1f).aspectRatio(0.6f).clip(RoundedCornerShape(8.dp)))
        }
    }
}

