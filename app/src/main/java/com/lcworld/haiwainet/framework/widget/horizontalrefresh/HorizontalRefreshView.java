package com.lcworld.haiwainet.framework.widget.horizontalrefresh;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

import com.lcworld.haiwainet.framework.util.ScreenUtil;
import com.nineoldandroids.view.ViewHelper;

public class HorizontalRefreshView extends FrameLayout {
    public HorizontalRefreshView(Context context) {
        super(context);
        init(context);
    }

    public HorizontalRefreshView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    private void init(Context context) {
        String text1 = "滑动加载", text2 = "松开加载";
        rightView = new MoreView(context);
        rightView.setId(rightViewId);
        rightView.setIsStats(2);
        rightView.setText(text1, text2);
        rightView.setBgColor(Color.parseColor("#F0F1F5"));
        maxW = ScreenUtil.dip2px(context, 100);

        LayoutParams params = new LayoutParams(maxW, -1);
        addView(rightView, params);
    }

    private View mChildView;
    private MoreView rightView;
    private int rightViewId = 12;
    private int scrollStats = 0;//滚动状态 0可以滚，1向左边不可以，2向右边不可以
    private float scrollW;//手指滑动宽度
    private int maxW = 100;//贝塞尔曲线最大范围
    private OnHorizontalRefresh onHorizontalRefresh;
    private int r, b;

    @Override
    protected void onLayout(boolean changed, int l, int t, int r, int b) {
        super.onLayout(changed, l, t, r, b);
        r = r - l;
        this.r = r;
        b = b - t;
        this.b = b;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getId() == rightViewId) {
                childAt.layout(r, 0, 0, b);
            } else {
                mChildView = childAt;
            }
        }
    }

    private float ox;

    @Override
    public boolean dispatchTouchEvent(MotionEvent ev) {
        switch (ev.getAction()) {
            case MotionEvent.ACTION_DOWN:
                ox = ev.getX();
                break;
            case MotionEvent.ACTION_MOVE:
                float x = ev.getX();
                float tempX = ox - x;
                if (tempX > 0 && !canScrollLeft()) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    scrollStats = 2;
                    if (oldX == 0) {
                        oldX = x;
                    } else {
                        scrollW = oldX - x;
                        float scrollW = 0;
                        if (this.scrollW < 0) {
                            this.scrollW = 0;
                        } else {
                            scrollW = Math.abs(this.scrollW);
                        }
                        ViewHelper.setTranslationX(mChildView, -scrollW);
                        rightView.layout((int) (r - (scrollW > maxW ? maxW : scrollW)), 0, r, b);
                        rightView.setShowStats(scrollW > maxW ? 2 : 1);
                    }
                    return true;
                }
            case MotionEvent.ACTION_UP:
            case MotionEvent.ACTION_CANCEL:
                if (scrollStats == 2) {
                    oldX = 0;
                    startAnim();
                    float scrollW = Math.abs(this.scrollW);
                    if (onHorizontalRefresh != null && scrollW > maxW) {
                        if (scrollStats == 2) {
                            onHorizontalRefresh.onRightRefresh(this);
                        }
                    }
                }
                break;
            default:
                break;
        }
        return super.dispatchTouchEvent(ev);
    }

    private float oldX;

    private void startAnim() {
        ValueAnimator animator = ValueAnimator.ofFloat(scrollW, 0);
        animator.setDuration(300);
        animator.addUpdateListener(valueAnimator -> {
            scrollW = (float) valueAnimator.getAnimatedValue();
            ViewHelper.setTranslationX(mChildView, -scrollW);
            float scrollW = Math.abs(HorizontalRefreshView.this.scrollW);
            if (scrollStats == 2) {
                rightView.layout((int) (r - (scrollW > maxW ? maxW : scrollW)), 0, r, b);
            }
        });
        animator.start();
    }

    private boolean canScrollLeft() {//向左
        if (mChildView == null) {
            return true;
        }
        return mChildView.canScrollHorizontally(1);
    }

    public void setOnHorizontalRefresh(OnHorizontalRefresh onHorizontalRefresh) {
        this.onHorizontalRefresh = onHorizontalRefresh;
    }

    public interface OnHorizontalRefresh {
        void onRightRefresh(HorizontalRefreshView view);
    }
}