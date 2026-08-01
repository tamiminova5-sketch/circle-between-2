package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HelpCenterScreen(onNavigateBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Help Center", fontWeight = FontWeight.SemiBold, fontSize = 18.sp) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = Color(0xFFF5F5F5)
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(Color.White)
        ) {
            item {
                SettingsSectionHeader("Support Options")
                SettingsMenuItem(icon = Icons.Default.SupportAgent, title = "Customer Support", subtitle = "24/7 dedicated support")
                SettingsMenuItem(icon = Icons.Default.ChatBubbleOutline, title = "Live Chat", subtitle = "Chat with our agents")
                SettingsMenuItem(icon = Icons.Default.Email, title = "Email Support", subtitle = "support@circlebazar.com")
                SettingsMenuItem(icon = Icons.Default.Phone, title = "Call Support", subtitle = "+880 1234 567890")
                
                HorizontalDivider(color = Color.LightGray.copy(alpha = 0.2f), thickness = 1.dp, modifier = Modifier.padding(vertical = 8.dp))
                
                SettingsSectionHeader("Self Service")
                SettingsMenuItem(icon = Icons.Default.QuestionAnswer, title = "FAQs", subtitle = "Frequently Asked Questions")
                SettingsMenuItem(icon = Icons.Default.ReportProblem, title = "Report Problem", subtitle = "Report an issue with the app")
                
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}
