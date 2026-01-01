package com.luorentao.a202305100126.whattoeat.network

import com.luorentao.a202305100126.whattoeat.data.RecipeDetailResponse
import com.luorentao.a202305100126.whattoeat.data.RecipeResponse
import com.luorentao.a202305100126.whattoeat.data.Restaurant
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query
import retrofit2.http.Url

interface ApiService {
    // 原有的探店接口
    @GET("v3/b429188d-346d-426b-9c4c-3914757c2378")
    fun getRecommendations(): Call<List<Restaurant>>

    // 新增：食谱搜索接口
    // TheMealDB 接口: https://www.themealdb.com/api/json/v1/1/filter.php?i=chicken
    @GET
    fun searchRecipes(@Url url: String): Call<RecipeResponse>

    // 新增：查询食谱详情
    // 示例: https://www.themealdb.com/api/json/v1/1/lookup.php?i=52772
    @GET("api/json/v1/1/lookup.php")
    fun getRecipeDetail(@Query("i") id: String): Call<RecipeDetailResponse>
}
