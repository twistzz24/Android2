package com.luorentao.a202305100126.whattoeat.data


import com.luorentao.a202305100126.whattoeat.data.Diary
import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Update
import androidx.room.Delete
import androidx.room.Query

@Dao
interface DiaryDao {
    @Insert
     fun insert(diary: Diary)

    @Update
    fun update(diary: Diary)

    @Delete
    fun delete(diary: Diary)

    @Query("SELECT * FROM diary_table ORDER BY id DESC")
    fun getAllDiaries(): LiveData<List<Diary>>
}
