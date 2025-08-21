package com.mobile_cafe.controllers


import android.graphics.Bitmap
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.unit.dp
import com.example.mobile_cafe.R
import com.mobile_cafe.model.data.Product
import com.mobile_cafe.model.design.Cart
import com.mobile_cafe.model.design.IntentKeys.CART
import com.mobile_cafe.model.design.IntentKeys.CUS_ID
import com.mobile_cafe.model.design.IntentKeys.MCART
import com.mobile_cafe.model.design.IntentUtility.createIntent
import com.mobile_cafe.model.design.IntentUtility.getInt
import com.mobile_cafe.model.design.IntentUtility.getSerializableCart
import com.mobile_cafe.model.design.IntentUtility.getSerializableMiniCart
import com.mobile_cafe.model.design.MiniCart
import com.mobile_cafe.model.dtos.MiniProduct
import com.mobile_cafe.model.repositories.ProductRepo

class MenuActivity : AppCompatActivity() {
    private lateinit var productRepo: ProductRepo
    private lateinit var products: ArrayList<Product>
    private var cart = MiniCart()
    private var selectedProduct: MiniProduct? = null
    private var cusID: Int = 0


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)
        //
        productRepo = ProductRepo(this)
        products = productRepo.getAvailableProducts()

        //get Intents
        cart = getSerializableMiniCart(intent, MCART)
        // handles users going back from payment
        cusID = getInt(intent, CUS_ID)

        val composeView: ComposeView = findViewById(R.id.composeView)
        "Add To Cart (${cart.getSize()})".also { findViewById<Button>(R.id.buttonCartAdd).text = it }
        composeView.setContent {


        ProductGrid(products) {product ->
            selectedProduct = MiniProduct(product.id,
                product.name,
                product.price,
                product.status
            )
        }
        }
    }

    @Composable
    fun ProductGrid(products: ArrayList<Product>, onProductSelected: (Product) -> Unit) {
        if (products.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), Alignment.Center) {
                Text("no products :(")
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.padding(8.dp)
            ) {
                items(products.size) {  i ->
                    val product = products[i]
                    ProductCard(
                        product,
                        product.id==selectedProduct?.id,
                        onClick = {
                            onProductSelected(product)

                        }
                    )
                }
            }
        }


    }
    @Composable
    fun ProductCard(product: Product, isSelected: Boolean, onClick: () -> Unit) {
        val highlight = if (isSelected) Color.Blue else Color.Gray
        val bitm: Bitmap = product.image.blobToBitmap()

        Card(modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth()
            .clickable { onClick() }, shape = CutCornerShape(8.dp)) {
            Column(
                modifier = Modifier
                    .padding(8.dp)
                    .fillMaxWidth()
                    .background(highlight),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    bitmap = bitm.asImageBitmap(), contentDescription = product.name,
                    modifier = Modifier.height(120.dp).fillMaxWidth().padding(bottom = 8.dp)
                )
                Text(
                    text = product.name,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
                Text(
                    text = "£${product.price}",
                    color = Color.Blue
                )
            }
        }

    }
    fun onClickAddToCartMenu(view: View) {
        if (selectedProduct == null) {
            Toast.makeText(this, "No Product Selected", Toast.LENGTH_LONG).show()
        } else {
            cart.addProduct(selectedProduct!!)
            "Add To Cart (${cart.getSize()})".also { findViewById<Button>(R.id.buttonCartAdd).text = it }
            Toast.makeText(this, "Added Successfully", Toast.LENGTH_SHORT).show()
        }
    }
    fun onClickRemoveFromCartMenu(view: View) {
        if (selectedProduct == null) {
            Toast.makeText(this, "No Product Selected", Toast.LENGTH_LONG).show()
        } else
            cart.removeProduct(selectedProduct!!)
        ("Add To Cart ( ${cart.getSize()} )").also { findViewById<Button>(R.id.buttonCartAdd).text = it }
        Toast.makeText(this, "Removed Successfully", Toast.LENGTH_SHORT).show()
    }

    fun onClickCheckoutMenu(view: View) {
        try{
            val mini = MiniCart()

                cart.inCart.forEach() { (product, quantity) ->
                    mini.addProduct(MiniProduct(product.id,
                        product.name,
                        product.price,
                        product.status
                    ),
                        quantity)
                }
            mini.cost = cart.calculateTotalCost()



            startActivity(
                createIntent(
                    this,
                    CartActivity::class.java,
                    mapOf(MCART to mini, CUS_ID to cusID)
                )
            )
        } catch (e: Exception) {
            Toast.makeText(
                this,
                "$e",
                Toast.LENGTH_LONG
            ).show()
        }

    }
}





