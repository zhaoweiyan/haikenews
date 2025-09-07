package com.lcworld.haiwainet.ui.home.presenter;

import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.ui.home.bean.FirstTimeBean;
import com.lcworld.haiwainet.ui.home.bean.FirstTimeFigureBean;
import com.lcworld.haiwainet.ui.home.model.FirstTimeModel;
import com.lcworld.haiwainet.ui.home.view.FirstTimeView;

import mvp.cn.rx.MvpRxPresenter;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 新闻详情
 */

public class FirstTimePresenter extends MvpRxPresenter<FirstTimeModel, FirstTimeView> {

    /**
     * 第一时间列表
     */
    public void requstFirstTimeList(String messageType,int current) {
        if (!getView().nbtstat()) {
            return;
        }
        getModel().firstTimeList(messageType,current).subscribe(new RxSubscriberCallBack<FirstTimeBean>(getView()) {

            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(FirstTimeBean firstTimeBean) {
                if (getView() != null)
                getView().setFirstTimeListData(firstTimeBean);
            }

        });
    }
    /**
     * 快讯
     */
    public void requstAlertsList(String templateCode, long startSendTime, long endSendTime) {
        if (!getView().nbtstat()) {
            return;
        }
        getModel().alertsList(templateCode,startSendTime,endSendTime).subscribe(new RxSubscriberCallBack<FirstTimeBean>(getView()) {

            @Override
            public void onFailed(String message) {
                if (getView() != null)
                    getView().setFirstTimeFailed();
            }

            @Override
            public void onSuccess(FirstTimeBean firstTimeBean) {
                if (getView() != null)
                    getView().setFirstTimeListData(firstTimeBean);
            }

        });
    }
    /**
     *  第一时间推荐图
     */
    public void requstFirstTimeFigure(String advertCode) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }

        getModel().firstTimeFigure(advertCode).subscribe(new RxSubscriberCallBack<FirstTimeFigureBean>(getView()){
            @Override
            public void onFailed(String message) {
                if (getView() != null)
                getView().showToast(message);
            }

            @Override
            public void onSuccess(FirstTimeFigureBean firstTimeFigureBean) {
                if (getView() != null)
                getView().setFirstTimeFigureData(firstTimeFigureBean);
            }

        });
    }
}