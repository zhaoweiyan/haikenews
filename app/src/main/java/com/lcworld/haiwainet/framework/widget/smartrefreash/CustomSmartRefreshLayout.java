package com.lcworld.haiwainet.framework.widget.smartrefreash;

import android.content.Context;
import android.util.AttributeSet;

import com.scwang.smartrefresh.layout.SmartRefreshLayout;

public class CustomSmartRefreshLayout extends SmartRefreshLayout {



    public CustomSmartRefreshLayout(Context context) {
        super(context);
        initDuratio();
    }



    public CustomSmartRefreshLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        initDuratio();
    }

    public CustomSmartRefreshLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initDuratio();
    }

    @Override
    public CustomSmartRefreshLayout setReboundDuration(int duration) {
        this.mReboundDuration = 50;
        return this;
    }
    private void initDuratio() {
        mKernel.requestFloorDuration(50);
    }


    @Override
    public SmartRefreshLayout finishRefresh() {
        return super.finishRefresh(10);
    }

    @Override
    public SmartRefreshLayout finishLoadMore(int delayed) {
        return super.finishLoadMore(10);
    }
}
