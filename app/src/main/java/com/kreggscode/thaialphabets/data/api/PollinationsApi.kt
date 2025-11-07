package com.kreggscode.thaialphabets.data.api

import com.kreggscode.thaialphabets.data.model.AIRequest
import com.kreggscode.thaialphabets.data.model.AIResponse
import com.kreggscode.thaialphabets.data.model.Message
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.engine.android.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.plugins.logging.*
import io.ktor.client.request.*
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PollinationsApi @Inject constructor() {
    
    private val client = HttpClient(Android) {
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
                isLenient = true
                prettyPrint = true
            })
        }
        install(Logging) {
            logger = Logger.DEFAULT
            level = LogLevel.INFO
        }
    }
    
    companion object {
        private const val BASE_URL = "https://text.pollinations.ai"
        private const val OPENAI_ENDPOINT = "$BASE_URL/openai"
        private const val TEMPERATURE = 1.0 // CRITICAL: Must be 1.0
    }
    
    /**
     * Send a chat message to Pollinations AI
     * Temperature is ALWAYS set to 1.0 as per requirements
     */
    suspend fun sendChatMessage(
        messages: List<Message>,
        systemPrompt: String = "You are a friendly and knowledgeable Thai language teacher. Help users learn Thai language, culture, and provide accurate translations. Be encouraging and provide detailed explanations."
    ): Result<String> {
        return try {
            val fullMessages = mutableListOf<Message>()
            
            // Add system prompt
            fullMessages.add(Message(role = "system", content = systemPrompt))
            
            // Add conversation history (last 5 messages)
            fullMessages.addAll(messages.takeLast(5))
            
            val request = AIRequest(
                model = "openai",
                messages = fullMessages,
                temperature = TEMPERATURE, // CRITICAL: Always 1.0
                max_tokens = 1000
            )
            
            val response: AIResponse = client.post(OPENAI_ENDPOINT) {
                contentType(ContentType.Application.Json)
                setBody(request)
            }.body()
            
            val content = response.choices.firstOrNull()?.message?.content
                ?: throw Exception("No response from AI")
            
            Result.success(content)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Get AI explanation for a specific Thai alphabet or phrase
     */
    suspend fun getExplanation(
        item: String,
        context: String
    ): Result<String> {
        val message = Message(
            role = "user",
            content = "Explain the Thai $context: $item. Include pronunciation, usage, example sentences, and cultural context."
        )
        
        return sendChatMessage(
            messages = listOf(message),
            systemPrompt = "You are an expert Thai language teacher specializing in $context. Provide detailed, accurate, and engaging explanations."
        )
    }
    
    /**
     * Translate detected object to Thai
     */
    suspend fun translateToThai(
        objectName: String
    ): Result<Pair<String, String>> {
        return try {
            val message = Message(
                role = "user",
                content = "Translate '$objectName' to Thai. Respond ONLY with: Thai word|romanization. Example: แมว|maeo"
            )
            
            val response = sendChatMessage(
                messages = listOf(message),
                systemPrompt = "You are a Thai translation expert. Respond only with the format: Thai word|romanization"
            )
            
            response.fold(
                onSuccess = { text ->
                    val parts = text.trim().split("|")
                    if (parts.size >= 2) {
                        Result.success(Pair(parts[0].trim(), parts[1].trim()))
                    } else {
                        Result.success(Pair(text.trim(), ""))
                    }
                },
                onFailure = { Result.failure(it) }
            )
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Get fallback response for offline mode
     */
    fun getFallbackResponse(context: String): String {
        return when (context.lowercase()) {
            "greeting" -> "สวัสดีครับ/ค่ะ (sawatdee khrap/kha) - Hello! I'm your Thai language assistant. I'm currently offline, but I'll be back soon to help you learn Thai!"
            "alphabet" -> "Thai has 44 consonants, 15 vowel symbols, and 4 tone marks. Each character has its own unique sound and cultural significance."
            "phrase" -> "Thai phrases often include polite particles: ครับ (khrap) for males and ค่ะ (kha) for females at the end of sentences."
            "culture" -> "Thai culture emphasizes respect, politeness, and the concept of 'sanuk' (fun). The wai gesture is used for greetings and showing respect."
            else -> "I'm currently offline. Please check your internet connection to access AI-powered Thai language learning features."
        }
    }
    
    fun close() {
        client.close()
    }
}
