package com.mobile_cafe.model.data

import java.io.Serializable


data class Product (
    val id: Int,
    val name: String,
    val image: Blob,
    val price: Double,
    val status: Int
        ) : Serializable {
    fun isAvailable(): Boolean {
        return status == 1 //1=active, 0=inactive
    }
}
