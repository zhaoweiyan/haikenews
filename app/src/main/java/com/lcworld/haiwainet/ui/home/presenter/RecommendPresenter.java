package com.lcworld.haiwainet.ui.home.presenter;

import android.app.Activity;

import com.lcworld.haiwainet.cache.LitePalUtils;
import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.ui.circle.bean.CircleBean;
import com.lcworld.haiwainet.ui.home.bean.AdResponse;
import com.lcworld.haiwainet.ui.home.bean.FirstTimeBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdVertBean;
import com.lcworld.haiwainet.ui.home.model.RecommendModel;
import com.lcworld.haiwainet.ui.home.view.RecommendView;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;
import com.lcworld.haiwainet.ui.video.bean.TopCircleCardBean;
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse;

import java.util.List;

import mvp.cn.rx.MvpRxPresenter;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */

public class RecommendPresenter extends MvpRxPresenter<RecommendModel, RecommendView> {

    /**
     * 视频列表顶部圈子
     */
    public void getRecommendVideoTop() {
        getModel().getRecommendVideoTop().subscribe(new RxSubscriberCallBack<BaseDataResponse<TopCircleCardBean>>(getView()) {

            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(BaseDataResponse<TopCircleCardBean> mResponse) {
                if (getView() != null) {
                    getView().getTopCircleSucc(mResponse.getData());
                }
            }

        });
    }

    /**
     * 视频列表带视频的专题
     */
    public void getSpecialVideo(int pageNo, int pageSize) {
        getModel().getSpecialVideo(pageNo, pageSize, "priority,releaseTimeStamp").subscribe(new RxSubscriberCallBack<BaseSearchResponse>(getView()) {

            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(BaseSearchResponse mResponse) {
                if (getView() != null) {
                    getView().getSpecialVideoSucc(mResponse.getData());
                }
            }

        });
    }

    /**
     * 推荐列表
     */
    public void recommendVideo(int current, String lastTime, int recommendCode, int action) {
        if (!getView().nbtstat()) {
            getView().stopRefresh(action);
            return;
        }

        getModel().recommendVideo(current, lastTime, recommendCode, action).subscribe(new RxSubscriberCallBack<BaseSearchResponse>(getView()) {

            @Override
            public void onFailed(String message) {
                if (getView() != null){
                    getView().stopRefresh(action);
                }
            }

            @Override
            public void onSuccess(BaseSearchResponse mResponse) {
                if (getView() == null) {
                    return;
                }
                getView().stopRefresh(action);
                if (mResponse.getData() != null && mResponse.getData().size() > 0) {
                    getView().setData(mResponse.getData(), action);
                }
            }
        });
    }

    public void recommendList(Activity acitity, int current, int action, String lastTime, int recommendCode) {
        getModel().recommendList(acitity, current, action, lastTime, recommendCode).subscribe(new RxSubscriberCallBack<BaseSearchResponse>(getView()) {

            @Override
            public void onFailed(String message) {
                if (getView() != null){
                    getView().stopRefresh(action);
                }
            }

            @Override
            public void onSuccess(BaseSearchResponse mResponse) {
                if (getView() == null) {
                    return;
                }
                getView().stopRefresh(action);
                if (mResponse.getData() != null) {
                    getView().setData(mResponse.getData(), action);
                }
            }
        });
    }

    public void recommendTop(int recommendCode) {

        getModel().recommendTop(recommendCode).subscribe(new RxSubscriberCallBack<BaseSearchResponse>(getView()) {

            @Override
            public void onFailed(String message) {
                getView().setTopDataFail();
            }

            @Override
            public void onSuccess(BaseSearchResponse mResponse) {
                if (getView() == null) {
                    return;
                }
                if (mResponse.getData() != null && mResponse.getData().size() > 0) {
                    getView().setTopData(mResponse.getData());
                }
            }
        });
    }


    /**
     * banner
     */
    public void banner(Integer advertCode) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }
        getModel().ad(advertCode).subscribe(new RxSubscriberCallBack<AdResponse>(getView()) {

            @Override
            public void onFailed(String message) {
                if (getView() == null) {
                    return;
                }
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

    /**
     * 信息流置顶下面的广告
     */
    public void getAdvertTop() {
        getAdVert(3);
    }
    /**
     * 信息流随机位置的广告
     */
    public void getAdvertRandom() {
        getAdVert(4);
    }

    /**
     * 悬浮APP的广告
     */
    public void getAdvertPaper() {
        getAdVert(5);
    }
    public void getAdVert(int id) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }
        getModel().getAdVert(id).subscribe(new RxSubscriberCallBack<BaseDataResponse<AdVertBean>>(getView()) {
            @Override
            public void onFailed(String message) {
                if(id==3){
                    getView().setAdVertDataTopFail();
                }else if(id==4){
                    getView().setAdVertDataRandomFail();
                }

            }

            @Override
            public void onSuccess(BaseDataResponse<AdVertBean> baseResponse) {
                if (getView() == null) {
                    return;
                }
                if(id==3){
                    getView().setAdVertDataTop(baseResponse.getData());
                }else if(id==4){
                    getView().setAdVertDataRandom(baseResponse.getData());
                }else if(id==5){
                    getView().setAdPaper(baseResponse.getData());
                }

            }
        });
    }
    /**
     * banner
     *  悬浮广告也改成单独广告系统的
     */
//    public void paperImg(float ratio) {
//        if (getView() == null) {
//            return;
//        }
//        if (!getView().nbtstat()) {
//            return;
//        }
//        getModel().adPaper(10013, ratio).subscribe(new RxSubscriberCallBack<AdResponse>(getView()) {
//
//            @Override
//            public void onFailed(String message) {
//
//            }
//
//            @Override
//            public void onSuccess(AdResponse mResponse) {
//                if (getView() == null) {
//                    return;
//                }
//                getView().setAdPaper(mResponse.getData());
//            }
//        });
//    }
}
