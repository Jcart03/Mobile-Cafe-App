package com.mobile_cafe.model.dtos

data class CustomerDTO (
    val fullName: String,
    val email: String,
    val phoneNo: String,
    val userName: String,
    val hashPwd: String,
    var status: Int
        )
