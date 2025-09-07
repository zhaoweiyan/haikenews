package com.lcworld.haiwainet.ui.video.presenter;

import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.ui.home.view.SmallVideoView;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;
import com.lcworld.haiwainet.ui.video.model.SmallVideoModel;
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse;

import mvp.cn.rx.MvpRxPresenter;

public class SmallVideoPresenter extends MvpRxPresenter<SmallVideoModel, SmallVideoView> {

    public void queryAllType(String ids) {

        BaseSwitch baseSwitch = new BaseSwitch();
        baseSwitch.setAllTrue();
        RetrofitUtils.getBaseAppInstance().queryAllType(1, Constants.TYPE_SMALL_VIDEO, "","", "", "", "", ids, baseSwitch).subscribe(new RxSubscriberCallBack<BaseSearchResponse>(getView()) {
            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(BaseSearchResponse mResponse) {
                if(getView()==null){
                    return;
                }
                if (mResponse.getData() != null) {
                    getView().setSmallData(mResponse.getData());
                }
            }
        });
    }

    public void deleteVideo(String auditStatus, String videoId,String isMod) {
        RetrofitUtils.getBaseAppInstance().deleteVideo(auditStatus, videoId,isMod).subscribe(new RxSubscriberCallBack<BaseResponse>(getView()) {
            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(BaseResponse mResponse) {
                if(getView()==null){
                    return;
                }
                getView().deleteSucc(videoId);
            }
        });
    }
}
