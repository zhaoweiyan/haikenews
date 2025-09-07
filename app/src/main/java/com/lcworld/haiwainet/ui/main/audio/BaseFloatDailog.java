/*
 * Copyright (c) 2016, Shanghai YUEWEN Information Technology Co., Ltd.
 * All rights reserved.
 * Redistribution and use in source and binary forms, with or without modification, are permitted provided that the following conditions are met:
 *
 *  Redistributions of source code must retain the above copyright notice, this list of conditions and the following disclaimer.
 *  Redistributions in binary form must reproduce the above copyright notice, this list of conditions and the following disclaimer in the documentation and/or other materials provided with the distribution.
 *  Neither the name of Shanghai YUEWEN Information Technology Co., Ltd. nor the names of its contributors may be used to endorse or promote products derived from this software without specific prior written permission.
 *
 * THIS SOFTWARE IS PROVIDED BY SHANGHAI YUEWEN INFORMATION TECHNOLOGY CO., LTD. AND CONTRIBUTORS "AS IS" AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE DISCLAIMED. IN NO EVENT SHALL THE REGENTS AND CONTRIBUTORS BE LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE OF THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 *
 */
package com.lcworld.haiwainet.ui.main.audio;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.PixelFormat;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;

import androidx.annotation.RequiresApi;

import com.airbnb.lottie.LottieAnimationView;
import com.google.zxing.UiUtil;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.application.SoftApplication;
import com.lcworld.haiwainet.framework.util.ScreenUtil;

/**
 * Created by wengyiming on 2017/8/25.
 */
public abstract class BaseFloatDailog {

    /**
     * 悬浮球 坐落 左 右 标记
     */
    public static final int LEFT = 0;

    /**
     * 记录 logo 停放的位置，以备下次恢复
     */
    private static final String LOCATION_X = "hintLocation";
    private static final String LOCATION_Y = "locationY";


    /**
     * 停靠默认位置
     */
    private int mDefaultLocation;


    /**
     * 悬浮窗 坐落 位置
     */
    private int mHintLocation;

    /**
     * 记录当前手指位置在屏幕上的横坐标值
     */
    private float mXInScreen;

    /**
     * 记录当前手指位置在屏幕上的纵坐标值
     */
    private float mYInScreen;

    /**
     * 记录手指按下时在屏幕上的横坐标的值
     */
    private float mXDownInScreen;

    /**
     * 记录手指按下时在屏幕上的纵坐标的值
     */
    private float mYDownInScreen;

    /**
     * 记录手指按下时在小悬浮窗的View上的横坐标的值
     */
    private float mXInView;

    /**
     * 记录手指按下时在小悬浮窗的View上的纵坐标的值
     */
    private float mYinview;

    /**
     * 记录屏幕的宽度
     */
    private int mScreenWidth;

    /**
     * 记录屏幕的高度
     */
    private int mScreenHeight;

    private int mOffsetToTop;//移动时距离顶部的距离，默认为100
    private int mOffsetToBottom = 0;//移动时距离底部的距离，默认为0

    /**
     * 来自 activity 的 wManager
     */
    private WindowManager wManager;
    private Handler handler = null;

    /**
     * 为 wManager 设置 LayoutParams
     */
    private WindowManager.LayoutParams wmParams;


    /**
     * 用于显示在 mActivity 上的 mActivity
     */
    public Context mActivity;
    public boolean isDismiss;
    private boolean isAddLogoView;
    private boolean isAddLeftView;
    private volatile int i = 0;
    /**
     * 用于 定时 隐藏 logo的定时器
     */
//    private CountDownTimer mHideTimer;


    /**
     * float menu的高度
     */
    private Handler mHandler = new Handler(Looper.getMainLooper());


    /**
     * 悬浮窗左右移动到默认位置 动画的 加速器
     */
    private Interpolator mLinearInterpolator = new LinearInterpolator();


    /**
     * 标记是否拖动中
     */
    private boolean isDraging = false;
    private boolean isAddView = false;
    /**
     * 用于恢复悬浮球的location的属性动画值
     */
    private int mResetLocationValue;

    public boolean isApplictionDialog() {
        return isApplictionDialog;
    }

