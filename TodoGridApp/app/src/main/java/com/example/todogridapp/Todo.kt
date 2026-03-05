package com.example.todogridapp

data class Todo(
    val task: String,
    var isDone: Boolean = false
)