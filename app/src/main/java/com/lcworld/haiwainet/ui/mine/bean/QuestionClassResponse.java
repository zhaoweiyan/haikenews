package com.lcworld.haiwainet.ui.mine.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;

import java.util.List;

public class QuestionClassResponse extends BaseResponse {
    public List<QuestionClassBean> getData() {
        return data;
    }

    public void setData(List<QuestionClassBean> data) {
        this.data = data;
    }

    public  List<QuestionClassBean> data;
}
