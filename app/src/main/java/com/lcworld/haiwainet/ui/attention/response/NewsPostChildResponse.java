package com.lcworld.haiwainet.ui.attention.response;

import com.lcworld.haiwainet.framework.network.BaseResponse;

public class NewsPostChildResponse extends BaseResponse {
    private CommentDataChildBean data;

    public CommentDataChildBean getData() {
        return data;
    }

    public void setData(CommentDataChildBean data) {
        this.data = data;
    }
}
