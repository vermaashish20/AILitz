package com.example.ailitz.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun LibraryScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Topic Library",
            style = MaterialTheme.typography.headlineMedium
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Topic with Progressive Disclosure Tabs
        TopicCard("Gradient Descent")
    }
}

@Composable
fun TopicCard(title: String) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = title, style = MaterialTheme.typography.titleLarge)
            
            Spacer(modifier = Modifier.height(8.dp))
            
            TabRow(selectedTabIndex = 0) {
                Tab(selected = true, onClick = { /* TODO */ }, text = { Text("Concept") })
                Tab(selected = false, onClick = { /* TODO */ }, text = { Text("Math") })
                Tab(selected = false, onClick = { /* TODO */ }, text = { Text("Code") })
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(
                text = "Gradient descent is an optimization algorithm used to find the minimum of a function."
            )
        }
    }
}
