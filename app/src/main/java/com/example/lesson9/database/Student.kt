package com.example.lesson9.database

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity (tableName = "Students")
data class  Student(
    @PrimaryKey @ColumnInfo(name = "student_id") val studentId:  Int,
    @ColumnInfo(name = "student_name")val studentName: String,
    @ColumnInfo(name = "student_course")val studentCourse: String
)

