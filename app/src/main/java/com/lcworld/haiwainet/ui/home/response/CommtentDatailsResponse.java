package com.lcworld.haiwainet.ui.home.response;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.ui.attention.bean.CommentBean;

/**
 * 作者 Wang
 * 日期 2017/11/20.
 * 描述 cms评论详情的解析类
 */

public class CommtentDatailsResponse extends BaseResponse {

    /**
     * status : 200
     * message : success
     * data : [{"siteId":null,"status":null,"createTime":1509621744000,"lastModifyTime":1509621747000,"countryId":1,"countryName":"中国","id":1}]
     */

    private CommentBean data;

    public CommentBean getData() {
        return data;
    }

    public void setData(CommentBean data) {
        this.data = data;
    }









}
