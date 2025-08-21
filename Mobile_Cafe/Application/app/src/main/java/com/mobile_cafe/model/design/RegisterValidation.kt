package com.mobile_cafe.model.design

import android.content.Context
import android.widget.Toast

object RegisterValidation {
    fun validateUsername(username:String, context: Context):Boolean {
        val regex1 = "^[a-zA-Z0-9]+$".toRegex()
        return if (username.length < 5) {
            Toast.makeText(context,
                "Create a longer Username",
                Toast.LENGTH_SHORT).show()
            false
        } else if (username.contains(regex1)) {
            Toast.makeText(context,
                "No Special Characters",
                Toast.LENGTH_SHORT).show()
            false
        } else if (username.length > 15) {
            Toast.makeText(context,
            "Create a shorter Username",
            Toast.LENGTH_SHORT).show()
            false
        }else {
            true
        }
    }
    fun validatePassword(password:String, context:Context) : Boolean {
        return if (password.length < 5) {
            Toast.makeText(context,
                "Create a longer password",
                Toast.LENGTH_SHORT).show()
            false
        } else if (password.length > 20) {
            Toast.makeText(context,
                "Create a shorter password",
                Toast.LENGTH_SHORT).show()
            false
        } else {
            true
        }
    }

    fun validateEmail(email: String, context: Context): Boolean {
        val emailRegex: Regex = ("^[A-Za-z0-9+_.-]+@[A-Za-9.-]+$").toRegex()
        return if(email.contains(emailRegex)) {
             true
        } else {
            Toast.makeText(context,
            "Invalid Email",
            Toast.LENGTH_SHORT).show()
            false
        }
    }
    fun validatePhone(phone:String, context:Context) {
        val phoneRegex = "^(?:"
    }
}
