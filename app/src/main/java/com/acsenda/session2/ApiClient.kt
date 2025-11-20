package com.acsenda.session2

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiClient {

    // The BASE_URL MUST end with a forward slash (/).
    private const val BASE_URL = "https://o6vbdwhkye.execute-api.us-east-1.amazonaws.com/Echo_Link_Stage/"

    val apiService: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL) // This is now the single source of truth for the base URL.
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}