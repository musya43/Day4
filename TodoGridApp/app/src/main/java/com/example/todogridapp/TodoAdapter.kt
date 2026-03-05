package com.example.todogridapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.DiffUtil

class TodoAdapter(private var todoList: MutableList<Todo>) :
    RecyclerView.Adapter<TodoAdapter.TodoViewHolder>() {

    class TodoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val tvTodo: TextView = itemView.findViewById(R.id.tvTodo)
        val checkTodo: CheckBox = itemView.findViewById(R.id.checkTodo)

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TodoViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_todo, parent, false)

        return TodoViewHolder(view)
    }

    override fun onBindViewHolder(holder: TodoViewHolder, position: Int) {

        val todo = todoList[position]

        holder.tvTodo.text = todo.task
        holder.checkTodo.isChecked = todo.isDone

        holder.itemView.setOnClickListener {

            todo.isDone = !todo.isDone
            notifyItemChanged(position)

        }
    }

    override fun getItemCount(): Int {
        return todoList.size
    }

    fun updateList(newList: MutableList<Todo>) {

        val diffResult = DiffUtil.calculateDiff(TodoDiffCallback(todoList, newList))

        todoList = newList

        diffResult.dispatchUpdatesTo(this)
    }
}