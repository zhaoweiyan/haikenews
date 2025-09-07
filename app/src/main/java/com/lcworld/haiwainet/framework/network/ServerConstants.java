package com.lcworld.haiwainet.framework.network;

import com.lcworld.haiwainet.framework.application.SoftApplication;

/**
 * 服务器
 */
public interface ServerConstants {
    String BASE_URL = SoftApplication.BASE_URL;

    /**
     * 文本协议H5地址：    20231011 美如给的默认地址
     * 测试：http://test-mk.haiwainet.cn/protocoltemplate/index.html?protocolId=
     * 生产：http://mk.haiwainet.cn/protocoltemplate/index.html?protocolId=
     *
     *
     * 生产的隐私政策地址-调用接口获取
     * 国内:
     * https://mk.haiwainet.cn/protocoltemplate/index.html?protocolId=2#/
     * 谷歌:
     * https://mk.haiwainet.cn/protocoltemplate/index.html?protocolId=8#/
     *
     */
    /**
     * 用户协议
     */
    String USER_PROTOCOL = "http://mk.haiwainet.cn/agreement1.html";
    /**
     * 隐私政策
     */
    String USER_PRIVACY = "http://mk.haiwainet.cn/privacy.html";
    /**
     * 谷歌隐私政策
     */
    String USER_PRIVACY_GOOGLE = "http://mk.haiwainet.cn/news_googleplay_privacy.html";
    /**
     * 注销协议
     */
    String USER_WITHDRAW_URL = "https://mk.haiwainet.cn/news_cancellation.html";

    String API_IMAGE = BASE_URL + "api-file/";

    //话题分享和动态详情分享前缀
    String API_TOPIC_SHARE = "http://mk.haiwainet.cn/topic/topic.html?topicId=";
    String API_DYNAMIC_SHARE = "http://mk.haiwainet.cn/trend/trend.html?trendId=";


}
