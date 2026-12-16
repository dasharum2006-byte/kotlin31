package com.example.module3task1

import androidx.annotation.DrawableRes


data class Card(
    @DrawableRes val imageResource: Int,
    val title: String,
    val content: String
)
