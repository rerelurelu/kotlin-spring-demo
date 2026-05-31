package com.example.demo.dto

import java.time.LocalDate

data class TaskRequest(
    val title: String,
    val description: String?,
    val status: String,
    val dueDate: LocalDate?,
    val userId: Long,
)