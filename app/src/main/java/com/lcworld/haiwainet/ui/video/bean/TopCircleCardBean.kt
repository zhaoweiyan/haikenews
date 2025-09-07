package com.lcworld.haiwainet.ui.video.bean

import com.lcworld.haiwainet.ui.circle.bean.CircleBean
import java.io.Serializable

class TopCircleCardBean : Serializable {

    var likeCircle:CircleBean?=CircleBean()
    var circle= mutableListOf<CircleBean>()
    var live= mutableListOf<BaseSearchBean>()
}