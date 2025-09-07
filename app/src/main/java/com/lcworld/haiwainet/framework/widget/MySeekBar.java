package com.lcworld.haiwainet.framework.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.SeekBar;

/**
 * Created by Tony on 2017/7/7.
 */

public class MySeekBar extends SeekBar {
    public MySeekBar(Context context) {
        super(context);
    }

    public MySeekBar(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public MySeekBar(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public MySeekBar(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        return super.onTouchEvent(event);
    }

    @Override
    public boolean dispatchKeyEvent(KeyEvent event) {
//        return super.dispatchKeyEvent(event);
        return true;
    }
    //    @Override
//    public boolean onTrackballEvent(MotionEvent event) {
//        return super.onTrackballEvent(event);
//    }
//
//    @Override
//    public boolean onDragEvent(DragEvent event) {
//        return super.onDragEvent(event);
//    }
//    protected void onDraw(Canvas c) {
////        drawThumb(c); //redrawing thumb
//
//        super.onDraw(c);
//    }
//
//    void drawThumb(Canvas canvas) {
//        Drawable thumb = getThumb();
//        if (thumb != null) {
//            Rect thumbBounds = thumb.getBounds();
//            canvas.save();
//            canvas.rotate(90, thumbBounds.exactCenterX(), thumbBounds.exactCenterY());
//            thumb.draw(canvas);
//            canvas.restore();
//        }
//    }

}
