
package com.lcworld.haiwainet.ui.home.model;

import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface OtherNewsModel extends MvpModel {

    Observable queryOtherNews(int pageNum, String contentType, String channelId,String columnId,String word, String circleId, String sort, String mediaId,String mediaType, BaseSwitch baseSwitch);

    Observable queryHotCircle(int pageNum, String circleId, String sort, BaseSwitch baseSwitch);
    Observable advertOut(String advertOut);


    Observable queryHotNews(int pageNo, int pageSize, double currentLongitude, double currentLatitude);

    Observable queryMySmallVideo(int pageNum,String contentType);
}
