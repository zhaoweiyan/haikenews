package com.lcworld.haiwainet.ui.mine.presenter;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.ui.mine.model.AloneModel;
import com.lcworld.haiwainet.ui.mine.view.AloneView;

import mvp.cn.rx.MvpRxPresenter;
import rx.Subscriber;

/**
 * Created by Lenovo on 2017/11/20.
 */

public class AlonePresenter extends MvpRxPresenter<AloneModel, AloneView> {
    /**
     * 新鲜事跟帖
     */
    public void save(String memberId, String topicType, String topicId, String parentId, String latitude, String longitude, String address
            , String content, String anonymou) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }
        getView().showProgressDialog();
        /*getModel().save(memberId, topicType, topicId, parentId, latitude, longitude, address, content, anonymou).subscribe(new Subscriber<BaseResponse>() {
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
                getView().commentSucc();
            }
        });*/
    }


    /**
     * 新鲜事点赞
     */
    public void upTopic(String memberId, String topicId) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }
        getView().showProgressDialog();
        getModel().upTopic(memberId, topicId).subscribe(new Subscriber<BaseResponse>() {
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
                getView().liketSucc();
            }
        });
    }
}
