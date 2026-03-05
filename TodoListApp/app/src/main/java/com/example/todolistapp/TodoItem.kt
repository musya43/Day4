package com.example.todolistapp

data class TodoItem(
    val title: String,
    var isDone: Boolean = false
)