package com.lcworld.haiwainet.ui.nearby.model;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 附近的新鲜事
 */
public interface PersonModel extends MvpModel {

    Observable nearPeoplesNew(String memberId, Double locLon, Double locLat, String topLeftLon, String topLeftLat,
                              String bottomRightLon, String bottomRightLat, String scale, int days,
                              int pageNo);
}
