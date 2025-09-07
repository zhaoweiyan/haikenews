package com.lcworld.haiwainet.ui.main.presenter;

import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.ui.main.bean.HuatiBean;
import com.lcworld.haiwainet.ui.main.bean.HuatiFreshResponse;
import com.lcworld.haiwainet.ui.main.bean.SearchHuatiResponse;
import com.lcworld.haiwainet.ui.main.model.HuatiModel;
import com.lcworld.haiwainet.ui.main.view.HuatiView;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse;

import mvp.cn.rx.MvpRxPresenter;
import rx.Subscriber;

/**
 * Created by zhao
 * 作用：
 */
public class HuatiPresenter extends MvpRxPresenter<HuatiModel, HuatiView> {

    public void searchHuati(String searchText, int size, int current) {
        if (!getView().nbtstat()) {
            return;
        }
        getModel().searchHuati(searchText, size, current).subscribe(new RxSubscriberCallBack<SearchHuatiResponse>(getView()) {

            @Override
            public void onFailed(String message) {
                if(getView()==null){
                    return;
                }
                getView().stopRefresh();
            }

            @Override
            public void onSuccess(SearchHuatiResponse mResponse) {
                if(getView()==null){
                    return;
                }
                getView().stopRefresh();
                getView().setSearchData(mResponse.getData());
            }

        });
    }


    public void createHuati(String title, String cover, double longitude, double latitude) {
        if (!getView().nbtstat()) {
            return;
        }
        getView().showProgressDialog();
        getModel().createHuati(title, "", longitude, latitude).subscribe(new RxSubscriberCallBack<BaseDataResponse<HuatiBean>>(getView()) {

            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(BaseDataResponse<HuatiBean> mResponse) {
                if(getView()==null){
                    return;
                }
                getView().setHuatiSucc(mResponse.getData());
            }
        });
    }

    public void huatiRefresh(int pageNum, String contentType, String topicId, String word, BaseSwitch baseSwitch) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }

        getModel().huatiRefresh(pageNum, contentType, topicId, word, baseSwitch).subscribe(new RxSubscriberCallBack<BaseSearchResponse>(getView()) {

            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(BaseSearchResponse mResponse) {
                if (getView() != null)
                    getView().setTopicsData(mResponse.getData());
            }
        });
    }

    public void huati2(String topicId, int currentPage) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }
        getModel().huati2(topicId, currentPage).subscribe(new Subscriber<HuatiFreshResponse>() {
            @Override
            public void onCompleted() {
                if (getView() == null) {
                    return;
                }
            }

            @Override
            public void onError(Throwable e) {
                if (getView() != null) {
                    return;
                }

            }

            @Override
            public void onNext(HuatiFreshResponse mResponse) {
                if (getView() == null) {
                    return;
                }
                if (mResponse == null && getView() != null) {
                    return;
                }
                if (mResponse.getStatus() != 200) {
                    getView().showToast(mResponse.getMessage());
                    return;
                }
//                getView().setTopicsData(mResponse.getData());
            }
        });
    }

    /**
     * 获取话题详情，在顶部展示
     * @param topicId
     */
    public void getHuatiDetail(String topicId) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }
        getModel().getHuatiDetail(topicId).subscribe(new RxSubscriberCallBack<BaseDataResponse<HuatiBean>>(getView()) {
            @Override
            public void onCompleted() {
                if (getView() == null) {
                    return;
                }
            }

            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(BaseDataResponse<HuatiBean> mResponse) {
                getView().setTopicsDetail(mResponse.getData());
            }

        });

    }


}
