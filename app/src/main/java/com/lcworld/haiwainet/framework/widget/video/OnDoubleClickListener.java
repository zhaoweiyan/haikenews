package com.lcworld.haiwainet.framework.widget.video;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/**
 * Author      : <Dr_dong>
 * Date        : 2018/12/27
 * Description :
 */

public class OnDoubleClickListener implements View.OnTouchListener {

    private int clickCount = 0;//记录连续点击次数
    private Handler handler;
    private MyClickCallBack myClickCallBack;
    private long mLastDownTime;
    private long mFirstClick;
    private boolean isDoubleClick;
    private long mSecondClick;
    private int mMoveX;
    private int mMoveY;
    private long mLastUpTime;
    private int mUpX;
    private int mUpY;
    private Runnable mSingleClickTask;
    private Runnable mLongPressTask;
    private int mDownX;
    private int mDownY;
    private int MAX_LONG_PRESS_TIME=500;// 长按/双击最长等待时间
    private int MAX_SINGLE_CLICK_TIME=350;// 单击最长等待时间
    private int MAX_MOVE_FOR_CLICK=10;// 最长改变距离,超过则算移动

    public OnDoubleClickListener(MyClickCallBack myClickCallBack) {
        this.myClickCallBack = myClickCallBack;
        handler = new Handler();
        mSingleClickTask = new Runnable() {
            @Override
            public void run() {
                clickCount=0;
                myClickCallBack.oneClick();

            }
        };
        mLongPressTask = new Runnable() {
            @Override
            public void run() {
                clickCount=0;
                myClickCallBack.longClick();

            }
        };
    }

    @Override
    public boolean onTouch(View v, MotionEvent event) {
        switch(event.getAction()) {
            case MotionEvent.ACTION_DOWN:
                mLastDownTime= System.currentTimeMillis();
                mDownX= (int) event.getX();
                mDownY= (int) event.getY();
                clickCount++;
            if (mSingleClickTask!=null) {
                handler.removeCallbacks(mSingleClickTask);
            }
            if(!isDoubleClick)handler.postDelayed(mLongPressTask,MAX_LONG_PRESS_TIME);
            if (1==clickCount) {
                mFirstClick= System.currentTimeMillis();
            }else if(clickCount==2) {// 双击
                mSecondClick= System.currentTimeMillis();

                if (mSecondClick-mFirstClick<=MAX_SINGLE_CLICK_TIME) {

                    //处理双击
                    isDoubleClick=true;
                    clickCount=0;
                    mFirstClick=0;
                    mSecondClick=0;
                    handler.removeCallbacks(mSingleClickTask);
                    handler.removeCallbacks(mLongPressTask);
                    myClickCallBack.doubleClick(mDownX,mDownY);
                }
            }
            break;
            case MotionEvent.ACTION_MOVE:
                mMoveX= (int) event.getX();
                mMoveY= (int) event.getY();
                int absMx = Math.abs(mMoveX-mDownX);
                int absMy = Math.abs(mMoveY-mDownY);
                if (absMx >MAX_MOVE_FOR_CLICK||absMy >MAX_MOVE_FOR_CLICK) {
                    handler.removeCallbacks(mLongPressTask);

                }

                break;
            case MotionEvent.ACTION_UP:
                mLastUpTime= System.currentTimeMillis();
                mUpX= (int) event.getX();
                mUpY= (int) event.getY();
                int mx = Math.abs(mUpX-mDownX);
                int my = Math.abs(mUpY-mDownY);

                    if((mLastUpTime-mLastDownTime) <=MAX_LONG_PRESS_TIME) {
                        handler.removeCallbacks(mLongPressTask);
                        if (!isDoubleClick){
                            handler.postDelayed(mSingleClickTask,MAX_SINGLE_CLICK_TIME);
                        }else {
                            handler.removeCallbacksAndMessages(this);
                        }
                            
                           
                    }else{
                        //超出了双击间隔时间
                        clickCount=0;
                    }

                if(isDoubleClick)isDoubleClick=false;
                break;
        }
        return false;
    }

    public interface MyClickCallBack {
        void oneClick();//点击一次的回调

        void longClick();

        void doubleClick(int mDownX, int mDownY);
    }
}