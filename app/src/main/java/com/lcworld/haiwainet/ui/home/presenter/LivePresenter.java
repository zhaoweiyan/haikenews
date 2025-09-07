package com.lcworld.haiwainet.ui.home.presenter;

import android.app.Activity;
import android.text.TextUtils;

import com.lcworld.haiwainet.cache.LitePalUtils;
import com.lcworld.haiwainet.framework.bean.LikeRequestBean;
import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.SensorsUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.ui.home.bean.AdResponse;
import com.lcworld.haiwainet.ui.home.bean.AppointmentBean;
import com.lcworld.haiwainet.ui.home.model.LiveModel;
import com.lcworld.haiwainet.ui.home.model.RecommendModel;
import com.lcworld.haiwainet.ui.home.view.LiveView;
import com.lcworld.haiwainet.ui.home.view.RecommendView;
import com.lcworld.haiwainet.ui.nearby.listener.ActionListener;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;
import com.lcworld.haiwainet.ui.video.inteface.AttentionListener;
import com.lcworld.haiwainet.ui.video.response.AttentionBean;
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse;

import java.util.List;

import mvp.cn.rx.MvpRxPresenter;

/**
 * 作者 zhao
 * 日期 2000/10/18.
 * 描述
 */

public class LivePresenter extends MvpRxPresenter<LiveModel, LiveView> {

    /**
     * banner
     */
    public void banner(Integer advertCode) {
        if (!getView().nbtstat()) {
            return;
        }
        getModel().ad(advertCode).subscribe(new RxSubscriberCallBack<AdResponse>(getView()) {

            @Override
            public void onFailed(String message) {
                getView().setAdDataFail();
            }

            @Override
            public void onSuccess(AdResponse mResponse) {
                if (getView() == null) {
                    return;
                }
                getView().setAdData(mResponse.getData());
            }
        });
    }

    public void queryLiveNews(int pageNum, int size, String contentType, String ids, BaseSwitch baseSwitch, boolean onlyUpdate) {

        getModel().queryLiveNews(pageNum, size, contentType, ids, baseSwitch).subscribe(new RxSubscriberCallBack<BaseSearchResponse>(getView()) {

            @Override
            public void onFailed(String message) {
                if (getView() == null) {
                    return;
                }
                getView().stopRefresh();
            }

            @Override
            public void onSuccess(BaseSearchResponse mResponse) {
                if (getView() == null) {
                    return;
                }
                getView().stopRefresh();
                List<BaseSearchBean> data = mResponse.getData();
                getView().setData(data, onlyUpdate);
            }
        });
    }



    public void getMessageSubrecords(String contentCode, String contentType, String noticeMethod, String reasonCode, String status) {
        getModel().getMessageSubrecords(contentCode, contentType, noticeMethod, reasonCode, status).subscribe(new RxSubscriberCallBack<AppointmentBean>(getView()) {

            @Override
            public void onFailed(String message) {
                if (getView() == null) {
                    return;
                }
            }

            @Override
            public void onSuccess(AppointmentBean mResponse) {
                if (getView() == null) {
                    return;
                }
                if (mResponse != null && mResponse.getData() != null) {
                    getView().appointmentSuccess(mResponse.getData());
                }
            }
        });
    }

    public void attention(String followedMediaId, String followedPgcId, String followType, String followedMediaType) {

//        if (!TextUtils.isEmpty(followedMediaId) && followedMediaType.equals("ugc")) {
//            SensorsUtils.attentionClick(followedMediaId, followedMediaType, followType);
//        } else if (!TextUtils.isEmpty(followedPgcId) && followedMediaType.equals("pgc")) {
//            SensorsUtils.attentionClick(followedPgcId, followedMediaType, followType);
//        }
        getModel().saveConcern(followedMediaId, followedPgcId, followType, followedMediaType).subscribe(new RxSubscriberCallBack<BaseDataResponse<AttentionBean>>(getView()) {

            @Override
            public void onFailed(String message) {
                ToastUtil.showShort(StringUtil.setStrText(message));
            }

            @Override
            public void onSuccess(BaseDataResponse<AttentionBean> baseResponse) {
                if (getView() == null) {
                    return;
                }
                getView().followSuccess(baseResponse.getData());
            }
        });
    }


    public void up(LikeRequestBean likeBean) {

//        SensorsUtils.likeClick(String.valueOf(likeBean.getType()), likeBean.getLikeType(), likeBean.getRelationId(), likeBean.getContentTitle(), likeBean.getCategory(), likeBean.getContentType(),
//                likeBean.getChannel_id(), likeBean.getChannel_name(), likeBean.getPublishTime(), likeBean.getMediaId(), likeBean.getPgcId(), likeBean.getMediaType(), likeBean.getMediaNam());


        getModel().getLikes(likeBean).subscribe(new RxSubscriberCallBack<BaseResponse>(getView()) {

            @Override
            public void onFailed(String message) {
                ToastUtil.showShort(StringUtil.setStrText(message));
            }

            @Override
            public void onSuccess(BaseResponse baseResponse) {
                if (getView() == null) {
                    return;
                }
                getView().upLiveSuccess(likeBean.getRelatedId(), likeBean.getType());
            }
        });
    }
}
