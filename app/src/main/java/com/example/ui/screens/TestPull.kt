package com.example.ui.screens
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.BoxScope

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TestPull() {
    PullToRefreshBox(
        isRefreshing = false, 
        onRefresh = {},
        indicator = {
            
        }
    ) {
    }
}
