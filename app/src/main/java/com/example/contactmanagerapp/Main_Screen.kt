package com.example.contactmanagerapp

import android.app.Dialog
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import com.example.contactmanagerapp.databinding.ActivityMainScreenBinding
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class Main_Screen : AppCompatActivity() {
    lateinit var binding : ActivityMainScreenBinding
    lateinit var dailog : Dialog
    lateinit var databaseContact : DatabaseReference
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)
        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.updatePadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        dailog = Dialog(this)
        dailog.setContentView(R.layout.dailoguebox)
        dailog.window?.setBackgroundDrawable(getDrawable(R.drawable.dailoguebg))


        binding.btnadd.setOnClickListener {
            val name = binding.nameEt.text.toString()
            val email = binding.emailEt.text.toString()
            val phone = binding.phoneEt.text.toString()

            val contact = contactdata(name, email, phone)
            databaseContact = FirebaseDatabase.getInstance().getReference("Contact")
            databaseContact.child(phone).setValue(contact).addOnSuccessListener {
                binding.nameEt.text?.clear()
                binding.emailEt.text?.clear()
                binding.phoneEt.text?.clear()
                Toast.makeText(this, "Successfully Added", Toast.LENGTH_SHORT).show()
                dailog.show()
                val btnOk = dailog.findViewById<Button>(R.id.btnOk)
                btnOk.setOnClickListener {
                    dailog.dismiss()
                }
            }.addOnFailureListener {
                Toast.makeText(this, "Please Enter Valid Data", Toast.LENGTH_SHORT).show()
            }

        }
    }
}