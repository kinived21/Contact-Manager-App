package com.example.contactmanagerapp

import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import com.example.contactmanagerapp.databinding.ActivitySignUpScreenBinding
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import kotlin.math.sign

class Sign_Up_Screen : AppCompatActivity() {
    lateinit var binding : ActivitySignUpScreenBinding
    lateinit var database : DatabaseReference
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySignUpScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)
        enableEdgeToEdge()

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.updatePadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.btnSignUp.setOnClickListener {
            val name = binding.etName.text.toString()
            val email = binding.etEmail.text.toString()
            val userid = binding.etUserid.text.toString()
            val password = binding.etPassword.text.toString()

            if (name.isEmpty() || email.isEmpty() || userid.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill all the fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener // Stop the execution here
            }
            if (binding.checkBox.isChecked) {

                val user = userdata(name, email, userid, password)
                database = FirebaseDatabase.getInstance().getReference("ContactLogin")
                database.child(userid).setValue(user).addOnSuccessListener {
                    binding.etName.text?.clear()
                    binding.etEmail.text?.clear()
                    binding.etUserid.text?.clear()
                    binding.etPassword.text?.clear()
                    Toast.makeText(this, "Successfully Signed Up", Toast.LENGTH_SHORT).show()
                    val screenMain = Intent(this, Main_Screen::class.java)
                    startActivity(screenMain)
                    finish()
                }.addOnFailureListener {
                    Toast.makeText(this, "Please Enter Valid Data", Toast.LENGTH_SHORT).show()
                }
            }else{
                binding.checkBox.buttonTintList = ColorStateList.valueOf(Color.RED)
                Toast.makeText(this, "Please Agree all T&C", Toast.LENGTH_SHORT).show()
            }
        }

        binding.tvAlready.setOnClickListener {
            val signScreen  = Intent(this, Sign_In_Screen::class.java)
            startActivity(signScreen)
            finish()
        }

    }
}