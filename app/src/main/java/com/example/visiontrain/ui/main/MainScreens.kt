package com.example.visiontrain.ui.main

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Alignment
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mail
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        BadgedBox(
            badge = {
                Badge()
            }
        ) {
            Icon(
                imageVector = Icons.Filled.Mail,
                contentDescription = "Email"
            )
        }
    }
}

@Composable
fun VisionScreen(modifier: Modifier = Modifier) {
    Box(modifier.fillMaxSize())
}

@Composable
fun ProfileScreen(modifier: Modifier = Modifier) {
    Box(modifier.fillMaxSize())
}
