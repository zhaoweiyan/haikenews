package com.lcworld.haiwainet.ui.main.presenter;

import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.ui.circle.bean.CircleBean;
import com.lcworld.haiwainet.ui.main.bean.AuthInfoResponse;
import com.lcworld.haiwainet.ui.main.bean.PutImagesResponse;
import com.lcworld.haiwainet.ui.main.bean.VideoUploadBean;
import com.lcworld.haiwainet.ui.main.model.PublishVideoModel;
import com.lcworld.haiwainet.ui.main.view.PublishVideoView;

import java.util.List;
import java.util.Map;

import mvp.cn.rx.MvpRxPresenter;
import rx.Subscriber;

/**
 * Author      : <Dr_dong>
 * Date        : 2018/11/3
 * Description :
 */
public class PublishVideoPresenter extends MvpRxPresenter<PublishVideoModel, PublishVideoView> {

    public void getMyCircle() {
        getView().showProgressDialog();
        getModel().getMyCircle(1).subscribe(new RxSubscriberCallBack<BaseDataResponse<List<CircleBean>>>(getView()) {

            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(BaseDataResponse<List<CircleBean>> mResponse) {
                if(getView()==null){
                    return;
                }
                getView().getMyCircleSucc(mResponse.getData());
            }

        });
    }

    /**
     */
    public void getAllCircle() {
        getView().showProgressDialog();
        getModel().getAllCircle().subscribe(new RxSubscriberCallBack<BaseDataResponse<List<CircleBean>>>(getView()) {

            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(BaseDataResponse<List<CircleBean>> mResponse) {
                if(getView()==null){
                    return;
                }
                getView().getAllCircleSucc(mResponse.getData());
            }

        });
    }

    /**
     * 发布视频
     *
     * @param requestbody
     */
    public void publishVideo(Map requestbody) {
        if (getView() != null)
            getView().showProgressDialog();
        getModel().publishVideo(requestbody).subscribe(new RxSubscriberCallBack<BaseDataResponse<VideoUploadBean>>(getView()) {

            @Override
            public void onFailed(String message) {
                if(getView()==null){
                    return;
                }
                getView().publishVideoFail();
            }

            @Override
            public void onSuccess(BaseDataResponse<VideoUploadBean> mResponse) {
                if(getView()==null){
                    return;
                }
                VideoUploadBean videoUploadBean = mResponse.getData();
                if (videoUploadBean != null) {
                    getView().publishVideoSucc(videoUploadBean);
                }
            }
        });
    }

    public void getImageAuthInfo(String title, String imageExt, String videoId) {
        if (getView() == null) {
            return;
        }
        getModel().getImageAuthInfo("title", imageExt, videoId).subscribe(new RxSubscriberCallBack<AuthInfoResponse>(getView()) {

            @Override
            public void onFailed(String message) {
                if(getView()==null){
                    return;
                }
                getView().getImageAuthInfoFail();
            }

            @Override
            public void onSuccess(AuthInfoResponse mResponse) {
                if(getView()==null){
                    return;
                }
                getView().getImageAuthInfoSucc(mResponse.getData());
            }

        });
    }

    public void getVideoAuthInfo(String title, String objectVideoName, String objectVideoPath, String objectImagePath) {
        if (getView() == null) {
            return;
        }
        getModel().getVideoAuthInfo("title", objectVideoName, objectVideoPath, objectImagePath).subscribe(new RxSubscriberCallBack<AuthInfoResponse>(getView()) {

            @Override
            public void onFailed(String message) {
                if(getView()==null){
                    return;
                }
                getView().getImageAuthInfoFail();
            }

            @Override
            public void onSuccess(AuthInfoResponse mResponse) {
                if(getView()==null){
                    return;
                }
                getView().getVideoAuthInfoSucc(mResponse.getData(), false);
            }
        });
    }

    public void putImage(String[] files,Boolean isCompress) {

        if (!getView().nbtstat()) {
            return;
        }
        getView().showProgressDialog();
        getModel().putImage(files, isCompress).subscribe(new RxSubscriberCallBack<PutImagesResponse>(getView()) {

            @Override
            public void onFailed(String message) {
                if(getView()==null){
                    return;
                }
                getView().getImageAuthInfoFail();
            }

            @Override
            public void onSuccess(PutImagesResponse mResponse) {
                if(getView()==null){
                    return;
                }
                getView().getImgSucc(mResponse.getData());
            }

        });
    }

    public void refreshVideoUpload(String videoId) {
        if (getView() == null) {
            return;
        }
        getModel().refreshVideoAuthInfo(videoId).subscribe(new Subscriber<AuthInfoResponse>() {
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
            public void onNext(AuthInfoResponse mResponse) {
                if (getView() == null) {
                    return;
                }
                if (mResponse == null) {
                    return;
                }
                if (mResponse.getStatus() == 200 || "0".equals(mResponse.getCode())) {
                    getView().getVideoAuthInfoSucc(mResponse.getData(), false);
                } else {
                    getView().showToast(mResponse.getMessage());
                    return;
                }
            }
        });
    }
}
