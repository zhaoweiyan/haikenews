package com.lcworld.haiwainet.ui.home.modelimpl;


import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.home.model.LiveCommentModel;
import com.lcworld.haiwainet.ui.home.model.LiveModel;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;

import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 推荐页
 */

public class LiveCommentImpl implements LiveCommentModel {


    @Override
    public Observable sendLiveMessage(String json) {
        Observable observer = RetrofitUtils.getBaseAppInstance().sendLiveMessage(json);
        return observer;
    }

    @Override
    public Observable getLiveHistoryMessage(int current, String liveId, int size, String barrageTypes) {
        Observable observer = RetrofitUtils.getBaseAppInstance().getLiveHistoryMessage(current, liveId, size, barrageTypes);
        return observer;
    }

}
