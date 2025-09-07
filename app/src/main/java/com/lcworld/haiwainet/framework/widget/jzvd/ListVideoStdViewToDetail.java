package com.lcworld.haiwainet.framework.widget.jzvd;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.util.AttributeSet;
import android.util.Log;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import cn.jzvd.JZUtils;

public class ListVideoStdViewToDetail extends ListVideoStdView {
    private OnClickListener setOnClickCover;
    public ListVideoStdViewToDetail(Context context) {
        super(context);
    }

    public ListVideoStdViewToDetail(Context context, AttributeSet attrs) {
        super(context, attrs);
    }


    /**
     * 点击跳转详情页
     */
    @Override
    public void clickStart() {
        setOnClickCover.onClick(this);

    }

    @Override
    public void clickPoster() {
        if (setOnClickCover != null) {
            setOnClickCover.onClick(this);
        }
    }

    public void setOnClickCover(OnClickListener setOnClickCover) {
        this.setOnClickCover = setOnClickCover;
    }


}
