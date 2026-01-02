package com.luorentao.a202305100126.whattoeat

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.luorentao.a202305100126.whattoeat.data.RecipeDetailResponse
import com.luorentao.a202305100126.whattoeat.network.ApiService
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class RecipeDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recipe_detail)

        val mealId = intent.getStringExtra("MEAL_ID") ?: return

        val ivImg = findViewById<ImageView>(R.id.iv_detail_img)
        val tvName = findViewById<TextView>(R.id.tv_detail_name)
        val tvCategory = findViewById<TextView>(R.id.tv_detail_category)
        val tvInstructions = findViewById<TextView>(R.id.tv_detail_instructions)

        // 初始化 Retrofit
        val retrofit = Retrofit.Builder()
            .baseUrl("https://www.themealdb.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        val api = retrofit.create(ApiService::class.java)

        // 请求详情
        api.getRecipeDetail(mealId).enqueue(object : Callback<RecipeDetailResponse> {
            override fun onResponse(call: Call<RecipeDetailResponse>, response: Response<RecipeDetailResponse>) {
                if (response.isSuccessful) {
                    val detail = response.body()?.meals?.firstOrNull()
                    if (detail != null) {
                        tvName.text = detail.name
                        tvCategory.text = "分类: ${detail.category}  |  地区: ${detail.area}"
                        tvInstructions.text = detail.instructions

                        Glide.with(this@RecipeDetailActivity)
                            .load(detail.imageUrl)
                            .into(ivImg)
                    }
                }
            }

            override fun onFailure(call: Call<RecipeDetailResponse>, t: Throwable) {
                Toast.makeText(this@RecipeDetailActivity, "加载失败", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
