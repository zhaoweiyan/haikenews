package com.lcworld.haiwainet.framework.widget;

import android.content.Context;
import android.widget.LinearLayout;

import com.lcworld.haiwainet.framework.util.ScreenUtil;
import com.lcworld.haiwainet.ui.home.bean.ChildChannelBean;

import java.util.ArrayList;
import java.util.List;

public class MediumPlateLayout extends LinearLayout {
    private List<PlateView> llPlates = new ArrayList<>();
    private Context context;

    public MediumPlateLayout(Context context) {
        super(context);
        this.context = context;
    }

    private int lastCount;

    public void updateView(List<ChildChannelBean> channelBeanList) {
        int count = channelBeanList.size();
        if (count > lastCount) {
            int dp20 = ScreenUtil.dip2px(context, 20);
            int dp34 = ScreenUtil.dip2px(context, 34);
            int dp56 = ScreenUtil.dip2px(context, 56);
            for (int i = lastCount; i < count; i++) {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                if (i == 0) {
                    layoutParams.leftMargin = dp20;
                } else if (i == count - 1) {
                    layoutParams.leftMargin = dp34;
                    layoutParams.rightMargin = dp20;
                } else {
                    layoutParams.leftMargin = dp34;
                }
                PlateView plateView = new PlateView(context, dp56);
                llPlates.add(plateView);
                addView(plateView, layoutParams);
            }
        } else if (count < lastCount) {
            for (int i = count; i < lastCount; i++) {
                PlateView childAt = (PlateView) getChildAt(getChildCount() - 1);
                llPlates.remove(childAt);
                removeView(childAt);
            }
        }
        lastCount = count;
        setContent(channelBeanList);
    }

    private void setContent(List<ChildChannelBean> channelBeanList) {
        for (int i = 0; i < llPlates.size(); i++) {
            llPlates.get(i).setData(channelBeanList.get(i));
        }
    }
}
