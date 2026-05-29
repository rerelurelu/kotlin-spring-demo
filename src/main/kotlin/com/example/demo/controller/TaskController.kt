package com.example.demo.controller

import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/tasks")
class TaskController {

    @GetMapping
    fun getTasks(): List<Any> = emptyList()

    @GetMapping("/{id}")
    fun getTask(@PathVariable id: Long): Any = TODO()

    @PostMapping()
    fun createTask(): Any = TODO()

    @PutMapping("/{id}")
    fun updateTask(@PathVariable id: Long): Any = TODO()

    @DeleteMapping("/{id}")
    fun deleteTask(@PathVariable id: Long): Any = TODO()
}