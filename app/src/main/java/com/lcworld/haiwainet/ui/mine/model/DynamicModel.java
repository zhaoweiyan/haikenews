package com.lcworld.haiwainet.ui.mine.model;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * Created by Administrator on 2017/11/14 0014.
 */

public interface DynamicModel extends MvpModel {

    /**
     * 动态，包括我的动态何其他人的动态
     *
     * @param memberId
     * @return
     */
    Observable dynamic(String memberId,String toMediaId, int pageNo);


    Observable searchMyTopics(String userid, String searchType, int currentPage, String word);
}
