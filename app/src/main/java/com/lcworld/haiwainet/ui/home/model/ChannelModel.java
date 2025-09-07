package com.lcworld.haiwainet.ui.home.model;

import android.content.Context;

import com.lcworld.haiwainet.ui.home.bean.NewChannelBean;

import java.util.List;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface ChannelModel extends MvpModel {

    Observable column(Context context, String userId);

    Observable saveColumn(List<NewChannelBean> cloumIds);

//    Observable updateUserColumns(String userId, String cloumIds);
//
//    Observable deleteUserColumn(String userId, String columnId);
//
//    Observable saveUserColumn(String userId, String columnId);

}
