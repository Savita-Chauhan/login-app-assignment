package com.example.loginapp

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "agent_table")
data class Agent(
    @PrimaryKey val mobile: String,
    val message: String
)
