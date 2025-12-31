package com.luorentao.a202305100126.whattoeat

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. 找到底部导航栏 View
        val navView: BottomNavigationView = findViewById(R.id.nav_view)

        // 2. 找到 Fragment 容器 (NavHostFragment)
        // 注意：这里不能直接 findViewById，因为是 FragmentContainerView
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment

        val navController = navHostFragment.navController

        // 3. 将底部导航栏与控制器绑定
        navView.setupWithNavController(navController)
    }
}
