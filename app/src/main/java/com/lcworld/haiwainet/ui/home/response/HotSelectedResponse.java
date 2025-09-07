package com.lcworld.haiwainet.ui.home.response;

import com.lcworld.haiwainet.cache.bean.NewsBean;
import com.lcworld.haiwainet.framework.network.BaseResponse;

import java.io.Serializable;
import java.util.List;

public class HotSelectedResponse extends BaseResponse implements Serializable {
    private List<NewsBean> content;

    public List<NewsBean> getContent() {
        return content;
    }

    public void setContent(List<NewsBean> content) {
        this.content = content;
    }
}
