package com.example.efm_interface

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SwitchCompat

class ActivityForm : AppCompatActivity() {

    lateinit var etNom : EditText
    lateinit var etPrenom : EditText
    lateinit var etAge : EditText
    lateinit var etGenre : RadioGroup
    lateinit var etFemme : RadioButton
    lateinit var etHomme : RadioButton
    lateinit var idWeb : CheckBox
    lateinit var idApp : CheckBox
    lateinit var idCs : CheckBox
    lateinit var spinnerId : Spinner

    lateinit var switchId : SwitchCompat
    lateinit var result: TextView
    lateinit var btnAdd : Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_form)

        etNom = findViewById(R.id.Nom)
        etPrenom = findViewById(R.id.Prenom)
        etAge = findViewById(R.id.age)
        etGenre = findViewById(R.id.Genre)
        etFemme = findViewById(R.id.female)
        etHomme = findViewById(R.id.male)
        idWeb = findViewById(R.id.webId)
        idApp = findViewById(R.id.appId)
        idCs = findViewById(R.id.cyberId)
        spinnerId = findViewById(R.id.spinnerId)
        switchId = findViewById(R.id.switchId)
        result = findViewById(R.id.tvResult)
        btnAdd = findViewById(R.id.btnAdd)

        val villes = listOf("Casablance", "Safi" , "Tanger" , "Agadir" , "Rabat")
        val spinnerAdapter = ArrayAdapter(this , android.R.layout.simple_spinner_item , villes)
        spinnerId.adapter = spinnerAdapter

        btnAdd.setOnClickListener {
            val nom = etNom.text.toString()
            val prenom = etPrenom.text.toString()
            val age = etAge.text.toString().toIntOrNull()
            val spinner = spinnerId.selectedItem.toString()


            if(etGenre.checkedRadioButtonId == -1){
                Toast.makeText(this ,"Veuillez choisir un genre" , Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }else{
                val selectedRadio = findViewById<RadioButton>(etGenre.checkedRadioButtonId)
                val genre = selectedRadio.text.toString()
            }

            //filiere (checkBox) :
            val filieres = mutableListOf<String>()
            if(idWeb.isChecked)
                filieres.add(idWeb.text.toString())
            if(idApp.isChecked)
                filieres.add(idApp.text.toString())
            if(idCs.isChecked)
                filieres.add(idCs.text.toString())
            val filiere = filieres.joinToString(",")

            //switch
            val switch : String = when{
                switchId.isChecked -> "Actif"
                else -> "Nom actif"
            }

            if(nom.isEmpty() || prenom.isEmpty()  || filiere.isEmpty() ){
                Toast.makeText(this,"veuillez remplir tout les champs !" , Toast.LENGTH_SHORT).show()
                return@setOnClickListener

            }


//            result.text = "nom & prenom : $nom $prenom \n" +
//                    "age : $age\n" +
//                    "genre : $genre\n" +
//                    "filiere : $filiere\n" +
//                    "ville : $spinner\n" +
//                    "switch : $switch"


            val intent = Intent(
                this,
                MainActivity::class.java
            )
            intent.putExtra("nom", nom)
            intent.putExtra("prenom", prenom)
            intent.putExtra("filiere", filiere)
            intent.putExtra("age" , age)
            startActivity(intent)

        }




    }
}