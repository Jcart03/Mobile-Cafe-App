package com.mobile_cafe.model.data


data class Order(
    val id: Int,
    val cusId: Int,
    val date: String,
    val time: String,
    val status: Int,
        ) {
    fun isAvailable(): Boolean {
        return status == 1 //1=active, 0=inactive
    }
}

