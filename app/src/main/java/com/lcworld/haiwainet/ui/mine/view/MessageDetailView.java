package com.lcworld.haiwainet.ui.mine.view;

import com.lcworld.haiwainet.ui.mine.bean.MessageDetailBean;

import java.util.List;

import mvp.cn.common.MvpView;

/**
 * Created by 李振强 on 2018/11/25.
 * QQ:1294668228
 * 微信：lzq1294668228
 * 作用：
 */
public interface MessageDetailView extends MvpView {
   public void setData(List<MessageDetailBean> data);

   public void deleteSucc();

    public void stopRefresh();
}
