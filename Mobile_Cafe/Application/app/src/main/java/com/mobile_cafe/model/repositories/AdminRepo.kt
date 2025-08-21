package com.mobile_cafe.model.repositories
import android.content.Context
import com.mobile_cafe.model.DBHelper
import com.mobile_cafe.model.data.Admin
import com.mobile_cafe.model.dtos.AdminDTO


class AdminRepo(context: Context) {
    private val dbHelper: DBHelper = DBHelper(context)

    fun addAdmin(fullName: String, Email: String, phoneNo: String, username: String,
                 hashPwd: String, status: Int) {
        val admin = AdminDTO( fullName, Email, phoneNo, username, hashPwd, status)
        return dbHelper.createAdmin(admin)
    }

    fun getAdminById(id: Int): AdminDTO {
        return dbHelper.getAdminById(id)
    }
    fun getALlAdmins(): ArrayList<Admin> {
        return dbHelper.getAllAdmins()
    }
    fun getAdminByUsername(username:String): Admin {
        return dbHelper.getAdminByUsername(username)
    }
    fun deleteAdmin(id: Int) {
        if(dbHelper.deleteRecord(id, "AdminId", "TAdmin")) {
            print("Delete Success")
        }else {
            print("Delete Failed")
        }
    }
    fun updateAdmin(id: Int, admin:Admin) {
        if(dbHelper.updateAdmin(id, admin)) {
            print("Update Success")
        } else {
            print("Update Failed")
        }
    }
    /**fun getAdminDetails(id: Int): CustomerDTO? {
    //retrieve specific data
    }
     */
}