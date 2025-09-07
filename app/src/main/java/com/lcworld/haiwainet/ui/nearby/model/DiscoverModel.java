package com.lcworld.haiwainet.ui.nearby.model;

import android.content.Context;

import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;

import mvp.cn.rx.MvpModel;
import rx.Observable;
public interface DiscoverModel extends MvpModel {
    /**
     * 获取详情
     */
    Observable queryAllType(Context context, int pageNum, String contentType, String columnId, String word, String circleId, String sort, String ids,String templateType,BaseSwitch baseSwitch);

    Observable ad(int advertCode);
    Observable getAdVert(int id);
}
