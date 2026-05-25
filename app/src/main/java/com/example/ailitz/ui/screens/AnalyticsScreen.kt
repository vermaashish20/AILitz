package com.example.ailitz.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AnalyticsScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Personal Analytics",
            style = MaterialTheme.typography.headlineMedium
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Text(text = "Mastery Heatmap", style = MaterialTheme.typography.titleLarge)
        
        // Placeholder for Heatmap
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp)
                .padding(vertical = 8.dp)
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                Text(text = "Grid of squares here...", modifier = Modifier.padding(16.dp))
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Text(text = "Weakest Concepts", style = MaterialTheme.typography.titleLarge)
        ListItem(
            headlineContent = { Text("Backpropagation") },
            supportingContent = { Text("Accuracy: 40%") }
        )
    }
}
