package com.example.testcimb.data.network


import com.example.testcimb.data.models.UserModel
import retrofit2.Response
import retrofit2.http.GET

interface ApiService {
    @GET("users")
    suspend fun getUsers(): Response<List<UserModel>>
}