package com.kreggscode.thaialphabets.data.repository

import com.kreggscode.thaialphabets.data.api.PollinationsApi
import com.kreggscode.thaialphabets.data.model.ChatMessage
import com.kreggscode.thaialphabets.data.model.Message
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AIRepository @Inject constructor(
    private val pollinationsApi: PollinationsApi
) {
    
    private val _chatHistory = MutableStateFlow<List<ChatMessage>>(emptyList())
    val chatHistory: StateFlow<List<ChatMessage>> = _chatHistory.asStateFlow()
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    /**
     * Send a chat message and get AI response
     */
    suspend fun sendMessage(userMessage: String): Result<String> {
        _isLoading.value = true
        
        // Add user message to history
        val userChatMessage = ChatMessage(role = "user", content = userMessage)
        _chatHistory.value = _chatHistory.value + userChatMessage
        
        // Convert chat history to API messages
        val messages = _chatHistory.value.map { 
            Message(role = it.role, content = it.content) 
        }
        
        // Get AI response
        val result = pollinationsApi.sendChatMessage(messages)
        
        result.fold(
            onSuccess = { response ->
                // Add AI response to history
                val aiChatMessage = ChatMessage(role = "assistant", content = response)
                _chatHistory.value = _chatHistory.value + aiChatMessage
            },
            onFailure = {
                // Add fallback response on error
                val fallback = pollinationsApi.getFallbackResponse("general")
                val aiChatMessage = ChatMessage(role = "assistant", content = fallback)
                _chatHistory.value = _chatHistory.value + aiChatMessage
            }
        )
        
        _isLoading.value = false
        return result
    }
    
    /**
     * Get AI explanation for a specific item with context
     */
    suspend fun getExplanation(item: String, context: String): Result<String> {
        _isLoading.value = true
        val result = pollinationsApi.getExplanation(item, context)
        _isLoading.value = false
        
        return result.fold(
            onSuccess = { Result.success(it) },
            onFailure = { 
                Result.success(pollinationsApi.getFallbackResponse(context))
            }
        )
    }
    
    /**
     * Translate object name to Thai
     */
    suspend fun translateToThai(objectName: String): Result<Pair<String, String>> {
        return pollinationsApi.translateToThai(objectName)
    }
    
    /**
     * Clear chat history
     */
    fun clearChatHistory() {
        _chatHistory.value = emptyList()
    }
    
    /**
     * Add initial greeting message
     */
    fun addGreeting() {
        if (_chatHistory.value.isEmpty()) {
            val greeting = ChatMessage(
                role = "assistant",
                content = "สวัสดีครับ/ค่ะ! (Sawatdee khrap/kha!) Hello! I'm your Thai language AI assistant. I can help you learn Thai alphabets, phrases, grammar, culture, and answer any questions about the Thai language. How can I help you today?"
            )
            _chatHistory.value = listOf(greeting)
        }
    }
}
