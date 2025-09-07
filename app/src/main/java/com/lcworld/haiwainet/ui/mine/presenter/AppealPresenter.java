package com.lcworld.haiwainet.ui.mine.presenter;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.ui.mine.model.AppealModel;
import com.lcworld.haiwainet.ui.mine.view.AppealView;

import mvp.cn.rx.MvpRxPresenter;

/**
 * Created by zhao
 * 用户信息
 */

public class AppealPresenter extends MvpRxPresenter<AppealModel, AppealView> {


    /**
     * 提交申诉
     */
    public void submitAppeal(String appealContent, String mediaType, String phone, String mediaName, String pgcEmail, String contactsPhone, String contactsName) {
        if (!getView().nbtstat()) {
            return;
        }
        getView().showProgressDialog();
        getModel().submitAppeal(appealContent, mediaType, phone, mediaName, pgcEmail, contactsPhone, contactsName).subscribe(new RxSubscriberCallBack<BaseResponse>(getView()) {

            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(BaseResponse mResponse) {
                if (getView() == null) {
                    return;
                }
                getView().submitSucc();
            }
        });
    }
}
