package com.lcworld.haiwainet.ui.home.presenter;

import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.ui.home.model.SearchTopicModel;
import com.lcworld.haiwainet.ui.home.view.SearchTopicView;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */

public class SearchTopicPresenter extends SearchBasePresenter<SearchTopicModel, SearchTopicView> {

    public void queryOtherNews(int pageNum, String contentType, String word, BaseSwitch baseSwitch) {

        if (!getView().nbtstat()) {
            getView().dismissProgressDialog();
            getView().stopRefresh();
            return;
        }

        getModel().queryOtherNews(pageNum, contentType, word, baseSwitch).subscribe(new RxSubscriberCallBack<BaseSearchResponse>(getView()) {

            @Override
            public void onFailed(String message) {
                if(getView()==null){
                    return;
                }
                getView().stopRefresh();
            }

            @Override
            public void onSuccess(BaseSearchResponse mResponse) {
                if(getView()==null){
                    return;
                }
                getView().stopRefresh();
                getView().setData(mResponse.getData());
            }
        });
    }

}
