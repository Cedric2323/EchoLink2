package com.acsenda.session2

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.launch

class ChatroomActivity : AppCompatActivity() {

    private lateinit var messagesRecyclerView: RecyclerView
    private lateinit var messageEditText: EditText
    private lateinit var sendMessageButton: Button
    private lateinit var messageAdapter: MessageAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chatroom)

        messagesRecyclerView = findViewById(R.id.messagesRecyclerView)
        messageEditText = findViewById(R.id.messageEditText)
        sendMessageButton = findViewById(R.id.sendMessageButton)

        messagesRecyclerView.layoutManager = LinearLayoutManager(this)
        messageAdapter = MessageAdapter(emptyList())
        messagesRecyclerView.adapter = messageAdapter

        val chatroomUid = intent.getStringExtra("CHATROOM_UID")

        if (chatroomUid == null) {
            Toast.makeText(this, "Chatroom not found", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        val token = TokenManager.token
        if (token == null) {
            Toast.makeText(this, "Authentication token not found. Please log in again.", Toast.LENGTH_LONG).show()
            finish()
            return
        }

        lifecycleScope.launch {
            try {
                val request = GetChatroomMessagesRequest(hash = "", chatroom_uid = chatroomUid) // Hash is no longer needed
                val response = ApiClient.apiService.getChatroomMessages("Bearer $token", request)
                messageAdapter.updateMessages(response.body)
                if (messageAdapter.itemCount > 0) {
                    messagesRecyclerView.scrollToPosition(messageAdapter.itemCount - 1)
                }
            } catch (e: Exception) {
                Toast.makeText(this@ChatroomActivity, "Failed to fetch messages: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }

        sendMessageButton.setOnClickListener {
            // TODO: Implement send message functionality
        }
    }
}