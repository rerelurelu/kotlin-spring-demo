package com.example.demo.dto

import java.time.LocalDate
import java.time.OffsetDateTime

data class TaskResponse(
    val id: Long,
    val title: String,
    val description: String?,
    val status: String,
    val dueDate: LocalDate?,
    val userId: Long,
    val createdAt: OffsetDateTime,
    val updatedAt: OffsetDateTime,
)
