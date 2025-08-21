package com.mobile_cafe.model.design

import com.mobile_cafe.model.data.Product
import com.mobile_cafe.model.dtos.MiniProduct
import java.io.Serializable

class MiniCart( var inCart: MutableMap<MiniProduct, Int>, var cost: Double) : Serializable {
    constructor() : this(mutableMapOf<MiniProduct, Int>(), 0.00)
    fun removeProduct(product: MiniProduct, quantity: Int = 1) {
        if(inCart.containsKey(product)) {
            if((inCart[product]!! - quantity) <= 0){
                inCart.remove(product)
            } else
            {
                inCart[product] = inCart[product]!! - quantity
            }
        }
    }

    fun addProduct(product: MiniProduct, quantity: Int = 1) {
        if(inCart.containsKey(product)) {
            inCart[product] = inCart[product]!! + quantity
        } else {
            inCart[product] = quantity
        }
    }
    fun getSize(): Int {
        var total = 0
        for((product, quantity) in inCart) {
            total += quantity
        }
        return total
    }

    fun calculateTotalCost(): Double {
        var total = 0.00
        for ((product, quantity) in inCart) {
            total += (product.price * quantity)
        }
        return total
    }
}