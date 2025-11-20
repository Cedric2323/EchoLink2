package com.acsenda.session2

import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST

interface ApiService {

    @POST("GetChatroomMessages")
    suspend fun getChatroomMessages(@Header("Authorization") token: String, @Body request: GetChatroomMessagesRequest): GetChatroomMessagesResponse

    @POST("Login")
    fun login(@Body request: LoginRequest): Call<LoginResponse>

    @POST("Register")
    fun createUser(@Body user: User): Call<RegistrationResponse>

    @POST("GetChatroomList")
    fun getChatroomList(@Header("Authorization") token: String): Call<List<Chatroom>>

}
