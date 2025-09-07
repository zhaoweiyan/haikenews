package com.lcworld.haiwainet.ui.home.presenter;

import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.framework.spfs.SearchHistoryData;
import com.lcworld.haiwainet.ui.home.model.SearchBaseModel;
import com.lcworld.haiwainet.ui.home.response.SearchHotKeyResponse;
import com.lcworld.haiwainet.ui.home.view.SearchBaseView;

import mvp.cn.rx.MvpRxPresenter;

/**
 * 作用：
 */
public class SearchBasePresenter<M extends SearchBaseModel, V extends SearchBaseView> extends MvpRxPresenter<M, V> {
    /**
     * 搜索历史/热词推荐
     */
    public void searchHotWordData() {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            getView().stopRefresh();
            return;
        }
        getModel().searchHotWordData().subscribe(new RxSubscriberCallBack<SearchHotKeyResponse>(getView()) {

            @Override
            public void onFailed(String message) {
                if(getView()==null){
                    return;
                }
                getView().stopRefresh();
            }

            @Override
            public void onSuccess(SearchHotKeyResponse mResponse) {
                if(getView()==null){
                    return;
                }
                getView().stopRefresh();
                getView().setHotWordData(SearchHistoryData.getHistoryWord(), mResponse.getData());
            }
        });
    }
}
