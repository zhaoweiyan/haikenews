package com.lcworld.haiwainet.ui.home.view.nested;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.ViewPager;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.DensityUtils;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.nineoldandroids.view.ViewHelper;


public class NestViewPager extends ViewPager {


    private final int MAXIMUM_FLING_VELOCITY = 8000;
    private final int MINIMUM_FLING_VELOCITY = 50;
    private Context mContext;

    private NestedParent mScrollView;
    private int maxScrollHeight;
    private VelocityTracker mVelocityTracker;
    private View llContentContainer, rlUserTop, linUserTop, linsBottom;
    private boolean isHidden = false;

    private float mTranslationY;
    private float mLastTranslationY;
    private static int MAX_TRANSLATE_Y = 500;
    private final static int MAX_EXIT_Y = 600;
    private final static long DURATION = 150;

    private int fadeIn = R.anim.fade_in;
    private int fadeOut = R.anim.fade_out;
    private boolean isAnimate = false;
    private boolean isDragDown = false;
    private boolean isContentVisible = true;
    private int invisibleheight = 0;
    private boolean isVisibleAll = false;
    private boolean isLastIndex = false;
    private View llRecyclerviewContainer;
    private Handler mHandler;


    public NestViewPager(@NonNull Context context) {
        super(context);
        init();
        this.mContext = context;
    }

    public NestViewPager(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
        this.mContext = context;
    }

    private void init() {
        mHandler = new Handler();
        mVelocityTracker = VelocityTracker.obtain();
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent ev) {
        return super.dispatchTouchEvent(ev);
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        return super.onInterceptTouchEvent(ev);
    }

    public void setBrotherScrollView(NestedParent mScrollView) {
        this.mScrollView = mScrollView;
    }

    public void setMaxScrollHeight(int maxScrollHeight, int invisibleheight) {
        this.maxScrollHeight = maxScrollHeight;
        this.invisibleheight = invisibleheight;
    }

    // 分别记录上次滑动的坐标
    private int mLastX = 0;
    private int mLastY = 0;
    boolean firstMove;
    boolean consumeBySelf;
    private float downY = 0;
    private float downX = 0;
    private float upY = 0;
    private float upX = 0;

