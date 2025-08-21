package com.mobile_cafe.controllers


import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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


class CartActivity : AppCompatActivity() {
    private lateinit var productList: MutableMap<MiniProduct, Int>
    private var cart = MiniCart()
    private var cusId = 0

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)
        val composeView: ComposeView = findViewById(R.id.composeView)

        cusId = getInt(intent, CUS_ID)

        cart = getSerializableMiniCart(intent, MCART)

        productList = cart.inCart
        "Total : ${"%.2f".format(cart.cost)}".also { findViewById<TextView>(R.id.TotalView).text = it }

        composeView.setContent {
            CartList(productList)
        }


    }
    @Composable
    fun CartList(productList: MutableMap<MiniProduct, Int>) {
        if (productList.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), Alignment.Center) {
                Text("no products :(")
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(productList.keys.size) { for ((product, i) in productList)
                    ListRow(product, i)
                }
            }
        }
    }

    @Composable
    fun ListRow(product: MiniProduct, i: Int) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp).height(60.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically)
        {
            Text(text = "Name = ${product.name}", modifier = Modifier.weight(1f))
            Text(text = "Price = £${product.price}", modifier = Modifier.weight(1f))
            Text(text = "Quantity = $i", modifier = Modifier.weight(1f))
        }
    }

    fun onClickBackCart(view: View) {
        try {
            startActivity(
                createIntent(
                    this,
                    MenuActivity::class.java,
                    mapOf(MCART to cart,
                        CUS_ID to cusId
                    )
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

    fun onClickPayCart(view: View) {
        try {
            startActivity(
                createIntent(
                    this,
                    PaymentActivity::class.java,
                    mapOf(MCART to cart,
                        CUS_ID to cusId
                    )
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