package com.mobile_cafe.model.dtos

data class OrderDTO (
    val cusId: Int,
    val date: String,
    val time: String,
    val isAvailable: Int
        )

//creates scalable architecture
