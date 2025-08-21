package com.mobile_cafe.model.dtos

import com.mobile_cafe.model.data.Blob

data class ProductDTO(
    val name: String,
    val image: Blob,
    val price: Double,
    val status: Int
    )
