package com.lcworld.haiwainet.framework.widget.video;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.viewpager.widget.ViewPager;

import com.lcworld.haiwainet.R;


public class HorizontallViewpager extends ViewPager {


    private Context context;
    private boolean noScroll = false;
    private int position;

    public HorizontallViewpager(Context context) {
        super(context);
        this.context = context;
    }

    public HorizontallViewpager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void setNoScroll(boolean noScroll, int position) {
        this.noScroll = noScroll;
        this.position = position;
    }



    public boolean onTouchEvent(MotionEvent event) {
        if (noScroll)
            return false;
        else {
            try {
                requestFocus();
                return super.onTouchEvent(event);
            } catch (Exception e) {
                return false;
            }
        }
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent arg0) {
        if (noScroll)
            return false;
        else {
            try {
                return super.onInterceptTouchEvent(arg0);
            } catch (IllegalArgumentException e) {
                return false;
            }
        }
    }


    public void setPageChangeAnimatoin(boolean bool) {

        this.setPageTransformer(true, new PageTransformer() {
            @Override
            public void transformPage(@NonNull View view, float v) {
                View container = view.findViewById(R.id.ll_main);
                if (container == null)
                    return;
                int pageWidth = view.getWidth();
                if (bool) {
                    container.setTranslationX(-v * pageWidth * 0.5f);
                } else {
                    container.setTranslationX(0);
                }

            }
        });
    }

    @Override
    public void setCurrentItem(int item) {
        super.setCurrentItem(item, true);
    }

    @Override
    protected boolean canScroll(View v, boolean checkV, int dx, int x, int y) {
        /**解决viewpager滑动冲突---weiyan*/
        if(v==this && v instanceof ViewPager){
          return noScroll;
        }else{
           return !noScroll;
        }
    }
}
