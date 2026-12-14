package com.example.sqlitedemo.db

import android.content.ContentValues
import android.content.Context
import com.example.sqlitedemo.model.Student

class StudentDAO(context: Context) {
    private val dbHelper = MyDatabaseHelper(context)

    fun insertStudent(nim: String, name: String, age: Int): Long {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(MyDatabaseHelper.COLUMN_NIM, nim)
            put(MyDatabaseHelper.COLUMN_NAME, name)
            put(MyDatabaseHelper.COLUMN_AGE, age)
        }
        return db.insert(MyDatabaseHelper.TABLE_NAME, null, values)
    }

    fun searchStudents(keyword: String): List<Student> {
        val students = mutableListOf<Student>()
        val db = dbHelper.readableDatabase
        val like = "%$keyword%"
        val cursor = db.query(
            MyDatabaseHelper.TABLE_NAME,
            null,
            "${MyDatabaseHelper.COLUMN_NAME} LIKE ? OR ${MyDatabaseHelper.COLUMN_NIM} LIKE ?",
            arrayOf(like, like),
            null, null, "${MyDatabaseHelper.COLUMN_ID} DESC"
        )
        with(cursor) {
            while (moveToNext()) {
                students.add(
                    Student(
                        getInt(getColumnIndexOrThrow(MyDatabaseHelper.COLUMN_ID)),
                        getString(getColumnIndexOrThrow(MyDatabaseHelper.COLUMN_NIM)),
                        getString(getColumnIndexOrThrow(MyDatabaseHelper.COLUMN_NAME)),
                        getInt(getColumnIndexOrThrow(MyDatabaseHelper.COLUMN_AGE))
                    )
                )
            }
        }
        cursor.close()
        return students
    }

    fun updateStudent(id: Int, nim: String, name: String, age: Int): Int {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(MyDatabaseHelper.COLUMN_NIM, nim)
            put(MyDatabaseHelper.COLUMN_NAME, name)
            put(MyDatabaseHelper.COLUMN_AGE, age)
        }
        return db.update(MyDatabaseHelper.TABLE_NAME, values, "${MyDatabaseHelper.COLUMN_ID}=?", arrayOf(id.toString()))
    }

    fun deleteStudent(id: Int): Int {
        val db = dbHelper.writableDatabase
        return db.delete(MyDatabaseHelper.TABLE_NAME, "${MyDatabaseHelper.COLUMN_ID}=?", arrayOf(id.toString()))
    }
}
