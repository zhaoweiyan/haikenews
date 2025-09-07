package com.lcworld.haiwainet.ui.home.view;


import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse;

import java.util.List;

import mvp.cn.common.MvpView;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface NewsDetailView extends MvpView {
    public void setVideoDetails(List<BaseSearchBean> baseSearchBean);
    public void setVideoDetailsFail();

}
