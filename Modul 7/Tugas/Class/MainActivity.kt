package com.example.sqlitedemo

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.sqlitedemo.adapter.StudentAdapter
import com.example.sqlitedemo.db.StudentDAO
import com.example.sqlitedemo.model.Student

class MainActivity : AppCompatActivity() {
    private lateinit var studentDAO: StudentDAO
    private lateinit var adapter: StudentAdapter
    private lateinit var tvTotal: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tugas)

        studentDAO = StudentDAO(this)
        val etNim = findViewById<EditText>(R.id.etNim)
        val etNama = findViewById<EditText>(R.id.etNama)
        val etUsia = findViewById<EditText>(R.id.etUsia)
        val etSearch = findViewById<EditText>(R.id.etSearch)
        val btnSimpan = findViewById<Button>(R.id.btnSimpan)
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        tvTotal = findViewById(R.id.tvTotalMahasiswa)

        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = StudentAdapter(
            mutableListOf(),
            onEdit = { student -> showEditDialog(student) },
            onDelete = { student -> confirmDelete(student) }
        )
        recyclerView.adapter = adapter
        refreshList("")

        btnSimpan.setOnClickListener {
            val nim = etNim.text.toString().trim()
            val nama = etNama.text.toString().trim()
            val usia = etUsia.text.toString().toIntOrNull() ?: 0
            if (nim.isEmpty() || nama.isEmpty() || usia <= 0) {
                Toast.makeText(this, "NIM, Nama, dan Usia valid wajib diisi", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            studentDAO.insertStudent(nim, nama, usia)
            etNim.text.clear(); etNama.text.clear(); etUsia.text.clear()
            refreshList(etSearch.text.toString())
            Toast.makeText(this, "Data tersimpan", Toast.LENGTH_SHORT).show()
        }

        etSearch.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) { refreshList(s?.toString() ?: "") }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }

    private fun refreshList(keyword: String) {
        val data = studentDAO.searchStudents(keyword)
        adapter.updateData(data)
        tvTotal.text = "Total Mahasiswa: ${data.size}"
    }

    private fun showEditDialog(student: Student) {
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(50, 40, 50, 10)
        }
        val etNim = EditText(this).apply { setText(student.nim); hint = "NIM" }
        val etNama = EditText(this).apply { setText(student.name); hint = "Nama" }
        val etUsia = EditText(this).apply {
            setText(student.age.toString()); hint = "Usia"
            inputType = android.text.InputType.TYPE_CLASS_NUMBER
        }
        layout.addView(etNim); layout.addView(etNama); layout.addView(etUsia)

        AlertDialog.Builder(this)
            .setTitle("Edit Mahasiswa")
            .setView(layout)
            .setPositiveButton("Simpan") { _, _ ->
                val nimBaru = etNim.text.toString().trim()
                val namaBaru = etNama.text.toString().trim()
                val usiaBaru = etUsia.text.toString().toIntOrNull() ?: 0
                if (nimBaru.isNotEmpty() && namaBaru.isNotEmpty() && usiaBaru > 0) {
                    studentDAO.updateStudent(student.id, nimBaru, namaBaru, usiaBaru)
                    refreshList("")
                    Toast.makeText(this, "Data diperbarui", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun confirmDelete(student: Student) {
        AlertDialog.Builder(this)
            .setTitle("Hapus Mahasiswa")
            .setMessage("Yakin ingin menghapus ${student.name}?")
            .setPositiveButton("Ya") { _, _ ->
                studentDAO.deleteStudent(student.id)
                refreshList("")
                Toast.makeText(this, "Data dihapus", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Batal", null)
            .show()
    }
}
