package com.example.efm_interface

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    lateinit var adapterStudent: StudentAdapter
    lateinit var recyclerView: RecyclerView
    lateinit var btnAjouter : Button
    companion object {
//        val students = mutableListOf(
//            Student("Ahmed", "Ali", "Web Full Stack"),
//            Student("Sara", "Khalid", "Application mobiles"),
//            Student("Youssef", "Omar", "Cyber Securitee"),
//            Student("Fatima", "Zahra", "Web Full Stack"),
//            Student("Mohamed", "Rachid", "Application mobiles"),
//            Student("Leila", "Samir", "Cyber Securitee"),
//            Student("Hassan", "Karim", "Web Full Stack"),
//            Student("Nadia", "Sami", "Application mobiles"),
//            Student("Salma", "Imane", "Cyber Securitee"),
//            Student("Anas", "Bilal", "Web Full Stack")
//        )

        val students = mutableListOf<Student>()
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerId)
        btnAjouter = findViewById(R.id.btnA)
        recyclerView.layoutManager = LinearLayoutManager(this)

        adapterStudent = StudentAdapter(students)
        recyclerView.adapter = adapterStudent
        itemTouchHelper.attachToRecyclerView(recyclerView)


        val nom = intent.getStringExtra("nom")
        val prenom = intent.getStringExtra("prenom")
        val age = intent.getIntExtra("age", -1)
        val filiere = intent.getStringExtra("filiere")

        if (!nom.isNullOrEmpty() && !prenom.isNullOrEmpty() && age != -1 && !filiere.isNullOrEmpty()) {
            students.add(Student(nom, prenom, age, filiere))
            adapterStudent.notifyItemInserted(students.size - 1)
        }



        btnAjouter.setOnClickListener {
            val intent = Intent(this, ActivityForm::class.java)
            startActivity(intent)

        }

    }
    val itemTouchHelper = ItemTouchHelper(object : ItemTouchHelper.SimpleCallback(
        0,
        ItemTouchHelper.LEFT  or ItemTouchHelper.RIGHT
    ){
        override fun onMove(
            recyclerView: RecyclerView,
            viewHolder: RecyclerView.ViewHolder,
            target: RecyclerView.ViewHolder
        ): Boolean {
            return false
        }

        override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction : Int){
            val position = viewHolder.adapterPosition

            if(direction == ItemTouchHelper.LEFT) {
                students.removeAt(position)
                adapterStudent.notifyItemRemoved(position)
                Toast.makeText(this@MainActivity, "Élément supprimé", Toast.LENGTH_SHORT)
                    .show()
            }

            if(direction == ItemTouchHelper.RIGHT){
                val intent = Intent(parent, ActivityUpdate::class.java)
                startActivity(intent)
            }
        }
    })


}