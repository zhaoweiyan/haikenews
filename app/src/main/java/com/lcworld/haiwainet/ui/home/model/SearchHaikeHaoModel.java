package com.lcworld.haiwainet.ui.home.model;

import rx.Observable;

public interface SearchHaikeHaoModel extends SearchBaseModel {

    /**
     * 海客号搜索
     */
    Observable searchHaiKeHao(String searchType,String word, int pageNo) ;


}