    private boolean isApplictionDialog = false;
    public static LottieAnimationView audio_lottie;
    public int openWidth;
    public int translationX;
    public int showLocationY;
    public float ofFloatValue;
    private boolean isRemoveView;
    private int closeWidth;
    private int navigationDistance;
    public static boolean isOpenLeft;
    /**
     * 这个事件用于处理移动、自定义点击或者其它事情，return true可以保证onclick事件失效
     */
    private View.OnTouchListener touchListener = new View.OnTouchListener() {
        @Override
        public boolean onTouch(View v, MotionEvent event) {
            switch (event.getAction()) {
                case MotionEvent.ACTION_DOWN:
                    floatEventDown(event);
                    break;
                case MotionEvent.ACTION_MOVE:
//                    floatEventMove(event);
                    break;
                case MotionEvent.ACTION_UP:
                case MotionEvent.ACTION_CANCEL:
                    floatEventUp();
                    break;
            }
            return true;
        }
    };

    ValueAnimator valueAnimator = null;
    public boolean isExpaned = false;

    private View logoView;
    private View leftView;
    //    private int keepPosition;
    private int openViewWidth;


    public Context getContext() {
        return mActivity;
    }

    public void setOffsetToTop(int mOffsetToTop) {
        this.mOffsetToTop = mOffsetToTop;
    }

    public void setOffsetToBottom(int mOffsetToBottom) {
        this.mOffsetToBottom = mOffsetToBottom;
    }


    /**
     * @param context
     */
    protected BaseFloatDailog(Context context, int defaultY) {
        this.mActivity = context;
//        keepPosition = UiUtils.dpToPx(context, 6);
        closeWidth = UiUtils.dpToPx(context, 36);
        mDefaultLocation = UiUtils.dpToPx(context, 10);
        translationX = UiUtils.dpToPx(context, 10);
        navigationDistance = UiUtils.dpToPx(context, 66);
        openViewWidth = UiUtils.dpToPx(context, 293);
        mHintLocation = mDefaultLocation;
        handler = new Handler();
        initFloatWindow(defaultY);
//        initTimer();
        initFloatView();
        //设置距离顶部的偏移
        mOffsetToTop = ScreenUtil.getStatusBarHeight(mActivity);
    }

    protected BaseFloatDailog(Context context, int location, int defaultY) {
        this(context, defaultY);
        mDefaultLocation = location;
        mHintLocation = mDefaultLocation;
    }

    private void initFloatView() {
        LayoutInflater inflater = LayoutInflater.from(mActivity);
        logoView = getLogoView(inflater);
        leftView = getLeftView(inflater, touchListener);

        if (logoView == null) {
            throw new IllegalArgumentException("Must impl GetViewCallback or impl " + this.getClass().getSimpleName() + "and make getLogoView() not return null !");
        }

        logoView.setOnTouchListener(touchListener);//恢复touch事件
        leftView.setOnTouchListener(touchListener);

    }

    /**
     * 初始化 隐藏悬浮球的定时器
     */
//    private void initTimer() {
//        mHideTimer = new CountDownTimer(2000, 10) {        //悬浮窗超过5秒没有操作的话会自动隐藏
//            @Override
//            public void onTick(long millisUntilFinished) {
//                if (isExpaned) {
//                    mHideTimer.cancel();
//                }
//            }
//
//            @Override
//            public void onFinish() {
//                if (isExpaned) {
//                    mHideTimer.cancel();
//                    return;
//                }
//                if (!isDraging) {
//                    if (mHintLocation == LEFT) {
//                        if (mGetViewCallback == null) {
//                            shrinkLeftLogoView(logoView);
//                        } else {
//                            mGetViewCallback.shrinkLeftLogoView(logoView);
//                        }
//                    } else {
//                        if (mGetViewCallback == null) {
//                            shrinkRightLogoView(logoView);
//                        } else {
//                            mGetViewCallback.shrinkRightLogoView(logoView);
//                        }
//                    }
//                }
//            }
//        };
//    }


