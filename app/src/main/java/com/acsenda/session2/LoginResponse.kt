package com.acsenda.session2

import com.google.gson.annotations.SerializedName

data class LoginResponse(
    @SerializedName("statusCode")
    val statusCode: Int,

    @SerializedName("body")
    val body: String

)

