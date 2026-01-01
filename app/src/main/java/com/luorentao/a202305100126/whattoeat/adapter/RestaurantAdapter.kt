package com.luorentao.a202305100126.whattoeat.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.luorentao.a202305100126.whattoeat.R
import com.luorentao.a202305100126.whattoeat.data.Restaurant

class RestaurantAdapter(private var list: List<Restaurant> = emptyList()) :
    RecyclerView.Adapter<RestaurantAdapter.ViewHolder>() {

    fun updateData(newList: List<Restaurant>) {
        list = newList
        notifyDataSetChanged()
    }

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val img: ImageView = view.findViewById(R.id.item_img)
        val name: TextView = view.findViewById(R.id.item_name)
        val type: TextView = view.findViewById(R.id.item_type)
        val rating: TextView = view.findViewById(R.id.item_rating)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        // 这里我们需要一个新的布局文件 item_restaurant，稍后创建
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_restaurant, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]
        holder.name.text = item.name
        holder.type.text = item.type
        holder.rating.text = "评分: ${item.rating}"

        // 使用 Glide 加载图片
        Glide.with(holder.itemView.context)
            .load(item.imageUrl)
            .placeholder(android.R.drawable.ic_menu_gallery) // 加载中占位图
            .into(holder.img)
    }

    override fun getItemCount() = list.size
}
