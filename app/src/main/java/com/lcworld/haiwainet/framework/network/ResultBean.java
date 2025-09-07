package com.lcworld.haiwainet.framework.network;

/**
 * 作者 Wang
 * 日期 2017/11/14.
 * 描述 接口返回数据的基本信息
 */

public class ResultBean {
    /**
     * errorCode : -3
     * errorMsg :
     * responseTimestamp : 1510627863
     * httpResponseCode : 404
     * hasMoreData : false
     */

    private int errorCode;
    private String errorMsg;
    private int responseTimestamp;
    private String httpResponseCode;
    private boolean hasMoreData;

    public int getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(int errorCode) {
        this.errorCode = errorCode;
    }

    public String getErrorMsg() {
        return errorMsg;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }

    public int getResponseTimestamp() {
        return responseTimestamp;
    }

    public void setResponseTimestamp(int responseTimestamp) {
        this.responseTimestamp = responseTimestamp;
    }

    public String getHttpResponseCode() {
        return httpResponseCode;
    }

    public void setHttpResponseCode(String httpResponseCode) {
        this.httpResponseCode = httpResponseCode;
    }

    public boolean isHasMoreData() {
        return hasMoreData;
    }

    public void setHasMoreData(boolean hasMoreData) {
        this.hasMoreData = hasMoreData;
    }
}
