package com.mobile_cafe.controllers

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.Toast
import com.example.mobile_cafe.R
import com.mobile_cafe.model.design.IntentKeys.CUS_ID
import com.mobile_cafe.model.design.IntentUtility.createIntent
import com.mobile_cafe.model.design.LoginAuthenticator
import com.mobile_cafe.model.repositories.CustomerRepo

class LoginActivity : AppCompatActivity() {
    lateinit var customerRepository: CustomerRepo
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)
        customerRepository = CustomerRepo(this)
    }

    fun onClickLoginLogin(view: View) {
        val userName = findViewById<EditText>(R.id.editTextUsername).text.toString()
        val userPassword = findViewById<EditText>(R.id.editTextPassword).text.toString()


        if(userName.isEmpty() || userPassword.isEmpty())
            Toast.makeText(this, "Please insert Username and Password", Toast.LENGTH_LONG).show()
        else {
            val auth = LoginAuthenticator(this)
            val id = auth.loginCustomer(userName, userPassword)
            if (id == 0) {
                Toast.makeText(this, "Incorrect Username/Password", Toast.LENGTH_LONG).show()
            } else {

                try {
                    startActivity(createIntent( this, MenuActivity::class.java, mapOf(CUS_ID to id)))
                } catch(e:Exception) {
                    print("$e")
                    Toast.makeText(
                        this,
                        "$e",
                        Toast.LENGTH_LONG
                    ).show()
                }

            }

        }
    }
    fun onClickRegisterLogin(view: View) {
        val intent = Intent(this, RegisterActivity::class.java)
        try{
            startActivity(intent)
        }catch(e:Exception) {
            Toast.makeText(
                this,
                "$e",
                Toast.LENGTH_LONG
            ).show()
        }
    }

}

