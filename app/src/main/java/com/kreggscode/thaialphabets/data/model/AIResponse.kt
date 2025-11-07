package com.kreggscode.thaialphabets.data.model

import kotlinx.serialization.Serializable

@Serializable
data class AIResponse(
    val choices: List<Choice>
)

@Serializable
data class Choice(
    val message: Message
)

@Serializable
data class Message(
    val role: String,
    val content: String
)

@Serializable
data class AIRequest(
    val model: String = "openai",
    val messages: List<Message>,
    val temperature: Double = 1.0,
    val max_tokens: Int = 1000
)

data class ChatMessage(
    val role: String,
    val content: String,
    val timestamp: Long = System.currentTimeMillis()
)
