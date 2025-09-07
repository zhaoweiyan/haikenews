package com.lcworld.haiwainet.framework.widget.video;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

import androidx.viewpager.widget.ViewPager;

import com.allure.lbanners.utils.ViewPagerScroller;

import java.lang.ref.WeakReference;
import java.util.Timer;
import java.util.TimerTask;


/**
 * 作用：复制bannerviewpager,去掉了分发事件的重写,增加了拦截事件的重写
 */
public class ShareBanner extends ViewPager {



    private static final int MSG_WHAT = 1003;
    private int SEND_TIME = 5000;
    private int DURATION_TIME = 800;
    private int position;
    private ViewPagerScroller mPagerScroller;
    private boolean isAutoPlay;

    private Timer timer;
    private Handler mHandler = new Handler() {
        @Override
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case MSG_WHAT:
                    position = getCurrentItem() + 1;
                    if (position == getAdapter().getCount()) {
                        position = 0;
                    }
                    setCurrentItem(position);
                    timer.schedule(new ShareBanner.WeakTimerTask(ShareBanner.this), SEND_TIME);
                    break;
                default:
                    break;
            }
        }
    };

    @Override
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        return false;
    }

    public ShareBanner(Context context) {
        this(context, null);
    }

    public ShareBanner(Context context, AttributeSet attrs) {
        super(context, attrs);
        mPagerScroller = new ViewPagerScroller(context);
        setScrollDuration(DURATION_TIME);
    }

    public void setScrollDuration(int duration) {
        mPagerScroller.setScrollDuration(duration);
        mPagerScroller.initViewPagerScroll(this);
    }

    public ShareBanner startAutoPlay() {
        isAutoPlay = true;
        if (timer != null) {
            timer.cancel();
        }
        timer = new Timer();
        timer.schedule(new ShareBanner.WeakTimerTask(this), SEND_TIME);
        return this;
    }

    public boolean isAutoPlay() {
        return isAutoPlay;
    }

    public void stopAutoPlay() {
        isAutoPlay = false;
        if (timer != null) {
            timer.cancel();
        }
    }

    public ShareBanner setTime(int time) {
        SEND_TIME = time;
        return this;
    }


    private class WeakTimerTask extends TimerTask {
        private WeakReference<ShareBanner> mRollPagerViewWeakReference;

        WeakTimerTask(ShareBanner mRollPagerView) {
            this.mRollPagerViewWeakReference = new WeakReference<>(mRollPagerView);
        }

        @Override
        public void run() {
            ShareBanner bannerPagerView = mRollPagerViewWeakReference.get();
            if (bannerPagerView != null) {
                bannerPagerView.mHandler.sendEmptyMessage(MSG_WHAT);
            }
        }
    }

    public static class CardTransformer implements ViewPager.PageTransformer {

        private static final float MAX_SCALE = 1.0f;
        private static final float MIN_SCALE = 0.94f;

        @Override
        public void transformPage(View page, float position) {
            if (position < -1.0f) {
                page.setScaleX(MIN_SCALE);
                page.setScaleY(MIN_SCALE);
                page.setTranslationY((MIN_SCALE - MAX_SCALE) * page.getHeight() / 2);
            } else if (position >= -1.0f && position < 0.0f) {
                page.setScaleX(1 + position * (MAX_SCALE - MIN_SCALE));
                page.setScaleY(1 + position * (MAX_SCALE - MIN_SCALE));
                page.setTranslationY((MAX_SCALE - MIN_SCALE) * page.getHeight() * position / 2);
            } else if (position >= 0.0f && position < 1.0f) {
                page.setScaleX((MIN_SCALE - MAX_SCALE) * position + MAX_SCALE);
                page.setScaleY((MIN_SCALE - MAX_SCALE) * position + MAX_SCALE);
                page.setTranslationY((MIN_SCALE - MAX_SCALE) * page.getHeight() * position / 2);
            } else {
                page.setScaleX(MIN_SCALE);
                page.setScaleY(MIN_SCALE);
                page.setTranslationY((MIN_SCALE - MAX_SCALE) * page.getHeight() / 2);
            }
        }
    }
}
