package com.lcworld.haiwainet.framework.widget.video;

import android.content.Context;
import android.media.AudioManager;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.LinearLayout;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.DensityUtils;
import com.lcworld.haiwainet.framework.util.LogUtils;

import cn.jzvd.JZUtils;
import cn.jzvd.JzvdStd;

public class SpalshJzvdstd extends SmallJzvdstd {

    public SpalshJzvdstd(Context context) {
        super(context);
    }

    public SpalshJzvdstd(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override
    public int getLayoutId() {
        return R.layout.splash_jzvdstd;
    }
    @Override
    protected void onClickPoster() {
        //不再暂停，使用 Jzvd.releaseAllVideos()  防止无详情跳转时依然给暂停了
//        mediaInterface.pause();
        if (videoFragmentHelper != null) {
            videoFragmentHelper.onClickPoster();
        }
    }

    public void onPause() {
        if (mediaInterface != null){
            mediaInterface.setVolume(0f,0f);
        }
    }
    public void onStart() {
        if (mediaInterface != null){
            mediaInterface.setVolume(1f,1f);
        }
    }

    /**
     * onStateNormal();
     * 为防止启动页最后一秒跳转主页的时候出现视频封面图，所以将reset这里的onStateNormal()删除掉
     */
    @Override
    public void reset() {
        Log.i(TAG, "reset " + " [" + this.hashCode() + "] ");
        if (state == STATE_PLAYING || state == STATE_PAUSE) {
            long position = getCurrentPositionWhenPlaying();
            JZUtils.saveProgress(getContext(), jzDataSource.getCurrentUrl(), position);
        }
        cancelProgressTimer();
        dismissBrightnessDialog();
        dismissProgressDialog();
        dismissVolumeDialog();
        textureViewContainer.removeAllViews();

        AudioManager mAudioManager = (AudioManager) getApplicationContext().getSystemService(Context.AUDIO_SERVICE);
        mAudioManager.abandonAudioFocus(onAudioFocusChangeListener);
        JZUtils.scanForActivity(getContext()).getWindow().clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        if (mediaInterface != null) {
            mediaInterface.release();
        }
        cancelDismissControlViewTimer();
        unregisterWifiListener(getApplicationContext());
    }

    public void setBottomProgressVisible(Boolean isVisible) {
        bottomProgress.setVisibility(isVisible ? View.VISIBLE : View.INVISIBLE);
    }

    @Override
    public void setAllControlsVisiblity(int topCon, int bottomCon, int startBtn, int loadingPro, int thumbImg, int bottomPro, int retryLayout) {
        topContainer.setVisibility(topCon);
        bottomContainer.setVisibility(bottomCon);
        startButton.setVisibility(startBtn);
        loadingProgressBar.setVisibility(GONE);
        posterImageView.setVisibility(thumbImg);
        loadingView.setVisibility(INVISIBLE);
        bottomProgressBar.setVisibility(INVISIBLE);
        mRetryLayout.setVisibility(retryLayout);
    }
    @Override
    public void updateStartImage() {
        LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) startButton.getLayoutParams();
        params.width = DensityUtils.dip2px(getContext(), 70);
        params.height = DensityUtils.dip2px(getContext(), 70);
        startButton.setLayoutParams(params);

        if (state == STATE_PLAYING) {
            startButton.setVisibility(INVISIBLE);
            startButton.setImageResource(R.drawable.jz_click_selector);
            replayTextView.setVisibility(INVISIBLE);
        } else if (state == STATE_ERROR) {
            startButton.setVisibility(INVISIBLE);
            replayTextView.setVisibility(INVISIBLE);
        } else if (state == STATE_AUTO_COMPLETE) {
            startButton.setVisibility(INVISIBLE);
            startButton.setImageResource(cn.jzvd.R.drawable.jz_click_replay_selector);
            replayTextView.setVisibility(INVISIBLE);
        } else if (state == STATE_PAUSE) {
            startButton.setVisibility(INVISIBLE);
            replayTextView.setVisibility(INVISIBLE);
        }
    }
    public void setAllControlsVisiblity() {
        setAllControlsVisiblity(View.INVISIBLE, View.INVISIBLE, View.VISIBLE,
                View.INVISIBLE, View.INVISIBLE, View.INVISIBLE, View.INVISIBLE);
    }
}
