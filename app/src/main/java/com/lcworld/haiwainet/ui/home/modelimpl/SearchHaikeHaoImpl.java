package com.lcworld.haiwainet.ui.home.modelimpl;

import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.home.model.SearchHaikeHaoModel;

import rx.Observable;

public class SearchHaikeHaoImpl implements SearchHaikeHaoModel {
    @Override
    public Observable searchHaiKeHao(String searchType,String word, int pageNo) {
        Observable observer = RetrofitUtils.getBaseAppInstance().searchMedia(searchType,word,pageNo);
        return observer ;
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
