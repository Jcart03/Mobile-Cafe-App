package com.mobile_cafe.model.dtos

data class AdminDTO (
    val fullName: String,
    val email: String,
    val phoneNo: String,
    val userName: String,
    val hashPwd: String,
    var status: Int
        )
