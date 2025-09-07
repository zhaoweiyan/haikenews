package com.lcworld.haiwainet.ui.attention.model;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * 个人详情
 */

public interface PersonageModel extends MvpModel {

    /**
     * 获取栏目内容
     *
     * @param memberId
     * @return
     */
    Observable channelContent(String memberId, String authorMemberId);

    /**
     * 获取用户详情
     */
    Observable personDetail(String searchType, String memberId);

}
