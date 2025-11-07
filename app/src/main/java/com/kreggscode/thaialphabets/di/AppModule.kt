package com.kreggscode.thaialphabets.di

import android.content.Context
import com.kreggscode.thaialphabets.data.api.PollinationsApi
import com.kreggscode.thaialphabets.data.repository.AIRepository
import com.kreggscode.thaialphabets.data.repository.ThaiContentRepository
import com.kreggscode.thaialphabets.utils.TTSManager
import com.kreggscode.thaialphabets.utils.ThemeManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    
    @Provides
    @Singleton
    fun providePollinationsApi(): PollinationsApi {
        return PollinationsApi()
    }
    
    @Provides
    @Singleton
    fun provideAIRepository(
        pollinationsApi: PollinationsApi
    ): AIRepository {
        return AIRepository(pollinationsApi)
    }
    
    @Provides
    @Singleton
    fun provideThaiContentRepository(): ThaiContentRepository {
        return ThaiContentRepository()
    }
    
    @Provides
    @Singleton
    fun provideTTSManager(
        @ApplicationContext context: Context
    ): TTSManager {
        return TTSManager(context)
    }
    
    @Provides
    @Singleton
    fun provideThemeManager(
        @ApplicationContext context: Context
    ): ThemeManager {
        return ThemeManager(context)
    }
}
