package com.example.test.repository

import com.example.test.api.TestApi
import com.example.test.model.TestResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class TestRepositoryImpl @Inject constructor(private val api: TestApi) : TestRepository {
    override suspend fun getInfo(): TestResponse =
        withContext(Dispatchers.IO) {
            api.getInfo()
        }
}