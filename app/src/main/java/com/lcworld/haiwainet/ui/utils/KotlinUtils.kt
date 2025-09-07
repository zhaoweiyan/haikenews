package com.lcworld.haiwainet.ui.utils

import android.os.Handler
import android.os.Looper

class KotlinUtils {

    val mainThread by lazy {
        Handler(Looper.getMainLooper())
    }

     fun onUI(callback: () -> Unit) {
        mainThread.post(callback)
    }
}