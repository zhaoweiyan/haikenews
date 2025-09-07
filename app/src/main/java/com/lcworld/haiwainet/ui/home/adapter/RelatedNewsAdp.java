package com.lcworld.haiwainet.ui.home.adapter;

import android.content.Context;

import androidx.recyclerview.widget.RecyclerView;

import com.lcworld.haiwainet.ui.home.bean.WrapContent;
import com.lcworld.haiwainet.ui.home.holder.ContentType;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.List;

import mvp.cn.common.MvpView;

public class RelatedNewsAdp extends BaseViewAdapter {
    private List<BaseSearchBean.RelatedNewsBean> lists;
    private Context context;
    private MvpView mvpView;
    private RecyclerView recyclerView;
    private ContentServiceBusiness business;

    public RelatedNewsAdp(Context context, List<BaseSearchBean.RelatedNewsBean> lists, RecyclerView recyclerView, MvpView mvpView) {
        super(context, null, mvpView);
//        ugcDataInflateBusiness = new UgcDataInflateBusiness(context, new ContentServiceBusiness(context, mvpView), true);
        init(context, lists, recyclerView, mvpView);
    }

    public RelatedNewsAdp(Context context, List<BaseSearchBean.RelatedNewsBean> lists, RecyclerView recyclerView, MvpView mvpView, String channelId, boolean showHaikeIcon) {
        super(context, channelId, mvpView);
//        ugcDataInflateBusiness = new UgcDataInflateBusiness(context, new ContentServiceBusiness(context, mvpView), true, channelId);
        init(context, lists, recyclerView, mvpView);
    }

    private void init(Context context, List<BaseSearchBean.RelatedNewsBean> lists, RecyclerView recyclerView, MvpView mvpView) {
        this.context = context;
        this.lists = lists;
        this.mvpView = mvpView;
        this.recyclerView = recyclerView;
//        ugcDataInflateBusiness.setLikeListener(this);
        if (business == null) {
            business = new ContentServiceBusiness(context, mvpView);
        }
    }

    @Override
    protected int getCount() {
        return lists != null ? (lists.size() > 5 ? 5 : lists.size()) : 0;
    }

    @Override
    protected int getItemType(int position) {
        if (lists == null) {
            return ContentType.COMMON;
        }
        return ContentType.RECOMMEND_RELATED_NEWS;
    }

    @Override
    protected WrapContent getData(int position) {
        int itemType = getItemType(position);
        BaseSearchBean.RelatedNewsBean baseSearchBean = lists.get(position);
        if (baseSearchBean == null) {
            return null;
        }
        return baseSearchBean;
    }


    @Override
    protected void contentClickEvent(int position, String channelId) {
//        SensorContentClickEvent.getInstance().recommendEvent(lists.get(position), position, channelId);
    }

    @Override
    protected List<? extends WrapContent> getWrapContent() {
        return null;
    }
}

