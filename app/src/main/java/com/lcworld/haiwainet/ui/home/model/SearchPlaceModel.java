package com.lcworld.haiwainet.ui.home.model;

import rx.Observable;

/**
 * Created by gaoj on 2018/2/12.
 */

public interface SearchPlaceModel extends SearchBaseModel {
    /**
     * 搜索历史/热词推荐
     */
    Observable searchHotWordData();

}
