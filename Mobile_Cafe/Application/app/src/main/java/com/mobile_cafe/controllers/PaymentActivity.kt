package com.mobile_cafe.controllers


import android.os.Bundle
import android.view.View
import android.widget.RadioButton
import android.widget.RadioGroup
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
import com.mobile_cafe.model.design.DateTimeUtility.getFormattedDate
import com.mobile_cafe.model.design.DateTimeUtility.getFormattedTime
import com.mobile_cafe.model.design.IntentKeys.CART
import com.mobile_cafe.model.design.IntentKeys.CUS_ID
import com.mobile_cafe.model.design.IntentKeys.MCART
import com.mobile_cafe.model.design.IntentUtility.createIntent
import com.mobile_cafe.model.design.IntentUtility.getInt
import com.mobile_cafe.model.design.IntentUtility.getSerializableCart
import com.mobile_cafe.model.design.IntentUtility.getSerializableMiniCart
import com.mobile_cafe.model.design.MiniCart
import com.mobile_cafe.model.dtos.MiniProduct
import com.mobile_cafe.model.repositories.OrderDetailsRepo
import com.mobile_cafe.model.repositories.OrderRepo
import com.mobile_cafe.model.repositories.PaymentRepo
import java.sql.Date
import java.text.SimpleDateFormat
import java.time.format.DateTimeFormatter
import java.util.Locale

class PaymentActivity: AppCompatActivity() {
    private lateinit var productList: MutableMap<MiniProduct, Int>
    private var cart = MiniCart()
    private var cusId = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        cusId = getInt(intent, CUS_ID)
        cart = getSerializableMiniCart(intent, MCART)
        //setting view values
        setContentView(R.layout.activity_payment)
        "Total : ${"%.2f".format(cart.cost)}".also { findViewById<TextView>(R.id.textTotal).text = it }
        val composeView: ComposeView = findViewById(R.id.composeView)

        //getting intents



        //getting products
        productList = cart.inCart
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
                items(productList.size) { for ((product, i) in productList)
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

    fun onClickBackPayment(view: View) {
        try {
            startActivity(
                createIntent(
                    this,
                    CartActivity::class.java,
                    mapOf(CART to cart,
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

    /**
     * Note - this needs to be changed, for demonstration purposes I have added both payment
     * and order creations to the same function. However I intend for the payment to be added
     * separately from this ie. when the user has actually paid
     *
     * This is a very hefty final function
     * @return Application complete
     * @param view: View
     */
    fun onClickCompletePayment(view:View) {
        val radioGroup = findViewById<RadioGroup>(R.id.paymentRadioGroup)
        val cardRadioButton = findViewById<RadioButton>(R.id.cardRadioButton)
        val cashRadioButton = findViewById<RadioButton>(R.id.cashRadioButton)
        var type = -1 //payment type, 1 for card; 2 for cash
        val order = OrderRepo(this)
        val payment = PaymentRepo(this)
        val details = OrderDetailsRepo(this)
        when (radioGroup.checkedRadioButtonId) {
            cardRadioButton.id -> {
                type = 1
            }
            cashRadioButton.id -> {
                type = 2
            }
            else -> {
                Toast.makeText(
                    this,
                    "Please select a payment type!",
                    Toast.LENGTH_LONG).show()
            }
        }
        if (type != -1 && cart.cost != 0.00) {
            try {
                val id = order.addOrder(cusId,
                    getFormattedDate(),
                    getFormattedTime(),
                    0 //unimplemented status check/update defaults to 0 (complete)
                )

                for ((product, int) in productList) {
                    for (i in 0 until int) {
                        details.addOrderDetails(mapOf(product.id to id))
                    }
                }
                payment.addPayment(id, type, cart.cost, getFormattedDate())

                Toast.makeText(this,
                    "Order Created, Payment Successful",
                    Toast.LENGTH_LONG)

            } catch (e: Exception) {
                Toast.makeText(
                    this,
                    "$e",
                    Toast.LENGTH_LONG
                ).show()
            }
        } else {
            Toast.makeText(
                this,
                "Error Has Occurred, Make sure you have selected a product",
                Toast.LENGTH_LONG
            ).show()
        }










    }

}
