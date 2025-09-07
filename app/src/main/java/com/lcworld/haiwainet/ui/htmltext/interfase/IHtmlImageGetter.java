package com.lcworld.haiwainet.ui.htmltext.interfase;

import android.text.Html;

/**
 * 作者: Created by AdminFun
 * 邮箱: 614484070@qq.com
 * 创建: 2018/12/25
 * 修改: 2018/12/25
 * 版本: v1.0.0
 */
public interface IHtmlImageGetter extends Html.ImageGetter {

    /**
     * Assets资源
     */
    String MODEL_ASSETS = "assets://";

    /**
     * 本地资源
     */
    String MODEL_FILE = "file://";

    /**
     * 项目资源
     */
    String MODEL_DRAWABLE = "drawable://";

    /**
     * 网络资源
     */
    String MODEL_HTTP = "http://";

    /**
     * 网络资源:HTTPS
     */
    String MODEL_HTTPS = "https://";
}