package com.lcworld.haiwainet.ui.main.modelimpl;

import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.main.model.PublishVideoModel;

import java.util.Map;

import rx.Observable;

public class PublishVideoImpl implements PublishVideoModel {
    @Override
    public Observable getImageAuthInfo(String title, String imageExt, String videoId) {
        Observable observer = RetrofitUtils.createApi().getImageAuthInfo(title, imageExt, imageExt);
        return observer;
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

    /**
     *
     * 获取我的圈子
     * @param current
     * @return
     */
    @Override
    public Observable getMyCircle(int current) {
        Observable observer = RetrofitUtils.getBaseAppInstance().getMyCircle(current,20);
        return observer ;
    }

    /**
     *
     * 获取全部圈子
     * @return
     */
    @Override
    public Observable getAllCircle() {
        Observable observer = RetrofitUtils.getBaseAppInstance().getAllCircle("",1,5);
        return observer ;
    }

    @Override
    public Observable publishVideo(Map map) {
        Observable observer = RetrofitUtils.getBaseAppInstance().videoUpload(map);
        return observer ;
    }

    @Override
    public Observable putImage(String[] files,Boolean isCompress) {
        Observable observer = RetrofitUtils.putImage(files, isCompress);
        return observer ;
    }
}
