package com.lcworld.haiwainet.framework;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.RelativeLayout;

public class DragRelativeLayout extends RelativeLayout implements GestureDetector.OnGestureListener {
    private GestureDetector detector;
    private float rlHotAlpha = 1.0f;
    private float distance;

    public DragRelativeLayout(Context context) {
        super(context);
        detector = new GestureDetector(context, this);
    }

    public DragRelativeLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        detector = new GestureDetector(context, this);
    }

    public DragRelativeLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        detector = new GestureDetector(context, this);
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent ev) {
        detector.onTouchEvent(ev);
        if (ev.getAction() == MotionEvent.ACTION_UP) {
            if (rlHotAlpha <= 0.4) {
                if (dragListener != null) {
                    dragListener.hideDialog();
                }
            } else {
                if (dragListener != null) {
                    dragListener.release();
                }
            }
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override
    public boolean onDown(MotionEvent e) {
        distance = 0;
        return false;
    }

    @Override
    public void onShowPress(MotionEvent e) {

    }

    @Override
    public boolean onSingleTapUp(MotionEvent e) {
        return false;
    }

    @Override
    public boolean onScroll(MotionEvent e1, MotionEvent e2, float distanceX, float distanceY) {
        distance += distanceY;
        if (distance >= 0 && distance <= 500) {
            rlHotAlpha = 1 - distance / 500;
            if (dragListener != null) {
                dragListener.setAlpha(rlHotAlpha);
            }
        }
        return false;
    }

    @Override
    public void onLongPress(MotionEvent e) {

    }

    @Override
    public boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX, float velocityY) {
        return false;
    }

    private DragListener dragListener;

    public void setDragListener(DragListener dragListener) {
        this.dragListener = dragListener;
    }

    public interface DragListener {
        void setAlpha(float rlHotAlpha);

        void hideDialog();

        void release();
    }
}
