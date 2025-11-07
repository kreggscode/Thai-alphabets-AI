package com.kreggscode.thaialphabets.ui.screens.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kreggscode.thaialphabets.data.repository.AIRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val aiRepository: AIRepository
) : ViewModel() {
    
    val messages = aiRepository.chatHistory
    val isLoading = aiRepository.isLoading
    
    init {
        aiRepository.addGreeting()
    }
    
    fun sendMessage(message: String) {
        viewModelScope.launch {
            aiRepository.sendMessage(message)
        }
    }
}
