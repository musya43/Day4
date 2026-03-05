package com.example.todolistapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val todos = mutableListOf<TodoItem>()
    private lateinit var adapter: TodoAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etTask = findViewById<EditText>(R.id.etTask)
        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val lvTodo = findViewById<ListView>(R.id.lvTodo)

        // Adapter
        adapter = TodoAdapter(todos)
        lvTodo.adapter = adapter

        // Tambah tugas
        btnAdd.setOnClickListener {
            val text = etTask.text.toString().trim()
            if (text.isEmpty()) {
                Toast.makeText(this, "Masukkan tugas dulu!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            todos.add(TodoItem(title = text, isDone = false))
            adapter.notifyDataSetChanged()
            etTask.text.clear()
        }

        // Klik item: toggle selesai/belum (coret)
        lvTodo.setOnItemClickListener { _, _, position, _ ->
            val item = todos[position]
            item.isDone = !item.isDone
            adapter.notifyDataSetChanged()
        }

        // Long click: hapus tugas
        lvTodo.setOnItemLongClickListener { _, _, position, _ ->
            val item = todos[position]

            AlertDialog.Builder(this)
                .setTitle("Hapus tugas?")
                .setMessage("Yakin hapus: ${item.title}?")
                .setPositiveButton("Hapus") { _, _ ->
                    todos.removeAt(position)
                    adapter.notifyDataSetChanged()
                }
                .setNegativeButton("Batal", null)
                .show()

            true
        }
    }
}