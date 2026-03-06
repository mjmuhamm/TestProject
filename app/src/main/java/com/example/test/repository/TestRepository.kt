package com.example.test.repository

import com.example.test.model.TestResponse

interface TestRepository {
    suspend fun getInfo(): TestResponse
}