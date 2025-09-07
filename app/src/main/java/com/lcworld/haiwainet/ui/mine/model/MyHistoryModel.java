package com.lcworld.haiwainet.ui.mine.model;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * 个人信息页
 * Created by Lenovo on 2017/11/20.
 */

public interface MyHistoryModel extends MvpModel {

    Observable getMyHistoryData(int  current, int size,String relatedType);

    Observable deleteMyHistoryData(String ids);

}