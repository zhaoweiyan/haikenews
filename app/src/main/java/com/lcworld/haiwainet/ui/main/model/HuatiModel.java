package com.lcworld.haiwainet.ui.main.model;

import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * Created by 李振强 on 2018/12/7.
 * QQ:1294668228
 * 微信：lzq1294668228
 * 作用：
 */
public interface HuatiModel extends MvpModel {
    Observable searchHuati(String searchText, int size, int current);
    Observable createHuati(String title,String cover,double longitude,double latitude);


    Observable huatiRefresh(int pageNum,String contentType, String topicId,String word, BaseSwitch baseSwitch);

    Observable huati2(String topicId, int currentPage);

    Observable getHuatiDetail(String topicId);

}
