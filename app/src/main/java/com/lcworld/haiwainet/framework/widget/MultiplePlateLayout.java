package com.lcworld.haiwainet.framework.widget;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

import com.lcworld.haiwainet.framework.util.ScreenUtil;
import com.lcworld.haiwainet.ui.home.bean.ChildChannelBean;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class MultiplePlateLayout extends RelativeLayout {
    private List<PlateView> llPlates = new ArrayList<>();
    private Context context;

    public MultiplePlateLayout(Context context) {
        super(context);
        this.context = context;
        init();
    }

    private int padding3 = 20;
    private int dp56, dp16;
    private int dpMargin;

    private void init() {
        dp56 = ScreenUtil.dip2px(context, 56);
        dp16 = ScreenUtil.dip2px(context, 16);
        int paddingDp = ScreenUtil.dip2px(context, padding3);
        dpMargin = (ScreenUtil.getScreenWidth(context) - paddingDp * 2 - dp56 * 5) / 4;
        setPadding(paddingDp, 0, paddingDp, 0);
        LinearLayout group0 = new LinearLayout(context);
        group0.setId(generateId());
        LinearLayout group1 = new LinearLayout(context);
        group1.setId(generateId());
        for (int i = 0; i < 10; i++) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            if (i != 0 && i != 5) {
                layoutParams.leftMargin = dpMargin;
            }
            PlateView plateView = new PlateView(context, dp56);
            if (i < 5) {
                group0.addView(plateView, layoutParams);
            } else {
                group1.addView(plateView, layoutParams);
            }
            llPlates.add(plateView);
        }
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(RelativeLayout.BELOW, group0.getId());
        layoutParams2.topMargin = dp16;
        addView(group0);
        addView(group1, layoutParams2);
    }

    private int lastCount = 10;

    public void updateView(List<ChildChannelBean> channelBeanList) {
        int count = channelBeanList.size();
        int childCount = getChildCount();
        int needChildCount = count % 10 == 0 ? count / 10 * 2 : count / 10 + count / 10 + 1;
        if (count % 10 > 1) {
            needChildCount++;
        }
        if (needChildCount > childCount) {
            View lastTopGroup = getChildAt(0), lastBottomGroup = getChildAt(1);
            for (int i = childCount; i < needChildCount; i++) {
                LinearLayout group = new LinearLayout(context);
                group.setId(generateId());
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                if (i % 2 == 0) {
                    layoutParams.addRule(RelativeLayout.RIGHT_OF, lastTopGroup.getId());
                    lastTopGroup = group;
                } else {
                    layoutParams.addRule(RelativeLayout.RIGHT_OF, lastBottomGroup.getId());
                    layoutParams.addRule(RelativeLayout.BELOW, lastTopGroup.getId());
                    layoutParams.topMargin = dp16;
                    lastBottomGroup = group;
                }
                layoutParams.leftMargin = dpMargin;
                addView(group, layoutParams);
            }
        } else if (needChildCount < childCount) {
            for (int i = needChildCount; i < childCount; i++) {
                LinearLayout childAt = (LinearLayout) getChildAt(getChildCount() - 1);
                for (int m = 0; m < childAt.getChildCount(); m++) {
                    llPlates.remove(childAt.getChildAt(m));
                    lastCount--;
                }
                removeView(childAt);
            }
        }
        if (count > lastCount) {
            for (int i = lastCount; i < count; i++) {
                int positionChild = i / 10 * 2;
                if (i % 2 != 0) {
                    positionChild++;
                }
                LinearLayout childAt = (LinearLayout) getChildAt(positionChild);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                PlateView plateView = new PlateView(context, dp56);
                if (childAt.getChildCount() != 0) {
                    layoutParams.leftMargin = dpMargin;
                }
                childAt.addView(plateView, layoutParams);
                llPlates.add(plateView);
            }
        } else {
            int i = count - 1;
            ArrayList<LinearLayout> removeViews = new ArrayList<>();
            while (i >= lastCount) {
                int positionChild = i / 10 * 2;
                if (i % 2 != 0) {
                    positionChild++;
                }
                LinearLayout childAt = (LinearLayout) getChildAt(positionChild);
                View child = childAt.getChildAt(childAt.getChildCount() - 1);
                childAt.removeView(child);
                if (childAt.getChildCount() == 0) {
                    removeViews.add(childAt);
                }
                llPlates.remove(child);
                i++;
            }
            for (LinearLayout linearLayout : removeViews) {
                removeView(linearLayout);
            }
        }
        lastCount = count;
        setContent(channelBeanList);
    }

//    public void updateView(int count) {
//        int childCount = getChildCount();
//        int needChildCount = count % 5 == 0 ? count / 5 : count / 5 + 1;
//        if (needChildCount > childCount) {
//            View lastTopGroup = getChildAt(0), lastBottomGroup = getChildAt(1);
//            for (int i = childCount; i < needChildCount; i++) {
//                LinearLayout group = new LinearLayout(context);
//                group.setId(generateId());
//                int current = i == needChildCount - 1 ? count - i * 5 : 5;
//                for (int j = 0; j < current; j++) {
//                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
//                    PlateView plateView = new PlateView(context, dp44);
//                    if (j % 5 != 0) {
//                        layoutParams.leftMargin = dpMargin;
//                    }
//                    group.addView(plateView, layoutParams);
//                    llPlates.add(plateView);
//                }
//                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
//                if (i % 2 == 0) {
//                    layoutParams.addRule(RelativeLayout.RIGHT_OF, lastTopGroup.getId());
//                    lastTopGroup = group;
//                } else {
//                    layoutParams.addRule(RelativeLayout.RIGHT_OF, lastBottomGroup.getId());
//                    layoutParams.addRule(RelativeLayout.BELOW, lastTopGroup.getId());
//                    layoutParams.topMargin = dp16;
//                    lastBottomGroup = group;
//                }
//                layoutParams.leftMargin = dpMargin;
//                addView(group, layoutParams);
//            }
//        } else if (needChildCount < childCount) {
//            for (int i = needChildCount; i < childCount; i++) {
//                LinearLayout childAt = (LinearLayout) getChildAt(getChildCount() - 1);
//                for (int m = 0; m < childAt.getChildCount(); m++) {
//                    llPlates.remove(childAt.getChildAt(m));
//                }
//                removeView(childAt);
//            }
//        }
//    }

    private void setContent(List<ChildChannelBean> channelBeanList) {
        for (int i = 0; i < llPlates.size(); i++) {
            llPlates.get(i).setData(channelBeanList.get(i));
        }
    }

    private final AtomicInteger sNextGeneratedId = new AtomicInteger(1);

    private int generateId() {
        for (; ; ) {
            final int result = sNextGeneratedId.get();
            int newValue = result + 1;
            if (newValue > 0x00FFFFFF) {
                newValue = 1;
            }
            if (sNextGeneratedId.compareAndSet(result, newValue)) {
                return result;
            }
        }
    }
}
