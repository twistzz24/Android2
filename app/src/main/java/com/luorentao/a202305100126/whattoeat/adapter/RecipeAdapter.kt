package com.luorentao.a202305100126.whattoeat.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.luorentao.a202305100126.whattoeat.R
import com.luorentao.a202305100126.whattoeat.data.Recipe

// 增加 onItemClick 参数
class RecipeAdapter(
    private var list: List<Recipe> = emptyList(),
    private val onItemClick: (String) -> Unit // 传入 ID
) : RecyclerView.Adapter<RecipeAdapter.ViewHolder>() {

    fun updateData(newList: List<Recipe>) {
        list = newList
        notifyDataSetChanged()
    }

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val img: ImageView = view.findViewById(R.id.item_img)
        val name: TextView = view.findViewById(R.id.item_name)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_restaurant, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]
        holder.name.text = item.name

        holder.itemView.findViewById<View>(R.id.item_rating).visibility = View.GONE
        holder.itemView.findViewById<TextView>(R.id.item_type).text = "点击查看做法" // 提示用户可点击

        Glide.with(holder.itemView.context)
            .load(item.imageUrl)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .into(holder.img)

        // 点击事件：把 ID 传出去
        holder.itemView.setOnClickListener {
            onItemClick(item.id)
        }
    }

    override fun getItemCount() = list.size
}
