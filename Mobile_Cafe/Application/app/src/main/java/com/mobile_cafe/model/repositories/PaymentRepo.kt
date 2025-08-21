package com.mobile_cafe.model.repositories

import android.content.Context
import com.mobile_cafe.model.DBHelper
import com.mobile_cafe.model.dtos.PaymentDTO

class PaymentRepo(context: Context) {
    private val dbHelper: DBHelper = DBHelper(context)

    fun addPayment( orderId: Int, paymentType: Int, amount: Double, date : String ) {
        val payment = PaymentDTO(orderId, paymentType, amount, date)
        dbHelper.createPayment(payment)
    }
    fun deletePayment(id: Int) {
        if(dbHelper.deleteRecord(id, "OrderId", "TPayment")) {
            print("Delete Success")
        }else {
            print("Delete Failed")
        }
    }



}