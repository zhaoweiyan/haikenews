package com.lcworld.haiwainet.framework.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;

import com.lcworld.haiwainet.framework.util.DensityUtils;

/**
 * Created by 颜银 on 2018/4/3.
 * QQ:443098360
 * 微信：y443098360
 * 作用：自定义最大高度
 */

public class MaxHeightScrollView extends ScrollView {
    private Context mContext;
//    private int maxHeigt = 10;
    public MaxHeightScrollView(Context context) {
        super(context);
        mContext = context;
//        init(context, null);
    }

    public MaxHeightScrollView(Context context, AttributeSet attrs) {
        super(context, attrs);
        mContext = context;
//        init(context, attrs);
    }

    public MaxHeightScrollView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);        mContext = context;
//        init(context, attrs);
    }

//    private void init(Context context, AttributeSet attrs) {
//        if(attrs != null) {
//            TypedArray a = context.obtainStyledAttributes(attrs, R.styleable.MyScrollView);
//            maxHeigt= a.getDimensionPixelSize(R.styleable.MyScrollView_maxHeigt, maxHeigt);
//        }
//    }
    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {

        View childAt = getChildAt(0);
        int height = childAt.getHeight();

//        Log.e("TAG", "height = " + height + ",maxHeigt = " + maxHeigt);
        if(height > DensityUtils.dip2px(mContext,100)){
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            layoutParams.height = DensityUtils.dip2px(mContext,100);

            setLayoutParams(layoutParams);
        }

        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }
}
