package com.kreggscode.thaialphabets.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.kreggscode.thaialphabets.ui.screens.alphabets.AlphabetDetailScreen
import com.kreggscode.thaialphabets.ui.screens.alphabets.AlphabetsScreen
import com.kreggscode.thaialphabets.ui.screens.basics.BasicsScreen
import com.kreggscode.thaialphabets.ui.screens.chat.ChatScreen
import com.kreggscode.thaialphabets.ui.screens.cuisine.CuisineScreen
import com.kreggscode.thaialphabets.ui.screens.culture.CultureScreen
import com.kreggscode.thaialphabets.ui.screens.grammar.GrammarScreen
import com.kreggscode.thaialphabets.ui.screens.home.HomeScreen
import com.kreggscode.thaialphabets.ui.screens.numbers.NumbersScreen
import com.kreggscode.thaialphabets.ui.screens.phrases.PhrasesScreen
import com.kreggscode.thaialphabets.ui.screens.scanner.ScannerScreen
import com.kreggscode.thaialphabets.ui.screens.writing.WritingScreen

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Scanner : Screen("scanner")
    object Chat : Screen("chat")
    object Alphabets : Screen("alphabets")
    object AlphabetDetail : Screen("alphabet_detail/{character}") {
        fun createRoute(character: String) = "alphabet_detail/$character"
    }
    object Phrases : Screen("phrases")
    object Grammar : Screen("grammar")
    object Basics : Screen("basics")
    object Culture : Screen("culture")
    object Cuisine : Screen("cuisine")
    object Numbers : Screen("numbers")
    object Writing : Screen("writing")
}

@Composable
fun NavGraph(
    navController: NavHostController,
    startDestination: String = Screen.Home.route
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Screen.Home.route) {
            HomeScreen(navController = navController)
        }
        composable(Screen.Scanner.route) {
            ScannerScreen(navController = navController)
        }
        composable(Screen.Chat.route) {
            ChatScreen(navController = navController)
        }
        composable(Screen.Alphabets.route) {
            AlphabetsScreen(navController = navController)
        }
        composable(
            route = Screen.AlphabetDetail.route,
            arguments = listOf(navArgument("character") { type = NavType.StringType })
        ) { backStackEntry ->
            val character = backStackEntry.arguments?.getString("character") ?: ""
            AlphabetDetailScreen(
                character = character,
                navController = navController
            )
        }
        composable(Screen.Phrases.route) {
            PhrasesScreen(navController = navController)
        }
        composable(Screen.Grammar.route) {
            GrammarScreen(navController = navController)
        }
        composable(Screen.Basics.route) {
            BasicsScreen(navController = navController)
        }
        composable(Screen.Culture.route) {
            CultureScreen(navController = navController)
        }
        composable(Screen.Cuisine.route) {
            CuisineScreen(navController = navController)
        }
        composable(Screen.Numbers.route) {
            NumbersScreen(navController = navController)
        }
        composable(Screen.Writing.route) {
            WritingScreen(navController = navController)
        }
    }
}
