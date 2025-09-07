package com.lcworld.haiwainet.ui.login.bean

import com.lcworld.haiwainet.framework.network.ServerConstants
import java.io.Serializable

class ProtocolBean : Serializable {
    /**
     * 用户协议
     */
    var videoAgreement: String? = ServerConstants.USER_PROTOCOL

    /**
     * 隐私政策
     */
    var privacyPolicy: String? = ServerConstants.USER_PRIVACY
    /**
     * 谷歌隐私政策
     */
    var PRIVACY_GOOGLE: String? = ServerConstants.USER_PRIVACY_GOOGLE

}