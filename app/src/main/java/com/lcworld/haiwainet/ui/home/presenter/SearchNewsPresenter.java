package com.lcworld.haiwainet.ui.home.presenter;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.ui.home.model.SearchNewsModel;
import com.lcworld.haiwainet.ui.home.response.SearchHaikeHaoResponse;
import com.lcworld.haiwainet.ui.home.view.SearchNewsView;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 综合新闻搜索
 */

public class SearchNewsPresenter extends SearchBasePresenter<SearchNewsModel, SearchNewsView> {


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
                getView().setHaikeData(mResponse.getData());
            }

        });
    }


    public void queryOtherNews(int pageNum, String contentType, String word,  String sort,BaseSwitch baseSwitch) {

        if (getView()!=null&&!getView().nbtstat()) {
            getView().dismissProgressDialog();
            getView().stopRefresh();
            return;
        }
        getModel().queryOtherNews(pageNum, contentType, word,  sort, baseSwitch).subscribe(new RxSubscriberCallBack<BaseSearchResponse>(getView()) {

            @Override
            public void onFailed(String message) {
                if(getView()==null){
                    return;
                }
                getView().dismissProgressDialog();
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
