package com.luorentao.a202305100126.whattoeat.data

import com.google.gson.annotations.SerializedName

// 确保这里有 RecipeDetailResponse 类
data class RecipeDetailResponse(
    val meals: List<RecipeDetail>?
)

data class RecipeDetail(
    @SerializedName("idMeal") val id: String,
    @SerializedName("strMeal") val name: String,
    @SerializedName("strMealThumb") val imageUrl: String,
    @SerializedName("strInstructions") val instructions: String,
    @SerializedName("strCategory") val category: String,
    @SerializedName("strArea") val area: String
)
