package com.lcworld.haiwainet.framework.widget;

import android.content.Context;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;

import com.lcworld.haiwainet.framework.util.ScreenUtil;
import com.lcworld.haiwainet.ui.home.bean.ChildChannelBean;

import java.util.ArrayList;
import java.util.List;

public class LessPlateLayout extends LinearLayout {
    private List<PlateView> llPlates = new ArrayList<>();
    private Context context;

    public LessPlateLayout(Context context) {
        super(context);
        this.context = context;
    }

    private int lastCount;

    public void updateView(@NonNull List<ChildChannelBean> channelBeanList) {
        int count = channelBeanList.size();
        if (count > lastCount) {
            int screenWidth = ScreenUtil.getScreenWidth(context);
            for (int i = lastCount; i < count; i++) {
                PlateView plateView = new PlateView(context, ScreenUtil.dip2px(context, 60));
                llPlates.add(plateView);
                addView(plateView, new LinearLayout.LayoutParams(screenWidth / 4, -2));
            }
        } else if (lastCount > count) {
            for (int i = count; i < lastCount; i++) {
                removeViewAt(getChildCount() - 1);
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
