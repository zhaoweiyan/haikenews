package com.lcworld.haiwainet.ui.video.adapter;

import android.content.Context;

import androidx.recyclerview.widget.RecyclerView;

import com.lcworld.haiwainet.ui.home.adapter.RecommendAdapter;
import com.lcworld.haiwainet.ui.home.bean.WrapContent;
import com.lcworld.haiwainet.ui.home.holder.ContentType;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.List;

import mvp.cn.common.MvpView;

public class RecommendVideoAdapter extends RecommendAdapter {
    private List<BaseSearchBean> lists;
    private Context context;
    private MvpView mvpView;
    private RecyclerView recyclerView;

    public RecommendVideoAdapter(Context context, List<BaseSearchBean> lists, RecyclerView recyclerView, MvpView mvpView) {
        super(context, null, recyclerView, mvpView);
        init(context, lists, recyclerView, mvpView);
    }


    private void init(Context context, List<BaseSearchBean> lists, RecyclerView recyclerView, MvpView mvpView) {
        this.context = context;
        this.lists = lists;
        this.mvpView = mvpView;
        this.recyclerView = recyclerView;
    }

    @Override
    protected int getCount() {
        if (lists == null) {
            return 0;
        }
        return lists.size();
    }

    @Override
    protected WrapContent getData(int position) {
        if (lists == null) {
            return null;
        }
        return lists.get(position);
    }

    @Override
    protected List<? extends WrapContent> getWrapContent() {
        return lists;
    }


    @Override
    protected int getItemType(int position) {
        if (lists == null) {
            return ContentType.VIDEO;
        }
        return lists.get(position).getItemType();
    }
}
