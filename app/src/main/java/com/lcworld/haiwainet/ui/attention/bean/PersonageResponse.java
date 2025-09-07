package com.lcworld.haiwainet.ui.attention.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.ui.login.bean.UserBean;
import com.lcworld.haiwainet.ui.mine.bean.DynamicBean;
import com.lcworld.haiwainet.ui.mine.bean.SignBean;

import java.util.List;

/**
 * 作者 Wang
 * 日期 2017/11/20.
 * 描述 个人详情解析类
 */
public class PersonageResponse extends BaseResponse {


    private int gCount;
    private int fCount;
    private UserBean ucenterMember;
    private List<DynamicBean> data;
    private DynamicBean upTopic;

    private String concernType;

    private List<SignBean> signs;

    public List<SignBean> getSigns() {
        return signs;
    }

    public void setSigns(List<SignBean> signs) {
        this.signs = signs;
    }

    public String getConcernType() {
        return concernType;
    }

    public void setConcernType(String concernType) {
        this.concernType = concernType;
    }

    public int getGCount() {
        return gCount;
    }

    public void setGCount(int gCount) {
        this.gCount = gCount;
    }

    public UserBean getUcenterMember() {
        return ucenterMember;
    }

    public void setUcenterMember(UserBean ucenterMember) {
        this.ucenterMember = ucenterMember;
    }

    public List<DynamicBean> getData() {
        return data;
    }

    public void setData(List<DynamicBean> data) {
        this.data = data;
    }

    public int getfCount() {
        return fCount;
    }

    public void setfCount(int fCount) {
        this.fCount = fCount;
    }


    public DynamicBean getUpTopic() {
        return upTopic;
    }

    public void setUpTopic(DynamicBean upTopic) {
        this.upTopic = upTopic;
    }


}
