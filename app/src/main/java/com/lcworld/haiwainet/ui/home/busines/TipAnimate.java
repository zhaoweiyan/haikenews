package com.lcworld.haiwainet.ui.home.busines;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;

import com.lcworld.haiwainet.framework.util.ScreenUtil;

public class TipAnimate {
    //    private static ObjectAnimator valueAnimator = new ObjectAnimator();
    private static ViewGroup.LayoutParams layoutParams;
    private static int startAnimY;

    public static void animateTip(Context context, final View view,int startY,int endY) {
        layoutParams = view.getLayoutParams();
        startAnimY=startY;
        ObjectAnimator transAnimator = ObjectAnimator.ofFloat(view, "translationY", ScreenUtil.dip2px(context,startY), ScreenUtil.dip2px(context,endY));
        ObjectAnimator alphaAnimator = ObjectAnimator.ofFloat(view, "alpha", 0f, 1f);

        AnimatorSet animationSet = new AnimatorSet();
        animationSet.setDuration(300);
        animationSet.setInterpolator(new LinearInterpolator());
        animationSet.addListener(new RefreshTipAnimateListener(context, view, listener));
        animationSet.playTogether(transAnimator, alphaAnimator);
        animationSet.start();
    }

    private static void animateTipHide(Context context, final View view) {
        float translationY = view.getTranslationY();
        ObjectAnimator transAnimator = ObjectAnimator.ofFloat(view, "translationY", translationY, ScreenUtil.dip2px(context,startAnimY));
        ObjectAnimator alphaAnimator = ObjectAnimator.ofFloat(view, "alpha", 1f, 0f);

        AnimatorSet animationSet = new AnimatorSet();
        animationSet.setDuration(300);
        animationSet.setInterpolator(new LinearInterpolator());
        animationSet.playTogether(transAnimator, alphaAnimator);
        animationSet.start();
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
