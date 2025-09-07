package com.lcworld.haiwainet.ui.home.bean

import java.io.Serializable

class AdVertIdBean : Serializable {
    /**
     * 信息流位置
     */
    var flowLocation: Int = 0

    var name: String = ""

    /**
     * 1是开屏 2是海客号顶部 3是信息流置顶下方 4是信息流位置不限
     */
    var id: Int = 0

    /**
     * 广告id
     */
    var advertId: Int = 0

}