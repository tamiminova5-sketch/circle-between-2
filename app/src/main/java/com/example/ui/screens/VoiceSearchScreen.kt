package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun VoiceSearchScreen(onNavigateBack: () -> Unit, onSearchQuery: (String) -> Unit) {
    var isListening by remember { mutableStateOf(true) }
    var recognizedText by remember { mutableStateOf("Listening...") }
    val coroutineScope = rememberCoroutineScope()
    
    LaunchedEffect(Unit) {
        // Mock voice recognition process
        delay(1500)
        recognizedText = "Premium Sneakers"
        isListening = false
        delay(1000)
        onSearchQuery(recognizedText)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .statusBarsPadding()
    ) {
        IconButton(onClick = onNavigateBack, modifier = Modifier.padding(16.dp)) {
            Icon(Icons.Default.Close, contentDescription = "Close", tint = Color.Black)
        }
        
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 100.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = recognizedText,
                fontSize = 24.sp,
                fontWeight = FontWeight.Medium,
                color = if (isListening) Color.Gray else Color.Black
            )
            
            Spacer(modifier = Modifier.height(48.dp))
            
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .background(if (isListening) Color(0xFF1B8036).copy(alpha = 0.1f) else Color(0xFFF5F5F5), CircleShape)
                    .border(1.dp, if (isListening) Color(0xFF1B8036) else Color.Transparent, CircleShape)
                    .clip(CircleShape)
                    .clickable {
                        // Toggle or restart listening
                        if (!isListening) {
                            isListening = true
                            recognizedText = "Listening..."
                            coroutineScope.launch {
                                delay(1500)
                                recognizedText = "Smart Watch"
                                isListening = false
                                delay(1000)
                                onSearchQuery(recognizedText)
                            }
                        }
                    },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Default.Mic, 
                    contentDescription = "Microphone", 
                    tint = if (isListening) Color(0xFF1B8036) else Color.Gray,
                    modifier = Modifier.size(36.dp)
                )
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Text(
                text = "Support Bengali & English",
                fontSize = 12.sp,
                color = Color.Gray
            )
        }
    }
}
