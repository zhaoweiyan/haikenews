package com.lcworld.haiwainet.ui.mine.view;

import com.lcworld.haiwainet.ui.mine.bean.SignBean;

import java.util.List;

import mvp.cn.common.MvpView;

/**
 * Created by Administrator on 2017/11/14 0014.
 */

public interface MyTracksView extends MvpView {

    public void setData(List<SignBean> list);


}
