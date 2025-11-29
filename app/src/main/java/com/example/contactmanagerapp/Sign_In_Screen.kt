package com.example.contactmanagerapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import com.example.contactmanagerapp.databinding.ActivitySignInScreenBinding
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class Sign_In_Screen : AppCompatActivity() {
    lateinit var binding: ActivitySignInScreenBinding
    lateinit var databaseReference: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySignInScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)
        enableEdgeToEdge()

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.updatePadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.btnSignIn.setOnClickListener {

            val userid = binding.etUserid.text.toString()
            val userpass = binding.etPassword.text.toString()
            if (userid.isNotEmpty() && userpass.isNotEmpty()) {
                readData(userid, userpass)
            } else {
                binding.etUserid.error = "Please enter User Id"
                binding.etPassword.error = "Please enter Password"
            }

        }

        binding.tvAlready.setOnClickListener {
            val signScreen = Intent(this, Sign_Up_Screen::class.java)
            startActivity(signScreen)
            finish()
        }

    }

    private fun readData(userid: String, userpass: String) {
        databaseReference = FirebaseDatabase.getInstance().getReference("ContactLogin")
        databaseReference.child(userid).get().addOnSuccessListener {
            if (it.exists()) {
                val storedpass = it.child("password").value.toString()
                if (storedpass == userpass) {
                    Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show()
                    val mainScreen = Intent(this, Main_Screen::class.java)
                    startActivity(mainScreen)
                    finish()
                } else {
                    binding.etPassword.error = "Invalid Password"
                }
            } else {
                binding.etUserid.error = "User does not exist"
            }
        }.addOnFailureListener {
            Toast.makeText(this, "Failed", Toast.LENGTH_SHORT).show()
        }
    }
}

