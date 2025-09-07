package com.lcworld.haiwainet.ui.video.bean

import java.io.Serializable

class RecommendInfo : Serializable {
    /**
     *    有更好的方法，之所以使用get set是为了尽快熟悉kotlin
     *     var name: String = ""
     *     var age: Int = 0
     *     refreshCode强制清空码，只有首页那里需要，其他地方不需要  20230823 吕杰宇鹏
     */

    var lastTime:String=""
    var refreshCode:String=""
    var current: Int = 0
        get() = field
        set(value) {
            field = value
        }
}