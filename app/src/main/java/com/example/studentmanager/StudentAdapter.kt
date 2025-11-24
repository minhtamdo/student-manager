package com.example.studentmanager

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView

class StudentAdapter(
    private val context: Context,
    private val list: ArrayList<Student>,
    private val onDelete: (Int) -> Unit
) : BaseAdapter() {

    override fun getCount(): Int = list.size

    override fun getItem(position: Int): Any = list[position]

    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_student, parent, false)

        val txtName = view.findViewById<TextView>(R.id.txtName)
        val txtMssv = view.findViewById<TextView>(R.id.txtMSSV)
        val btnDelete = view.findViewById<ImageView>(R.id.btnDelete)

        val s = list[position]
        txtName.text = s.name
        txtMssv.text = s.mssv

        btnDelete.setOnClickListener {
            onDelete(position)
        }

        return view
    }
}
