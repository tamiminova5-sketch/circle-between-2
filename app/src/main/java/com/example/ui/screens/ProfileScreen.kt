package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Help
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Contacts
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ProfileScreen(modifier: Modifier = Modifier, onNavigateToCoupons: () -> Unit = {}, onNavigateToLogin: () -> Unit = {}, onNavigateToWallet: () -> Unit = {}, onNavigateToSettings: () -> Unit = {}, onNavigateToHelpCenter: () -> Unit = {}) {
    var showLogoutDialog by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        item {
            // Profile Header
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                IconButton(
                    onClick = onNavigateToSettings,
                    modifier = Modifier.align(Alignment.TopEnd)
                ) {
                    Icon(Icons.Default.Settings, contentDescription = "Settings", tint = Color.Gray)
                }
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(100.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFE8F5E9)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Person, contentDescription = "Profile", modifier = Modifier.size(60.dp), tint = Color(0xFF1B8036))
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Jane Doe", fontWeight = FontWeight.Bold, fontSize = 24.sp, color = Color.Black)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("ID: CB-98765432", color = Color.Gray, fontSize = 14.sp)
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = { /* TODO */ },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1B8036)),
                        shape = RoundedCornerShape(20.dp),
                        contentPadding = PaddingValues(horizontal = 24.dp, vertical = 0.dp),
                        modifier = Modifier.height(36.dp)
                    ) {
                        Text("Edit Profile", color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
        }
        
        item {
            // Stats / Wallet Row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .background(Color(0xFFF9F9F9), RoundedCornerShape(16.dp))
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                ProfileStatItem("Wallet", "৳1,250", Icons.Default.AccountBalanceWallet, onClick = onNavigateToWallet)
                ProfileStatItem("Orders", "12", Icons.Default.Person)
                ProfileStatItem("Coupons", "3", Icons.Default.LocalOffer, onClick = onNavigateToCoupons)
            }
            Spacer(modifier = Modifier.height(24.dp))
        }
        
        item {
            Text("My Account", fontWeight = FontWeight.Bold, fontSize = 18.sp, modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp))
            ProfileMenuItem(Icons.Default.ShoppingBag, "My Orders")
            ProfileMenuItem(Icons.Default.Favorite, "Wishlist")
            ProfileMenuItem(Icons.Default.AccountBalanceWallet, "Wallet", onClick = onNavigateToWallet)
            ProfileMenuItem(Icons.Default.MonetizationOn, "Circle Coins")
            ProfileMenuItem(Icons.Default.Savings, "Collect Coins")
            ProfileMenuItem(Icons.Default.History, "Coin History")
            ProfileMenuItem(Icons.Default.Contacts, "Address Book")
            ProfileMenuItem(Icons.Default.Notifications, "Notifications")
            
            Spacer(modifier = Modifier.height(16.dp))
            Text("General", fontWeight = FontWeight.Bold, fontSize = 18.sp, modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp))
            ProfileMenuItem(Icons.AutoMirrored.Filled.Help, "Help Center", onClick = onNavigateToHelpCenter)
            ProfileMenuItem(Icons.Default.Info, "About Circle Bazar")
            ProfileMenuItem(Icons.Default.Settings, "Settings", onClick = onNavigateToSettings)
            
            Spacer(modifier = Modifier.height(16.dp))
            ProfileMenuItem(Icons.AutoMirrored.Filled.Logout, "Logout", tint = Color.Red, showArrow = false, onClick = { showLogoutDialog = true })
            Spacer(modifier = Modifier.height(32.dp))
        }
    }
    
    if (showLogoutDialog) {
        AlertDialog(
            onDismissRequest = { showLogoutDialog = false },
            title = { Text("Logout", fontWeight = FontWeight.Bold) },
            text = { Text("Are you sure you want to logout from Circle Bazar?") },
            confirmButton = {
                Button(
                    onClick = {
                        showLogoutDialog = false
                        onNavigateToLogin()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
                ) {
                    Text("Yes")
                }
            },
            dismissButton = {
                TextButton(onClick = { showLogoutDialog = false }) {
                    Text("No", color = Color.Gray)
                }
            },
            containerColor = Color.White
        )
    }
}

@Composable
fun ProfileStatItem(label: String, value: String, icon: ImageVector, onClick: () -> Unit = {}) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable(onClick = onClick)
    ) {
        Icon(icon, contentDescription = null, tint = Color(0xFF1B8036))
        Spacer(modifier = Modifier.height(8.dp))
        Text(value, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color.Black)
        Text(label, color = Color.Gray, fontSize = 12.sp)
    }
}

@Composable
fun ProfileMenuItem(icon: ImageVector, title: String, tint: Color = Color.Black, showArrow: Boolean = true, onClick: () -> Unit = {}) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = tint)
        Spacer(modifier = Modifier.width(16.dp))
        Text(title, modifier = Modifier.weight(1f), fontSize = 16.sp, fontWeight = FontWeight.Medium, color = tint)
        if (showArrow) {
            Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = Color.Gray)
        }
    }
}
