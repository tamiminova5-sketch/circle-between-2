package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class Coupon(
    val id: String,
    val code: String,
    val discount: String,
    val expiryDate: String,
    val terms: String,
    val isCollected: Boolean = false
)

object CouponRepository {
    private val _coupons = MutableStateFlow<List<Coupon>>(
        listOf(
            Coupon("1", "WELCOME50", "50% OFF", "Valid until 31 Dec 2024", "Applicable on first order only. Max discount ৳500."),
            Coupon("2", "FREESHIP", "Free Shipping", "Valid until 15 Aug 2024", "Minimum order value ৳1000."),
            Coupon("3", "FESTIVAL20", "20% OFF", "Valid until 25 Dec 2024", "Valid on selected electronics. Max discount ৳2000.")
        )
    )
    val coupons: StateFlow<List<Coupon>> = _coupons.asStateFlow()
    
    private val _appliedCoupon = MutableStateFlow<Coupon?>(null)
    val appliedCoupon: StateFlow<Coupon?> = _appliedCoupon.asStateFlow()

    fun collectCoupon(id: String) {
        _coupons.update { list ->
            list.map { if (it.id == id) it.copy(isCollected = true) else it }
        }
    }
    
    fun applyCoupon(coupon: Coupon) {
        _appliedCoupon.value = coupon
    }
    
    fun removeCoupon() {
        _appliedCoupon.value = null
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CouponsScreen(onNavigateBack: () -> Unit, isSelectionMode: Boolean = false, onCouponSelected: (Coupon?) -> Unit = {}) {
    val coupons by CouponRepository.coupons.collectAsState()
    val appliedCoupon by CouponRepository.appliedCoupon.collectAsState()
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (isSelectionMode) "Select Coupon" else "Coupons", fontWeight = FontWeight.SemiBold, fontSize = 18.sp) },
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
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(coupons) { coupon ->
                CouponCard(
                    coupon = coupon,
                    isSelectionMode = isSelectionMode,
                    isApplied = appliedCoupon?.id == coupon.id,
                    onCollect = { CouponRepository.collectCoupon(coupon.id) },
                    onApply = { 
                        if (isSelectionMode) {
                            CouponRepository.applyCoupon(coupon)
                            onCouponSelected(coupon)
                            onNavigateBack()
                        }
                    },
                    onRemove = {
                        if (isSelectionMode) {
                            CouponRepository.removeCoupon()
                            onCouponSelected(null)
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun CouponCard(
    coupon: Coupon,
    isSelectionMode: Boolean,
    isApplied: Boolean,
    onCollect: () -> Unit,
    onApply: () -> Unit,
    onRemove: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)
        ) {
            // Left part (Discount Info)
            Box(
                modifier = Modifier
                    .weight(0.35f)
                    .fillMaxHeight()
                    .background(Color(0xFFE8F5E9))
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Filled.LocalOffer, contentDescription = null, tint = Color(0xFF1B8036), modifier = Modifier.size(24.dp))
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(coupon.discount, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF1B8036))
                }
            }
            
            // Divider
            Box(
                modifier = Modifier.width(1.dp).fillMaxHeight().background(Color(0xFFE0E0E0))
            )
            
            // Right part (Details & Action)
            Column(
                modifier = Modifier
                    .weight(0.65f)
                    .padding(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Code: ${coupon.code}", fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                    if (isApplied) {
                        Text("Applied", color = Color(0xFF1B8036), fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(coupon.terms, color = Color.Gray, fontSize = 12.sp, lineHeight = 16.sp)
                Spacer(modifier = Modifier.height(8.dp))
                Text(coupon.expiryDate, color = Color(0xFFD32F2F), fontSize = 11.sp, fontWeight = FontWeight.Medium)
                
                Spacer(modifier = Modifier.height(12.dp))
                
                if (isSelectionMode) {
                    if (isApplied) {
                        OutlinedButton(
                            onClick = onRemove,
                            modifier = Modifier.fillMaxWidth().height(36.dp),
                            shape = RoundedCornerShape(8.dp),
                            contentPadding = PaddingValues(0.dp)
                        ) {
                            Text("Remove", color = Color.Red, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                        }
                    } else if (coupon.isCollected) {
                        Button(
                            onClick = onApply,
                            modifier = Modifier.fillMaxWidth().height(36.dp),
                            shape = RoundedCornerShape(8.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1B8036)),
                            contentPadding = PaddingValues(0.dp)
                        ) {
                            Text("Apply", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                        }
                    } else {
                        Button(
                            onClick = onCollect,
                            modifier = Modifier.fillMaxWidth().height(36.dp),
                            shape = RoundedCornerShape(8.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
                            contentPadding = PaddingValues(0.dp)
                        ) {
                            Text("Collect to Apply", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                        }
                    }
                } else {
                    if (coupon.isCollected) {
                        OutlinedButton(
                            onClick = { },
                            modifier = Modifier.fillMaxWidth().height(36.dp),
                            shape = RoundedCornerShape(8.dp),
                            enabled = false,
                            contentPadding = PaddingValues(0.dp)
                        ) {
                            Text("Collected", color = Color.Gray, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                        }
                    } else {
                        Button(
                            onClick = onCollect,
                            modifier = Modifier.fillMaxWidth().height(36.dp),
                            shape = RoundedCornerShape(8.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1B8036)),
                            contentPadding = PaddingValues(0.dp)
                        ) {
                            Text("Collect", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
            }
        }
    }
}
