package com.lcworld.haiwainet.ui.home.modelimpl;


import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.home.model.SearchTopicModel;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;

import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 新鲜事搜索
 */

public class SearchTopicImpl implements SearchTopicModel {

    /**
     * 综合新闻搜索
     */
    @Override
    public Observable queryOtherNews(int pageNum, String contentType, String word, BaseSwitch baseSwitch) {
        Observable observer = RetrofitUtils.getBaseAppInstance().queryAllType(pageNum, contentType, "", "",word, "", "", "", baseSwitch);
        return observer;
    }

    /**
     * 搜索历史/热词推荐
     */
    @Override
    public Observable searchHotWordData() {
        Observable observer = RetrofitUtils.getBaseAppInstance().searchHotWordData();
        return observer ;
    }

}
