package com.example.ailitz.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ProfileScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Profile & Settings",
            style = MaterialTheme.typography.headlineMedium
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        ListItem(
            headlineContent = { Text("Daily Reminders") },
            trailingContent = { Switch(checked = true, onCheckedChange = { /* TODO */ }) }
        )
        
        ListItem(
            headlineContent = { Text("Dark Mode") },
            trailingContent = { Switch(checked = true, onCheckedChange = { /* TODO */ }) }
        )
    }
}
