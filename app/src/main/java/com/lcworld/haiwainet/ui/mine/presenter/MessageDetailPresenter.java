package com.lcworld.haiwainet.ui.mine.presenter;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.ui.mine.bean.MessageDetailResponse;
import com.lcworld.haiwainet.ui.mine.model.MessageDetailModle;
import com.lcworld.haiwainet.ui.mine.view.MessageDetailView;

import mvp.cn.rx.MvpRxPresenter;
import rx.Subscriber;

/**
 * Created by 李振强 on 2018/11/25.
 * QQ:1294668228
 * 微信：lzq1294668228
 * 作用：
 */
public class MessageDetailPresenter extends MvpRxPresenter<MessageDetailModle, MessageDetailView> {
    /**
     * 收到的赞/我的关注/活动提醒/评论消息
     */
    public void messageDetail(String userCode,String messagetype) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()){
            return;
        }
        getView().showProgressDialog();
        getModel().messageDetail(userCode,messagetype).subscribe(new Subscriber<MessageDetailResponse>() {
            @Override
            public void onCompleted() {
                if (getView() == null) {
                    return;
                }
                getView().dismissProgressDialog();
            }

            @Override
            public void onError(Throwable e) {
                if (getView() == null) {
                    return;
                }
                LogUtils.d("接口异常" + e);
                getView().dismissProgressDialog();
                getView().setData(null);
            }

            @Override
            public void onNext(MessageDetailResponse myResponse) {
                if (getView() == null) {
                    getView().stopRefresh();
                    return;
                }

                if (myResponse == null){
                    getView().stopRefresh();
                    return;
                }

                if (myResponse.getStatus() !=200) {
                    getView().showToast(myResponse.getMessage());
                    getView().stopRefresh();
                    return;
                }
                getView().stopRefresh();
                getView().setData(myResponse.getData());
            }
        });
    }
    //批量删除
    public void delete(String ids) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()){
            return;
        }
        getView().showProgressDialog();
        getModel().delete(ids).subscribe(new Subscriber<BaseResponse>() {
            @Override
            public void onCompleted() {
                if (getView() == null) {
                    return;
                }
                getView().dismissProgressDialog();
            }

            @Override
            public void onError(Throwable e) {
                if (getView() == null) {
                    return;
                }
                LogUtils.d("接口异常" + e);
                getView().dismissProgressDialog();
            }

            @Override
            public void onNext(BaseResponse myResponse) {
                if (getView() == null) {
                    return;
                }
                if (myResponse == null) {
                    return;
                }
                if (myResponse.getStatus() !=200) {
                    getView().showToast(myResponse.getMessage());
                    return;
                }
                getView().deleteSucc();
            }
        });

    }
}