    @Override
    public boolean onTouchEvent(MotionEvent ev) {
        mVelocityTracker.addMovement(ev);

        int x = (int) ev.getX();
        int y = (int) ev.getY();
        switch (ev.getAction()) {
            case MotionEvent.ACTION_DOWN: {
                super.onTouchEvent(ev);
                firstMove = true;
                consumeBySelf = true;
                downY = ev.getRawY();
                downX = ev.getRawX();
                break;
            }
            case MotionEvent.ACTION_MOVE: {
                int deltaX = x - mLastX;
                int deltaY = y - mLastY;
                float moveY = ev.getRawY();
                /**
                 * 下滑退出当前页
                 */
                LogUtils.d("move, scrollY:"
                        + mScrollView.getScrollY()
                        + "     moveY==" + (downY - moveY)
                        + "     maxScrollHeight=" + maxScrollHeight
                        + "     Math.abs(deltaX)=" + Math.abs(deltaX)
                        + "     Math.abs(deltaY)=" + Math.abs(deltaY));
                if (mScrollView.getScrollY() >= maxScrollHeight - 1000 && Math.abs(deltaX) > Math.abs(deltaY)) {
                    LogUtils.d("move, scrollY:" + mScrollView.getScrollY());
                    break;
                }
                if (downY - moveY < 0 && mScrollView.getScrollY() <= 0) {
                    isDragDown = true;
                } else {
                    isDragDown = false;
                }
                if (isDragDown) {
                    if (Math.abs(deltaX) < Math.abs(deltaY) && !isLastIndex) {
                        onOneFingerPanActionMove(ev);
                    }
                    // java.lang.IllegalArgumentException: pointerIndex out of range  这个图片缩放的异常只能靠try处理了
                    try {
                        super.onTouchEvent(ev);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                    break;
                }

                /**
                 * 内容隐藏时，禁止上滑
                 */
                if (isHidden) {
                    try {
                        super.onTouchEvent(ev);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    break;
                }
                /**
                 * 下拉图片再上拉，禁止recyclerview窜上去
                 */
                if (!isContentVisible) {
                    try {
                        super.onTouchEvent(ev);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    break;
                }

                if (Math.abs(deltaX) == Math.abs(deltaY)) {
                    try {
                        super.onTouchEvent(ev);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    break;
                }
                if (firstMove) {
                    if (Math.abs(deltaX) < Math.abs(deltaY)) {
                        consumeBySelf = false;
                        mScrollView.scrollBy(0, -deltaY);
                    } else {
                        try {
                            super.onTouchEvent(ev);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    firstMove = false;
                } else {
                    if (consumeBySelf) {
                        try {
                            super.onTouchEvent(ev);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    } else {
                        mScrollView.scrollBy(0, -deltaY);
                    }
                }
                break;
            }
            case MotionEvent.ACTION_UP: {
                upY = ev.getRawY();
                upX = ev.getRawX();
                LogUtils.d("(Math.abs(upY - downY) :" + Math.abs(upY - downY) + "  (Math.abs(upX - downX)=" + Math.abs(upX - downX) + " " + isLastIndex);
                if ((Math.abs(upY - downY) < 10) && (Math.abs(upX - downX) < 20) && mScrollView.getScrollY() < 50 && !isLastIndex) {
                    LogUtils.d("move, scrollY:" + mScrollView.getScrollY() + "  maxHeight=" + maxScrollHeight);
                    // 隐藏动画
                    if (llContentContainer != null) {
//                      ViewPropertyAnimator属性动画
                        if (isHidden) {
                            llContentContainer.animate().translationY(DensityUtils.dip2px(mContext, 0));
                            if (linsBottom != null)
                                linsBottom.animate().translationY(DensityUtils.dip2px(mContext, 0));
                            if (linUserTop != null)
                                linUserTop.animate().translationY(DensityUtils.dip2px(mContext, 0));
                            llRecyclerviewContainer.animate().translationY(DensityUtils.dip2px(mContext, 0));
                        } else {
                            llContentContainer.animate().translationY(DensityUtils.dip2px(mContext, 500));
                            if (linsBottom != null)
                                linsBottom.animate().translationY(DensityUtils.dip2px(mContext, 500));
                            if (linUserTop != null)
                                linUserTop.animate().translationY(DensityUtils.dip2px(mContext, -314));
                            llRecyclerviewContainer.animate().translationY(DensityUtils.dip2px(mContext, 500));
                        }
                        isHidden = !isHidden;
                    }

                } else {
                    if (!isLastIndex) {
                        onActionUp();
                    }
                    if (consumeBySelf) {
                        try {
                            super.onTouchEvent(ev);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    } else {
                        if (!isLastIndex) {
                            if (!isHidden) {//隐藏底部内容时禁止上滑
                                mVelocityTracker.computeCurrentVelocity(1000, MAXIMUM_FLING_VELOCITY);
                                int yVelocity = (int) mVelocityTracker.getYVelocity();
//                    if ((Math.abs(yVelocity) > MINIMUM_FLING_VELOCITY)) {
//                        mScrollView.fling(-yVelocity);
//                    }
                                LogUtils.d("move, yVelocity" + yVelocity + " maxScrollHeight=" + maxScrollHeight);
                                if (yVelocity < 0) {
                                    mScrollView.post(new Runnable() {
                                        @Override
                                        public void run() {
                                            if (invisibleheight > 0) {
                                                if (yVelocity > -4000 && !isVisibleAll) {
                                                    mScrollView.smoothScrollTo(0, invisibleheight);
                                                    isVisibleAll = true;
                                                } else {
                                                    mScrollView.smoothScrollTo(0, maxScrollHeight);
                                                    isVisibleAll = false;
                                                }
                                            } else {
                                                mScrollView.smoothScrollTo(0, maxScrollHeight);
                                                isVisibleAll = false;
                                            }
                                        }
                                    });
                                } else {
                                    mScrollView.post(new Runnable() {
                                        @Override
                                        public void run() {
                                            mScrollView.smoothScrollTo(0, 0);
                                            isVisibleAll = false;
                                        }
                                    });
                                }
                            }
                        } else {
                            try {
                                super.onTouchEvent(ev);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }

                    }
                }

                break;
            }
            default:
                break;
        }
        mLastX = x;
        mLastY = y;
        return true;
    }


    public Boolean isHidden() {
        return isHidden;
    }

    private void onOneFingerPanActionMove(MotionEvent ev) {
        float moveY = ev.getRawY();
        mTranslationY = moveY - downY + mLastTranslationY;
        LogUtils.d("mTranslationY==" + mTranslationY + " mLastTranslationY=" + mLastTranslationY);
        float percent = Math.abs(mTranslationY / (MAX_TRANSLATE_Y + maxScrollHeight));
        float mAlpha = (1 - percent);
        if (mAlpha > 1) {
            mAlpha = 1;
        } else if (mAlpha < 0) {
            mAlpha = 0;
        }
        FrameLayout linearLayout = (FrameLayout) getParent();
        if (null != linearLayout) {
            linearLayout.getBackground().mutate().setAlpha((int) (mAlpha * 255));
        }
        //触发回调 根据距离处理其他控件的透明度 显示或者隐藏角标，文字信息等
        if (null != mOnAlphaChangedListener) {
            mOnAlphaChangedListener.onTranslationYChanged(mTranslationY);
        }
        ViewHelper.setScrollY(this, -(int) mTranslationY);

        if (mTranslationY > 100 && isContentVisible && !isHidden) {
            if (llContentContainer != null)
                llContentContainer.animate().translationY(DensityUtils.dip2px(mContext, 500));
            if (linsBottom != null)
                linsBottom.animate().translationY(DensityUtils.dip2px(mContext, 500));
            rlUserTop.animate().translationY(DensityUtils.dip2px(mContext, -314));
            isContentVisible = false;
        }
    }

    private void onActionUp() {
        if (Math.abs(mTranslationY) > MAX_EXIT_Y) {
            exitWithTranslation(mTranslationY);
        } else {
            resetCallBackAnimation();
        }
    }

    private void resetCallBackAnimation() {
        ValueAnimator animatorY = ValueAnimator.ofFloat(mTranslationY, 0);
        animatorY.setDuration(DURATION);
        animatorY.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (isAnimate) {
                    mTranslationY = (float) valueAnimator.getAnimatedValue();
                    mLastTranslationY = mTranslationY;
                    ViewHelper.setScrollY(NestViewPager.this, -(int) mTranslationY);
                }
            }
        });
        animatorY.addListener(new Animator.AnimatorListener() {
            @Override
            public void onAnimationStart(Animator animation) {
                isAnimate = true;
            }

            @Override
            public void onAnimationEnd(Animator animation) {
                if (isAnimate) {
                    mTranslationY = 0;
                    mLastTranslationY = 0;
                    FrameLayout linearLayout = (FrameLayout) getParent();
                    if (null != linearLayout) {
                        linearLayout.getBackground().mutate().setAlpha(255);
                    }
                    invalidate();
                    reset();
                }
                isAnimate = false;
            }

            @Override
            public void onAnimationCancel(Animator animation) {

            }

            @Override
            public void onAnimationRepeat(Animator animation) {

            }
        });
        animatorY.start();
    }

    public void exitWithTranslation(float currentY) {
        if (currentY > 0) {
            ValueAnimator animDown = ValueAnimator.ofFloat(mTranslationY, getHeight());
            animDown.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public void onAnimationUpdate(ValueAnimator animation) {
                    float fraction = (float) animation.getAnimatedValue();
                    ViewHelper.setScrollY(NestViewPager.this, -(int) fraction);
                }
            });
            animDown.addListener(new Animator.AnimatorListener() {
                @Override
                public void onAnimationStart(Animator animation) {

                }

                @Override
                public void onAnimationEnd(Animator animation) {
                    reset();
                    Activity activity = ((Activity) getContext());
                    LogUtils.d("finish=1" + mTranslationY + " mLastTranslationY=" + mLastTranslationY);
                    activity.finish();
                    activity.overridePendingTransition(fadeIn, fadeOut);
                }

                @Override
                public void onAnimationCancel(Animator animation) {

                }

                @Override
                public void onAnimationRepeat(Animator animation) {

                }
            });
            animDown.setDuration(DURATION);
            animDown.setInterpolator(new LinearInterpolator());
            animDown.start();
        } else {
            ValueAnimator animUp = ValueAnimator.ofFloat(mTranslationY, -getHeight());
            animUp.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public void onAnimationUpdate(ValueAnimator animation) {
                    float fraction = (float) animation.getAnimatedValue();
                    ViewHelper.setScrollY(NestViewPager.this, -(int) fraction);
                }
            });
            animUp.addListener(new Animator.AnimatorListener() {
                @Override
                public void onAnimationStart(Animator animation) {

                }

                @Override
                public void onAnimationEnd(Animator animation) {
                    reset();
                    LogUtils.d("finish=2= " + mTranslationY + " mLastTranslationY=" + mLastTranslationY);
                    ((Activity) getContext()).finish();
                    ((Activity) getContext()).overridePendingTransition(fadeIn, fadeOut);
                }

                @Override
                public void onAnimationCancel(Animator animation) {

                }

                @Override
                public void onAnimationRepeat(Animator animation) {

                }
            });
            animUp.setDuration(DURATION);
            animUp.setInterpolator(new LinearInterpolator());
            animUp.start();
        }
    }

    public void setTransteView(View llRecyclerviewContainer, View llContentContainer, View rlUserTop, View linUserTop, LinearLayout linsBottom) {
        this.llRecyclerviewContainer = llRecyclerviewContainer;
        this.llContentContainer = llContentContainer;
        this.rlUserTop = rlUserTop; //下拉时顶部整体隐藏
        this.linUserTop = linUserTop;//单击时，顶部底部信息隐藏，只保留返回及分享
        this.linsBottom = linsBottom;//底部控件
    }

    private onAlphaChangedListener mOnAlphaChangedListener;

    public void isLastIndex(boolean isLastIndex) {
        this.isLastIndex = isLastIndex;
    }


    public interface onAlphaChangedListener {
        void onAlphaChanged(float alpha);

        void onTranslationYChanged(float translationY);
    }

    private void reset() {
        if (!isHidden) {
            if (llContentContainer != null)
                llContentContainer.animate().translationY(0);
            if (linsBottom != null) {
                linsBottom.animate().translationY(0);
            }
            rlUserTop.animate().translationY(0);
            isContentVisible = true;
        }
        if (null != mOnAlphaChangedListener) {
            mOnAlphaChangedListener.onTranslationYChanged(mTranslationY);
            mOnAlphaChangedListener.onAlphaChanged(1);
        }
    }

    public void setOnAlphaChangeListener(onAlphaChangedListener alphaChangeListener) {
        mOnAlphaChangedListener = alphaChangeListener;
    }

    @Override
    protected void onDetachedFromWindow() {
        if (mVelocityTracker != null) {
            mVelocityTracker.recycle();
            mVelocityTracker = null;
        }
        super.onDetachedFromWindow();
    }

}
