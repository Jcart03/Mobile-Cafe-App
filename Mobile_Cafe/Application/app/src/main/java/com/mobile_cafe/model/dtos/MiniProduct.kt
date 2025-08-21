package com.mobile_cafe.model.dtos

import com.mobile_cafe.model.data.Blob
import java.io.Serializable

data class MiniProduct(
    val id: Int,
    val name: String,
    val price: Double,
    val status: Int
) : Serializable