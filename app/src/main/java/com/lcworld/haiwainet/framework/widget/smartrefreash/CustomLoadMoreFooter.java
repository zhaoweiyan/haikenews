package com.lcworld.haiwainet.framework.widget.smartrefreash;

import android.content.Context;
import android.util.AttributeSet;

import androidx.annotation.NonNull;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.ScreenUtil;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.footer.ClassicsFooter;


public class CustomLoadMoreFooter extends ClassicsFooter {


    public CustomLoadMoreFooter(Context context) {
        super(context);
        initSetting(context);
    }

    public CustomLoadMoreFooter(Context context, AttributeSet attrs) {
        super(context, attrs);
        initSetting(context);
    }

    public CustomLoadMoreFooter(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initSetting(context);
    }

    private void initSetting(Context context) {
        //背景及文字颜色
        setBackgroundColor(context.getResources().getColor(R.color.white));
        setAccentColor(context.getResources().getColor(R.color.A0A1A3));
        mTitleText.setTextSize(14);

//        //加载所占的地方大小
        mPaddingTop = ScreenUtil.dip2px(context,10);
        mPaddingBottom = ScreenUtil.dip2px(context,15);
        //转圈及文字的间距
        MarginLayoutParams lpProgress = (MarginLayoutParams)mProgressView.getLayoutParams();
        lpProgress.rightMargin = 2;
        mProgressView.setLayoutParams(lpProgress);
        //结束动画所需时间
        mFinishDuration=10;


    }

    @Override
    public int onFinish(@NonNull RefreshLayout layout, boolean success) {
        if (!mNoMoreData) {
            if (mProgressDrawable != null) {
                mProgressDrawable.stop();
            } else {
                //动画持续时长
                mProgressView.animate().rotation(0).setDuration(50);
            }
            mProgressView.setVisibility(GONE);
            if (success) {
                mTitleText.setText(REFRESH_FOOTER_FINISH);
            } else {
                mTitleText.setText(REFRESH_FOOTER_FAILED);
            }
            return mFinishDuration;
        }
        return 0;
    }
}
