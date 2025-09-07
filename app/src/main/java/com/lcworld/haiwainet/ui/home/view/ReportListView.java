package com.lcworld.haiwainet.ui.home.view;


import com.lcworld.haiwainet.ui.home.bean.SearchHaikeHaoBean;
import com.lcworld.haiwainet.ui.mine.bean.DynamicBean;
import com.lcworld.haiwainet.ui.mine.bean.IndexMapBean;

import java.util.List;

import mvp.cn.common.MvpView;


/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface ReportListView extends MvpView {

    public void setAttData(List<SearchHaikeHaoBean> list);

    public void setDynamictData(List<DynamicBean> list);

    // create by lugq
    void addTocicOverlayNew(List<IndexMapBean> list);
}
