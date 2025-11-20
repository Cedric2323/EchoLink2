package com.acsenda.session2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val usernameEditText = findViewById<EditText>(R.id.Username)
        val passwordEditText = findViewById<EditText>(R.id.Password)
        val loginButton = findViewById<Button>(R.id.buttonLogin)
        val registerButton = findViewById<Button>(R.id.buttonRegister)

        loginButton.setOnClickListener {
            val username = usernameEditText.text.toString().trim()
            val password = passwordEditText.text.toString().trim()

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please enter username and password", Toast.LENGTH_SHORT)
                    .show()
                return@setOnClickListener
            }

            val loginRequest = LoginRequest(username, password)

            // --- THIS IS THE FIX ---
            // Use ApiClient for the login call, as it does not have the auth interceptor.
            ApiClient.apiService.login(loginRequest).enqueue(object : Callback<LoginResponse> {
                override fun onResponse(
                    call: Call<LoginResponse>,
                    response: Response<LoginResponse>
                ) {
                    val loginResponse = response.body()

                    if (response.isSuccessful && loginResponse != null) {
                        val isLoginTrulySuccessful =
                            loginResponse.statusCode == 200 && !loginResponse.body.contains("failed", ignoreCase = true)

                        if (isLoginTrulySuccessful) {
                            Toast.makeText(
                                applicationContext,
                                "Login Successful!",
                                Toast.LENGTH_SHORT
                            ).show()

                            // Get the hash from the response body
                            val userHash = loginResponse.body

                            // Navigate to ChannelActivity, now with the user hash
                            val intent = Intent(this@MainActivity, ChannelActivity::class.java)
                            intent.putExtra("USERNAME", username)
                            intent.putExtra("USER_HASH", userHash)
                            startActivity(intent)
                            finish()
                        } else {
                            val errorMessage = loginResponse.body ?: "Invalid username or password"
                            Toast.makeText(
                                applicationContext,
                                "Login Failed: $errorMessage",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    } else {
                        Toast.makeText(
                            applicationContext,
                            "Login Failed: Invalid response from server.",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }

                override fun onFailure(call: Call<LoginResponse>, t: Throwable) {
                    Toast.makeText(
                        applicationContext,
                        "Network Error: ${t.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            })
        }

        registerButton.setOnClickListener {
            val intent = Intent(this, UserEntryActivity::class.java)
            startActivity(intent)
        }
    }
}