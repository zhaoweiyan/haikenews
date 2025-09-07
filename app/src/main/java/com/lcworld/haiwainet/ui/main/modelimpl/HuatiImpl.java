package com.lcworld.haiwainet.ui.main.modelimpl;

import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.main.model.HuatiModel;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;

import rx.Observable;

/**
 * Created by 李振强 on 2018/12/7.
 * QQ:1294668228
 * 微信：lzq1294668228
 * 作用：
 */
public class HuatiImpl implements HuatiModel {
    @Override
    public Observable searchHuati(String searchText, int size, int current) {
        Observable observer = RetrofitUtils.getBaseAppInstance().searchHuati(searchText, size, current);
        return observer;
    }

    @Override
    public Observable huatiRefresh(int pageNum,String contentType, String topicId,String word, BaseSwitch baseSwitch) {
        Observable observer = RetrofitUtils.getBaseAppInstance().queryHuatiDetail(pageNum, contentType, topicId,word, baseSwitch);
        return observer;
    }

    @Override
    public Observable huati2(String topicId, int currentPage) {
        Observable observer = RetrofitUtils.getBaseAppInstance().huati(topicId, currentPage);
        return observer;
    }

    @Override
    public Observable getHuatiDetail(String topicId) {
        Observable observer = RetrofitUtils.getBaseAppInstance().getHuatiDetail(topicId);
        return observer;

    }

    @Override
    public Observable createHuati(String title,String cover,double longitude,double latitude) {
        Observable observer = RetrofitUtils.getBaseAppInstance().createHuati(title,"",longitude,latitude);
        return observer ;
    }

}
