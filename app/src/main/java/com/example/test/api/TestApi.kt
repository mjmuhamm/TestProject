package com.example.test.api

import com.example.test.model.TestResponse
import retrofit2.http.GET

interface TestApi {
    
    @GET("random")
    suspend fun getInfo() : TestResponse
}