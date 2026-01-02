package com.luorentao.a202305100126.whattoeat

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.luorentao.a202305100126.whattoeat.adapter.RecipeAdapter
import com.luorentao.a202305100126.whattoeat.data.RecipeResponse
import com.luorentao.a202305100126.whattoeat.network.ApiService
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class RecipeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recipe)

        val etIngredient = findViewById<EditText>(R.id.et_ingredient)
        val btnSearch = findViewById<Button>(R.id.btn_search)
        val recyclerView = findViewById<RecyclerView>(R.id.recycler_recipe)

        val adapter = RecipeAdapter { mealId ->
            // 跳转到详情页
            val intent = android.content.Intent(this, RecipeDetailActivity::class.java)
            intent.putExtra("MEAL_ID", mealId)
            startActivity(intent)
        }
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(this)

        val retrofit = Retrofit.Builder()
            .baseUrl("https://www.themealdb.com/") // 必须以此结尾
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val api = retrofit.create(ApiService::class.java)

        btnSearch.setOnClickListener {
            val ingredient = etIngredient.text.toString().trim()
            if (ingredient.isEmpty()) {
                Toast.makeText(this, "请输入食材", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 构造完整 URL
            // API 示例: https://www.themealdb.com/api/json/v1/1/filter.php?i=chicken
            val fullUrl = "https://www.themealdb.com/api/json/v1/1/filter.php?i=$ingredient"

            api.searchRecipes(fullUrl).enqueue(object : Callback<RecipeResponse> {
                override fun onResponse(call: Call<RecipeResponse>, response: Response<RecipeResponse>) {
                    if (response.isSuccessful) {
                        val meals = response.body()?.meals
                        if (meals != null && meals.isNotEmpty()) {
                            adapter.updateData(meals)
                        } else {
                            Toast.makeText(this@RecipeActivity, "未找到相关食谱", Toast.LENGTH_SHORT).show()
                            adapter.updateData(emptyList())
                        }
                    }
                }

                override fun onFailure(call: Call<RecipeResponse>, t: Throwable) {
                    Toast.makeText(this@RecipeActivity, "搜索失败: ${t.message}", Toast.LENGTH_SHORT).show()
                }
            })
        }
    }
}
