package com.mobile_cafe.model.data

data class Admin(
    val id: Int,
    val fullName: String,
    val email: String,
    val phoneNo: String,
    val userName: String,
    val hashPwd: String,
    var status: Int
        ){
    fun isActive(): Boolean {
        return status == 1 //1=active, 0=inactive
    }
}




