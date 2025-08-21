package com.mobile_cafe.model.repositories
import android.content.Context
import com.mobile_cafe.model.DBHelper
import com.mobile_cafe.model.data.Customer
import com.mobile_cafe.model.dtos.CustomerDTO

class CustomerRepo(context: Context) {
    private val dbHelper: DBHelper = DBHelper(context)
    fun addCustomer(fullName: String, Email: String, phoneNo: String, username: String,
                 hashPwd: String, status: Int) : Boolean {
        val customer = CustomerDTO(fullName, Email, phoneNo, username, hashPwd, status)

        return dbHelper.createCustomer(customer)
    }
    fun getCustomerById(id: Int): CustomerDTO {
        return dbHelper.getCustomerById(id)
    }
    fun getALlCustomers(): ArrayList<Customer> {
        return dbHelper.getAllCustomers()
    }
    fun getCustomerByUsername(username:String): Customer? {
        return dbHelper.getCustomerByUsername(username)
    }
    fun deleteCustomer(id: Int) {
        if(dbHelper.deleteRecord(id, "CusId", "TCustomer")) {
            print("Success")
        }else {
            print("Failed")
        }
    }
    fun updateCustomer(id: Int, customer: Customer) {
        if(dbHelper.updateCustomer(id, customer)) {
            print("Update Success")
        } else {
            print("Update Failed")
        }
    }


    /**fun getCustomerDetails(id: Int): CustomerDTO? {
        //retrieve specific data
    }
    */
}

