package com.lcworld.haiwainet.ui.circle.presenter;

import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.ui.circle.bean.AttentionCircleBean;
import com.lcworld.haiwainet.ui.circle.bean.CircleBean;
import com.lcworld.haiwainet.ui.circle.model.CircleDetailModel;
import com.lcworld.haiwainet.ui.circle.view.CircleDetailView;

import mvp.cn.rx.MvpRxPresenter;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */

public class CircleDetailPresenter extends MvpRxPresenter<CircleDetailModel, CircleDetailView> {

    /**
     * 圈子详情
     */
    public void getCircleDetail(String circleId) {
        getView().showProgressDialog();
        getModel().getCircleDetail(circleId).subscribe(new RxSubscriberCallBack<BaseDataResponse<CircleBean>>(getView()) {

            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(BaseDataResponse<CircleBean> mResponse) {
                if (getView() != null){
                    getView().getCircleDetailSucc(mResponse.getData());
                }
            }

        });
    }

    /**
     * 打卡圈子
     * @param circleId
     * @param status   状态 0 取消关注 1 关注
     */
    public void joinCircle(String circleId, String status) {
        getModel().joinCircle(circleId, status).subscribe(new RxSubscriberCallBack<BaseDataResponse<AttentionCircleBean>>(getView()) {

            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(BaseDataResponse<AttentionCircleBean> mResponse) {
                if (getView() != null){
                    getView().attentionCircleSucc(mResponse.getData());
                }
            }

        });
    }
}
