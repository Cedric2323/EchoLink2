package com.acsenda.session2

import com.google.gson.annotations.SerializedName

data class Message(
    @SerializedName("message_content") val content: String,
    @SerializedName("message_sender") val sender: String,
    @SerializedName("message_timestamp") val timestamp: String
)