package com.lcworld.haiwainet.ui.video.presenter;

import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;
import com.lcworld.haiwainet.ui.video.bean.ColumnBean;
import com.lcworld.haiwainet.ui.video.model.VideoModel;
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse;
import com.lcworld.haiwainet.ui.video.view.VideoView;

import java.util.List;

import mvp.cn.rx.MvpRxPresenter;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */

public class VideoPresenter extends MvpRxPresenter<VideoModel, VideoView> {
    /**
     * 查询视频导航栏目
     */
    public void columnVideo() {

        if (!getView().nbtstat()) {
            return;
        } else {
            getModel().columnVideo().subscribe(new RxSubscriberCallBack<BaseDataResponse<List<ColumnBean>>>(getView()) {

                @Override
                public void onFailed(String message) {
                }

                @Override
                public void onSuccess(BaseDataResponse<List<ColumnBean>> mResponse) {
                    if(getView()==null){
                        return;
                    }
                    getView().setData(mResponse.getData());
                }
            });
        }
    }


    public void getRelateVideo(int current, String releaseTimeStamp, BaseSwitch baseSwitch){
        getModel().getRelateVideo(current,releaseTimeStamp, baseSwitch).subscribe(new RxSubscriberCallBack<BaseSearchResponse>(getView()) {
            @Override
            public void onFailed(String message) {
                if (getView() == null) {
                    return;
                }
                getView().showToast(message);
            }

            @Override
            public void onSuccess(BaseSearchResponse baseSearchResponse) {
                if (getView() == null) {
                    return;
                }
                getView().setRelateVideo(baseSearchResponse);
            }

        });
    }

}
