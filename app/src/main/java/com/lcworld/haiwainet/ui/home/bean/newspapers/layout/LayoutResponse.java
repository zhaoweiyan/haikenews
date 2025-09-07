package com.lcworld.haiwainet.ui.home.bean.newspapers.layout;

import java.util.List;

/**
 * 作者 Wang
 * 日期 2017/11/10.
 * 描述
 */

public class LayoutResponse {


    private String code;
    private String message;

    private List<LayoutBean> data;

    public List<LayoutBean> getData() {
        return data;
    }

    public void setData(List<LayoutBean> data) {
        this.data = data;
    }


    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }


}
