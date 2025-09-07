package com.lcworld.haiwainet.ui.alerts;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;

import com.luck.picture.lib.tools.ScreenUtils;

public class TipAnimation {
    private static ValueAnimator valueAnimator = new ValueAnimator();
    private static ViewGroup.LayoutParams layoutParams;

    public static void animateTip(Context context, final View view) {
        layoutParams = view.getLayoutParams();
        if (valueAnimator.isRunning()) {
            tipHide(context, view);
        }
        if (!valueAnimator.isRunning()) {
            valueAnimator = ValueAnimator.ofInt(0, ScreenUtils.dip2px(context, 32));
            valueAnimator.setDuration(500);
            valueAnimator.setInterpolator(new LinearInterpolator());
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public void onAnimationUpdate(ValueAnimator animation) {
                    layoutParams.height = (int) animation.getAnimatedValue();
                    view.setLayoutParams(layoutParams);
                }
            });
            valueAnimator.addListener(new RefreshTipAnimateListener(context, view, listener));
            valueAnimator.start();
        }
    }

    private static void animateTipHide(Context context, final View view) {
        if (!valueAnimator.isRunning()) {
            valueAnimator = ValueAnimator.ofInt(ScreenUtils.dip2px(context, 32), 0);
            valueAnimator.setDuration(500);
            valueAnimator.setInterpolator(new LinearInterpolator());
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public void onAnimationUpdate(ValueAnimator animation) {
                    layoutParams.height = (int) animation.getAnimatedValue();
                    view.setLayoutParams(layoutParams);
                }
            });
            valueAnimator.start();
        }
    }

    private static void tipHide(Context context, final View view) {
        if (valueAnimator.isRunning()) {
            valueAnimator = ValueAnimator.ofInt(ScreenUtils.dip2px(context, 32), 0);
            valueAnimator.setDuration(0);
            valueAnimator.setInterpolator(new LinearInterpolator());
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public void onAnimationUpdate(ValueAnimator animation) {
                    layoutParams.height = (int) animation.getAnimatedValue();
                    view.setLayoutParams(layoutParams);
                }
            });
            valueAnimator.start();
        }
    }

    private static Handler mHandler = new Handler();

    private static class RefreshTipAnimateListener implements Animator.AnimatorListener {
        private Context context;
        private View view;
        private TipAnimationEndListener listener;

        private RefreshTipAnimateListener(Context context, View view, TipAnimationEndListener listener) {
            this.context = context;
            this.view = view;
            this.listener = listener;
        }

        @Override
        public void onAnimationStart(Animator animation) {

        }

        @Override
        public void onAnimationEnd(Animator animation) {
            new Thread() {
                @Override
                public void run() {
                    try {
                        sleep(2000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    mHandler.post(new Runnable() {
                        @Override
                        public void run() {
                            animateTipHide(context, view);
                            if (listener != null) {
                                listener.onTipAnimationEnd();
                            }
                        }
                    });
                }
            }.start();
        }

        @Override
        public void onAnimationCancel(Animator animation) {

        }

        @Override
        public void onAnimationRepeat(Animator animation) {

        }
    }

    public static TipAnimationEndListener listener;

    public void setOnTipAnimationEndListener(TipAnimationEndListener tipAnimationEndListener) {
        this.listener = tipAnimationEndListener;
    }

    public interface TipAnimationEndListener {
        void onTipAnimationEnd();
    }

}
