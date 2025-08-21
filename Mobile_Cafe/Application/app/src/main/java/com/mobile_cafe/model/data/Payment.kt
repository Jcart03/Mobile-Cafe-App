package com.mobile_cafe.model.data



data class Payment (
    val id: Int,
    val orderId: Int,
    val paymentType: Int,
    val amount: Double,
    val date: String
        )
