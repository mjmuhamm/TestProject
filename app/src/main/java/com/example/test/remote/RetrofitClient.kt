package com.example.test.remote

import com.example.test.api.TestApi
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create

object RetrofitClient {

    const val BASE_URL = "https://api.chucknorris.io/jokes/"

    val api : TestApi by lazy {
        Retrofit.Builder().baseUrl(BASE_URL).addConverterFactory(GsonConverterFactory.create()).build().create(
            TestApi::class.java)
    }

}