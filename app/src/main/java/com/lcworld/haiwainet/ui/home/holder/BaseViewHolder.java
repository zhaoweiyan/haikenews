package com.lcworld.haiwainet.ui.home.holder;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;

import androidx.recyclerview.widget.RecyclerView;

import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.ui.home.bean.WrapContent;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdBean;
import com.lcworld.haiwainet.ui.home.busines.SensorViewWebNewsDetailEvent;
import com.lcworld.haiwainet.ui.utils.TransitIntent;

import java.util.ArrayList;
import java.util.List;

public abstract class BaseViewHolder extends RecyclerView.ViewHolder {

    public BaseViewHolder(View itemView) {
        super(itemView);
    }

    public abstract void setData(WrapContent content, int position);

    public abstract void setData(List<Object> payloads);

    /**
     * 进入详情页
     */
    public void intoDetailPage(Context context, AdBean adBean, String contentType) {
        if (adBean == null) {
            return;
        }
        TransitIntent.intoDetailPage(context,adBean);
    }

}
