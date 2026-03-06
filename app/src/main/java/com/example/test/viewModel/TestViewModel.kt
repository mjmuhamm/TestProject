package com.example.test.viewModel

import android.util.Log
import androidx.compose.ui.geometry.Rect
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.test.model.TestResponse
import com.example.test.repository.TestRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.contracts.Returns

@HiltViewModel
class TestViewModel @Inject constructor(private val repository: TestRepository) : ViewModel() {

    private val _state = MutableStateFlow(TestResponse())
    var state = _state.asStateFlow()

    init {
        getInfo()
    }

    fun getInfo() {

        viewModelScope.launch {
            try {
                val result = repository.getInfo()
                _state.value = result
                Result.success(state)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
}