package com.mobile_cafe.controllers

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.mobile_cafe.R
import com.mobile_cafe.model.design.LoginAuthenticator
import com.mobile_cafe.model.repositories.CustomerRepo

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)
    }

    fun onClickRegisterRegister(view: View) {
        val auth = LoginAuthenticator(this)
        val check: String
        val fullName = findViewById<EditText>(R.id.editTextFullName).text.toString()
        val email = findViewById<EditText>(R.id.editTextEmail).text.toString()
        val phoneNo = findViewById<EditText>(R.id.editTextPhoneNo).text.toString()
        val userName = findViewById<EditText>(R.id.editTextUsername2).text.toString()
        val pw1 = findViewById<EditText>(R.id.editTextTextPassword2).text.toString()
        val pw2 = findViewById<EditText>(R.id.editTextTextPassword).text.toString()


        val message = findViewById<TextView>(R.id.textView3)

        if (fullName.isEmpty())
            "Full Name Is Required!".also { message.text = it }
        else if (userName.isEmpty() || pw1.isEmpty() || pw2.isEmpty())
            "Username And Password Required!".also { message.text = it }
        else if (email.isEmpty() || phoneNo.isEmpty())
            "Email And Phone Number Are Required".also { message.text = it }
        else {
            check = auth.register(userName, pw1, pw2)
            message.text = check
        }
        if (message.text.toString()=="Success") {
            val hash = auth.hasher(pw1)
            val c = CustomerRepo(this).addCustomer(
                fullName,
                email,
                phoneNo,
                userName,
                hash,
                1)
            when (c) {
                false -> "Failed to be added to the database".also { message.text = it }
                true -> {
                    "Successfully added to the database!!".also { message.text = it }
                    findViewById<Button>(R.id.buttonRegister).isEnabled = false
                }
            }
        }
    }


    fun onClickBackRegister(view: View) {
        val intent = Intent(this, LoginActivity::class.java)
        try {
            startActivity(intent)
        } catch(e: Exception) {
            Toast.makeText(
                this,
                "$e",
                Toast.LENGTH_LONG
            ).show()
        }


    }
}

