package com.kot.testkot.product

import java.math.BigDecimal

data class Product(
    val id: Long? = null,
    var title: String,
    var price: BigDecimal,
    var vendor: String,
    val jsonData: String
)