package com.lcworld.haiwainet.ui.home.response;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.ui.home.bean.CommentDataBean;

/**
 * Created by Administrator on 2018/1/21.
 */

public class NewsPostResponse extends BaseResponse {
    private CommentDataBean data;

    public CommentDataBean getData() {
        return data;
    }

    public void setData(CommentDataBean data) {
        this.data = data;
    }
}
