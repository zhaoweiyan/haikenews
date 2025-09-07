package com.lcworld.haiwainet.ui.home.modelimpl;

import android.content.Context;

import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.home.model.HomeModel;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;

import java.util.Map;

import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 读报
 */

public class HomeImpl implements HomeModel {

    /**
     * 栏目列表
     */
    @Override
    public Observable column(Context context,String productCode) {
        Observable observer = RetrofitUtils.getBaseAppInstance().column(context,productCode);
        return observer ;
    }

    @Override
    public Observable tag(String tagId) {
//        Observable observer = RetrofitUtils.getInstance().tag(tagId);
        return null ;
    }

    @Override
    public Observable getVideoAuthInfo(String title,String objectVideoName, String objectVideoPath, String objectImagePath) {
        Observable observer = RetrofitUtils.createApi().getVideoAuthInfo(title,  objectVideoName, objectVideoPath, objectImagePath);
        return observer;
    }

    @Override
    public Observable refreshVideoAuthInfo(String videoId) {
        Observable observer = RetrofitUtils.createApi().refreshVideoAuthInfo(videoId);
        return observer;
    }

    @Override
    public Observable publishVideo(Map map) {
        Observable observer = RetrofitUtils.getBaseAppInstance().videoUpload(map);
        return observer ;
    }


}
