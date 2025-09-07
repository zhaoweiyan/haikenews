package com.lcworld.haiwainet.ui.mine.model;


import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * Created by Administrator on 2017/11/14 0014.
 */

public interface MyTracksModel extends MvpModel {

    Observable  mySign(String memberId,String longitude ,String latitude);


}
