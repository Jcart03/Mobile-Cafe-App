package com.mobile_cafe.model.repositories

import android.content.Context
import com.mobile_cafe.model.DBHelper
import com.mobile_cafe.model.data.Product
import com.mobile_cafe.model.dtos.ProductDTO

class ProductRepo(context: Context) {
    private val dbHelper: DBHelper = DBHelper(context)

    fun getProductById(productId: Int): ProductDTO {
        return dbHelper.getProductById(productId)
    }
    fun getAllProducts(): ArrayList<Product> {
        return dbHelper.getAllProducts()
    }
    fun getAvailableProducts() : ArrayList<Product> {
        val prod = dbHelper.getAllProducts()
        prod.removeIf{!it.isAvailable()}
        return prod

    }
    fun updateProduct(id: Int, product:Product) {
        if(dbHelper.updateProduct(id,product)) {
            print("Update Success")
        } else {
            print("Update Failed")
        }
    }
    fun deleteProduct(id: Int) {
        if(dbHelper.deleteRecord(id, "ProdId", "TProduct")) {
            print("Delete Success")
        }else {
            print("Delete Failed")
        }
    }
}