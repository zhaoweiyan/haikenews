package com.lcworld.haiwainet.ui.home.modelimpl;


import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.home.model.SearchNewsModel;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;

import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 综合新闻搜索
 */

public class SearchNewsImpl implements SearchNewsModel {
    /**
     * 综合新闻搜索
     */
    @Override
    public Observable queryOtherNews(int pageNum, String contentType, String word, String sort,BaseSwitch baseSwitch) {
        Observable observer = RetrofitUtils.getBaseAppInstance().queryAllType(pageNum, contentType, "","", word, "", sort, "", baseSwitch);
        return observer;
    }

    /**
     * 搜索历史/热词推荐
     */
    @Override
    public Observable searchHotWordData() {
        Observable observer = RetrofitUtils.getBaseAppInstance().searchHotWordData();
        return observer;
    }

    @Override
    public Observable searchHaiKeHao(String searchType,String word, int pageNo) {
        Observable observer = RetrofitUtils.getBaseAppInstance().searchMedia(searchType,word,"",pageNo,1);
        return observer ;
    }


}
