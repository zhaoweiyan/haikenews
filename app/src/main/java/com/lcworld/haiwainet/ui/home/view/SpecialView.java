package com.lcworld.haiwainet.ui.home.view;


import com.lcworld.haiwainet.ui.home.response.SpecialDetailResponse;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.List;

import mvp.cn.common.MvpView;


/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface SpecialView extends MvpView {

    void setData(SpecialDetailResponse mResponse);

    void setMoreData(List<BaseSearchBean> list, int index);

}
