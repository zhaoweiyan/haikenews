package com.lcworld.haiwainet.ui.circle.adapter;

import android.content.Context;

import androidx.viewpager.widget.ViewPager;

import com.lcworld.haiwainet.ui.home.adapter.BaseViewAdapter;
import com.lcworld.haiwainet.ui.home.bean.WrapContent;
import com.lcworld.haiwainet.ui.home.holder.ContentType;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.List;

import mvp.cn.common.MvpView;


public class BaseAllCircleAdapter extends BaseViewAdapter {
    private List<BaseSearchBean> lists;
    private Context context;

    public BaseAllCircleAdapter(Context context, List<BaseSearchBean> lists, MvpView mvpView) {
        super(context, null, mvpView);
        this.context = context;
        this.lists = lists;
    }



    @Override
    protected int getCount() {
        if (lists == null) {
            return 0;
        }
        return lists.size();
    }

    @Override
    protected int getItemType(int position) {
        if (lists == null) {
            return ContentType.COMMON;
        }
        if (lists.get(position) == null) {
            return ContentType.COMMON;
        }
        return lists.get(position).getItemType();
    }

    @Override
    protected WrapContent getData(int position) {
        if (lists != null && lists.get(position) == null) {
            return new BaseSearchBean();
        }
        return lists.get(position);
    }

    @Override
    protected List<? extends WrapContent> getWrapContent() {
        return lists;
    }

    public List<BaseSearchBean> getLists() {
        return lists;
    }
}
