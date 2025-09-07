package com.lcworld.haiwainet.framework.widget.newspapers;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.LogUtils;

/**
 * Created by ljf on 2016-04-11.
 */
@TargetApi(Build.VERSION_CODES.HONEYCOMB)
public class MyViewGroup extends ViewGroup {


    private View viewTop;
    private View viewBottom;

    private GestureDetector mGestureDetector;
    private GestureDetector.OnGestureListener onGestureListener;

    private ValueAnimator anim1;
    private ValueAnimator anim2;
    private ValueAnimator anim3;
    private ValueAnimator anim4;

    MyCallBack callBack;
    private float layoutOffset = 1f;

    public MyViewGroup(Context context) {
        this(context, null);
    }

    public void setLayoutOffset(float layoutOffset) {
        this.layoutOffset = layoutOffset;
        requestLayout();
    }

    public MyViewGroup(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public MyViewGroup(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        onGestureListener = new GestureDetector.SimpleOnGestureListener() {
            @Override
            public boolean onDown(MotionEvent e) {
                return true;
            }

            @Override
            public boolean onScroll(MotionEvent e1, MotionEvent e2, float distanceX, float distanceY) {
                if (distanceY < 0) {// 手势向下滑动是负值
                    LogUtils.d("-----------向下滑---------------");
                    setTopMoveDown();
                    setBottomMoveDown();
                }

                if (distanceY > 0) {  // 手势向上滑动是证值
                    LogUtils.d("-----------向上滑---------------");
                    setTopMoveUp();
                    setBottomMoveUp();

                }
                return true;
            }
        };
        mGestureDetector = new GestureDetector(getContext(), onGestureListener);
    }

    @Override
    protected void onFinishInflate() {
        super.onFinishInflate();
        viewTop = findViewById(R.id.ll_top);
        viewBottom = findViewById(R.id.ll_bottom);
    }

    @Override
    protected void onLayout(boolean changed, int l, int t, int r, int b) {

        int topHeight = viewTop.getMeasuredHeight();
        float offset = layoutOffset * topHeight;
        int width = r - l;

        float topViewYTop = offset - topHeight;
        float topViewYBottom = topViewYTop + topHeight;
      /*  viewTop.layout(0, (int) topViewYTop, width, (int) topViewYBottom);

        viewBottom.layout(0, (int) topViewYBottom, width, (int) topViewYBottom + viewBottom.getMeasuredHeight());*/
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int width = MeasureSpec.getSize(widthMeasureSpec);
        int height = MeasureSpec.getSize(heightMeasureSpec);
        viewTop.measure(MeasureSpec.makeMeasureSpec(width, MeasureSpec.EXACTLY), MeasureSpec.makeMeasureSpec(height, MeasureSpec.AT_MOST));
        viewBottom.measure(MeasureSpec.makeMeasureSpec(width, MeasureSpec.EXACTLY), MeasureSpec.makeMeasureSpec(height, MeasureSpec.EXACTLY));
        setMeasuredDimension(width, height);
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent ev) {
        mGestureDetector.onTouchEvent(ev);
        return super.dispatchTouchEvent(ev);
    }

    /**
     * 头部布局上移
     */
    private void setTopMoveUp() {
        if (anim1 != null && anim1.isRunning()) {
            return;
       }
        anim1 = ObjectAnimator.ofFloat(viewTop, "scaleY",  5f, 1f);
        anim1.setDuration(2000);
        anim1.addListener(listener);
        anim1.start();
    }

    /**
     * @param
     */
    private void setTopMoveDown() {
        if (anim2 != null && anim2.isRunning()) {
            return;
        }

        anim2 = ObjectAnimator.ofFloat(viewTop, "scaleY", 1f, 5f);
        anim2.setDuration(2000);
        anim2.addListener(listener);
        anim2.start();
    }

    /**
     * @param
     */
    private void setBottomMoveUp() {
        if (anim3 != null && anim3.isRunning()) {
            return;
        }
        anim3 = ObjectAnimator.ofFloat(viewBottom, "translationY", 0, -900);
        anim3.setDuration(2000);
        anim3.addListener(listener);
        anim3.start();
    }

    /**
     * @param
     */
    private void setBottomMoveDown() {
        if (anim4 != null && anim4.isRunning()) {
            return;
        }

        anim4 = ObjectAnimator.ofFloat(viewBottom, "translationY",-900 ,0 );
        anim4.setDuration(2000);
        anim4.addListener(listener);
        anim4.start();
    }

    public void setMyCallBack(MyCallBack callBack){
        this.callBack=callBack;
    }

    public interface MyCallBack{
        void finish();
    }

    Animator.AnimatorListener listener=new Animator.AnimatorListener() {
        @Override
        public void onAnimationStart(Animator animation) {

        }

        @Override
        public void onAnimationEnd(Animator animation) {
            if (callBack!=null){
                callBack.finish();
            }
        }

        @Override
        public void onAnimationCancel(Animator animation) {

        }

        @Override
        public void onAnimationRepeat(Animator animation) {

        }
    };

}
