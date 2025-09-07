package com.lcworld.haiwainet.ui.attention.modelimpl;

import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.attention.model.PersonageModel;

import rx.Observable;

/**
 * 个人详情
 */

public class PersonageImpl implements PersonageModel {


    @Override
    public Observable channelContent(String memberId, String authorMemberId) {
        return null;
    }

    @Override
    public Observable personDetail(String searchType, String memberId) {
        return RetrofitUtils.getBaseAppInstance().searchMediainfo(searchType, memberId);
    }
}
