package com.lcworld.haiwainet.ui.nearby.view;


import com.lcworld.haiwainet.ui.mine.bean.DynamicBean;
import com.lcworld.haiwainet.ui.mine.bean.IndexMapBean;

import java.util.List;

import mvp.cn.common.MvpView;


/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface NearbyView extends MvpView {

//    public void setAttData(List<AttentionUserBean> list);

    public void setDynamictData(List<DynamicBean> list);

    // create by lugq
    void addTocicOverlayNew(List<IndexMapBean> list);

}
