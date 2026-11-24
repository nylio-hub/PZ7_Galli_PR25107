package com.example.pz7_galli_pr25107.domain.model


data class Credentials(val email: String, val password: String)


data class RegistrationData(
    val email: String,
    val password: String,
    val name: String = ""
)


data class AuthSession(val token: String, val userId: String)


data class Game(
    val id: String,
    val title: String,
    val date: String,
    val time: String,
    val format: String,
    val participants: Int = 0
)


data class NewGame(
    val title: String,
    val date: String,
    val time: String,
    val format: String
)
