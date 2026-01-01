package com.luorentao.a202305100126.whattoeat.data

data class Restaurant(
    val id: Int,
    val name: String,
    val type: String, // 比如 "火锅"
    val rating: Float, // 评分
    val imageUrl: String // 图片链接
)
