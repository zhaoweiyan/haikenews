package com.lcworld.haiwainet.ui.comment;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper;
import com.lcworld.haiwainet.framework.util.DataUtils;
import com.lcworld.haiwainet.framework.util.LogUtils;

import java.util.Date;

public class ViewRefreshHeader extends LinearLayout implements BaseRefreshHeader {

    private LinearLayout mContainer;
    private int mState = STATE_NORMAL;

    private Animation mRotateUpAnim;
    private Animation mRotateDownAnim;
    private static final int ROTATE_ANIM_DURATION = 180;

    public int mMeasuredHeight;
    private boolean isUpdateTiem = true;
    private Context mContext;
    private ImageView mImage;
    private TextView tvTitle;
    private AnimationDrawable refreshingAnim;

    public ViewRefreshHeader(Context context) {
        super(context);
        this.mContext = context;
        initView();
    }

    /**
     * @param context
     * @param attrs
     */
    public ViewRefreshHeader(Context context, AttributeSet attrs) {
        super(context, attrs);
        initView();
    }


    private void initView() {
        // 初始情况，设置下拉刷新view高度为0
        mContainer = (LinearLayout) LayoutInflater.from(getContext()).inflate(
                R.layout.widget_custom_refresh_header, null);
        LayoutParams lp = new LayoutParams(RelativeLayout.LayoutParams.MATCH_PARENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
        lp.setMargins(0, 0, 0, 0);
        this.setLayoutParams(lp);
        this.setPadding(0, 0, 0, 0);


        addView(mContainer, new LayoutParams(LayoutParams.MATCH_PARENT, 0));
        setGravity(Gravity.BOTTOM);

        mImage = (ImageView) findViewById(R.id.iv_refresh_header);
        tvTitle = (TextView) findViewById(R.id.tv_title);

        mRotateUpAnim = new RotateAnimation(0.0f, -180.0f,
                Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.5f);
        mRotateUpAnim.setDuration(ROTATE_ANIM_DURATION);
        mRotateUpAnim.setFillAfter(true);
        mRotateDownAnim = new RotateAnimation(-180.0f, 0.0f,
                Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.5f);
        mRotateDownAnim.setDuration(ROTATE_ANIM_DURATION);
        mRotateDownAnim.setFillAfter(true);

        measure(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        mMeasuredHeight = getMeasuredHeight();
    }


    public void setState(int state) {
        if (state == mState) return;

        if (state == STATE_REFRESHING) {    // 显示进度
//            mArrowImageView.clearAnimation();
//            mArrowImageView.setVisibility(View.INVISIBLE);
//            mProgressBar.setVisibility(View.VISIBLE);
            smoothScrollTo(mMeasuredHeight);
            mImage.setImageResource(R.drawable.anim_pull_refreshing);
            refreshingAnim = (AnimationDrawable) mImage.getDrawable();
            refreshingAnim.start();
        } else if (state == STATE_DONE) {
//            mArrowImageView.setVisibility(View.INVISIBLE);
//            mProgressBar.setVisibility(View.INVISIBLE);
        } else {    // 显示箭头图片
//            mArrowImageView.setVisibility(View.VISIBLE);
//            mProgressBar.setVisibility(View.INVISIBLE);
        }

        switch (state) {
            case STATE_NORMAL:
                if (mState == STATE_RELEASE_TO_REFRESH) {
//                    mArrowImageView.startAnimation(mRotateDownAnim);
                }
                if (mState == STATE_REFRESHING) {
//                    mArrowImageView.clearAnimation();
                }
//                mStatusTextView.setText(R.string.pull_to_refresh);
                tvTitle.setText("下拉刷新");
                break;
            case STATE_RELEASE_TO_REFRESH:
                if (mState != STATE_RELEASE_TO_REFRESH) {
//                    mArrowImageView.clearAnimation();
//                    mArrowImageView.startAnimation(mRotateUpAnim);
//                    mStatusTextView.setText(R.string.release_to_refresh);
                    tvTitle.setText("释放刷新");
                }
                break;
            case STATE_REFRESHING:
//                mStatusTextView.setText(R.string.refreshing);
                tvTitle.setText("正在刷新");
                break;
            case STATE_DONE:
//                mStatusTextView.setText(R.string.refresh_succeed);
                break;
            default:
        }

        mState = state;
    }

    public int getState() {
        return mState;
    }

    @Override
    public void refreshComplete() {
        isUpdateTiem = true;
        setState(STATE_DONE);
        new Handler().postDelayed(new Runnable() {
            public void run() {
                reset();
            }
        }, 200);
    }

    public void setVisibleHeight(int height) {
        if (height < 0) height = 0;
        LayoutParams lp = (LayoutParams) mContainer.getLayoutParams();
        lp.height = height;
        mContainer.setLayoutParams(lp);
    }

    public void setLastUpdateTime(Date time) {
        if (isUpdateTiem) {
            isUpdateTiem = false;
//            mHeaderTimeView.setText(DateUtil.getLastRefreshTime(mContext));
            SharedPrefHelper.getInstance(mContext).saveLastRefreshTime(time.getTime());
        }
    }

    public int getVisibleHeight() {
        LayoutParams lp = (LayoutParams) mContainer.getLayoutParams();
        return lp.height;
    }

    @Override
    public void onMove(float delta) {
        if (getVisibleHeight() > 0 || delta > 0) {
            setLastUpdateTime(new Date());
            setVisibleHeight((int) delta + getVisibleHeight());
            setLastUpdateTime(new Date());
            if (mState <= STATE_RELEASE_TO_REFRESH) { // 未处于刷新状态，更新箭头
                if (getVisibleHeight() > mMeasuredHeight) {
                    setState(STATE_RELEASE_TO_REFRESH);
                    LogUtils.d("delta=1=" + getVisibleHeight());
                } else {
                    setState(STATE_NORMAL);
                    float percent=DataUtils.txfloat(getVisibleHeight(), mMeasuredHeight);
                    if (percent < 1) {
//                        tvTitle.setText("下拉刷新");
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
                    }

                    //当下拉的高度达到Header高度100%时，开始加载正在下拉的初始动画，即翻跟头
                    if (percent >= 1.0) {
                        mImage.setImageResource(R.drawable.refreshing_image_frame_21);
//            tv_title.setText("正在刷新");
//            //因为这个方法是不停调用的，防止重复
//            if (!hasSetPullDownAnim) {
//                mImage.setImageResource(R.drawable.anim_pull_refreshing);
//                pullDownAnim = (AnimationDrawable) mImage.getDrawable();
//                pullDownAnim.start();
//                hasSetPullDownAnim = true;
//            }
                    }
                    LogUtils.d("delta=2=" + DataUtils.txfloat(getVisibleHeight(), mMeasuredHeight));
                }
            }
        }
    }

    @Override
    public boolean releaseAction() {
        boolean isOnRefresh = false;
        int height = getVisibleHeight();
        if (height == 0) // not visible.
            isOnRefresh = false;
        if (getVisibleHeight() > mMeasuredHeight && mState < STATE_REFRESHING) {
            setState(STATE_REFRESHING);
            isOnRefresh = true;
        }
        if (mState == STATE_REFRESHING && height <= mMeasuredHeight) {
            //return;
        }
        if (mState != STATE_REFRESHING) {
            smoothScrollTo(0);
        }

        if (mState == STATE_REFRESHING) {
            int destHeight = mMeasuredHeight;
            smoothScrollTo(destHeight);
        }

        return isOnRefresh;
    }

    public void reset() {
        smoothScrollTo(0);
        new Handler().postDelayed(new Runnable() {
            public void run() {
                setState(STATE_NORMAL);
            }
        }, 500);
    }

    private void smoothScrollTo(int destHeight) {
        ValueAnimator animator = ValueAnimator.ofInt(getVisibleHeight(), destHeight);
        animator.setDuration(300).start();
        animator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public void onAnimationUpdate(ValueAnimator animation) {
                setVisibleHeight((int) animation.getAnimatedValue());
            }
        });
        animator.start();
    }
}