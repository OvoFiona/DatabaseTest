package com.example.lesson9.ui
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.lesson9.database.Student
import com.example.lesson9.database.StudentDao
import com.example.lesson9.database.StudentDatabase
import com.example.lesson9.databinding.ActivityMainBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.text.clear

class MainActivity: AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    // 1. room objects
    private lateinit var database: StudentDatabase
    private lateinit var dao: StudentDao
    private lateinit var studentListView: ListView
    private lateinit var studentAdapter: ArrayAdapter<String>
    private val studentList = mutableListOf<String>()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // binding object intialization
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 2. Initialize Room objects
        database = StudentDatabase.getDatabase(this)
        dao = database.studentDao()

        // 3. Use Room objects to perform DB operations
        binding.btnAddStudent.setOnClickListener {
            val id = binding.etStudentNumber.text.toString()
            val name = binding.etStudentName.text.toString()
            val course = binding.etStudentCourse.text.toString()
            

            if (id.isNotEmpty() && name.isNotEmpty() && course.isNotEmpty()){
                // 3.1 build student object (data)
                val student = Student(id.toInt(), name, course)
                // 3.2 execute query using Dao object

                // coroutine
                lifecycleScope.launch{
                    withContext(Dispatchers.IO){
                        dao.insertStudent(student)
                    }
                }

                binding.tvStudents.text = "Student Added Successfully"
                clearFields()
            }else{
                binding.tvStudents.text = "Please fill in all the fields"
            }
        }

        binding.btnViewStudents.setOnClickListener {

            lifecycleScope.launch {
                val students =  withContext(Dispatchers.IO){
                    dao.getAllStudents()
                }

                if (students.isNotEmpty()){
                    val builder = StringBuilder()
                    for (s in students){
                        builder.append("${s.studentId} - ${s.studentName} - ${s.studentCourse}\n")
                    }
                    binding.tvStudents.text = builder.toString()
                }else{
                    binding.tvStudents.text = "No students found"
                }
            }
        }
    }

    private fun clearFields() {
        binding.etStudentNumber.text.clear()
        binding.etStudentName.text.clear()
        binding.etStudentCourse.text.clear()
    }
}