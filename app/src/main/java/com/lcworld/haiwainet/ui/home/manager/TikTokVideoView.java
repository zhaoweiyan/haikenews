package com.lcworld.haiwainet.ui.home.manager;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.ScreenUtil;

import xyz.doikki.videoplayer.player.VideoView;
import xyz.doikki.videoplayer.util.PlayerUtils;

/**
 * 主要是设置16:9时候的播放位置，需要稍微靠上点
 */
public class TikTokVideoView extends VideoView {
    private Activity mActivity;
    private boolean is16V9 = false;

    public TikTokVideoView(@NonNull Activity mActivity) {
        super(mActivity);
        this.mActivity = mActivity;
    }

    public TikTokVideoView(@NonNull Activity mActivity, @Nullable AttributeSet attrs) {
        super(mActivity, attrs);
        this.mActivity = mActivity;
    }

    public TikTokVideoView(@NonNull Activity mActivity, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(mActivity, attrs, defStyleAttr);
        this.mActivity = mActivity;
    }

    public void setIs16V9(boolean is16V9) {
        this.is16V9 = is16V9;
    }

    @Override
    protected void addDisplay() {
        if (mRenderView != null) {
            mPlayerContainer.removeView(mRenderView.getView());
            mRenderView.release();
        }
        mRenderView = mRenderViewFactory.createRenderView(getContext());
        mRenderView.attachToPlayer(mMediaPlayer);
        if (!isFullScreen() && is16V9) {
            MarginLayoutParams params;
            int screenWidth = AppUtils.getScreenWidth(mActivity);
            int height;
            if (screenWidth > 0) {
                height = screenWidth * 9 / 16;
                params = new MarginLayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        height
                );
            } else {
                params = new MarginLayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.MATCH_PARENT
                );
            }
            int dp172 = ScreenUtil.dip2px(mActivity, 172);
            params.topMargin = dp172;
            mPlayerContainer.addView(mRenderView.getView(), 0, params);
            mPlayerContainer.setPadding(0, 0, 0, 0);
        } else {
            LayoutParams params = new LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT);
            params.gravity = Gravity.CENTER;
