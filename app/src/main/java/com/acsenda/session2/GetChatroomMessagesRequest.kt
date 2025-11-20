package com.acsenda.session2

data class GetChatroomMessagesRequest(
    val hash: String,
    val chatroom_uid: String
)