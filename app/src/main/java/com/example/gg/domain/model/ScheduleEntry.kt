package com.example.gg.domain.model

data class ScheduleEntry(
    val id: Long,
    val date: String,
    val shiftStart: String,
    val shiftEnd: String,
    val role: String
)
