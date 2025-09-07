package com.lcworld.haiwainet.ui.home.presenter;

import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.ui.home.model.SearchHaikeHaoModel;
import com.lcworld.haiwainet.ui.home.response.SearchHaikeHaoResponse;
import com.lcworld.haiwainet.ui.home.view.SearchHaikeHaoView;

public class SearchHaikeHaoPresenter extends SearchBasePresenter<SearchHaikeHaoModel, SearchHaikeHaoView> {
    /**
     * 海客号搜索
     */
    public void searchHaiKeHao(String searchType,String word, int pageNo) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            getView().stopRefresh();
            return;
        }

        getModel().searchHaiKeHao(searchType,word, pageNo).subscribe(new RxSubscriberCallBack<SearchHaikeHaoResponse>(getView()) {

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
                getView().setData(mResponse.getData());
            }

        });
    }

}
