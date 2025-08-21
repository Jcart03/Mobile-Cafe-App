package com.mobile_cafe.model.design


import com.mobile_cafe.model.data.Product
import java.io.Serializable

/**
 * class to represent the user cart
 */
data class Cart(var productsInCart: MutableMap<Product, Int>) : Serializable {

    constructor() : this(mutableMapOf<Product, Int>())


    /**
     * Making use of MutableMaps here which is a kotlin exclusive collection
     * that allows the change of elements once the map is created, consequently I can increment
     * the int value when there are duplicate products
     */


    /**
     * adds a product/s to the cart
     * @param product:Product
     * @param quantity: Int = 1
     */
    fun addProduct(product: Product, quantity: Int = 1) {
        if(productsInCart.containsKey(product)) {
            productsInCart[product] = productsInCart[product]!! + quantity
        } else {
            productsInCart[product] = quantity
        }
    }
    /**
     * removes a product/s to the cart
     * @param product:Product
     * @param quantity: Int = 1
     */
    fun removeProduct(product: Product, quantity: Int = 1) {
        if(productsInCart.containsKey(product)) {
            if((productsInCart[product]!! - quantity) <= 0){
                productsInCart.remove(product)
            } else
            {
                productsInCart[product] = productsInCart[product]!! - quantity
            }
        }
    }

    /**
     * clears the cart
     */
    fun clearCart() {
        productsInCart.clear()
    }

    /**
     * removes all of a single product from the cart
     */
    fun removeAllProduct(product: Product) {
        productsInCart.remove(product)
    }

    /**
     * calculates total cost of items in cart
     * iterates through map and multiplies the key by its value pair and adds it to the total
     * @return total: Double
     */
    fun calculateTotalCost(): Double {
        var total = 0.00
        for ((product, quantity) in productsInCart) {
            total += (product.price * quantity)
        }
        return total
    }
    fun getCart(): MutableMap<Product, Int> {
        return productsInCart
    }
    fun getSize(): Int {
        var total = 0
        for((product, quantity) in productsInCart) {
            total += quantity
        }
        return total
    }




}

