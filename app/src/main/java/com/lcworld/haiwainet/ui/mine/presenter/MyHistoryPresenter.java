package com.lcworld.haiwainet.ui.mine.presenter;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.ui.mine.model.MyHistoryModel;
import com.lcworld.haiwainet.ui.mine.view.MyHistoryView;
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse;

import mvp.cn.rx.MvpRxPresenter;

/**
 * Created by Administrator on 2017/11/14 0014.
 */

public class MyHistoryPresenter extends MvpRxPresenter<MyHistoryModel, MyHistoryView> {

    /**
     * 我的历史
     */
    public void getMyHistoryData(int current, int size, String relatedType) {
        if (!getView().nbtstat()) {
            getView().dismissProgressDialog();
            return;
        }
        getModel().getMyHistoryData(current, size, relatedType).subscribe(new RxSubscriberCallBack<BaseSearchResponse>(getView()) {

            @Override
            public void onFailed(String message) {
                if (getView() == null) {
                    return;
                }
                getView().dismissProgressDialog();
            }

            @Override
            public void onSuccess(BaseSearchResponse myConcernsResponse) {
                if (getView() == null) {
                    return;
                }
                getView().dismissProgressDialog();
                if (myConcernsResponse.getData() != null) {
                    getView().getMyHistoryDataSucc(myConcernsResponse.getData());
                }
            }

        });
    }

    /**
     * 删除我的历史
     */
    public void deleteMyHistoryData(String ids) {
        if (getView() != null) {
            getView().showProgressDialog();
        }
        getModel().deleteMyHistoryData(ids).subscribe(new RxSubscriberCallBack<BaseResponse>(getView()) {

            @Override
            public void onFailed(String message) {
                if (getView() == null) {
                    return;
                }
                getView().dismissProgressDialog();
            }

            @Override
            public void onSuccess(BaseResponse baseResponse) {
                if (getView() == null) {
                    return;
                }
                getView().dismissProgressDialog();
                getView().deleteMyHistoryDataSucc();
            }

        });
    }

}
