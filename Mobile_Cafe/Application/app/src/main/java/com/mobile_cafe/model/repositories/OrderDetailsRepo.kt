package com.mobile_cafe.model.repositories

import android.content.Context
import com.mobile_cafe.model.DBHelper
import com.mobile_cafe.model.dtos.OrderDetailsDTO
import com.mobile_cafe.model.dtos.PaymentDTO

class OrderDetailsRepo(context: Context) {
    private val dbHelper: DBHelper = DBHelper(context)

    fun addOrderDetails( map:Map <Int, Int> ) {
        for ((productId, orderId) in map) {
            val details = OrderDetailsDTO(productId, orderId)
            dbHelper.createOrderDetails(details)
        }
    }
    fun deleteOrderDetails(id: Int) {
        if(dbHelper.deleteRecord(id, "OrderId", "TPayment")) {
            print("Delete Success")
        }else {
            print("Delete Failed")
        }
    }

}