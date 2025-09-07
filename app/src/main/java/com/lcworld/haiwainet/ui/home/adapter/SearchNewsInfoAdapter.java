package com.lcworld.haiwainet.ui.home.adapter;

import android.content.Context;
import android.location.Location;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

import com.lcworld.haiwainet.framework.util.DateUtil;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.UNBDLocationUtil;
import com.lcworld.haiwainet.ui.home.bean.WrapContent;
import com.lcworld.haiwainet.ui.home.holder.ContentType;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.List;

import mvp.cn.common.MvpView;

public class SearchNewsInfoAdapter extends BaseViewAdapter {
    private List<BaseSearchBean> lists;
    private Context context;

    public SearchNewsInfoAdapter(Context context, List<BaseSearchBean> lists, MvpView mvpView) {
        super(context, "0", mvpView);
        this.context = context;
        this.lists = lists;
    }

    public SearchNewsInfoAdapter(Context context, List<BaseSearchBean> lists, MvpView mvpView, String channelId) {
        this(context, lists, mvpView);
    }

    public SearchNewsInfoAdapter(Context context, List<BaseSearchBean> lists, MvpView mvpView, boolean showHaikeIcon) {
        this(context, lists, mvpView);
    }

    public void setOriginAndDate(BaseSearchBean newsInfoBean, TextView tvDate, TextView tvVideoOrigin,
                                 TextView tvOriginShade, TextView tvDateCopy, TextView tvVideoOriginCopy, TextView tvOriginShadeCopy) {
        if (newsInfoBean == null) {
            return;
        }

        String releaseTime = newsInfoBean.getReleaseTime();

        BaseSearchBean.Origin origin = newsInfoBean.getOrigin();
        String originName = "";
        if (origin != null) {
            originName = StringUtil.setStrText(origin.getMediaName());
        } else {
            originName = StringUtil.setStrText(newsInfoBean.getMediaName());
        }
        tvOriginShadeCopy.setText(originName);
        tvVideoOriginCopy.setText(originName);
        tvVideoOrigin.setText(originName);
        tvOriginShade.setText(originName);
        if (releaseTime != null) {
            tvDateCopy.setVisibility(View.VISIBLE);
            tvDateCopy.setText("·" + DateUtil.getStandardDate(releaseTime));
            tvDate.setVisibility(View.VISIBLE);
            tvDate.setText("·" + DateUtil.getStandardDate(releaseTime));
        } else {
            tvDateCopy.setVisibility(View.GONE);
            tvDate.setVisibility(View.GONE);
        }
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

    public void setData(List<BaseSearchBean> mList) {
        this.lists = mList;
        notifyDataSetChanged();
    }

}
