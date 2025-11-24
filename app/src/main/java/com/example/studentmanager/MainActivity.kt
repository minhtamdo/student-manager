package com.example.studentmanager

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*

class MainActivity : AppCompatActivity() {

    private lateinit var edtMSSV: EditText
    private lateinit var edtHoTen: EditText
    private lateinit var btnAdd: Button
    private lateinit var btnUpdate: Button
    private lateinit var listView: ListView

    private lateinit var adapter: StudentAdapter
    private val students = ArrayList<Student>()
    private var selectedIndex = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        edtMSSV = findViewById(R.id.edtMSSV)
        edtHoTen = findViewById(R.id.edtHoTen)
        btnAdd = findViewById(R.id.btnAdd)
        btnUpdate = findViewById(R.id.btnUpdate)
        listView = findViewById(R.id.listView)

        adapter = StudentAdapter(this, students) { position ->
            // xóa phần tử
            students.removeAt(position)
            // reset selection nếu cần
            if (selectedIndex == position) {
                selectedIndex = -1
                edtMSSV.setText("")
                edtHoTen.setText("")
            } else if (selectedIndex > position) {
                selectedIndex--
            }
            adapter.notifyDataSetChanged()
        }

        listView.adapter = adapter

        btnAdd.setOnClickListener {
            val mssv = edtMSSV.text.toString().trim()
            val name = edtHoTen.text.toString().trim()

            if (mssv.isEmpty() || name.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập MSSV và Họ tên", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // thêm mới
            students.add(Student(mssv, name))
            adapter.notifyDataSetChanged()
            // clear form
            edtMSSV.setText("")
            edtHoTen.setText("")
            // reset selection
            selectedIndex = -1
        }

        // khi click item -> load lên form
        listView.setOnItemClickListener { _, _, position, _ ->
            selectedIndex = position
            val s = students[position]
            edtMSSV.setText(s.mssv)
            edtHoTen.setText(s.name)
        }

        btnUpdate.setOnClickListener {
            if (selectedIndex == -1) {
                Toast.makeText(this, "Chọn một sinh viên để cập nhật", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val mssv = edtMSSV.text.toString().trim()
            val name = edtHoTen.text.toString().trim()
            if (mssv.isEmpty() || name.isEmpty()) {
                Toast.makeText(this, "MSSV và Họ tên không được để trống", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val s = students[selectedIndex]
            s.mssv = mssv
            s.name = name
            adapter.notifyDataSetChanged()
            // optional: clear selection
            selectedIndex = -1
            edtMSSV.setText("")
            edtHoTen.setText("")
            Toast.makeText(this, "Cập nhật thành công", Toast.LENGTH_SHORT).show()
        }
    }
}
