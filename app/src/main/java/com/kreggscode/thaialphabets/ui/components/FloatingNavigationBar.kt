package com.kreggscode.thaialphabets.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.kreggscode.thaialphabets.ui.theme.*

@Composable
fun FloatingNavigationBar(
    navController: NavHostController,
    currentRoute: String,
    modifier: Modifier = Modifier
) {
    if (currentRoute in listOf("scanner", "chat")) return
    
    val isDark = MaterialTheme.colorScheme.background == DarkBackground
    
    NavigationBar(
        containerColor = if (isDark) 
            GlassDark.copy(alpha = 0.8f) 
        else 
            GlassWhite.copy(alpha = 0.8f),
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .clip(RoundedCornerShape(24.dp))
            .border(
                width = 1.dp,
                brush = Brush.linearGradient(
                    colors = listOf(
                        Color.White.copy(alpha = 0.3f),
                        Color.White.copy(alpha = 0.1f)
                    )
                ),
                shape = RoundedCornerShape(24.dp)
            )
    ) {
        NavigationBarItem(
            icon = { Icon(Icons.Default.Home, "Home") },
            label = { Text("Home") },
            selected = currentRoute == "home",
            onClick = { navController.navigate("home") {
                popUpTo("home") { inclusive = true }
            }}
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.TextFields, "Alphabets") },
            label = { Text("Alphabets") },
            selected = currentRoute == "alphabets",
            onClick = { navController.navigate("alphabets") }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.CameraAlt, "Scanner") },
            label = { Text("Scanner") },
            selected = currentRoute == "scanner",
            onClick = { navController.navigate("scanner") }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Chat, "Phrases") },
            label = { Text("Phrases") },
            selected = currentRoute == "phrases",
            onClick = { navController.navigate("phrases") }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.AutoAwesome, "AI") },
            label = { Text("AI Chat") },
            selected = currentRoute == "chat",
            onClick = { navController.navigate("chat") }
        )
    }
}
