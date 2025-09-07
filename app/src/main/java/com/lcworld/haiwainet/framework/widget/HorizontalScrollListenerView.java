package com.lcworld.haiwainet.framework.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.HorizontalScrollView;

public class HorizontalScrollListenerView extends HorizontalScrollView {
    public HorizontalScrollListenerView(Context context) {
        super(context);
    }

    public HorizontalScrollListenerView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public HorizontalScrollListenerView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    @Override
    protected void onScrollChanged(int l, int t, int oldl, int oldt) {
        super.onScrollChanged(l, t, oldl, oldt);
        if (onScrollChangeListener != null) {
            onScrollChangeListener.onScrollChange(l);
        }
    }

    private OnScrollChangeListener onScrollChangeListener;

    public void setOnScrollChangeListener(OnScrollChangeListener l) {
        this.onScrollChangeListener = l;
    }

    public interface OnScrollChangeListener {
        void onScrollChange(int l);
    }
}
