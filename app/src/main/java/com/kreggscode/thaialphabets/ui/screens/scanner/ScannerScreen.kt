package com.kreggscode.thaialphabets.ui.screens.scanner

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.kreggscode.thaialphabets.ui.components.GlassmorphicCard
import com.kreggscode.thaialphabets.ui.components.SpeakButton
import com.kreggscode.thaialphabets.ui.components.AskAIButton
import com.kreggscode.thaialphabets.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScannerScreen(
    navController: NavHostController
) {
    var detectedObject by remember { mutableStateOf("Camera") }
    var thaiTranslation by remember { mutableStateOf("กล้อง") }
    var romanization by remember { mutableStateOf("glong") }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Object Scanner", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent
                )
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "Camera Preview\n(ML Kit Integration)",
                    style = MaterialTheme.typography.headlineMedium,
                    color = Color.Gray
                )
            }
            
            Column(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                GlassmorphicCard {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            detectedObject,
                            style = MaterialTheme.typography.headlineLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            thaiTranslation,
                            style = MaterialTheme.typography.displaySmall,
                            color = Purple
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            romanization,
                            style = MaterialTheme.typography.titleLarge,
                            color = Teal
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            SpeakButton(onClick = { })
                            AskAIButton(
                                onClick = { navController.navigate("chat") },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }
        }
    }
}
