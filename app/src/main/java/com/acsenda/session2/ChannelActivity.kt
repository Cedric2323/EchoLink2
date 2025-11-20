package com.acsenda.session2

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.MediaController
import android.widget.TextView
import android.widget.Toast
import android.widget.VideoView
import androidx.appcompat.app.AppCompatActivity

class ChannelActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_channel)

        val greetingTextView = findViewById<TextView>(R.id.greetingTextView)
        val username = intent.getStringExtra("USERNAME") ?: "User"
        val userHash = intent.getStringExtra("USER_HASH")

        greetingTextView.text = "Hello $username, Welcome to EchoLink. Get started now."

        val videoView = findViewById<VideoView>(R.id.videoView)
        val generalButton = findViewById<Button>(R.id.generalButton)
        val secondaryButton = findViewById<Button>(R.id.secondaryButton)
        val misChatButton = findViewById<Button>(R.id.misChatButton)
        val logoutButton = findViewById<Button>(R.id.logoutButton)

        //Embed the AWS video
        val videoUrl = ""
        val videoUri = Uri.parse(videoUrl)  //Need a working link from AWS to unred

        videoView.setVideoURI(videoUri)
        val mediaController = MediaController(this)
        mediaController.setAnchorView(videoView)
        videoView.setMediaController(mediaController)

        videoView.setOnPreparedListener { mediaPlayer ->
            mediaPlayer.start()
        }

        generalButton.setOnClickListener {
            val intent = Intent(this, MessagingActivity::class.java)
            intent.putExtra("USER_HASH", userHash)
            intent.putExtra("CHANNEL_NAME", "General")
            startActivity(intent)
        }

        secondaryButton.setOnClickListener {
            val intent = Intent(this, MessagingActivity::class.java)
            intent.putExtra("USER_HASH", userHash)
            intent.putExtra("CHANNEL_NAME", "Secondary")
            startActivity(intent)
        }

        misChatButton.setOnClickListener {
            val intent = Intent(this, MessagingActivity::class.java)
            intent.putExtra("USER_HASH", userHash)
            intent.putExtra("CHANNEL_NAME", "MIS Chat")
            startActivity(intent)
        }

        // Set click listener for the logout button
        logoutButton.setOnClickListener {
            // Optional: Clear any saved user session data or token here
            // TokenManager.token = null

            val intent = Intent(this, MainActivity::class.java)
            // These flags clear the activity stack and start a new task
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            Toast.makeText(this, "You have been logged out.", Toast.LENGTH_SHORT).show()
        }
    }
}
