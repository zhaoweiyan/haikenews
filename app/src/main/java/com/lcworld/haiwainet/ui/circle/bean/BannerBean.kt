package com.lcworld.haiwainet.ui.circle.bean

import java.io.Serializable

class BannerBean : Serializable {
    /**
     * 推荐位id
     */
    var id: Int = 0

    /**
     *圈子id
     */
    var circleId: Int = 0
    var contentType: String = ""

    /**
     *   内容id
     */
    var contentCode: String = ""
    var title: String = ""
    var coverUrl: String = ""
    var outLink: String = ""
    var createTime: String = ""
    var updateTime: String = ""

}