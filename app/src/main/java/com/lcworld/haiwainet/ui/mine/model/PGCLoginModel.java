package com.lcworld.haiwainet.ui.mine.model;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * 个人信息页
 * Created by Lenovo on 2017/11/20.
 */

public interface PGCLoginModel extends MvpModel {

    Observable getPgcLogin(String email, String password,String pgcId);
    Observable getUserInfo(String media_id);
}