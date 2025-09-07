package com.example.quizappbd.di

import android.content.Context
import com.example.quizappbd.QuizApp
import com.example.quizappbd.data.remote.ApiService
import com.example.quizappbd.data.repository.QuizRepositoryImpl
import com.example.quizappbd.data.store.ThemePreferences
import com.example.quizappbd.domain.repository.QuizRepository
import com.example.quizappbd.utils.TokenManager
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
    fun provideApiService() : ApiService {
        return RetrofitInstance.provideApiService()
    }

    @Provides
    @Singleton
    fun provideQuizRepository(apiService: ApiService, tokenManager: TokenManager) : QuizRepository {
        return QuizRepositoryImpl(apiService, tokenManager)
    }

    @Provides
    @Singleton
    fun provideTokenManager(@ApplicationContext context: Context): TokenManager {
        return TokenManager(context)
    }

    @Provides
    @Singleton
    fun provideThemePreferences(@ApplicationContext context: Context): ThemePreferences {
        return ThemePreferences(context)
    }
}