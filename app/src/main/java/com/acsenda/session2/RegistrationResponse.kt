package com.acsenda.session2

import com.google.gson.annotations.SerializedName

// This class represents the JSON response from the server when creating a user.
data class RegistrationResponse(
    @SerializedName("statusCode")
    val statusCode: Int,

    @SerializedName("body")
    val body: String
)
