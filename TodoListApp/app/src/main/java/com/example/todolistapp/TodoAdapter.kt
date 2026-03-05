package com.example.todolistapp

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView

class TodoAdapter(
    private val items: MutableList<TodoItem>
) : BaseAdapter() {

    override fun getCount(): Int = items.size
    override fun getItem(position: Int): TodoItem = items[position]
    override fun getItemId(position: Int): Long = position.toLong()

    private class ViewHolder(val tvTask: TextView)

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view: View
        val holder: ViewHolder

        if (convertView == null) {
            view = LayoutInflater.from(parent.context).inflate(R.layout.item_todo, parent, false)
            holder = ViewHolder(view.findViewById(R.id.tvTask))
            view.tag = holder
        } else {
            view = convertView
            holder = view.tag as ViewHolder
        }

        val item = getItem(position)
        holder.tvTask.text = item.title

        // Coret teks jika selesai
        holder.tvTask.paintFlags = if (item.isDone) {
            holder.tvTask.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
        } else {
            holder.tvTask.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
        }

        return view
    }
}