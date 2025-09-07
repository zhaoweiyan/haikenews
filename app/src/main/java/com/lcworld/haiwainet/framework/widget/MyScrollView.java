package com.lcworld.haiwainet.framework.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ScrollView;

/**
 * 作者 Wang
 * 日期 2017/12/7.
 * 描述 由于事件先由ScrollView获得，所以要重写ScrollView，
 * 把事件传递给它的子控件，所以 重写onInterceptTouchEvent 方法，返回false。就可以把事件传给子控件了
 */

public class MyScrollView extends ScrollView {

    public MyScrollView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    public MyScrollView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public MyScrollView(Context context) {
        super(context);
    }


    @Override
    public boolean onInterceptTouchEvent(MotionEvent ev) {

        return false;
    }

}

