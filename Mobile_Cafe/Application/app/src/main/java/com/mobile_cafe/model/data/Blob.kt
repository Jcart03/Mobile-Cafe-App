package com.mobile_cafe.model.data

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import java.io.Serializable

/**
 * Made a separate data class for the image data as I cant have a byte array in a data object
 */
data class Blob(val data: ByteArray): Serializable {
    /**
     * auto generated
     */
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as Blob

        if (!data.contentEquals(other.data)) return false

        return true
    }
    /**
     * auto generated
     */

    override fun hashCode(): Int {
        return data.contentHashCode()
    }

    fun blobToBitmap(): Bitmap {
        return BitmapFactory.decodeByteArray(data,0,data.size)
    }

}