package com.lcworld.haiwainet.ui.home.presenter;

import android.content.Context;
import android.text.TextUtils;

import com.lcworld.haiwainet.cache.LitePalUtils;
import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.ui.home.bean.AdResponse;
import com.lcworld.haiwainet.ui.home.bean.NewChannelData;
import com.lcworld.haiwainet.ui.home.model.HomeModel;
import com.lcworld.haiwainet.ui.home.response.NewChannelResponse;
import com.lcworld.haiwainet.ui.home.view.HomeView;
import com.lcworld.haiwainet.ui.main.bean.AuthInfoResponse;
import com.lcworld.haiwainet.ui.main.bean.VideoUploadBean;

import java.util.Map;

import mvp.cn.rx.MvpRxPresenter;
import rx.Subscriber;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */

public class HomePresenter extends MvpRxPresenter<HomeModel, HomeView> {

    /**
     * 查询首页栏目
     */
    public void column(Context context, String productCode) {
        if (getView() == null) {
            return;
        }
        /**
         * 20240621 逻辑向ios靠拢，不再判断是否登录，只判断是否可连接网络
         */
//        if (UserData.getNowToken() != null) {
        if (!getView().nbtstat()) {
            NewChannelData response = LitePalUtils.getInstance().getChannel();
            if (response != null) {
                getView().setData(response.getShowList(), response.getHiddenList());
            }
        } else {
            getColumn(context, productCode);
        }
//        } else {
//            NewChannelData response = LitePalUtils.getInstance().getChannel();
//            if (response != null) {
//                getView().setData(response.getShowList(), response.getHiddenList());
//            } else {
//                getColumn(context, productCode);
//            }
//        }
    }

    private void getColumn(Context context, String productCode) {
        getModel().column(context, productCode).subscribe(new RxSubscriberCallBack<NewChannelResponse>(getView()) {

            @Override
            public void onFailed(String message) {
                if (getView() == null) {
                    return;
                }
                NewChannelData response = LitePalUtils.getInstance().getChannel();
                if (response != null) {
                    getView().setData(response.getShowList(), response.getHiddenList());
                }
            }

            @Override
            public void onSuccess(NewChannelResponse mResponse) {
                if (getView() == null) {
                    return;
                }
                if (mResponse == null || mResponse.getData() == null) {
                    NewChannelData response = LitePalUtils.getInstance().getChannel();
                    if (response != null) {
                        getView().setData(response.getShowList(), response.getHiddenList());
                    } else {
                        if (mResponse != null && !TextUtils.isEmpty((mResponse.getMessage()))) {
                            getView().showToast(mResponse.getMessage());
                        }
                    }
                } else {
                    getView().setData(mResponse.getData().getShowList(), mResponse.getData().getHiddenList());
                    LitePalUtils.getInstance().saveChannel(mResponse.getData());
                }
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
                if (getView() == null) {
                    return;
                }
                getView().getImageAuthInfoFail();
            }

            @Override
            public void onSuccess(AuthInfoResponse mResponse) {
                if (getView() == null) {
                    return;
                }
                getView().getVideoAuthInfoSucc(mResponse.getData(), false);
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

    /**
     * 发布视频
     *
     * @param requestbody
     */
    public void publishVideo(Map requestbody) {
        getModel().publishVideo(requestbody).subscribe(new RxSubscriberCallBack<BaseDataResponse<VideoUploadBean>>(getView()) {

            @Override
            public void onFailed(String message) {
                if (getView() == null) {
                    return;
                }
                getView().publishVideoFail();
            }

            @Override
            public void onSuccess(BaseDataResponse<VideoUploadBean> mResponse) {
                if (getView() == null) {
                    return;
                }
                VideoUploadBean videoUploadBean = mResponse.getData();
                if (videoUploadBean != null) {
                    getView().publishVideoSucc(videoUploadBean);
                }
            }
        });
    }

}
