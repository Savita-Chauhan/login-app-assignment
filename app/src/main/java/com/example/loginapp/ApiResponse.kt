package com.example.loginapp

import com.example.loginapp.model.AgentResponse

data class ApiResponse(
    val Success: Boolean,
    val Message: String,
    val Data: List<AgentResponse>
)
