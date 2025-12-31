package com.luorentao.a202305100126.whattoeat

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.RecyclerView
import com.luorentao.a202305100126.whattoeat.adapter.RestaurantAdapter
import com.luorentao.a202305100126.whattoeat.data.Restaurant
import com.luorentao.a202305100126.whattoeat.network.ApiService
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class ExploreFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_explore, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<View>(R.id.fab_recipe).setOnClickListener {
            startActivity(android.content.Intent(requireContext(), RecipeActivity::class.java))
        }

        view.findViewById<View>(R.id.fab_map).setOnClickListener {
            val intent = android.content.Intent(requireContext(), MapActivity::class.java)
            startActivity(intent)
        }

        val recyclerView = view.findViewById<RecyclerView>(R.id.recycler_explore)
        val loadingBar = view.findViewById<ProgressBar>(R.id.loading_bar)

        val adapter = RestaurantAdapter()
        recyclerView.adapter = adapter

        // 1. 创建 Retrofit 实例
        val retrofit = Retrofit.Builder()
            .baseUrl("https://run.mocky.io/") // 基础地址
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val api = retrofit.create(ApiService::class.java)

        // 2. 发起请求
        api.getRecommendations().enqueue(object : Callback<List<Restaurant>> {
            override fun onResponse(call: Call<List<Restaurant>>, response: Response<List<Restaurant>>) {
                loadingBar.visibility = View.GONE
                if (response.isSuccessful) {
                    val list = response.body() ?: emptyList()
                    adapter.updateData(list)
                } else {
                    Toast.makeText(context, "加载失败: ${response.code()}", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<List<Restaurant>>, t: Throwable) {
                loadingBar.visibility = View.GONE
                // 网络失败时，我们可以为了演示效果，手动填充一些假数据
                // 这样即使答辩时没网也能展示东西 (防挂科策略)
                val fallbackList = listOf(
                    Restaurant(1, "西径食堂(离线)", "食堂", 4.0f, ""),
                    Restaurant(2, "曼波烧烤(离线)", "烧烤", 4.8f, "")
                )
                adapter.updateData(fallbackList)
                Toast.makeText(context, "网络错误，显示离线数据", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
