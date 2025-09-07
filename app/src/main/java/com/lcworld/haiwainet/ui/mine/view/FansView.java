package com.lcworld.haiwainet.ui.mine.view;

import com.lcworld.haiwainet.ui.home.bean.SearchHaikeHaoBean;

import java.util.List;

import mvp.cn.common.MvpView;

/**
 * Created by Administrator on 2017/11/14 0014.
 */

public interface FansView extends MvpView {
    /**
     * 粉丝
     */
    public void getFan(List<SearchHaikeHaoBean> list);

    public void stopRefresh();

}
