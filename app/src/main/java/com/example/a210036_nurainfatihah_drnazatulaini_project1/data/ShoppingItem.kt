package com.example.a210036_nurainfatihah_drnazatulaini_project1.data

import androidx.annotation.DrawableRes

data class ShoppingItem(
    val id: Int,
    val name: String,
    val initialQuantity: Int,
    val weight: String,
    val emoji: String, // Ditambah untuk menyokong ikon emoji
    @DrawableRes val imageRes: Int
)