package com.lcworld.haiwainet.ui.mine.model;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * Created by Administrator on 2017/11/14 0014.
 */

public interface CollectionModel extends MvpModel {

    /**
     * 我的收藏
     */
    Observable collection(int pageNo);


    /**
     * 批量删除收藏
     */
    Observable deleteCollections(String ids);
}
