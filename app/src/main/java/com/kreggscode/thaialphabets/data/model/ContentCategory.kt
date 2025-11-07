package com.kreggscode.thaialphabets.data.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

data class ContentCategory(
    val id: String,
    val titleEnglish: String,
    val titleThai: String,
    val icon: ImageVector,
    val description: String,
    val route: String
)

val contentCategories = listOf(
    ContentCategory(
        id = "alphabets",
        titleEnglish = "Thai Alphabets",
        titleThai = "อักษรไทย",
        icon = Icons.Default.TextFields,
        description = "Learn all 44 Thai consonants, vowels, and tone marks",
        route = "alphabets"
    ),
    ContentCategory(
        id = "grammar",
        titleEnglish = "Thai Grammar",
        titleThai = "ไวยากรณ์ไทย",
        icon = Icons.Default.MenuBook,
        description = "Master Thai sentence structure and grammar rules",
        route = "grammar"
    ),
    ContentCategory(
        id = "basics",
        titleEnglish = "Thai Basics",
        titleThai = "พื้นฐานภาษาไทย",
        icon = Icons.Default.School,
        description = "Essential Thai words and expressions for beginners",
        route = "basics"
    ),
    ContentCategory(
        id = "phrases",
        titleEnglish = "Thai Phrases",
        titleThai = "วลีภาษาไทย",
        icon = Icons.Default.Chat,
        description = "Common Thai phrases for everyday conversations",
        route = "phrases"
    ),
    ContentCategory(
        id = "culture",
        titleEnglish = "Thai Culture",
        titleThai = "วัฒนธรรมไทย",
        icon = Icons.Default.Temple,
        description = "Explore Thai traditions, customs, and etiquette",
        route = "culture"
    ),
    ContentCategory(
        id = "cuisine",
        titleEnglish = "Thai Cuisine",
        titleThai = "อาหารไทย",
        icon = Icons.Default.Restaurant,
        description = "Discover Thai food vocabulary and culinary culture",
        route = "cuisine"
    ),
    ContentCategory(
        id = "numbers",
        titleEnglish = "Thai Numbers",
        titleThai = "ตัวเลขไทย",
        icon = Icons.Default.Numbers,
        description = "Learn Thai numerals and counting system",
        route = "numbers"
    ),
    ContentCategory(
        id = "writing",
        titleEnglish = "Thai Writing",
        titleThai = "การเขียนภาษาไทย",
        icon = Icons.Default.Edit,
        description = "Practice writing Thai characters with stroke order",
        route = "writing"
    )
)
