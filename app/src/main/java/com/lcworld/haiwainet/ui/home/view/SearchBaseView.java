package com.lcworld.haiwainet.ui.home.view;

import com.lcworld.haiwainet.ui.home.bean.SearchWordBean;

import java.util.List;

import mvp.cn.common.MvpView;

/**
 * Created by 李振强 on 2018/12/3.
 * QQ:1294668228
 * 微信：lzq1294668228
 * 作用：
 */
public interface SearchBaseView extends MvpView {

    /**
     * 历史记录
     */
    public void setHotWordData(List<SearchWordBean> historyList, List<SearchWordBean> wordList);

    public void stopRefresh();
}
