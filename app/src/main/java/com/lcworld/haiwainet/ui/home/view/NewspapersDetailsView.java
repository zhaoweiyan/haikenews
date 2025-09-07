package com.lcworld.haiwainet.ui.home.view;


import com.lcworld.haiwainet.ui.home.bean.newspapers.HWPaperDetailBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.PaperDetailBean;

import mvp.cn.common.MvpView;


/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface NewspapersDetailsView extends MvpView {

    public void setDetailsData(PaperDetailBean bean);

    public void setHWDetailsData(HWPaperDetailBean mResponse);

}
