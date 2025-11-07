package com.kreggscode.thaialphabets.ui.screens.writing

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.kreggscode.thaialphabets.ui.components.FloatingNavigationBar
import com.kreggscode.thaialphabets.ui.components.GlassmorphicCard
import com.kreggscode.thaialphabets.ui.components.AskAIButton

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WritingScreen(navController: NavHostController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Thai Writing", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
            )
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize()) {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 100.dp)
            ) {
                item { Spacer(modifier = Modifier.height(8.dp)) }
                item {
                    GlassmorphicCard {
                        Column {
                            Text("Character Stroke Order", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("Practice writing Thai characters with proper stroke order.")
                            Spacer(modifier = Modifier.height(12.dp))
                            AskAIButton(onClick = { navController.navigate("chat") }, modifier = Modifier.fillMaxWidth())
                        }
                    }
                }
            }
            Box(modifier = Modifier.fillMaxSize().padding(bottom = 16.dp), contentAlignment = Alignment.BottomCenter) {
                FloatingNavigationBar(navController = navController, currentRoute = "writing")
            }
        }
    }
}
