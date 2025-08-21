package com.mobile_cafe.model.design
import android.content.Context
import com.mobile_cafe.model.data.Admin
import com.mobile_cafe.model.data.Customer
import com.mobile_cafe.model.repositories.CustomerRepo
import com.mobile_cafe.model.repositories.AdminRepo
import java.security.MessageDigest

class LoginAuthenticator(context: Context) {
    private val customer: CustomerRepo = CustomerRepo(context)
    private val admin: AdminRepo = AdminRepo(context)
    /**
     * returns customer.id if entered username and password match and 0 if not
     *
     *
     */
    fun loginCustomer(username: String, password: String):Int {
        val cust: Customer? = customer.getCustomerByUsername(username)
        val hash = hasher(password)

        return if(cust?.hashPwd==hash){cust.id}else{0}

    }

    fun loginAdmin(username: String, password: String): Boolean {
        val adm: Admin = admin.getAdminByUsername(username)
        val hash = hasher(password)
        return if(adm.hashPwd==hash){adm.status=1;true}else{false}
    }

    /**
     * for hashing things, using java's built in security package - adapted from stackoverflow question
     * seen here - https://stackoverflow.com/questions/57582226/what-is-the-kotlin-equivalent-of-cc-sha256-from-swift
     * @param pwdR: String
     * @return String
     */
    fun hasher(pwdR: String):String  {
        val digest = MessageDigest.getInstance("SHA-256")
        val salt = "trees"
        val saltInp = pwdR + salt
        val hash = digest.digest(saltInp.toByteArray())
        return hash.joinToString("") { "%02x".format(it) }
    }

    fun register(us1:String,pw1:String,pw2:String): String {
        return if (customer.getCustomerByUsername(us1) != null) {
            "This username is taken"
        } else if (pw1 != pw2) {
            "Passwords must match"
        } else {
            "Success"
        }
    }
}