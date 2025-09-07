package com.lcworld.haiwainet.ui.home.adapter;

import android.content.Context;

import androidx.recyclerview.widget.RecyclerView;

import com.lcworld.haiwainet.ui.home.bean.NewsConstructBean;

import java.util.List;

import mvp.cn.common.MvpView;

public class SessionAdapter extends RecommendAdapter {
    private Context context;

    public SessionAdapter(Context context, List<NewsConstructBean> lists, RecyclerView recyclerView, MvpView mvpView) {
        super(context, null, recyclerView, mvpView, "60", false);
        this.context = context;
    }

}
