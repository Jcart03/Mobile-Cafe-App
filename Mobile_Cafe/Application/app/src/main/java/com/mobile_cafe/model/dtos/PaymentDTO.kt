package com.mobile_cafe.model.dtos
//may not be necessary - delete if unused
data class PaymentDTO (
    val orderId: Int,
    val paymentType: Int,
    val amount: Double,
    val date: String
)