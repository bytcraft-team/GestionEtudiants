package com.example.efm_interface

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import kotlin.contracts.contract

class StudentAdapter( var students : MutableList<Student>)
    : RecyclerView.Adapter<StudentAdapter.StudentViewHolder>(){
    class StudentViewHolder(itemView : View) : RecyclerView.ViewHolder(itemView){
        val nom : TextView = itemView.findViewById(R.id.tvNom)
        val prenom : TextView = itemView.findViewById(R.id.tvPrenom)

        val age : TextView = itemView.findViewById(R.id.tvAge)
        val filiere : TextView = itemView.findViewById(R.id.tvFiliere)

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StudentViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_student , parent , false)

        return StudentViewHolder(view)
    }

    override fun onBindViewHolder(holder: StudentViewHolder, position: Int) {
        val student = students[position]
        holder.nom.text = student.nom
        holder.prenom.text = student.prenom
        holder.age.text = student.age.toString()
        holder.filiere.text = student.filiere

        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, ActivityDetails::class.java)
            intent.putExtra("nom" , student.nom)
            intent.putExtra("prenom" , student.prenom)
            intent.putExtra("age" , student.age)
            intent.putExtra("filiere",student.filiere)
         context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return students.size
    }
}