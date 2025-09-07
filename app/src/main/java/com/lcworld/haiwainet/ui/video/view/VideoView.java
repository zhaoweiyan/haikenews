package com.lcworld.haiwainet.ui.video.view;

import com.lcworld.haiwainet.ui.video.bean.ColumnBean;
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse;

import java.util.List;

import mvp.cn.common.MvpView;


/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface VideoView extends MvpView {

    public void setData(List<ColumnBean> list);
    void setRelateVideo(BaseSearchResponse baseSearchResponse);
}
