package com.kreggscode.thaialphabets.ui.screens.alphabets

import androidx.compose.foundation.layout.*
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
import com.kreggscode.thaialphabets.data.model.thaiConsonants
import com.kreggscode.thaialphabets.data.model.thaiVowels
import com.kreggscode.thaialphabets.data.model.thaiToneMarks
import com.kreggscode.thaialphabets.ui.components.GlassmorphicCard
import com.kreggscode.thaialphabets.ui.components.SpeakButton
import com.kreggscode.thaialphabets.ui.components.AskAIButton
import com.kreggscode.thaialphabets.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AlphabetDetailScreen(
    character: String,
    navController: NavHostController
) {
    val alphabet = (thaiConsonants + thaiVowels + thaiToneMarks).find { it.character == character }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Alphabet Detail", fontWeight = FontWeight.Bold) },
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (alphabet != null) {
                GlassmorphicCard {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            alphabet.character,
                            style = MaterialTheme.typography.displayLarge,
                            color = Purple
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            alphabet.name,
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            alphabet.romanization,
                            style = MaterialTheme.typography.titleLarge,
                            color = Teal
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            alphabet.englishName,
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }
                
                GlassmorphicCard {
                    Column {
                        Text(
                            "Example Word",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            alphabet.exampleWord,
                            style = MaterialTheme.typography.headlineMedium,
                            color = Purple
                        )
                        Text(
                            "${alphabet.exampleWordEnglish} (${alphabet.exampleWordRomanization})",
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }
                
                GlassmorphicCard {
                    Column {
                        Text(
                            "Description",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            alphabet.description,
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }
                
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
