package com.acsenda.session2

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class LoginActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var chatroomAdapter: ChatroomAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        recyclerView = findViewById(R.id.your_recycler_view_id)
        chatroomAdapter = ChatroomAdapter(mutableListOf())

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = chatroomAdapter

        if (TokenManager.token == null) {
            // Redirect to login screen
            // Don't even try to open the chatrooms
            Toast.makeText(this, "Please login to continue", Toast.LENGTH_SHORT).show()
        } else {
            // Proceed to open chatrooms
            fetchChatrooms()
        }
    }

    private fun fetchChatrooms() {
        val call = RetrofitClient.instance.getChatroomList("Bearer " + TokenManager.token!!)

        call.enqueue(object : Callback<List<Chatroom>> {
            override fun onResponse(call: Call<List<Chatroom>>, response: Response<List<Chatroom>>) {
                if (response.isSuccessful) {
                    val chatroomList = response.body()
                    if (chatroomList != null && chatroomList.isNotEmpty()) {
                        // This is the success path!
                        Log.d("ChatroomActivity", "Successfully fetched ${chatroomList.size} chatrooms.")
                        // TODO: Update your RecyclerView adapter with this list
                        chatroomAdapter.updateChatrooms(chatroomList)
                    } else {
                        // API returned a success code, but the list is empty or null
                        Log.w("ChatroomActivity", "API call successful, but chatroom list is empty or null.")
                        Toast.makeText(this@LoginActivity, "No chatrooms available.", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    // The API returned an error (e.g., 401 Unauthorized, 404 Not Found)
                    Log.e("ChatroomActivity", "API Error Response: ${response.errorBody()?.string()}")
                    Toast.makeText(this@LoginActivity, "Error: ${response.code()}", Toast.LENGTH_LONG).show()
                }
            }

            override fun onFailure(call: Call<List<Chatroom>>, t: Throwable) {
                // The network request itself failed (e.g., no internet, DNS issue)
                Log.e("ChatroomActivity", "Network call failed.", t)
                Toast.makeText(this@LoginActivity, "Network failure. Check connection.", Toast.LENGTH_LONG).show()
            }
        })
    }
}
