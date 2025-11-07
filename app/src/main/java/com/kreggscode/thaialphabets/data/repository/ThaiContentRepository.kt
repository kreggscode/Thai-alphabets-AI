package com.kreggscode.thaialphabets.data.repository

import com.kreggscode.thaialphabets.data.model.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ThaiContentRepository @Inject constructor() {
    
    fun getAllConsonants(): Flow<List<ThaiAlphabet>> = flow {
        emit(thaiConsonants)
    }
    
    fun getAllVowels(): Flow<List<ThaiAlphabet>> = flow {
        emit(thaiVowels)
    }
    
    fun getAllToneMarks(): Flow<List<ThaiAlphabet>> = flow {
        emit(thaiToneMarks)
    }
    
    fun getAllAlphabets(): Flow<List<ThaiAlphabet>> = flow {
        emit(thaiConsonants + thaiVowels + thaiToneMarks)
    }
    
    fun getAlphabetByCharacter(character: String): ThaiAlphabet? {
        return (thaiConsonants + thaiVowels + thaiToneMarks)
            .find { it.character == character }
    }
    
    fun getAllPhrases(): Flow<List<ThaiPhrase>> = flow {
        emit(thaiPhrases)
    }
    
    fun getPhrasesByCategory(category: PhraseCategory): Flow<List<ThaiPhrase>> = flow {
        emit(thaiPhrases.filter { it.category == category })
    }
    
    fun searchPhrases(query: String): Flow<List<ThaiPhrase>> = flow {
        val lowerQuery = query.lowercase()
        emit(thaiPhrases.filter { 
            it.thai.contains(query) || 
            it.english.lowercase().contains(lowerQuery) ||
            it.romanization.lowercase().contains(lowerQuery)
        })
    }
    
    fun getContentCategories(): Flow<List<ContentCategory>> = flow {
        emit(contentCategories)
    }
    
    fun getCategoryById(id: String): ContentCategory? {
        return contentCategories.find { it.id == id }
    }
}
