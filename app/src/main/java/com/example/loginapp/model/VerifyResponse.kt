package com.example.loginapp.model

data class VerifyResponse(
    val Success: Boolean,
    val Message: String,
    val Data: List<AgentData>
)
