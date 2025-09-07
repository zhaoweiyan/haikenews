package com.lcworld.haiwainet.framework.widget.jzvd;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.WindowManager;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

import cn.jzvd.JZMediaInterface;
import cn.jzvd.JZUtils;
import cn.jzvd.Jzvd;

public class ListVideoStdView extends CustomerVideoJzvdStd {
    private final String TAG = "ListVideoJzvdStd";
    private final int CURRENT_SCREEN = SCREEN_NORMAL;
    private BaseSearchBean baseSearchBean;
    private boolean unPlayGoDetail = false;
    private Boolean isSetVolume = false;

    public ListVideoStdView(Context context) {
        this(context, null);
    }

    public ListVideoStdView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override
    public void init(Context context) {
        super.init(context);
        FULLSCREEN_ORIENTATION = ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE;
        lastScreen = CURRENT_SCREEN;
    }

    @Override
    public void updateStartImage() {
        if (state == STATE_PLAYING) {
            startButton.setImageResource(R.drawable.jz_click_selector);
        } else if (state == STATE_ERROR) {
        } else if (state == STATE_AUTO_COMPLETE) {
            startButton.setVisibility(VISIBLE);
            startButton.setImageResource(cn.jzvd.R.drawable.jz_click_replay_selector);
        } else if (state == STATE_PAUSE) {
            startButton.setImageResource(R.drawable.jz_click_play_selector);
        }
    }

    public void startVideoBegin(Boolean isSetVolume) {
        this.isSetVolume = isSetVolume;
        if (unPlayGoDetail) return;
        if (state == STATE_NORMAL) {
            if (!jzDataSource.getCurrentUrl().toString().startsWith("file") && !
                    jzDataSource.getCurrentUrl().toString().startsWith("/") &&
                    !JZUtils.isWifiConnected(getContext()) && !WIFI_TIP_DIALOG_SHOWED) {
//                showWifiDialog();
                return;
            }
            startVideo();
        } else if (state == STATE_PAUSE) {
            mediaInterface.start();
            onStatePlaying();
        } else if (state == STATE_AUTO_COMPLETE) {
            startVideo();
        }
//            else if (state == STATE_PLAYING) {
//            mediaInterface.pause();
//            onStatePause();
//            }
    }

    /**
     * 设置静音
     */
    @Override
    public void onPrepared() {
        super.onPrepared();
        if (mediaInterface != null && isSetVolume) {
            mediaInterface.setVolume(0, 0);
        }
    }

    /**
     * 只有审核未通过的禁止播放
     */
    @Override
    public void startVideo() {
        if (baseSearchBean != null) {
            String auditStatus = StringUtil.setStrText(baseSearchBean.getAuditStatus());
            if (auditStatus.equals(Constants.AuditStatus_NOPASS) && baseSearchBean.getIsMod() != null && "0".equals(baseSearchBean.getIsMod())) {
                ToastUtil.showShort("审核未通过，禁止播放");
            } else {
                if (!unPlayGoDetail) {
                    super.startVideo();
                }
                if (screen == CURRENT_SCREEN) {
                    if (onVideoPlayerListener != null) {
                        onVideoPlayerListener.onStartPlay();
                    }
                }
            }
        } else {
            if (!unPlayGoDetail) {
                super.startVideo();
            }
            if (screen == CURRENT_SCREEN) {
                if (onVideoPlayerListener != null) {
                    onVideoPlayerListener.onStartPlay();
                }
            }
        }
    }


    public void setBaseSearchBean(BaseSearchBean baseSearchBean) {
        this.baseSearchBean = baseSearchBean;
    }

    @Override
    public void changeUiToPlayingShow() {
        super.changeUiToPlayingShow();
        if (screen == CURRENT_SCREEN) {
            if (onVideoPlayerListener != null) {
                onVideoPlayerListener.changeUiShow();
            }
        } else if (screen == SCREEN_FULLSCREEN) {
            batteryTimeLayout.setVisibility(INVISIBLE);
        }
    }


    @Override
    public void onStatePause() {

        super.onStatePause();
    }

    @Override
    public void changeUiToPauseShow() {
        super.changeUiToPauseShow();

        if (screen == CURRENT_SCREEN) {
            if (onVideoPlayerListener != null) {
                onVideoPlayerListener.changeUiShow();
            }
        } else if (screen == SCREEN_FULLSCREEN) {
            batteryTimeLayout.setVisibility(INVISIBLE);
        }
        if (onVideoPlayerListener != null) {
            onVideoPlayerListener.changeUiPause();
        }
    }

    @Override
    public void onStateAutoComplete() {
        super.onStateAutoComplete();
        if (screen == CURRENT_SCREEN) {
            if (onVideoPlayerListener != null) {
                onVideoPlayerListener.onStateAutoComplete();
            }
        }
    }

    private OnVideoPlayerListener onVideoPlayerListener;

    public void setOnVideoPlayerListener(OnVideoPlayerListener onVideoPlayerListener) {
        this.onVideoPlayerListener = onVideoPlayerListener;
    }

    public void gotoDetail(boolean b) {
        this.unPlayGoDetail = b;
    }

    public interface OnVideoPlayerListener {
        void onStartPlay();

        void onStateAutoComplete();

        void onStateNormal();

        void changeUiShow();

        void changeUiPause();
    }

    private static int lastScreen;

    @Override
    public void onStateNormal() {
        Log.i(TAG, Thread.currentThread().getStackTrace()[2].getMethodName());
        super.onStateNormal();
//        LogUtils.d("screen=onStateNormal="+curr
        if (screen == CURRENT_SCREEN) {
            if (onVideoPlayerListener != null && lastScreen == CURRENT_SCREEN) {
                onVideoPlayerListener.onStateNormal();
            }
        }
        lastScreen = screen;
    }


}
