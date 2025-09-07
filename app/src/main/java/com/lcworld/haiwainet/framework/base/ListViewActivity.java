package com.lcworld.haiwainet.framework.base;


import android.widget.ListView;

import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.widget.smartrefreash.CustomSmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import mvp.cn.common.MvpView;
import mvp.cn.rx.MvpModel;
import mvp.cn.rx.MvpRxPresenter;

/**
 * 带刷新加载的listview父类
 */
public abstract class ListViewActivity<M extends MvpModel, V extends MvpView, P extends MvpRxPresenter<M, V>> extends BaseActivity<M,V,P> implements OnRefreshLoadMoreListener {

    protected int currentPage = 1;
    protected boolean isRefreshing = false;
    public void initListView(CustomSmartRefreshLayout smartRefreshLayout, ListView listView) {
        smartRefreshLayout.setEnableRefresh(true);
        smartRefreshLayout.setEnableLoadMore(false);
        smartRefreshLayout.setOnRefreshLoadMoreListener(this);
        showProgressDialog();
        request();

    }

    public abstract void request();


    @Override
    public boolean nbtstat() {
        boolean bln= AppUtils.hasNetwork(this);
        if (!bln){
            showToast("请检查网络");
        }
        return bln;
    }

    @Override
    public void onLoadMore(RefreshLayout refreshLayout) {
        if(!isRefreshing){
            request();
        }
    }

    @Override
    public void onRefresh(RefreshLayout refreshLayout) {
        if(!isRefreshing) {
            currentPage = 1;
            request();
        }
    }

}
