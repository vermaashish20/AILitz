package com.example.ailitz.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DashboardScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Welcome back, Learner!",
            style = MaterialTheme.typography.headlineMedium
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Daily Streak & XP
        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = "Daily Streak: 5 days 🔥")
                Text(text = "XP: 1250")
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Resume Learning Card
        Button(
            onClick = { /* TODO */ },
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.medium
        ) {
            Text(text = "Resume Learning: Gradient Descent")
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Text(
            text = "Curated Paths",
            style = MaterialTheme.typography.titleLarge
        )
        
        LazyColumn {
            item {
                PathItem("Linear Algebra Foundations")
                PathItem("Supervised Learning")
                PathItem("LLM Fine-Tuning")
            }
        }
    }
}

@Composable
fun PathItem(title: String) {
    OutlinedCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Text(
            text = title,
            modifier = Modifier.padding(16.dp)
        )
    }
}
