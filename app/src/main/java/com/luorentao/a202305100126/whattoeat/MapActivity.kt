package com.luorentao.a202305100126.whattoeat

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.webkit.GeolocationPermissions
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MapActivity : AppCompatActivity() {

    private lateinit var webView: WebView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_map)

        webView = findViewById(R.id.webview_map)
        val fabBack = findViewById<FloatingActionButton>(R.id.fab_back)

        // 1. 配置 WebView
        val settings = webView.settings
        settings.javaScriptEnabled = true
        settings.domStorageEnabled = true
        settings.databaseEnabled = true
        settings.setGeolocationEnabled(true) // 允许定位

        webView.webViewClient = WebViewClient()

        // 关键点：重写 WebChromeClient 以处理网页的定位请求
        webView.webChromeClient = object : WebChromeClient() {
            override fun onGeolocationPermissionsShowPrompt(
                origin: String?,
                callback: GeolocationPermissions.Callback?
            ) {
                // 自动同意网页的定位请求
                callback?.invoke(origin, true, false)
            }
        }

        // 2. 检查并请求系统权限
        checkPermissionAndLoad()

        fabBack.setOnClickListener {
            finish()
        }
    }

    private fun checkPermissionAndLoad() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
            != PackageManager.PERMISSION_GRANTED) {

            // 如果没权限，就去申请
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION),
                1001
            )
        } else {
            // 如果已有权限，直接加载
            loadMap()
        }
    }

    // 处理权限申请结果
    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == 1001) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // 用户同意了，加载地图
                loadMap()
            } else {
                Toast.makeText(this, "需要定位权限才能显示周围美食哦", Toast.LENGTH_SHORT).show()
                // 即使用户拒绝，也加载地图，只是没定位
                loadMap()
            }
        }
    }

    private fun loadMap() {
        // 加载高德地图移动版
        webView.loadUrl("https://m.amap.com/search/mapview/keywords=美食")
    }
}
