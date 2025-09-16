package com.example.testcimb.data.repository

import com.example.testcimb.data.models.UserModel
import com.example.testcimb.data.network.ApiService
import com.example.testcimb.util.UiState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class UserRepository(private val apiService: ApiService) {

    fun getUsers(): Flow<UiState<List<UserModel>>> = flow {
        emit(UiState.Loading)
        try {
            val response = apiService.getUsers()
            if (response.isSuccessful && response.body() != null) {
                emit(UiState.Success(response.body()!!))
            } else {
                emit(UiState.Error("Failed to load users: ${response.message()}"))
            }
        } catch (e: Exception) {
            emit(UiState.Error("Network error: ${e.localizedMessage ?: "Unknown error"}"))
        }
    }
}