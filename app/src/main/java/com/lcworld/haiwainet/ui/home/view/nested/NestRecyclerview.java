package com.lcworld.haiwainet.ui.home.view.nested;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

public class NestRecyclerview extends RecyclerView {
    private NestedParent mScrollView;

    public NestRecyclerview(@NonNull Context context) {
        super(context);
    }

    public NestRecyclerview(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public NestRecyclerview(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    float mDownY = 0;
    float mUpY = 0;
    @Override
    public boolean onTouchEvent(MotionEvent e) {
        boolean b = super.onTouchEvent(e);
        switch (e.getAction()){
            case MotionEvent.ACTION_DOWN:
                if (mScrollView != null){
                    mScrollView.actionDownInChildView();
                }
                break;
            case MotionEvent.ACTION_UP:
                if (mScrollView != null){
                    mScrollView.actionUpInChildView();
                }
                break;
        }
        return b;
    }

    public void setScrollView(NestedParent mScrollView) {
        this.mScrollView = mScrollView;
    }
}
