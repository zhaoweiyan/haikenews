package com.lcworld.haiwainet.framework.widget.jzvd;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.widget.jzvd.CustomerVideoJzvdStd;

import cn.jzvd.Jzvd;

public class DetailsVideo extends CustomerVideoJzvdStd {
    private final String TAG = "DetailsVideoJzvdStd";
    private final int CURRENT_SCREEN = SCREEN_NORMAL;
    public View imgAudioScreen,imgMoreScreen;

    public DetailsVideo(Context context) {
        this(context, null);
    }

    public DetailsVideo(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override
    public void init(Context context) {
        super.init(context);
        imgAudioScreen=findViewById(R.id.img_audio_screen);
        imgMoreScreen=findViewById(R.id.img_more_screen);
        Jzvd.FULLSCREEN_ORIENTATION = ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE;
        topContainer.setVisibility(INVISIBLE);
    }
    @Override
    public void changeUiToPlayingShow() {
        super.changeUiToPlayingShow();
        if (screen == CURRENT_SCREEN) {
            topContainer.setVisibility(INVISIBLE);
        } else if (screen == SCREEN_FULLSCREEN) {
            batteryTimeLayout.setVisibility(INVISIBLE);
        }
        if (changeUiListener != null) {
            changeUiListener.show();
        }
    }


    @Override
    public void dissmissControlView() {
        super.dissmissControlView();
        if (changeUiListener != null) {
            changeUiListener.dismiss();
        }
    }

    @Override
    public void changeUiToPlayingClear() {
        super.changeUiToPlayingClear();
        if (changeUiListener != null) {
            changeUiListener.dismiss();
        }
    }


    @Override
    public void changeUiToPauseShow() {
        super.changeUiToPauseShow();
        if (screen == CURRENT_SCREEN) {
            topContainer.setVisibility(INVISIBLE);
        } else if (screen == SCREEN_FULLSCREEN) {
            batteryTimeLayout.setVisibility(INVISIBLE);
        }
        if (changeUiListener != null) {
            changeUiListener.onPlayPause();
        }
    }

    @Override
    public void onStateAutoComplete() {
        super.onStateAutoComplete();
        if (screen == CURRENT_SCREEN) {
            topContainer.setVisibility(INVISIBLE);
        }
        if (changeUiListener != null) {
            changeUiListener.show();
        }
        if (changeUiListener != null) {
            changeUiListener.complete();
        }
    }

    @Override
    public void onStateNormal() {
        Log.i(TAG, Thread.currentThread().getStackTrace()[2].getMethodName());
        super.onStateNormal();
        if (screen == CURRENT_SCREEN) {
            topContainer.setVisibility(INVISIBLE);
        }
    }
    @Override
    public void startVideo() {
        super.startVideo();
        if (screen == CURRENT_SCREEN) {
            if (changeUiListener != null) {
                changeUiListener.startPlay();
            }
        }
    }



    @Override
    public void clickBack() {
        super.clickBack();
        changeUiListener.screenState(SCREEN_NORMAL);
    }

    @Override
    public void setScreenFullscreen() {
        super.setScreenFullscreen();
        changeUiListener.screenState(SCREEN_FULLSCREEN);
    }

    private VideoChangeUiLisnter changeUiListener;

    public void setChangeUiListener(VideoChangeUiLisnter changeUiListener) {
        this.changeUiListener = changeUiListener;
    }

}
