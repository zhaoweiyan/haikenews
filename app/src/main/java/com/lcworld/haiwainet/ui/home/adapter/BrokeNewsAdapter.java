package com.lcworld.haiwainet.ui.home.adapter;

import android.content.Context;

import com.lcworld.haiwainet.ui.home.bean.WrapContent;
import com.lcworld.haiwainet.ui.home.holder.ContentType;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.List;

import mvp.cn.common.MvpView;

public class BrokeNewsAdapter extends BaseViewAdapter {
    private List<BaseSearchBean> lists;
    private Context context;

    public BrokeNewsAdapter(Context context, List<BaseSearchBean> lists, MvpView mvpView) {
        super(context, "0", mvpView);
        this.context = context;
        this.lists = lists;
    }

    public BrokeNewsAdapter(Context context, List<BaseSearchBean> lists, MvpView mvpView, String channelId) {
        this(context, lists, mvpView);
    }

    public BrokeNewsAdapter(Context context, List<BaseSearchBean> lists, MvpView mvpView, boolean showHaikeIcon) {
        this(context, lists, mvpView);
    }

    @Override
    protected int getCount() {
        return lists != null ? lists.size() : 0;
    }

    @Override
    protected int getItemType(int position) {
        if (lists == null) {
            return ContentType.COMMON;
        }
        return ContentType.UGC;
    }

    @Override
    protected WrapContent getData(int position) {
        BaseSearchBean baseSearchBean = lists.get(position);
//        WrapContent wrapContent = new WrapContent();
//        wrapContent.setObject(newsInfoBean);
        return baseSearchBean;
    }

    @Override
    protected List<? extends WrapContent> getWrapContent() {
        return lists;
    }
}
