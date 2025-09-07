package com.aliyun.apsara.alivclittlevideo.net.data;

import com.aliyun.apsara.alivclittlevideo.sts.StsTokenInfo;

/**
 * http response
 * 包含公共部分和独有部分
 */
public class LittleHttpResponse {
    public boolean result;
    public String requestId;
    public String message;
    public int code;



    /**
     * 生成随机用户
     */
    public class LittleUserInfoResponse extends LittleHttpResponse {
        public LittleUserInfo data;
        @Override
        public String toString() {
            return "LittleUserInfoResponse{" +
                   "userData=" + data +
                   '}';
        }
    }
    /**
     * 获取sts信息
     */
    public class LittleStsInfoResponse extends LittleHttpResponse {
        public StsTokenInfo data;
    }
}
