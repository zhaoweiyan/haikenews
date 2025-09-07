package com.lcworld.haiwainet.ui.discover.adapter;

import android.content.Context;

import com.lcworld.haiwainet.ui.home.adapter.BaseViewAdapter;
import com.lcworld.haiwainet.ui.home.bean.WrapContent;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.List;

import mvp.cn.common.MvpView;

public class DiscoverAdapter extends BaseViewAdapter {
    private List<BaseSearchBean> lists;

    public DiscoverAdapter(Context context, String channelId, MvpView mvpView) {
        super(context, channelId, mvpView);
    }
    public void setData(List<BaseSearchBean> lists) {
        this.lists = lists;
        notifyDataSetChanged();
    }

    @Override
    protected int getCount() {
        return lists != null ? lists.size() : 0;
    }

    @Override
    protected int getItemType(int position) {
        return lists.get(position).getItemType();
    }

    @Override
    protected WrapContent getData(int position) {
        return lists.get(position);
    }

    @Override
    protected List<? extends WrapContent> getWrapContent() {
        return lists;
    }
}
