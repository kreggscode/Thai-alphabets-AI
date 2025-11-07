package com.kreggscode.thaialphabets.ui.screens.alphabets

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.kreggscode.thaialphabets.data.model.thaiConsonants
import com.kreggscode.thaialphabets.data.model.thaiVowels
import com.kreggscode.thaialphabets.data.model.thaiToneMarks
import com.kreggscode.thaialphabets.navigation.Screen
import com.kreggscode.thaialphabets.ui.components.FloatingNavigationBar
import com.kreggscode.thaialphabets.ui.components.GlassmorphicCard
import com.kreggscode.thaialphabets.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AlphabetsScreen(
    navController: NavHostController
) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Consonants (44)", "Vowels (15)", "Tone Marks (4)")
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Thai Alphabets", fontWeight = FontWeight.Bold) },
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
        ) {
            TabRow(
                selectedTabIndex = selectedTab,
                containerColor = Color.Transparent
            ) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = { Text(title) }
                    )
                }
            }
            
            Box(modifier = Modifier.fillMaxSize()) {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(3),
                    modifier = Modifier.padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 100.dp)
                ) {
                    val items = when (selectedTab) {
                        0 -> thaiConsonants
                        1 -> thaiVowels
                        else -> thaiToneMarks
                    }
                    
                    items(items) { alphabet ->
                        GlassmorphicCard(
                            onClick = {
                                navController.navigate(
                                    Screen.AlphabetDetail.createRoute(alphabet.character)
                                )
                            }
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    alphabet.character,
                                    style = MaterialTheme.typography.displayMedium,
                                    color = Purple
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    alphabet.romanization,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Teal
                                )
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
                        currentRoute = "alphabets"
                    )
                }
            }
        }
    }
}
