package com.acsenda.session2

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.Calendar

class UserEntryActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_user_entry)

        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etDob = findViewById<EditText>(R.id.etDob)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)
        val backButton = findViewById<Button>(R.id.btnGoBack)

        etDob.setOnClickListener {
            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            val datePickerDialog = DatePickerDialog(
                this,
                { _, selectedYear, selectedMonth, selectedDay ->
                    val selectedDate = "${selectedMonth + 1}/$selectedDay/$selectedYear"
                    etDob.setText(selectedDate)
                },
                year,
                month,
                day
            )
            datePickerDialog.show()
        }

        btnSubmit.setOnClickListener {
            val user = User(
                username = etUsername.text.toString(),
                password = etPassword.text.toString(),
                email = etEmail.text.toString(),
                dob = etDob.text.toString()
            )
            val postUrl = "https://o6vbdwhkye.execute-api.us-east-1.amazonaws.com/Echo_Link_Stage/Register"
            RetrofitClient.instance.createUser(user).enqueue(object : Callback<RegistrationResponse> {
                override fun onResponse(call: Call<RegistrationResponse>, response: Response<RegistrationResponse>) {
                    val registrationResponse = response.body()
                    if (response.isSuccessful && registrationResponse != null && !registrationResponse.body.contains("Registration failed")) {
                        Toast.makeText(applicationContext, "User Created Successfully", Toast.LENGTH_SHORT).show()

                        finish()
                    } else {
                        val errorMessage = registrationResponse?.body ?: "Failed to create user: ${response.code()}"
                        Toast.makeText(applicationContext, errorMessage, Toast.LENGTH_LONG).show()
                    }
                }

                override fun onFailure(call: Call<RegistrationResponse>, t: Throwable) {
                    Toast.makeText(applicationContext, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
                }
            })
        }

        backButton.setOnClickListener {
            finish()
        }
    }
}
