package com.lcworld.haiwainet.ui.home.modelimpl;

import android.content.Context;

import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;

import mvp.cn.rx.MvpModel;
import rx.Observable;

public interface ConsulModel extends MvpModel {
    Observable consulChannel(String channelCode);
    Observable securityReminder(String contentType, String columnId, String sort, BaseSwitch baseSwitch);

    /**
     * 获取详情
     */
    Observable queryAllType(Context context, int pageNum, String contentType, String columnId, String word, String circleId, String sort, String ids, String templateType, BaseSwitch baseSwitch);

    /**
     * 获取详情
     */
    Observable queryOtherNews(int pageNum, String contentType, String channelId,String columnId,String word, String circleId, String sort, String mediaId,String mediaType, BaseSwitch baseSwitch);

}
