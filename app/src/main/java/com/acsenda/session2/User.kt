package com.acsenda.session2

// This class is now designed to handle both data entry and user list responses.
data class User(
    val id: String? = null,      // The ID received from the server (nullable)
    val username: String,
    val password: String?,    // Sent during registration, but not received in user lists
    val email: String,
    val dob: String
)
