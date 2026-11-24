package com.example.pz7_galli_pr25107.data.dto

import com.google.gson.annotations.SerializedName


data class AuthRequest(
    @SerializedName("email") val email: String,
    @SerializedName("password") val password: String,
    @SerializedName("name") val name: String? = null
)


data class AuthResponse(
    @SerializedName("token") val token: String,
    @SerializedName("user_id") val userId: String
)


data class GameRequest(
    @SerializedName("title") val title: String,
    @SerializedName("date") val date: String,
    @SerializedName("time") val time: String,
    @SerializedName("format") val format: String
)


data class GameResponse(
    @SerializedName("id") val id: String,
    @SerializedName("title") val title: String,
    @SerializedName("date") val date: String,
    @SerializedName("time") val time: String,
    @SerializedName("format") val format: String,
    @SerializedName("participants") val participants: Int = 0
)
