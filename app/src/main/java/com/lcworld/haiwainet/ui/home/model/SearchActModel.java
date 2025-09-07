package com.lcworld.haiwainet.ui.home.model;

import rx.Observable;

/**
 * Created by 李振强 on 2018/12/3.
 * QQ:1294668228
 * 微信：lzq1294668228
 * 作用：
 */
public interface SearchActModel extends SearchBaseModel {

    /**
     * 海客号搜索
     */
    Observable searchAct(String userId, String searchType,String longitude,String latitude,String orderBy,int pageNo,int pageSize,String str,String id) ;


}
