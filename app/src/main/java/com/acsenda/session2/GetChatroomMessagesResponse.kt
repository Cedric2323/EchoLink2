package com.acsenda.session2

import com.google.gson.annotations.JsonAdapter

data class GetChatroomMessagesResponse(
    @JsonAdapter(MessageListDeserializer::class)
    val body: List<Message>
)