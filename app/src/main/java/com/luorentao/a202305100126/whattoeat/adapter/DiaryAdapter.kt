package com.luorentao.a202305100126.whattoeat.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.luorentao.a202305100126.whattoeat.data.Diary

class DiaryAdapter(
    // 传入两个回调函数
    private val onItemClick: (Diary) -> Unit,
    private val onItemLongClick: (Diary) -> Unit
) : ListAdapter<Diary, DiaryAdapter.DiaryViewHolder>(DiaryComparator()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DiaryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(android.R.layout.simple_list_item_2, parent, false)
        return DiaryViewHolder(view)
    }

    override fun onBindViewHolder(holder: DiaryViewHolder, position: Int) {
        val current = getItem(position)
        holder.bind(current)

        // 设置点击事件 -> 编辑
        holder.itemView.setOnClickListener {
            onItemClick(current)
        }

        // 设置长按事件 -> 删除
        holder.itemView.setOnLongClickListener {
            onItemLongClick(current)
            true // 返回 true 表示事件已被消费，不会触发点击事件
        }
    }

    class DiaryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val titleView: TextView = itemView.findViewById(android.R.id.text1)
        private val subtitleView: TextView = itemView.findViewById(android.R.id.text2)

        fun bind(diary: Diary) {
            titleView.text = diary.restaurantName
            subtitleView.text = "${diary.date}: ${diary.comment}"
        }
    }

    class DiaryComparator : DiffUtil.ItemCallback<Diary>() {
        override fun areItemsTheSame(oldItem: Diary, newItem: Diary): Boolean = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Diary, newItem: Diary): Boolean = oldItem == newItem
    }
}
