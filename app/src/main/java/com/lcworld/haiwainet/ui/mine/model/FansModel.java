package com.lcworld.haiwainet.ui.mine.model;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * Created by Administrator on 2017/11/14 0014.
 */

public interface FansModel extends MvpModel {
    /**
     * 我的粉丝
     */
    Observable getFans(String memberId,String longitude, String latitude,int pageNo);
}
