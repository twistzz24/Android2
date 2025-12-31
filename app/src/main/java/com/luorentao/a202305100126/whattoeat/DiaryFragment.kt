package com.luorentao.a202305100126.whattoeat

import android.app.AlertDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.luorentao.a202305100126.whattoeat.adapter.DiaryAdapter
import com.luorentao.a202305100126.whattoeat.data.AppDatabase
import com.luorentao.a202305100126.whattoeat.data.Diary
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class DiaryFragment : Fragment() {

    private lateinit var database: AppDatabase
    private lateinit var adapter: DiaryAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_diary, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        database = AppDatabase.getDatabase(requireContext())

        // 初始化 Adapter，传入点击和长按的处理逻辑
        adapter = DiaryAdapter(
            onItemClick = { diary -> showEditDialog(diary) },       // 点击 -> 编辑
            onItemLongClick = { diary -> showDeleteDialog(diary) }  // 长按 -> 删除
        )

        val recyclerView = view.findViewById<RecyclerView>(R.id.recycler_view)
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(context)

        database.diaryDao().getAllDiaries().observe(viewLifecycleOwner) { diaries ->
            adapter.submitList(diaries)
        }

        view.findViewById<FloatingActionButton>(R.id.fab_add).setOnClickListener {
            showAddDialog()
        }
    }

    // --- 新增：添加日记 ---
    private fun showAddDialog() {
        showDiaryDialog(null) // 传入 null 表示是新增模式
    }

    // --- 新增：编辑日记 ---
    private fun showEditDialog(diary: Diary) {
        showDiaryDialog(diary) // 传入 diary 对象表示是编辑模式
    }

    // --- 通用的弹窗方法 (新增和编辑共用) ---
    private fun showDiaryDialog(existingDiary: Diary?) {
        val context = requireContext()
        val layout = LinearLayout(context)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(50, 40, 50, 10)

        val nameInput = EditText(context)
        nameInput.hint = "店名"
        layout.addView(nameInput)

        val commentInput = EditText(context)
        commentInput.hint = "评价"
        layout.addView(commentInput)

        // 如果是编辑模式，回填数据
        if (existingDiary != null) {
            nameInput.setText(existingDiary.restaurantName)
            commentInput.setText(existingDiary.comment)
        }

        val title = if (existingDiary == null) "记一笔" else "修改日记"

        AlertDialog.Builder(context)
            .setTitle(title)
            .setView(layout)
            .setPositiveButton("保存") { _, _ ->
                val name = nameInput.text.toString()
                val comment = commentInput.text.toString()
                if (name.isNotEmpty()) {
                    if (existingDiary == null) {
                        // 新增
                        saveNewDiary(name, comment)
                    } else {
                        // 更新：需要复制旧对象的 ID，否则会变成插入新数据
                        val updatedDiary = existingDiary.copy(
                            restaurantName = name,
                            comment = comment,
                            // date 可以选择更新或保持原样，这里我们更新时间
                            date = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
                        )
                        updateDiary(updatedDiary)
                    }
                }
            }
            .setNegativeButton("取消", null)
            .show()
    }

    // --- 新增：删除确认弹窗 ---
    private fun showDeleteDialog(diary: Diary) {
        AlertDialog.Builder(requireContext())
            .setTitle("删除日记")
            .setMessage("确定要删除这条关于“${diary.restaurantName}”的记录吗？")
            .setPositiveButton("删除") { _, _ ->
                deleteDiary(diary)
            }
            .setNegativeButton("取消", null)
            .show()
    }

    // --- 数据库操作 (后台线程) ---

    private fun saveNewDiary(name: String, comment: String) {
        val date = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
        val diary = Diary(restaurantName = name, comment = comment, date = date)
        Thread { database.diaryDao().insert(diary) }.start()
    }

    private fun updateDiary(diary: Diary) {
        Thread { database.diaryDao().update(diary) }.start()
    }

    private fun deleteDiary(diary: Diary) {
        Thread { database.diaryDao().delete(diary) }.start()
        // 这里的 Toast 其实应该在主线程显示，不过简单的先这样写
    }
}
