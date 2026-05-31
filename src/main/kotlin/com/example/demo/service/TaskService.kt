package com.example.demo.service

import com.example.demo.dto.TaskRequest
import com.example.demo.dto.TaskResponse
import com.example.demo.model.Task
import com.example.demo.model.toResponse
import com.example.demo.repository.TaskRepository
import com.example.demo.repository.UserRepository
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service

@Service
class TaskService(
    private val taskRepository: TaskRepository,
    private val userRepository: UserRepository,
) {
    fun findAll(): List<TaskResponse> = taskRepository.findAll().map { it.toResponse() }

    fun findById(id: Long): TaskResponse? = taskRepository.findByIdOrNull(id)?.toResponse()

    fun create(request: TaskRequest): TaskResponse {
        val user = userRepository.findByIdOrNull(request.userId)
            ?: throw NoSuchElementException("User not found: ${request.userId}")
        val task = Task(
            user = user,
            title = request.title,
            description = request.description,
            status = request.status,
            dueDate = request.dueDate,
        )
        return taskRepository.save(task).toResponse()
    }

    fun update(id: Long, request: TaskRequest): TaskResponse? {
        val task = taskRepository.findByIdOrNull(id) ?: return null
        val user = userRepository.findByIdOrNull(request.userId)
            ?: throw NoSuchElementException("User not found: ${request.userId}")
        task.title = request.title
        task.description = request.description
        task.status = request.status
        task.dueDate = request.dueDate
        task.user = user
        return taskRepository.save(task).toResponse()
    }

    fun delete(id: Long) = taskRepository.deleteById(id)
}
