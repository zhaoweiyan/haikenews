package com.lcworld.haiwainet.ui.mine.view;

import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.List;

import mvp.cn.common.MvpView;

/**
 * Created by Lenovo on 2017/11/20.
 */

public interface MyHistoryView extends MvpView {

    public void getMyHistoryDataSucc(List<BaseSearchBean> baseSearchBeanList);

    public void deleteMyHistoryDataSucc();

}