    /**
     * 初始化悬浮球 window
     */
    private void initFloatWindow(int defaultY) {
        wmParams = new WindowManager.LayoutParams();
        if (mActivity instanceof Activity) {
            Activity activity = (Activity) mActivity;
            wManager = activity.getWindowManager();
            //类似dialog，寄托在activity的windows上,activity关闭时需要关闭当前float
            wmParams.type = WindowManager.LayoutParams.TYPE_APPLICATION;
            isApplictionDialog = true;
        } else {
            wManager = (WindowManager) mActivity.getSystemService(Context.WINDOW_SERVICE);
            //判断状态栏是否显示 如果不显示则statusBarHeight为0
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
                if (Build.VERSION.SDK_INT > 23) {
                    //在android7.1以上系统需要使用TYPE_PHONE类型 配合运行时权限
                    wmParams.type = WindowManager.LayoutParams.TYPE_PHONE;
                } else {
                    wmParams.type = WindowManager.LayoutParams.TYPE_TOAST;
                }
            } else {
                wmParams.type = WindowManager.LayoutParams.TYPE_PHONE;
            }
            isApplictionDialog = false;
        }
        mScreenWidth = wManager.getDefaultDisplay().getWidth();
        mScreenHeight = UiUtil.getScreenHeight(mActivity);

