package com.lcworld.haiwainet.ui.mine.presenter;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.ui.home.bean.SmallVideoResponse;
import com.lcworld.haiwainet.ui.mine.model.MyVideoModel;
import com.lcworld.haiwainet.ui.mine.view.MyVideoView;

import java.util.List;

import mvp.cn.rx.MvpRxPresenter;
import rx.Subscriber;

public class MyVideoPresenter extends MvpRxPresenter<MyVideoModel, MyVideoView> {

    /**
     * 获取我的视频
     */
    public void getMyVideo(String media_id, int pageNum, int pageSize) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }
        getModel().myVideo(media_id, pageNum, "1,3,5,6", pageSize).subscribe(new Subscriber<SmallVideoResponse>() {

            @Override
            public void onCompleted() {
                if (getView() == null) {
                    return;
                }
            }

            @Override
            public void onError(Throwable e) {
                if (getView() == null) {
                    return;
                }
            }

            @Override
            public void onNext(SmallVideoResponse mResponse) {
                if (getView() == null) {
                    return;
                }
                getView().stopRefresh();
                if (mResponse == null) {
                    return;
                }
                if (!mResponse.getCode().equals("0")) {
                    getView().showToast(mResponse.getMsg());
                    return;
                }
                getView().setData(mResponse.getData());
            }
        });
    }

    /**
     * 批量删除我的视频
     *
     * @param mids
     */
    public void deleteMyVideo(final List<String> mids) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }
        getView().showProgressDialog();
        getModel().deleteMyVideo(mids).subscribe(new Subscriber<BaseResponse>() {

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
                getView().dismissProgressDialog();
            }

            @Override
            public void onNext(BaseResponse mResponse) {
                if (getView() == null) {
                    return;
                }
                getView().dismissProgressDialog();
                if (mResponse == null) {
                    return;
                }
                if (mResponse.getStatus() !=200) {
                    getView().showToast(mResponse.getMsg());
                    return;
                }
                getView().deleteSuccess();
            }
        });
    }
}