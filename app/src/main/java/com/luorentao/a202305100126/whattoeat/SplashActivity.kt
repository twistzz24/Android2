package com.luorentao.a202305100126.whattoeat

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Handler
import android.os.Looper

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        // 使用 Handler 延迟 2000 毫秒 (2秒) 后跳转
        Handler(Looper.getMainLooper()).postDelayed({
            // 跳转到 MainActivity
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            // 关闭当前页面，防止用户按返回键回到启动页
            finish()
        }, 2000)
    }
}