        wmParams.format = PixelFormat.RGBA_8888;
        wmParams.gravity = Gravity.LEFT | Gravity.TOP;
        wmParams.flags = WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE | WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN;
        mHintLocation = getSetting(LOCATION_X, mDefaultLocation);
        int y = UiUtils.getShowMusicControlY() - defaultY;
//        int y = mScreenHeight - defaultY;
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
//            if (!isHaveSoftKey((Activity) mActivity)) {
//                y = y - navigationBarHeight;
//            } else {
//                y = y - navigationDistance;
//            }
//        }
//        if (mHintLocation == LEFT) {
        wmParams.x = mDefaultLocation;
//        } else {
//            wmParams.x = mScreenWidth;
//        }
//        if (y != 0 && y != defaultY) {
        wmParams.y = y;
//        } else {
//            wmParams.y = y;
//        }
        wmParams.alpha = 1;
        wmParams.width = closeWidth;
        wmParams.height = WindowManager.LayoutParams.WRAP_CONTENT;
    }

    /**
     * 悬浮窗touch事件的 down 事件
     */
    private void floatEventDown(MotionEvent event) {
        isDraging = false;
//        mHideTimer.cancel();

//        logoView.setVisibility(View.VISIBLE);
        resetLogoViewSize(mHintLocation, logoView);

        mXInView = event.getX();
        mYinview = event.getY();
        mXDownInScreen = event.getRawX();
        mYDownInScreen = event.getRawY();
        mXInScreen = event.getRawX();
        mYInScreen = event.getRawY();


    }

    /**
     * 悬浮窗touch事件的 move 事件
     */
    private void floatEventMove(MotionEvent event) {
        if (!isExpaned) {
            mXInScreen = event.getRawX();
            mYInScreen = event.getRawY();
            //连续移动的距离超过3则更新一次视图位置
            if (Math.abs(mXInScreen - mXDownInScreen) > logoView.getWidth() / 4 || Math.abs(mYInScreen - mYDownInScreen) > logoView.getWidth() / 4) {
                wmParams.x = (int) (mXInScreen - mXInView);
                wmParams.y = (int) (mYInScreen - mYinview) - logoView.getHeight() / 2;
                updateViewPosition(); // 手指移动的时候更新小悬浮窗的位置
                double a = mScreenWidth / 2;
                float offset = (float) ((a - (Math.abs(wmParams.x - a))) / a);
//                logoView.setVisibility(View.VISIBLE);
                dragingLogoViewOffset(logoView, isDraging, false, offset);

            } else {
                isDraging = false;
//                logoView.setVisibility(View.VISIBLE);
                dragingLogoViewOffset(logoView, false, true, 0);
            }
        }
    }

    /**
     * 悬浮窗touch事件的 up 事件
     */
    private void floatEventUp() {
//        if (mXInScreen < mScreenWidth / 2) {   //在左边
        mHintLocation = LEFT;
//        } else {                   //在右边
//            mHintLocation = RIGHT;
//        }


//        valueAnimator = ValueAnimator.ofInt(64);
////        valueAnimator.setInterpolator(mLinearInterpolator);
//        valueAnimator.setDuration(1000);
//        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
//            @Override
//            public void onAnimationUpdate(ValueAnimator animation) {
//                mResetLocationValue = (int) animation.getAnimatedValue();
////                mHandler.post(updatePositionRunnable);
//            }
//        });
//
//        valueAnimator.addListener(new Animator.AnimatorListener() {
//            @Override
//            public void onAnimationStart(Animator animation) {
//
//            }
//
//            @Override
//            public void onAnimationEnd(Animator animation) {
//                if (Math.abs(wmParams.x) < 0) {
//                    wmParams.x = 0;
//                } else if (Math.abs(wmParams.x) > mScreenWidth) {
//                    wmParams.x = mScreenWidth;
//                }
//
////                updateViewPosition();
//                isDraging = false;
//                logoView.setVisibility(View.VISIBLE);
//                dragingLogoViewOffset(logoView, false, true, 0);
////                mHideTimer.start();
//            }
//
//            @Override
//            public void onAnimationCancel(Animator animation) {
//                if (Math.abs(wmParams.x) < 0) {
//                    wmParams.x = 0;
//                } else if (Math.abs(wmParams.x) > mScreenWidth) {
//                    wmParams.x = mScreenWidth;
//                }
//
//                updateViewPosition();
//                isDraging = false;
////                logoView.setVisibility(View.VISIBLE);
//                dragingLogoViewOffset(logoView, false, true, 0);
//
//            }
//
//            @Override
//            public void onAnimationRepeat(Animator animation) {
//
//            }
//        });
//        if (!valueAnimator.isRunning()) {
//            valueAnimator.start();
//        }
        //这里需要判断如果如果手指所在位置和logo所在位置在一个宽度内则不移动,
        if (Math.abs(mXInScreen - mXDownInScreen) > logoView.getWidth() / 5 || Math.abs(mYInScreen - mYDownInScreen) > logoView.getHeight() / 5) {
            isDraging = false;
        } else {
            openOrCloseMenu(false);
        }

    }

    /**
     * 手指离开屏幕后 用于恢复 悬浮球的 logo 的左右位置
     */
    private Runnable updatePositionRunnable = new Runnable() {
        @Override
        public void run() {
            isDraging = true;
//            checkPosition();
        }
    };

    /**
     * 用于检查并更新悬浮球的位置
     */
    private void checkPosition() {
        if (wmParams.x > 0 && wmParams.x < mScreenWidth) {
            wmParams.x = wmParams.x - mResetLocationValue;
            updateViewPosition();
            double a = mScreenWidth / 2;
            float offset = (float) ((a - (Math.abs(wmParams.x - a))) / a);
            dragingLogoViewOffset(logoView, false, true, 0);
            return;
        }

        if (Math.abs(wmParams.x) < 0) {
            wmParams.x = 0;
        } else if (Math.abs(wmParams.x) > mScreenWidth) {
            wmParams.x = mScreenWidth;
        }
        if (valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        updateViewPosition();
        isDraging = false;
    }

    public void show() {
        try {
            if (showLocationY <= 0) {
                showLocationY = UiUtils.getShowMusicControlY() - navigationDistance;
                wmParams.y = showLocationY;
            }
            if (wManager != null && wmParams != null && logoView != null) {
                audio_lottie = logoView.findViewById(R.id.audio_lottie);
                wmParams.x = 0;

                if (getPlayService().isPlaying()) {
                    audio_lottie.loop(true);
                    audio_lottie.playAnimation();
                } else {
                    audio_lottie.cancelAnimation();
                    audio_lottie.pauseAnimation();
                }
                wmParams.width = closeWidth;
                logoView.setVisibility(View.VISIBLE);
                if (!isAddLogoView) {
                    if (isAddLeftView) {
                        isAddLeftView = false;
                        wManager.removeViewImmediate(leftView);
                    }
                    isAddLogoView = true;
                    wManager.addView(logoView, wmParams);
                }
                getPlayService().setPlayListener(new PlayService.PlayListener() {
                    @Override
                    public void playState(boolean isPlay) {
                        if (audio_lottie != null) {
                            audio_lottie.cancelAnimation();
                            audio_lottie.pauseAnimation();
                        }
                    }
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    /**
     * 打开菜单
     */

    public void openOrCloseMenu(boolean isCloseDismiss) {
        isDismiss = isCloseDismiss;
        if (isDraging) return;
        if (!isExpaned) {
            try {
                logoView.setVisibility(View.GONE);
                wmParams.width = openWidth;
                if (!isAddLeftView) {
                    isAddLeftView = true;
                    wManager.addView(leftView, wmParams);
                }
                if (isAddLogoView) {
                    isAddLogoView = false;
                    wManager.removeViewImmediate(logoView);
                }
                wmParams.x = mDefaultLocation;
                leftView.setVisibility(View.VISIBLE);
                leftViewOpened(leftView);
            } catch (Exception e) {
                e.printStackTrace();
            }
            isExpaned = true;
            isOpenLeft = true;
        } else {
            try {
                leftOrRightViewClosed(logoView);
                LinearLayout ll_audio = leftView.findViewById(R.id.ll_audio);
                LinearLayout lin_inter = leftView.findViewById(R.id.lin_inter);
                isRemoveView = false;
                isOpenLeft = false;
                isExpaned = false;
                final AnimatorSet animatorSet = new AnimatorSet();
                ll_audio.setPivotX(0);
                animatorSet.playTogether(
                        ObjectAnimator.ofFloat(ll_audio, "scaleX", 1, ofFloatValue)
                                .setDuration(300)
                );


                animatorSet.addListener(new Animator.AnimatorListener() {
                    @Override
                    public void onAnimationStart(Animator animator) {
                        lin_inter.setVisibility(View.GONE);
                    }

                    @Override
                    public void onAnimationEnd(Animator animator) {
                        lin_inter.setVisibility(View.GONE);
                        leftView.setVisibility(View.GONE);
                        if (!isDismiss) {
                            logoView.setVisibility(View.VISIBLE);
                            if (isAddLeftView) {
                                isAddLeftView = false;
                                wManager.removeViewImmediate(leftView);
                            }
                            wmParams.width = closeWidth;
                            if (!isAddLogoView) {
                                isAddLogoView = true;
                                wManager.addView(logoView, wmParams);
                            }
                        } else {
                            isDismiss = false;
                        }

                    }

                    @Override
                    public void onAnimationCancel(Animator animator) {

                    }

                    @Override
                    public void onAnimationRepeat(Animator animator) {

                    }
                });
                ObjectAnimator objectAnimator = ObjectAnimator.ofFloat(ll_audio, "translationX", translationX, 0f);
                //      设置移动时间
                objectAnimator.setDuration(250);
                //      开始动画
                objectAnimator.start();
                animatorSet.start();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

    }

    /**
     * 更新悬浮窗在屏幕中的位置。
     */
    private void updateViewPosition() {
        isDraging = true;
        try {
            if (!isExpaned) {
                if (wmParams.y - logoView.getHeight() / 2 <= 0) {
                    wmParams.y = mOffsetToTop;
                    isDraging = true;
                } else if (wmParams.y + logoView.getHeight() >= mScreenHeight) {
                    wmParams.y = mScreenHeight - logoView.getHeight() - mOffsetToBottom;
                    isDraging = true;
                }
                isOpenLeft = false;
            } else {
                if (wmParams.y - leftView.getHeight() / 2 <= 0) {
                    wmParams.y = mOffsetToTop;
                    isDraging = true;
                } else if (wmParams.y + leftView.getHeight() >= mScreenHeight) {
                    wmParams.y = mScreenHeight - leftView.getHeight() - mOffsetToBottom;
                    isDraging = true;
                }
                isOpenLeft = true;
                leftView.setVisibility(View.VISIBLE);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 移除所有悬浮窗 释放资源
     */
    public void dismiss() {
        //记录上次的位置logo的停放位置，以备下次恢复
        saveSetting(LOCATION_X, mHintLocation);
        try {
//            logoView.setVisibility(View.GONE);

//            if (isAddView) {
//                isAddView = false;
//                wManager.removeViewImmediate(logoView);
//                wManager.removeViewImmediate(leftView);
//            }
            if (isExpaned) {
                leftView.setVisibility(View.GONE);
                if (isAddLeftView) {
                    isAddLeftView = false;
                    wManager.removeViewImmediate(leftView);
                }
            } else {
                logoView.setVisibility(View.GONE);
                if (isAddLogoView) {
                    isAddLogoView = false;
                    wManager.removeViewImmediate(logoView);
                }
            }
            isApplictionDialog = false;
            isExpaned = false;
            isDraging = false;
//
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void dismiss(boolean isDismiss) {
        this.isDismiss = isDismiss;
        //记录上次的位置logo的停放位置，以备下次恢复
        saveSetting(LOCATION_X, mHintLocation);
        try {
            new Thread() {
                public void run() {
                    handler.post(runnableUi);
                }
            }.start();
            if (isExpaned) {

                leftView.setVisibility(View.GONE);
                if (isAddLeftView) {
                    isAddLeftView = false;
                    wManager.removeViewImmediate(leftView);
                }
            } else {
                logoView.setVisibility(View.GONE);
                if (isAddLogoView) {
                    isAddLogoView = false;
                    wManager.removeViewImmediate(logoView);
                }
            }
            isApplictionDialog = false;
            isExpaned = false;
            isDraging = false;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    Runnable runnableUi = new Runnable() {
        @Override
        public void run() {
            logoView.setVisibility(View.GONE);
            leftView.setVisibility(View.GONE);
        }

    };

    @TargetApi(Build.VERSION_CODES.JELLY_BEAN_MR1)
    public static boolean isHaveSoftKey(Activity activity) {
        Display d = activity.getWindowManager().getDefaultDisplay();
        DisplayMetrics realDisplayMetrics = new DisplayMetrics();
        d.getRealMetrics(realDisplayMetrics);
        int realHeight = realDisplayMetrics.heightPixels;
        int realWidth = realDisplayMetrics.widthPixels;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        d.getMetrics(displayMetrics);
        int displayHeight = displayMetrics.heightPixels;
        int displayWidth = displayMetrics.widthPixels;
        return (realWidth - displayWidth) > 0 || (realHeight - displayHeight) > 0;
    }

    @RequiresApi(api = Build.VERSION_CODES.JELLY_BEAN_MR1)
    public static int getBottomSoftKeysHeight(Activity activity) {
        Display d = activity.getWindowManager().getDefaultDisplay();
        DisplayMetrics realDisplayMetrics = new DisplayMetrics();
        d.getRealMetrics(realDisplayMetrics);
        int realHeight = realDisplayMetrics.heightPixels;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        d.getMetrics(displayMetrics);
        int displayHeight = displayMetrics.heightPixels;
        return (realHeight - displayHeight);
    }

    protected abstract View getLeftView(LayoutInflater inflater, View.OnTouchListener touchListener);

    protected abstract View getRightView(LayoutInflater inflater, View.OnTouchListener touchListener);

    protected abstract View getLogoView(LayoutInflater inflater);

    protected abstract void resetLogoViewSize(int hintLocation, View logoView);//logo恢复原始大小

    protected abstract void dragingLogoViewOffset(View logoView, boolean isDraging, boolean isResetPosition, float offset);

    protected abstract void shrinkLeftLogoView(View logoView);//logo左边收缩

    protected abstract void shrinkRightLogoView(View logoView);//logo右边收缩

    protected abstract void leftViewOpened(View leftView);//左菜单打开

    protected abstract void rightViewOpened(View rightView);//右菜单打开

    protected abstract void leftOrRightViewClosed(View logoView);

    protected abstract void onPlayPause();

    protected abstract void onDestoryed();


    /**
     * 用于保存悬浮球的位置记录
     *
     * @param key          String
     * @param defaultValue int
     * @return int
     */
    private int getSetting(String key, int defaultValue) {
        try {
            SharedPreferences sharedata = mActivity.getSharedPreferences("floatLogo", 0);
            return sharedata.getInt(key, defaultValue);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return defaultValue;
    }

    /**
     * 用于保存悬浮球的位置记录
     *
     * @param key   String
     * @param value int
     */
    public void saveSetting(String key, int value) {
        try {
            SharedPreferences.Editor sharedata = mActivity.getSharedPreferences("floatLogo", 0).edit();
            sharedata.putInt(key, value);
            sharedata.apply();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static int dp2Px(float dp, Context mContext) {
        return (int) TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP,
                dp,
                mContext.getResources().getDisplayMetrics());
    }

    public PlayService getPlayService() {
        return SoftApplication.getPlayService();
    }
}
