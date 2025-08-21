package com.mobile_cafe.model.repositories
import android.content.Context
import com.mobile_cafe.model.DBHelper
import com.mobile_cafe.model.data.Order
import com.mobile_cafe.model.dtos.OrderDTO

class OrderRepo(context: Context) {
    private val dbHelper: DBHelper = DBHelper(context)

    fun getOrderByCusId(cusId: Int): OrderDTO {
        return dbHelper.getOrderByCusId(cusId)
    }
    fun getOrderById(orderId: Int): OrderDTO {
        return dbHelper.getOrderById(orderId)

    }
    fun addOrder( cusId: Int, date: String, time: String, status: Int ) : Int {
        val order = OrderDTO(cusId, date, time, status)
        return dbHelper.createOrder(order)
    }
    fun getAllOrders(): ArrayList<Order> {
        return dbHelper.getAllOrders()
    }
    fun deleteOrder(id: Int) {
        if(dbHelper.deleteRecord(id, "OrderId", "TOrder")) {
            print("Delete Success")
        }else {
            print("Delete Failed")
        }
    }
}