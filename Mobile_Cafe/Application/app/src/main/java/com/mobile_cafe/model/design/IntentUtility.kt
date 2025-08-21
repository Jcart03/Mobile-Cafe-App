package com.mobile_cafe.model.design

import android.content.Context
import android.content.Intent
import java.io.Serializable

object IntentUtility {
    /**
     * creates an Intent using a when statement which is functionally the same as a case-switch
     * @param context: Context
     * @param activity: Class<*>
     * @param extra: Map<String, Any?>
     * @return Intent of (Int, Serializable or String)
     */
    fun createIntent(context: Context, activity: Class<*>, extra: Map<String, Serializable>): Intent {
        return Intent(context, activity).apply {
            extra.forEach {(key, item) ->
                when (item) {
                    is Int -> putExtra(key, item)
                    is Serializable -> putExtra(key, item)
                    is String -> putExtra(key, item)
                    //add more types if there are more intents (scalability)
                }
            }
        }
    }
    //add more for other serializable items
    fun getSerializableCart(intent: Intent, key: String): Cart {
        return intent.getSerializableExtra(key) as? Cart ?: Cart() //creates new cart if null
    }
    fun getSerializableMiniCart(intent: Intent, key: String): MiniCart {
        return intent.getSerializableExtra(key) as? MiniCart ?: MiniCart() //creates new cart if null
    }
    fun getInt(intent: Intent, key: String): Int {
        return intent.getIntExtra(key, 0)
    }
    fun getString(intent: Intent, key: String): String? {
        return intent.getStringExtra(key)
    }
}