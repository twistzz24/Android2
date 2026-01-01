package com.luorentao.a202305100126.whattoeat.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "diary_table")
data class Diary(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val restaurantName: String, // 店名
    val comment: String,        // 评价
    val date: String            // 日期
)
