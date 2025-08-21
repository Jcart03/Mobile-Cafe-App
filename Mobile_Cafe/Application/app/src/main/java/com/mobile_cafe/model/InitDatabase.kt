package com.mobile_cafe.model


import android.content.Context
import com.example.mobile_cafe.R


object InitDatabase {

        val coffee = R.drawable.coffee
        val cake = R.drawable.cake
        val tea = R.drawable.tea

    fun convertToByteArray(res: Int, context: Context): ByteArray {
        return context.resources.openRawResource(res).readBytes()
    }

}
/**
 *  For future reference, storing the image references in the database would be a much better option
 *  both to do with ease of use and storage size.
 */



