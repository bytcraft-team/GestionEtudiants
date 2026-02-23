package com.example.efm_interface

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.time.format.TextStyle

class ActivityDetails : AppCompatActivity() {
    lateinit var tvNom : TextView
    lateinit var tvPrenom : TextView
    lateinit var tvAge : TextView
    lateinit var tvFiliere : TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_details)

        tvNom = findViewById(R.id.nom)
        tvPrenom = findViewById(R.id.prenom)
        tvAge = findViewById(R.id.age)
        tvFiliere = findViewById(R.id.filiere)

        val nom = intent.getStringExtra("nom")
        val prenom = intent.getStringExtra("prenom")
        val age = intent.getIntExtra("age" , 0)
        val filiere = intent.getStringExtra("filiere")

        tvNom.text = nom
        tvPrenom.text = prenom
        tvAge.text = age.toString()
        tvFiliere.text = filiere


    }
}