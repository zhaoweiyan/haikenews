package com.lcworld.haiwainet.framework.widget;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.widget.ScrollView;

import com.lcworld.haiwainet.framework.util.ScreenUtil;

public class ScrollViewYhq extends ScrollView {
    private Context mContext;


    public ScrollViewYhq(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context);

    }

    public ScrollViewYhq(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context);
    }

    private void init(Context context) {
        mContext = context;
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        try {
            //最大高度显示为屏幕内容高度的一半
            Display display = ((Activity) mContext).getWindowManager().getDefaultDisplay();
            DisplayMetrics d = new DisplayMetrics();
            display.getMetrics(d);
            //此处是关键，设置控件高度不能超过屏幕高度一半（d.heightPixels / 2）
            heightMeasureSpec = View.MeasureSpec.makeMeasureSpec(ScreenUtil.dip2px(mContext,430), View.MeasureSpec.AT_MOST);//这里我设置了700

        } catch (Exception e) {
            e.printStackTrace();
        }
        //重新计算控件高、宽
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }
}
