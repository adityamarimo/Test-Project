package com.example.testcimb.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.testcimb.data.models.UserModel
import com.example.testcimb.data.network.RetrofitClient
import com.example.testcimb.data.repository.UserRepository
import com.example.testcimb.util.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class UserViewModel : ViewModel() {

    private val repository = UserRepository(RetrofitClient.apiService)

    private val _uiState = MutableStateFlow<UiState<List<UserModel>>>(UiState.Loading)
    val uiState: StateFlow<UiState<List<UserModel>>> = _uiState.asStateFlow()

    init {
        loadUsers()
    }

    private fun loadUsers() {
        viewModelScope.launch {
            repository.getUsers().collect { state ->
                _uiState.value = state
            }
        }
    }

    fun retryLoadUsers() {
        loadUsers()
    }
}