package com.changan.qiyuan.desktop

import android.app.Application
import android.util.Log
import com.changan.sda.opensdk.client.CaOpenSdkManager
import com.changan.sda.opensdk.client.OpenSdkInitCallback

/**
 * Application 入口
 * 负责启源 A06 OpenSDK 的全局初始化
 */
class App : Application() {

    companion object {
        private const val TAG = "QiyuanDesktop"
        var sdkReady = false
            private set
    }

    override fun onCreate() {
        super.onCreate()
        initOpenSdk()
    }

    private fun initOpenSdk() {
        try {
            CaOpenSdkManager.getInstance().init(this, object : OpenSdkInitCallback {
                override fun onInitSuccess() {
                    sdkReady = true
                    Log.i(TAG, "启源 OpenSDK 初始化成功")
                }

                override fun onInitError(errorMsg: String?) {
                    sdkReady = false
                    Log.e(TAG, "启源 OpenSDK 初始化失败: $errorMsg — 将使用 Mock 数据")
                }
            })
        } catch (e: Exception) {
            sdkReady = false
            Log.w(TAG, "启源 OpenSDK 不可用（非车机环境）: ${e.message}")
        }
    }
}
