package com.lcworld.haiwainet.framework.widget;

import android.content.Context;
import android.util.AttributeSet;

import com.lcworld.haiwainet.framework.widget.jzvd.CustomerVideoJzvdStd;

public class SmallVideoStdView extends CustomerVideoJzvdStd {
    private final String TAG = "SmallVideoStdView";

    public SmallVideoStdView(Context context) {
        this(context, null);
    }

    public SmallVideoStdView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override
    public void init(Context context) {
        super.init(context);
        fullscreenButton.setVisibility(GONE);

    }

    @Override
    public void onStateAutoComplete() {
        super.onStateAutoComplete();
        startButton.performClick();
    }


    @Override
    public void changeUiToPlayingShow() {
        super.changeUiToPlayingShow();
        topContainer.setVisibility(INVISIBLE);
        if (onVideoPlayerListener != null) {
            onVideoPlayerListener.changeUiShow();
        }
    }

    @Override
    public void changeUiToPlayingClear() {
        super.changeUiToPlayingClear();
        if (onVideoPlayerListener != null) {
            onVideoPlayerListener.changeUiClean();
        }
    }

    @Override
    public void changeUiToPauseShow() {
        super.changeUiToPauseShow();
        topContainer.setVisibility(INVISIBLE);
        if (onVideoPlayerListener != null) {
            onVideoPlayerListener.changeUiShow();
        }
    }

    @Override
    public void changeUiToPauseClear() {
        super.changeUiToPauseClear();
        if (onVideoPlayerListener != null) {
            onVideoPlayerListener.changeUiClean();
        }
    }

    @Override
    public void changeUiToComplete() {
        super.changeUiToComplete();
        topContainer.setVisibility(INVISIBLE);
    }

    @Override
    public void dissmissControlView() {
        super.dissmissControlView();
        if (onVideoPlayerListener != null) {
            onVideoPlayerListener.dissmissControlView();
        }
    }



    @Override
    public void setAllControlsVisiblity(int topCon, int bottomCon, int startBtn, int loadingPro, int thumbImg, int bottomPro, int retryLayout) {
        super.setAllControlsVisiblity(topCon, bottomCon, startBtn, loadingPro, thumbImg, bottomPro, retryLayout);
        bottomContainer.setVisibility(INVISIBLE);
    }

    private OnVideoPlayerListener onVideoPlayerListener;

    public void setOnVideoPlayerListener(OnVideoPlayerListener onVideoPlayerListener) {
        this.onVideoPlayerListener = onVideoPlayerListener;
    }

    public interface OnVideoPlayerListener {
        void dissmissControlView();

        void changeUiShow();

        void changeUiClean();
    }
}
