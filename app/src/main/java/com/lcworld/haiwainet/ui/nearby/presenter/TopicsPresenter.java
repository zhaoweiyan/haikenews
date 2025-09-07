package com.lcworld.haiwainet.ui.nearby.presenter;

import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.ui.main.bean.SearchHuatiResponse;
import com.lcworld.haiwainet.ui.nearby.bean.TopicsResponseNew;
import com.lcworld.haiwainet.ui.nearby.model.TopicsModel;
import com.lcworld.haiwainet.ui.nearby.view.TopicsView;

import mvp.cn.rx.MvpRxPresenter;
import rx.Subscriber;

/**
 * 日期 2018/11/20
 * 描述 附近的新鲜事
 */

public class TopicsPresenter extends MvpRxPresenter<TopicsModel, TopicsView> {
    /**
     * 附近新鲜事
     */
    public void nearTopics(int current, final int refreshOrLoadMore,int type,String currlat,String currlng) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            getView().setData(null, refreshOrLoadMore);
            getView().dismissProgressDialog();
            getView().stopRefresh();
            return;
        }
        getModel().nearTopicsNew(current,refreshOrLoadMore,type,currlat,currlng).subscribe(new Subscriber<TopicsResponseNew>() {
            @Override
            public void onCompleted() {
                if (getView() == null) {
                    return;
                }
                getView().dismissProgressDialog();
                getView().stopRefresh();

            }

            @Override
            public void onError(Throwable e) {
                    LogUtils.d("接口异常" + e);
                if (getView() == null) {
                    return;
                }
                getView().dismissProgressDialog();
                getView().stopRefresh();
                getView().setData(null, refreshOrLoadMore);
            }

            @Override
            public void onNext(TopicsResponseNew mResponse) {
                if (getView() == null) {
                    return;
                }
                if (mResponse == null) {
                    getView().setData(null, refreshOrLoadMore);
                    getView().stopRefresh();
                    return;
                }
                if (mResponse.getStatus() !=200) {
                    getView().showToast(mResponse.getMessage());
                    getView().stopRefresh();
                    getView().setData(null, refreshOrLoadMore);
                    return;
                }
                getView().setData(mResponse.data,refreshOrLoadMore);
            }
        });
    }

    public void getTopics(double latitude, double longitude) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            getView().dismissProgressDialog();
            getView().stopRefresh();
            return;
        }
        getModel().getTopics(latitude,longitude).subscribe(new Subscriber<SearchHuatiResponse>() {
            @Override
            public void onCompleted() {
                if (getView() == null) {
                    return;
                }
                getView().dismissProgressDialog();
                getView().stopRefresh();

            }

            @Override
            public void onError(Throwable e) {
                LogUtils.d("接口异常" + e);
                if (getView() == null) {
                    return;
                }
                getView().dismissProgressDialog();
                getView().stopRefresh();
            }

            @Override
            public void onNext(SearchHuatiResponse mResponse) {
                if (getView() == null) {
                    return;
                }
                if (mResponse == null) {
                    getView().stopRefresh();
                    return;
                }
                if (mResponse.getStatus() !=200) {
                    getView().showToast(mResponse.getMessage());
                    getView().stopRefresh();
                    return;
                }
                getView().setTopicsData(mResponse);
            }
        });
    }



    public void nearFreshNews(int currentPage) {

            if (getView() == null) {
                return;
            }
            if (!getView().nbtstat()) {
                getView().dismissProgressDialog();
                getView().stopRefresh();
                return;
            }
            getModel().nearFreshNews(currentPage).subscribe(new Subscriber<TopicsResponseNew>() {
                @Override
                public void onCompleted() {
                    if (getView() == null) {
                        return;
                    }
                    getView().dismissProgressDialog();
                    getView().stopRefresh();
                }

                @Override
                public void onError(Throwable e) {
                    LogUtils.d("接口异常" + e);
                    if (getView() == null) {
                        return;
                    }
                    getView().dismissProgressDialog();
                    getView().stopRefresh();

                }

                @Override
                public void onNext(TopicsResponseNew mResponse) {
                    if (getView() == null) {
                        return;
                    }
                    if (mResponse == null) {
                        getView().stopRefresh();
                        return;
                    }
                    if (mResponse.getStatus() !=200) {
                        getView().showToast(mResponse.getMessage());
                        getView().stopRefresh();
                        return;
                    }
                    getView().setData(mResponse.getData());

                }
            });
    }
}
