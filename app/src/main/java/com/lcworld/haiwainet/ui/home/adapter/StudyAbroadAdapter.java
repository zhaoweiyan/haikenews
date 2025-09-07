package com.lcworld.haiwainet.ui.home.adapter;

import android.content.Context;

import com.lcworld.haiwainet.ui.home.bean.WrapContent;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.List;

import mvp.cn.common.MvpView;

public class StudyAbroadAdapter extends BaseViewAdapter {
    private List<BaseSearchBean> lists;
    private Context context;
    private MvpView mvpView;

    public StudyAbroadAdapter(Context context, List<BaseSearchBean> lists, String channelId, MvpView mvpView) {
        super(context, channelId, mvpView);
        this.context = context;
        this.lists = lists;
        this.mvpView = mvpView;
    }

    @Override
    protected int getCount() {
        return lists.size();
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
