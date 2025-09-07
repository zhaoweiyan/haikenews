package com.lcworld.haiwainet.framework.widget.smartrefreash;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.scwang.smartrefresh.layout.api.RefreshHeader;
import com.scwang.smartrefresh.layout.api.RefreshKernel;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;

/**
 * Created by solo on 2018/1/31.
 * SmartRefreshLayout 的自定义下拉刷新 Header
 */

@SuppressLint("RestrictedApi")
public class CustomRefreshHeader extends LinearLayout implements RefreshHeader {

    private LinearLayout linHeader;
    private TextView tv_title;
    private ImageView mImage;
    private AnimationDrawable pullDownAnim;
    private AnimationDrawable refreshingAnim;

    private boolean hasSetPullDownAnim = false;

    public CustomRefreshHeader(Context context) {
        this(context, null, 0);
    }

    public CustomRefreshHeader(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public CustomRefreshHeader(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        View view = View.inflate(context, R.layout.widget_custom_refresh_header, this);
        mImage = (ImageView) view.findViewById(R.id.iv_refresh_header);
        tv_title = (TextView) view.findViewById(R.id.tv_title);
        linHeader = (LinearLayout) view.findViewById(R.id.lin_header);
    }

    @NonNull
    @Override
    public View getView() {
        return this;
    }

    @Override
    public SpinnerStyle getSpinnerStyle() {
        return SpinnerStyle.Translate;
    }

    @Override
    public void onStartAnimator(RefreshLayout layout, int height, int extendHeight) {

    }

    public void setBackGround(int color){
        if(linHeader!=null){
            linHeader.setBackgroundColor(color);
        }
    }

    /**
     * 状态改变时调用
     *
     * @param refreshLayout
     * @param oldState
     * @param newState
     */
    @Override
    public void onStateChanged(RefreshLayout refreshLayout, RefreshState oldState, RefreshState newState) {
        switch (newState) {
            case PullDownToRefresh: //下拉刷新开始。正在下拉还没松手时调用
                tv_title.setText("下拉刷新");
                break;
            case Refreshing: //正在刷新。只调用一次
                mImage.setImageResource(R.drawable.anim_pull_refreshing);
                refreshingAnim = (AnimationDrawable) mImage.getDrawable();
                refreshingAnim.start();
                tv_title.setText("正在刷新");
                break;
            case ReleaseToRefresh:
                tv_title.setText("释放刷新");
                break;
        }
    }


    /**
     * 动画结束后调用
     */
    @Override
    public int onFinish(RefreshLayout layout, boolean success) {
        // 结束动画
        if (pullDownAnim != null && pullDownAnim.isRunning()) {
            pullDownAnim.stop();
        }
        if (refreshingAnim != null && refreshingAnim.isRunning()) {
            refreshingAnim.stop();
        }
        //重置状态
        hasSetPullDownAnim = false;
        return 10;
    }


    @Override
    public void onReleasing(float percent, int offset, int headerHeight, int extendHeight) {

    }

    @Override
    public void onReleased(RefreshLayout refreshLayout, int height, int extendHeight) {

    }


    @Override
    public void setPrimaryColors(int... colors) {

    }

    @Override
    public void onInitialized(RefreshKernel kernel, int height, int extendHeight) {

    }

    @Override
    public void onPulling(float percent, int offset, int height, int extendHeight) {
        // 下拉的百分比小于100%时，不断调用 setScale 方法改变图片大小
        if (percent < 1) {
            tv_title.setText("下拉刷新");
//            mImage.setScaleX(percent);
//            mImage.setScaleY(percent);
           if ( percent < 0.65) {
                mImage.setImageResource(R.drawable.refreshing_image_frame_01);
            } else if (percent >= 0.66 && percent < 0.68) {
                mImage.setImageResource(R.drawable.refreshing_image_frame_02);
            } else if (percent >= 0.68 && percent < 0.69) {
                mImage.setImageResource(R.drawable.refreshing_image_frame_03);
            } else if (percent >= 0.69 && percent < 0.70) {
                mImage.setImageResource(R.drawable.refreshing_image_frame_04);
            } else if (percent >= 0.70 && percent < 0.71) {
                mImage.setImageResource(R.drawable.refreshing_image_frame_05);
            } else if (percent >= 0.71 && percent < 0.73) {
                mImage.setImageResource(R.drawable.refreshing_image_frame_06);
            } else if (percent >= 0.73 && percent < 0.75) {
                mImage.setImageResource(R.drawable.refreshing_image_frame_07);
            } else if (percent >= 0.75 && percent < 0.77) {
                mImage.setImageResource(R.drawable.refreshing_image_frame_08);
            } else if (percent >= 0.77 && percent < 0.78) {
                mImage.setImageResource(R.drawable.refreshing_image_frame_09);
            } else if (percent >= 0.78 && percent < 0.80) {
                mImage.setImageResource(R.drawable.refreshing_image_frame_10);
            } else if (percent >= 0.80 && percent < 0.82) {
                mImage.setImageResource(R.drawable.refreshing_image_frame_11);
            } else if (percent >= 0.82 && percent < 0.84) {
                mImage.setImageResource(R.drawable.refreshing_image_frame_12);
            } else if (percent >= 0.84 && percent < 0.86) {
                mImage.setImageResource(R.drawable.refreshing_image_frame_13);
            } else if (percent >= 0.86 && percent < 0.87) {
                mImage.setImageResource(R.drawable.refreshing_image_frame_14);
            } else if (percent >= 0.87 && percent < 0.88) {
                mImage.setImageResource(R.drawable.refreshing_image_frame_15);
            } else if (percent >= 0.88 && percent < 0.89) {
                mImage.setImageResource(R.drawable.refreshing_image_frame_16);
            } else if (percent >= 0.89 && percent < 0.90) {
                mImage.setImageResource(R.drawable.refreshing_image_frame_17);
            } else if (percent >= 0.90 && percent < 0.97) {
                mImage.setImageResource(R.drawable.refreshing_image_frame_18);
            } else if (percent >= 0.97 && percent < 0.98) {
                mImage.setImageResource(R.drawable.refreshing_image_frame_19);
            } else if (percent >= 0.98 && percent < 0.99) {
                mImage.setImageResource(R.drawable.refreshing_image_frame_20);
            } else if (percent >= 0.99 && percent < 1.0) {
                mImage.setImageResource(R.drawable.refreshing_image_frame_21);
            } else if (percent >= 1.0) {
                mImage.setImageResource(R.drawable.refreshing_image_frame_21);
            }
            if (hasSetPullDownAnim) {
                hasSetPullDownAnim = false;
            }
        }

        //当下拉的高度达到Header高度100%时，开始加载正在下拉的初始动画，即翻跟头
        if (percent >= 1.0) {
            mImage.setImageResource(R.drawable.refreshing_image_frame_21);
            tv_title.setText("释放刷新");
//            //因为这个方法是不停调用的，防止重复
//            if (!hasSetPullDownAnim) {
//                mImage.setImageResource(R.drawable.anim_pull_refreshing);
//                pullDownAnim = (AnimationDrawable) mImage.getDrawable();
//                pullDownAnim.start();
//                hasSetPullDownAnim = true;
//            }
        }
    }

    @Override
    public void onHorizontalDrag(float percentX, int offsetX, int offsetMax) {

    }

    @Override
    public boolean isSupportHorizontalDrag() {
        return false;
    }


}
