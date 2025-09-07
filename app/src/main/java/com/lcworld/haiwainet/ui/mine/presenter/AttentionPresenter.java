package com.lcworld.haiwainet.ui.mine.presenter;

import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.ui.home.response.SearchHaikeHaoResponse;
import com.lcworld.haiwainet.ui.mine.model.AttentionModel;
import com.lcworld.haiwainet.ui.mine.view.AttentionView;
import com.lcworld.haiwainet.ui.video.response.AttentionBean;

import java.util.List;

import mvp.cn.rx.MvpRxPresenter;

/**
 * Created by Administrator on 2017/11/14 0014.
 */

public class AttentionPresenter extends MvpRxPresenter<AttentionModel, AttentionView> {

    /**
     * /关注列表
     */
    public void getAttention(String mediaId, String pgcId, String followedMediaType,int pageNo) {
        if (!getView().nbtstat()) {
            getView().stopRefresh();
            return;
        }
        getModel().getAttention( mediaId,  pgcId,  followedMediaType,pageNo).subscribe(new RxSubscriberCallBack<BaseDataResponse<List<AttentionBean>>>(getView()) {

            @Override
            public void onFailed(String message) {
                if(getView()==null){
                    return;
                }
                getView().stopRefresh();
            }

            @Override
            public void onSuccess(BaseDataResponse<List<AttentionBean>> myConcernsResponse) {
                if(getView()==null){
                    return;
                }
                getView().stopRefresh();
                if (myConcernsResponse.getData() != null) {
                    getView().getAtt(myConcernsResponse.getData());
                }
            }

        });
    }

    /**
     * //粉丝列表
     */
    public void searchFans(String mediaId, String pgcId, int pageNo) {
        if (!getView().nbtstat()) {
            getView().stopRefresh();
            return;
        }
        getModel().searchFans( mediaId,  pgcId,pageNo).subscribe(new RxSubscriberCallBack<BaseDataResponse<List<AttentionBean>>>(getView()) {

            @Override
            public void onFailed(String message) {
                if(getView()==null){
                    return;
                }
                getView().stopRefresh();
            }

            @Override
            public void onSuccess(BaseDataResponse<List<AttentionBean>> myConcernsResponse) {
                if(getView()==null){
                    return;
                }
                getView().stopRefresh();
                if (myConcernsResponse.getData() != null) {
                    getView().getAtt(myConcernsResponse.getData());
                }
            }

        });
    }

    /**
     * 媒体号搜索
     */
    public void searchMedia(String searchType,String word, int pageNo) {
        if (!getView().nbtstat()) {
            getView().stopRefresh();
            return;
        }

        getModel().searchMedia(searchType,word, pageNo).subscribe(new RxSubscriberCallBack<SearchHaikeHaoResponse>(getView()) {

            @Override
            public void onFailed(String message) {
                if(getView()==null){
                    return;
                }
                getView().stopRefresh();
            }

            @Override
            public void onSuccess(SearchHaikeHaoResponse mResponse) {
                if(getView()==null){
                    return;
                }
                getView().stopRefresh();
                getView().setMedia(mResponse.getData());
            }

        });
    }
}
