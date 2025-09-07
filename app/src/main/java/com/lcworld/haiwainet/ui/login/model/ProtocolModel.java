package com.lcworld.haiwainet.ui.login.model;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface ProtocolModel extends MvpModel {

    Observable getProtocol();
}
