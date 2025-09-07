package com.lcworld.haiwainet.ui.mine.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

import androidx.recyclerview.widget.RecyclerView;

import com.aliyun.svideo.base.widget.beauty.seekbar.IndicatorUtils;

public class HeightLimitRecyclerView extends RecyclerView {

    private static final String TAG = HeightLimitRecyclerView.class.getSimpleName();

    private int mMaxHeight;

    public HeightLimitRecyclerView(Context context) {
        this(context, null, 0);
    }

    public HeightLimitRecyclerView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public HeightLimitRecyclerView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context, attrs);
    }

    private void init(Context context, AttributeSet attrs) {
        mMaxHeight =
                IndicatorUtils.dp2px(context, 75);
    }

    public void setMaxHeight(int mMaxHeight) {
        this.mMaxHeight = mMaxHeight;
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int temHeightSpec = heightMeasureSpec;
        if (mMaxHeight >= 0 && getMeasuredHeight() > mMaxHeight) {
            temHeightSpec = MeasureSpec.makeMeasureSpec(mMaxHeight, View.MeasureSpec.EXACTLY);
        }
        super.onMeasure(widthMeasureSpec, temHeightSpec);

    }
}