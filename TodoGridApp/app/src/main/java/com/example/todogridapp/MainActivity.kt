package com.example.todogridapp

import android.os.Bundle
import android.view.LayoutInflater
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var adapter: TodoAdapter
    private val todoList = mutableListOf<Todo>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView: RecyclerView = findViewById(R.id.recyclerViewTodo)
        val btnAdd: Button = findViewById(R.id.btnAdd)

        adapter = TodoAdapter(todoList)

        recyclerView.layoutManager = GridLayoutManager(this, 2)
        recyclerView.adapter = adapter

        btnAdd.setOnClickListener {
            showAddDialog()
        }
    }

    private fun showAddDialog() {

        val view = LayoutInflater.from(this).inflate(R.layout.dialog_add_task, null)
        val etTask = view.findViewById<EditText>(R.id.etTask)

        AlertDialog.Builder(this)
            .setTitle("Tambah Tugas")
            .setView(view)
            .setPositiveButton("Tambah") { _, _ ->

                val task = etTask.text.toString()

                if (task.isNotEmpty()) {

                    val newList = todoList.toMutableList()
                    newList.add(Todo(task))

                    adapter.updateList(newList)
                    todoList.clear()
                    todoList.addAll(newList)
                }
            }
            .setNegativeButton("Batal", null)
            .show()
    }
}