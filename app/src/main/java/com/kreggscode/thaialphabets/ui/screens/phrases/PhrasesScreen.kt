package com.kreggscode.thaialphabets.ui.screens.phrases

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import com.kreggscode.thaialphabets.data.model.thaiPhrases
import com.kreggscode.thaialphabets.ui.components.FloatingNavigationBar
import com.kreggscode.thaialphabets.ui.components.GlassmorphicCard
import com.kreggscode.thaialphabets.ui.components.SpeakButton
import com.kreggscode.thaialphabets.ui.components.AskAIButton
import com.kreggscode.thaialphabets.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PhrasesScreen(
    navController: NavHostController
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Thai Phrases", fontWeight = FontWeight.Bold) },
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
        Box(modifier = Modifier.fillMaxSize()) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 100.dp)
            ) {
                item { Spacer(modifier = Modifier.height(8.dp)) }
                
                items(thaiPhrases) { phrase ->
                    GlassmorphicCard {
                        Column {
                            Text(
                                phrase.thai,
                                style = MaterialTheme.typography.headlineMedium,
                                color = Purple,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                phrase.english,
                                style = MaterialTheme.typography.titleMedium
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                phrase.romanization,
                                style = MaterialTheme.typography.bodyLarge,
                                color = Teal
                            )
                            Spacer(modifier = Modifier.height(12.dp))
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
            
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(bottom = 16.dp),
                contentAlignment = Alignment.BottomCenter
            ) {
                FloatingNavigationBar(
                    navController = navController,
                    currentRoute = "phrases"
                )
            }
        }
    }
}
