package com.example.test.di

import com.example.test.api.TestApi
import com.example.test.remote.RetrofitClient
import com.example.test.remote.RetrofitClient.BASE_URL
import com.example.test.repository.TestRepository
import com.example.test.repository.TestRepositoryImpl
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
    fun provideApi() : TestApi =
        Retrofit.Builder().baseUrl(BASE_URL).addConverterFactory(GsonConverterFactory.create()).build().create(
            TestApi::class.java)

    @Provides
    fun provideRepository(api : TestApi) : TestRepository = TestRepositoryImpl(api)
}