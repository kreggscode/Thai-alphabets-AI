package com.kreggscode.thaialphabets.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kreggscode.thaialphabets.utils.ThemeManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val themeManager: ThemeManager
) : ViewModel() {
    
    val isDarkTheme: StateFlow<Boolean> = themeManager.isDarkTheme as StateFlow<Boolean>
    
    fun toggleTheme() {
        viewModelScope.launch {
            themeManager.toggleTheme()
        }
    }
}