//            params.topMargin = AppUtils.getStatusBarHeight(mActivity);
//            params.bottomMargin = ScreenUtil.dip2px(mActivity, 55);
            mPlayerContainer.addView(mRenderView.getView(), 0, params);
            mPlayerContainer.setPadding(0, AppUtils.getStatusBarHeight(mActivity), 0, ScreenUtil.dip2px(mActivity, 55));
        }
    }

    public void scrollTop(Float scale) {

        scrollTop();
        /**
         * 第一种方法**从这里往下，是根据dialog滑动而滑动的缩放，还不完美，先放着，先使用第二种方法实现快速显示
         */
        Log.d("tag", "scale==" + scale);

        int screenWidth = ScreenUtil.getScreenWidth(mActivity);
        int screenHeight = ScreenUtil.getScreenHeight(mActivity);

//        int dialogHeight = screenHeight - PlayerUtils.getStatusBarHeight(mActivity) - getScreenWidth(mActivity) * 9 / 16;
//        int videoHeight = screenHeight - PlayerUtils.getStatusBarHeight(mActivity);

        int heightTop = screenWidth * 9 / 16;

        float py = (float) (heightTop + PlayerUtils.getStatusBarHeight(mActivity) + ScreenUtil.dip2px(mActivity, 20)) / (screenHeight);
        /**
         * 720   1280  是视频宽高
         */
        float px = ((float) this.getVideoSize()[0] / this.getHeight()) * heightTop / screenWidth;

        Log.d("xx", "px==" + getVideoSize()[0] + " py=" + getVideoSize()[1] + "" + this.getWidth() + " " + this.getHeight());


//        float x = screenWidth / 2f;
//        mRenderView.getView().setScaleX(py+ (1 - py) * scale);//设置视图在 X 轴方向上的缩放比例-按道理应该是缩放比例相同
//        mRenderView.getView().setScaleY(py + (1 - py) * scale);
//        mRenderView.getView().setPivotX(x);//设置视图在 X 轴方向上的旋转中心点（枢轴点）的横坐标位置
//        mRenderView.getView().setPivotY(0);
        /**
         * 第二种方法**快速显示，但是有个动画.没使用，因为动画太明显，不像是dialog推上去的
         */
//        FrameLayout.LayoutParams currentParams = (FrameLayout.LayoutParams) mRenderView.getView().getLayoutParams();
//
//// 设置目标布局参数
//        int width = (int) (heightTop * ((float)getVideoSize()[0] / getVideoSize()[1]));
//        FrameLayout.LayoutParams targetParams = new FrameLayout.LayoutParams(width, heightTop);
//        targetParams.gravity = Gravity.TOP | Gravity.CENTER_HORIZONTAL;
//        targetParams.topMargin = ScreenUtil.getStatusBarHeight(mActivity);
//
//// 清除 mPlayerContainer 的 padding
//        mPlayerContainer.setPadding(0, 0, 0, 0);
//
//// 创建动画，这里使用 ValueAnimator 来改变高度和宽度
//        ValueAnimator animator = ValueAnimator.ofFloat(0, 1);
//        animator.setDuration(300); // 动画持续时间
//        animator.setInterpolator(new DecelerateInterpolator()); // 动画插值器
//        animator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
//            @Override
//            public void onAnimationUpdate(ValueAnimator animation) {
//                float fraction = animation.getAnimatedFraction();
//
//                // 计算中间值
////                int newWidth = (int) (currentParams.width + fraction * (targetParams.width - currentParams.width));
//                int newWidth =targetParams.width;
//                int newHeight = (int) (currentParams.height + fraction * (targetParams.height - currentParams.height));
//                int newTopMargin = currentParams.topMargin + (int) (fraction * (targetParams.topMargin - currentParams.topMargin));
//
//                // 更新 LayoutParams
//                FrameLayout.LayoutParams tempParams = new FrameLayout.LayoutParams(newWidth, newHeight);
//                tempParams.gravity = Gravity.TOP | Gravity.CENTER_HORIZONTAL;
//                tempParams.topMargin = newTopMargin;
//                mRenderView.getView().setLayoutParams(tempParams);
//
//                // 如果需要，也可以在这里调整 mRenderView.getView() 的位置或透明度等属性
//            }
//        });
//
//        animator.start();
//
//// 动画结束后，最终设置目标 LayoutParams
//        animator.addListener(new Animator.AnimatorListener() {
//            @Override
//            public void onAnimationStart(Animator animation) {}
//
//            @Override
//            public void onAnimationEnd(Animator animation) {
//                mRenderView.getView().setLayoutParams(targetParams);
//            }
//
//            @Override
//            public void onAnimationCancel(Animator animation) {}
//
//            @Override
//            public void onAnimationRepeat(Animator animation) {}
//        });
        /**
         * 第三种方法**快速显示，比较生硬
         */
//        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) mRenderView.getView().getLayoutParams();
//        layoutParams.height = heightTop;
//        layoutParams.width = (int) (heightTop * ((float)getVideoSize()[0] / getVideoSize()[1]));
//        layoutParams.gravity = Gravity.TOP|Gravity.CENTER_HORIZONTAL;
//        layoutParams.topMargin = ScreenUtil.getStatusBarHeight(mActivity);
//        mRenderView.getView().setLayoutParams(layoutParams);
//        mPlayerContainer.setPadding(0, 0, 0, 0);
    }

    private void scrollTop() {
        int screenWidth = ScreenUtil.getScreenWidth(mActivity);
        int screenHeight = ScreenUtil.getScreenHeightUse(mActivity);

        int heightTop = screenWidth * 9 / 16;
        int newheight = heightTop;
        int dp55 = ScreenUtil.dip2px(mActivity, 55);
        int statusBarHeight = ScreenUtil.getStatusBarHeight(mActivity);
        int nowWidth = (int) (heightTop * ((float) getVideoSize()[0] / getVideoSize()[1]));

        int[] location = new int[2];
        mRenderView.getView().getLocationOnScreen(location);
        int x = location[0];  // 获取View左上角的x坐标（相对于屏幕）
        int y = location[1];  // 获取View左上角的y坐标（相对于屏幕）

        float currentY = y;
        float translationY = (screenHeight - newheight  - dp55) / 2;
//        float translationY = (screenHeight-newheight-PlayerUtils.getStatusBarHeight(mActivity)-PlayerUtils.dp2px(55))/2;
        Log.d("", "newwidth=scaleY=" + " translationY" + translationY + " y" + y + " getVideoSize()[0]=" + getVideoSize()[0] + " getVideoSize()[1]=" + getVideoSize()[1]);
        // 创建平移动画
        ObjectAnimator animator = ObjectAnimator.ofFloat(mRenderView.getView(), "translationY", 0, -translationY);
//        ObjectAnimator animator = ViewAnimationUtils.moveTo(mRenderView.getView(), 1, 1);
        Log.d("", "newwidth=" + currentY + " PlayerUtils.getStatusBarHeight(mActivity)=" + PlayerUtils.getStatusBarHeight(mActivity));

        /**
         * xy轴的缩放比例是一致的
         */
        float scaleXY = (float) nowWidth / screenWidth;
//        float scaleXY= 0.36f;
        Log.d("", "newwidth=scaleX=" + scaleXY + " scaleY" + scaleXY + " y==" + y + " ");
        // 创建宽度的缩放动画
        ObjectAnimator widthAnimator = ObjectAnimator.ofFloat(mRenderView.getView(), "scaleX", scaleXY);
        // 创建高度的缩放动画
        ObjectAnimator heightAnimator = ObjectAnimator.ofFloat(mRenderView.getView(), "scaleY", scaleXY);

        // 创建一个AnimatorSet来同时运行宽度和高度的动画
        AnimatorSet animatorSet = new AnimatorSet();

        if (!isFullScreen() && is16V9) {
            translationY=ScreenUtil.dip2px(mActivity,172)-statusBarHeight;
            animator = ObjectAnimator.ofFloat(mRenderView.getView(), "translationY", 0, -translationY);
            animatorSet.playTogether(animator);
        } else {
            animatorSet.playTogether(animator, widthAnimator, heightAnimator);
        }

        // 设置动画时长
        animatorSet.setDuration(200); // 500毫秒

        // 开始动画
        animatorSet.start();
    }
    public void scrollCenter(){
        int screenWidth = ScreenUtil.getScreenWidth(mActivity);
        int screenHeight = ScreenUtil.getScreenHeight(mActivity);

        int heightTop = screenWidth * 9 / 16;
        int newheight = heightTop;
        int dp55 = ScreenUtil.dip2px(mActivity, 55);
        int statusBarHeight = ScreenUtil.getStatusBarHeight(mActivity);

        int nowWidth = (int) (heightTop * ((float) getVideoSize()[0] / getVideoSize()[1]));
        int[] location = new int[2];
        mRenderView.getView().getLocationOnScreen(location);
        int x = location[0];  // 获取View左上角的x坐标（相对于屏幕）
        int y = location[1];  // 获取View左上角的y坐标（相对于屏幕）

        float currentY = y;
        float currentTranslationY = mRenderView.getView().getTranslationY();
        // 创建平移动画
        ObjectAnimator animator = ObjectAnimator.ofFloat(mRenderView.getView(), "translationY", currentTranslationY,0);

        /**
         * xy轴的缩放比例是一致的
         */
        float scaleXY = (float) nowWidth / screenWidth;
        // 创建宽度的缩放动画
        ObjectAnimator widthAnimator = ObjectAnimator.ofFloat(mRenderView.getView(), "scaleX", 1.0f);
        // 创建高度的缩放动画
        ObjectAnimator heightAnimator = ObjectAnimator.ofFloat(mRenderView.getView(), "scaleY", 1.0f);

        // 创建一个AnimatorSet来同时运行宽度和高度的动画
        AnimatorSet animatorSet = new AnimatorSet();
        if (!isFullScreen() && is16V9) {
            animator = ObjectAnimator.ofFloat(mRenderView.getView(), "translationY", currentTranslationY, 0);
            animatorSet.playTogether(animator);
        } else {
            animatorSet.playTogether(animator, widthAnimator, heightAnimator);
        }

        // 设置动画时长
        animatorSet.setDuration(500); // 500毫秒

        // 开始动画
        animatorSet.start();
    }
    private void setFullScreenView() {

        LayoutParams layoutParams = (LayoutParams) mRenderView.getView().getLayoutParams();
        layoutParams.height = ViewGroup.LayoutParams.MATCH_PARENT;
        layoutParams.width = ViewGroup.LayoutParams.MATCH_PARENT;
        layoutParams.gravity = Gravity.CENTER;
        layoutParams.topMargin = 0;
        mRenderView.getView().setLayoutParams(layoutParams);
        mPlayerContainer.setPadding(0, 0, 0, 0);
    }

    public void setStopFullScreenView() {
        LayoutParams layoutParams = (LayoutParams) mRenderView.getView().getLayoutParams();
        int screenWidth = ScreenUtil.getScreenWidth(mActivity);
        int height;
        if (screenWidth > 0 && is16V9) {
            height = screenWidth * 9 / 16;
            layoutParams.height = height;
            layoutParams.width = ViewGroup.LayoutParams.MATCH_PARENT;
            layoutParams.gravity = Gravity.TOP;
            layoutParams.topMargin = ScreenUtil.dip2px(mActivity, 172);
        } else {
            layoutParams.height = ViewGroup.LayoutParams.MATCH_PARENT;
            layoutParams.width = ViewGroup.LayoutParams.MATCH_PARENT;
            layoutParams.gravity = Gravity.CENTER;
            layoutParams.topMargin = AppUtils.getStatusBarHeight(mActivity);
            layoutParams.bottomMargin = ScreenUtil.dip2px(mActivity, 55);
        }
        mRenderView.getView().setLayoutParams(layoutParams);
    }



    /**
     * 进入全屏
     */
    @Override
    public void startFullScreen() {
        if (mIsFullScreen)
            return;

        ViewGroup decorView = getDecorView();
        if (decorView == null)
            return;

        mIsFullScreen = true;

        //隐藏NavigationBar和StatusBar
        hideSysBar(decorView);

        //从当前FrameLayout中移除播放器视图
        this.removeView(mPlayerContainer);
        setFullScreenView();
        //将播放器视图添加到DecorView中即实现了全屏
        decorView.addView(mPlayerContainer);

        setPlayerState(PLAYER_FULL_SCREEN);

    }


    @Override
    public void stopFullScreen() {
        if (!mIsFullScreen)
            return;

        ViewGroup decorView = getDecorView();
        if (decorView == null)
            return;

        mIsFullScreen = false;

        //显示NavigationBar和StatusBar
        showSysBar(decorView);

        //把播放器视图从DecorView中移除并添加到当前FrameLayout中即退出了全屏
        decorView.removeView(mPlayerContainer);
        setStopFullScreenView();
        this.addView(mPlayerContainer);

        setPlayerState(PLAYER_NORMAL);
    }

    private void hideSysBar(ViewGroup decorView) {
        int uiOptions = decorView.getSystemUiVisibility();
        uiOptions |= View.SYSTEM_UI_FLAG_HIDE_NAVIGATION;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
            uiOptions |= View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY;
        }
        decorView.setSystemUiVisibility(uiOptions);
        getActivity().getWindow().setFlags(
                WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);
    }

    private void showSysBar(ViewGroup decorView) {
        int uiOptions = decorView.getSystemUiVisibility();
        uiOptions &= ~View.SYSTEM_UI_FLAG_HIDE_NAVIGATION;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
            uiOptions &= ~View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY;
        }
        decorView.setSystemUiVisibility(uiOptions);
        getActivity().getWindow().clearFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);
    }
}






























