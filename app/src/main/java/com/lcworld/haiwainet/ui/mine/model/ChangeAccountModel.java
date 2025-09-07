package com.lcworld.haiwainet.ui.mine.model;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * 个人信息页
 * Created by Lenovo on 2017/11/20.
 */

public interface ChangeAccountModel extends MvpModel {

    Observable getPgcList( );
    Observable getPgcLogin(String email,String password,String pgcId);
    Observable searchMediainfo(String searchType, String mediaId);
    Observable refreshToken(String refreshToken);
}