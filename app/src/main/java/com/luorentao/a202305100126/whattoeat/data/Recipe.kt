package com.luorentao.a202305100126.whattoeat.data

import com.google.gson.annotations.SerializedName

data class Recipe(
    @SerializedName("idMeal") val id: String,
    @SerializedName("strMeal") val name: String,
    @SerializedName("strMealThumb") val imageUrl: String
)
