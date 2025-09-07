package com.lcworld.haiwainet.ui.mine.model;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * Created by Lenovo on 2017/11/23.
 */

public interface MyPersonalModel extends MvpModel {
    Observable getUserInfo(String mediaType,String media_id);
    Observable getAuthorizationBinding(String loginType, String thirdCode, String thirdToken);
    Observable getAuthorizationRelieve(String loginType);
    Observable getAuthorizationList();
    Observable thirdpartlogin(String loginType , String thirdCode, String weiboToken);
    Observable message();
}
