package com.lcworld.haiwainet.ui.home.view;

import com.lcworld.haiwainet.ui.home.bean.SearchHaikeHaoBean;

import java.util.List;

public interface SearchHaikeHaoView extends SearchBaseView {

    public void setData(List<SearchHaikeHaoBean> list);

    /**
     * 不感兴趣设置成功
     */
    public void setNewUninterested();
}
