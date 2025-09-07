package com.lcworld.haiwainet.ui.attention.presenter;

import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.ui.attention.model.PersonageModel;
import com.lcworld.haiwainet.ui.attention.view.PersonageView;
import com.lcworld.haiwainet.ui.login.bean.UserBean;

import java.util.List;

import mvp.cn.rx.MvpRxPresenter;

/**
 * 作者 Wang
 * 日期 2017/11/15.
 * 描述 个人详情的Presenter层
 */

public class PersonagePresenter extends MvpRxPresenter<PersonageModel, PersonageView> {
    /**
     * 个人详情
     */
    public void userInfo(String searchType, String mediaId) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }
        getModel().personDetail(searchType, mediaId).subscribe(new RxSubscriberCallBack<BaseDataResponse<List<UserBean>>>(getView()) {

            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(BaseDataResponse<List<UserBean>> myResponse) {
                if (getView() == null) {
                    return;
                }
                getView().setUserInfoData(myResponse.getData());
            }
        });
    }

}
