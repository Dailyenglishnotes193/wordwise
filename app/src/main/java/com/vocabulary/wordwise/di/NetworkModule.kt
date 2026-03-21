package com.vocabulary.wordwise.di

import com.vocabulary.wordwise.confusewords.network.ConfusingWordsApiService
import com.vocabulary.wordwise.home.network.HomeApiService
import com.vocabulary.wordwise.oneword.network.OneWordApiService
import com.vocabulary.wordwise.titlelist.network.TitleListApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {

        return Retrofit.Builder()
            .baseUrl("https://raw.githubusercontent.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideHomeApiService(retrofit: Retrofit): HomeApiService {

        return retrofit.create(HomeApiService::class.java)

    }

    @Provides
    @Singleton
    fun provideTitleListApiService(retrofit: Retrofit): TitleListApiService {

        return retrofit.create(TitleListApiService::class.java)

    }

    @Provides
    @Singleton
    fun provideOneWordApiService(retrofit: Retrofit): OneWordApiService {

        return retrofit.create(OneWordApiService::class.java)

    }

    @Provides
    @Singleton
    fun provideConfusingWordsApiService(retrofit: Retrofit): ConfusingWordsApiService {

        return retrofit.create(ConfusingWordsApiService::class.java)

    }
}