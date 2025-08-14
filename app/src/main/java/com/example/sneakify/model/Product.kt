package com.example.sneakify.model

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color

data class Product(
    var id : String,
    var name : String,
    var color : Color,
    var price : Int,
    var discountPrice : Int,
    var size : Int,
    var rating : Float,
    @DrawableRes val imageRes : Int
)