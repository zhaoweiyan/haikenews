package com.lcworld.haiwainet.ui.mine.model;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * Created by 李振强 on 2018/11/25.
 * QQ:1294668228
 * 微信：lzq1294668228
 * 作用：
 */
public interface MessageDetailModle extends MvpModel {
    Observable messageDetail(String userCode, String messagetype);

    Observable delete(String ids);
}
