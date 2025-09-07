package com.lcworld.haiwainet.framework.network.retrofit;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */

import retrofit2.Call;

/**
 * 文件上传基类
 * Created by：hcs on 2016/10/20 11:29
 * e_mail：aaron1539@163.com
 */
public abstract class BaseFileUpload {

    public abstract Call getFileUploadCall(NetAPI retrofitService);
}
