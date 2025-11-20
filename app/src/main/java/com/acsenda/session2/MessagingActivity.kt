package com.acsenda.session2

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MessagingActivity : AppCompatActivity() {

    private lateinit var channelsRecyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_messaging)

        channelsRecyclerView = findViewById(R.id.channelsRecyclerView)
        channelsRecyclerView.layoutManager = LinearLayoutManager(this)


        }
    }
