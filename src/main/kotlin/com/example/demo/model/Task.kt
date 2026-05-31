package com.example.demo.model

import com.example.demo.dto.TaskResponse
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import org.hibernate.annotations.ColumnDefault
import org.hibernate.annotations.OnDelete
import org.hibernate.annotations.OnDeleteAction
import java.time.LocalDate
import java.time.OffsetDateTime

@Entity
@Table(name = "tasks")
class Task(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    var id: Long = 0L,

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "user_id", nullable = false)
    var user: User? = null,

    @Column(name = "title", nullable = false)
    var title: String = "",

    @Column(name = "description", length = Integer.MAX_VALUE)
    var description: String? = null,

    @Column(name = "due_date")
    var dueDate: LocalDate? = null,

    @ColumnDefault("now()")
    @Column(name = "created_at", nullable = false)
    var createdAt: OffsetDateTime = OffsetDateTime.now(),

    @ColumnDefault("now()")
    @Column(name = "updated_at", nullable = false)
    var updatedAt: OffsetDateTime = OffsetDateTime.now(),

    @ColumnDefault("'TODO'")
    @Column(name = "status", nullable = false, length = 20)
    var status: String = "TODO",
)

fun Task.toResponse() = TaskResponse(
    id = id,
    title = title,
    description = description,
    status = status,
    dueDate = dueDate,
    userId = user?.id ?: 0L,
    createdAt = createdAt,
    updatedAt = updatedAt,
)
