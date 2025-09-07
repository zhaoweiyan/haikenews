package com.lcworld.haiwainet.ui.home.bean.newspapers;

import com.lcworld.haiwainet.ui.home.bean.WrapContent;

import java.util.List;

public class AdContentBean implements WrapContent {
    private int id;
    private String advertCode;
    private String advertName;

    public int position=1;  //广告位所在位置,从置顶最后一个位置，开始算起


    private List<AdBean> contentMaterialList;




    public String getAdvertCode() {
        return advertCode;
    }

    public void setAdvertCode(String advertCode) {
        this.advertCode = advertCode;
    }

    public String getAdvertName() {
        return advertName;
    }

    public void setAdvertName(String advertName) {
        this.advertName = advertName;
    }

    public List<AdBean> getContentMaterialList() {
        return contentMaterialList;
    }

    public void setContentMaterialList(List<AdBean> contentMaterialList) {
        this.contentMaterialList = contentMaterialList;
    }
}
