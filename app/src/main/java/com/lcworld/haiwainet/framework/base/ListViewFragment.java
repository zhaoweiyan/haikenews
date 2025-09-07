package com.lcworld.haiwainet.framework.base;


import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.widget.pulltorefresh.XListView;

import mvp.cn.common.MvpView;
import mvp.cn.rx.MvpModel;
import mvp.cn.rx.MvpRxPresenter;

/**
 * 带刷新加载的listview父类
 */
public abstract class ListViewFragment<M extends MvpModel, V extends MvpView, P extends MvpRxPresenter<M, V>> extends BaseFragment<M,V,P> implements XListView.IXListViewListener {

    protected int currentPage = 1;
    protected boolean isRefreshing = false;

    /**
     * 刷新还是加载 1:刷新 2:加载
     */
    protected int refreshOrLoadMore = 1;


    public void initListView(XListView listView) {

        listView.setPullRefreshEnable(true);
        listView.setPullLoadEnable(false);
        listView.setXListViewListener(this);
        request();

    }

    public abstract void request();

    @Override
    public void onRefresh() {
        if(!isRefreshing) {
            refreshOrLoadMore = 1;
            currentPage = 1;
            request();
        }

    }

    @Override
    public void onLoadMore() {
        if(!isRefreshing) {
            refreshOrLoadMore = 2;
            request();
        }
    }

    public void refresh(){

    }

    @Override
    public boolean nbtstat() {
        boolean bln= AppUtils.hasNetwork(getActivity());
        if (!bln){
            showToast("请检查网络");
        }
        return bln;
    }

}
