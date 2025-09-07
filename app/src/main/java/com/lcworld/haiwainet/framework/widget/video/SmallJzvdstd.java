package com.lcworld.haiwainet.framework.widget.video;

import android.content.Context;
import android.media.AudioManager;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.DensityUtils;
import com.lcworld.haiwainet.framework.util.LogUtils;

import cn.jzvd.JZUtils;
import cn.jzvd.JzvdStd;

public class SmallJzvdstd extends JzvdStd {

    private StatusVideoListener statusVideoListener;

    protected VideoFragmentHelper videoFragmentHelper;
    private Boolean isVisible = true;

    public SmallJzvdstd(Context context) {
        super(context);
    }

    public SmallJzvdstd(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    LoadingView loadingView;
    FrameLayout container;
    public ImageView startButton;
    /**
     * 底部PV量、播放进度条
     */
    public LinearLayout bottomProgress;

    @Override
    public void init(Context context) {
        super.init(context);
        bottomProgress = findViewById(R.id.layout_bottom_progress);
        loadingView = findViewById(R.id.loading_view);
        startButton = findViewById(R.id.start);
        container = findViewById(R.id.surface_container);
        /**
         * 先隐藏重试按钮
         */
        setAllControlsVisiblity(View.VISIBLE, View.INVISIBLE, View.INVISIBLE,
                View.INVISIBLE, View.VISIBLE, View.INVISIBLE, View.INVISIBLE);
        updateStartImage();

        container.setOnTouchListener(new OnDoubleClickListener(new OnDoubleClickListener.MyClickCallBack() {
            @Override
            public void oneClick() {
                LogUtils.d("state==="+state);
                if (state == STATE_NORMAL) {
                    if (!jzDataSource.getCurrentUrl().toString().startsWith("file") && !
                            jzDataSource.getCurrentUrl().toString().startsWith("/") &&
                            !JZUtils.isWifiConnected(getContext()) && !WIFI_TIP_DIALOG_SHOWED) {
                        showWifiDialog();
                        return;
                    }
                    startVideo();

                } else if (state == STATE_PLAYING) {
                    onClickPoster();
                } else if (state == STATE_PAUSE) {
                    mediaInterface.start();
                    onStatePlaying();
                } else if (state == STATE_AUTO_COMPLETE) {
                    startVideo();
                }
            }


            @Override
            public void longClick() {
                if (videoFragmentHelper != null) {
                    videoFragmentHelper.onLongClick();
                }
            }

            @Override
            public void doubleClick(int mDownX, int mDownY) {
                if (videoFragmentHelper != null) {
                    videoFragmentHelper.onDoubleClick(mDownX, mDownY);
                }

            }
        }));
        posterImageView.setOnTouchListener(new OnDoubleClickListener(new OnDoubleClickListener.MyClickCallBack() {
            @Override
            public void oneClick() {
                if (state == STATE_NORMAL) {
                    if (!jzDataSource.getCurrentUrl().toString().startsWith("file") && !
                            jzDataSource.getCurrentUrl().toString().startsWith("/") &&
                            !JZUtils.isWifiConnected(getContext()) && !WIFI_TIP_DIALOG_SHOWED) {
                        showWifiDialog();
                        return;
                    }
                    startVideo();
                } else if (state == STATE_PLAYING || state == STATE_PREPARING) {
//                    onEvent(JZUserAction.ON_CLICK_PAUSE);
//                    Log.d(TAG, "pauseVideo [" + this.hashCode() + "] ");
//                    JZMediaManager.pause();
//                    onStatePause();
                } else if (state == STATE_PAUSE) {
                    mediaInterface.start();
                    onStatePlaying();
                } else if (state == STATE_AUTO_COMPLETE) {
                    startVideo();
                }
            }


            @Override
            public void longClick() {
                if (videoFragmentHelper != null) {
                    videoFragmentHelper.onLongClick();
                }
            }

            @Override
            public void doubleClick(int mDownX, int mDownY) {
                if (videoFragmentHelper != null) {
                    videoFragmentHelper.onDoubleClick(mDownX, mDownY);
                }

            }
        }));
    }

    protected void onClickPoster() {
        mediaInterface.pause();
        onStatePause();
    }


    @Override
    public int getLayoutId() {
        return R.layout.home_jzvdstd;
    }




    //隐藏不相干布局
    @Override
    public void changeUiToPlayingShow() {
        switch (screen) {
            case SCREEN_NORMAL:
                setAllControlsVisiblity(View.INVISIBLE, View.INVISIBLE, View.VISIBLE,
                        View.INVISIBLE, View.INVISIBLE, View.INVISIBLE, View.INVISIBLE);
                updateStartImage();
                break;
            case SCREEN_FULLSCREEN:
                setAllControlsVisiblity(View.INVISIBLE, View.INVISIBLE, View.VISIBLE,
                        View.INVISIBLE, View.INVISIBLE, View.INVISIBLE, View.INVISIBLE);
                updateStartImage();
                break;
            case SCREEN_TINY:
                break;
        }
    }

    //隐藏不相干布局
    @Override
    public void changeUiToPauseShow() {
        switch (screen) {
            case SCREEN_NORMAL:
                setAllControlsVisiblity(View.INVISIBLE, View.INVISIBLE, View.VISIBLE,
                        View.INVISIBLE, View.INVISIBLE, View.VISIBLE, View.INVISIBLE);
                updateStartImage();
                break;
            case SCREEN_FULLSCREEN:
                setAllControlsVisiblity(View.INVISIBLE, View.INVISIBLE, View.VISIBLE,
                        View.INVISIBLE, View.INVISIBLE, View.VISIBLE, View.INVISIBLE);
                updateStartImage();
                break;
            case SCREEN_TINY:
                break;
        }
    }

    @Override
    public void changeUiToComplete() {
        switch (screen) {
            case SCREEN_NORMAL:
                setAllControlsVisiblity(View.VISIBLE, View.INVISIBLE, View.INVISIBLE,
                        View.INVISIBLE, View.VISIBLE, View.INVISIBLE, View.INVISIBLE);
                updateStartImage();
                break;
            case SCREEN_FULLSCREEN:
                setAllControlsVisiblity(View.VISIBLE, View.INVISIBLE, View.INVISIBLE,
                        View.INVISIBLE, View.VISIBLE, View.INVISIBLE, View.INVISIBLE);
                updateStartImage();
                break;
            case SCREEN_TINY:
                break;
        }

    }

    @Override
    public void changeUiToNormal() {
        switch (screen) {
            case SCREEN_NORMAL:
                setAllControlsVisiblity(View.VISIBLE, View.INVISIBLE, View.INVISIBLE,
                        View.INVISIBLE, View.VISIBLE, View.INVISIBLE, View.INVISIBLE);
                updateStartImage();
                break;
            case SCREEN_FULLSCREEN:
                setAllControlsVisiblity(View.VISIBLE, View.INVISIBLE, View.VISIBLE,
                        View.INVISIBLE, View.VISIBLE, View.INVISIBLE, View.INVISIBLE);
                updateStartImage();
                break;
            case SCREEN_TINY:
                break;
        }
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
            startButton.setImageResource(R.mipmap.icon_video_bo);
            startButton.setVisibility(VISIBLE);
            replayTextView.setVisibility(INVISIBLE);
        }
    }

    //屏蔽该功能
    @Override
    public void startDismissControlViewTimer() {
    }

    //自动播放
    @Override
    public void onStateAutoComplete() {
        super.onStateAutoComplete();
        startVideo();
        if (videoFragmentHelper != null) {
            videoFragmentHelper.onComplete();
        }
    }

    //屏蔽自动保存进度条
    @Override
    public void onCompletion() {
        Runtime.getRuntime().gc();
        Log.i(TAG, "onAutoCompletion " + " [" + this.hashCode() + "] ");
        cancelProgressTimer();
        dismissBrightnessDialog();
        dismissProgressDialog();
        dismissVolumeDialog();
        onStateAutoComplete();
        mediaInterface.release();
        JZUtils.scanForActivity(getContext()).getWindow().clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        JZUtils.saveProgress(getContext(), jzDataSource.getCurrentUrl(), 0);

        if (screen == SCREEN_FULLSCREEN) {
            if (CONTAINER_LIST.size() == 0) {
                clearFloatScreen();//直接进入全屏
            } else {
                gotoNormalCompletion();
            }
        }
    }


    /**
     * 播放
     */
    @Override
    public void onStatePlaying() {
        super.onStatePlaying();
        /**注释部分去掉了，每次切换全屏，这里都要先把静音的声音再次启动，是个bug*/
//            if (videoVoiceBtn.isSelected()) {
//                JZMediaManager.instance().jzMediaInterface.setVolume(1f, 1f);
//            } else {
//                JZMediaManager.instance().jzMediaInterface.setVolume(0f, 0f);
//            }
        if (statusVideoListener != null) {
            statusVideoListener.videoStatusListener(-1);
        }
    }

    public void setStatusVideoListener(StatusVideoListener statusVideoListener) {
        this.statusVideoListener = statusVideoListener;
    }

    public interface StatusVideoListener {

        /**
         * @param status -1，播放；-2，播放完
         */
        void videoStatusListener(long status);
    }

    @Override
    public void setAllControlsVisiblity(int topCon, int bottomCon, int startBtn, int loadingPro, int thumbImg, int bottomPro, int retryLayout) {
        topContainer.setVisibility(topCon);
        bottomContainer.setVisibility(bottomCon);
        startButton.setVisibility(startBtn);
        loadingProgressBar.setVisibility(GONE);
        posterImageView.setVisibility(thumbImg);
        loadingView.setVisibility(loadingPro);
        bottomProgressBar.setVisibility(VISIBLE);
        mRetryLayout.setVisibility(retryLayout);
    }


    public interface VideoFragmentHelper {
        void onComplete();

        void onDoubleClick(int x, int y);

        void onLongClick();

        void onClickPoster();
    }

    public void setVideoFragmentHelper(VideoFragmentHelper videoFragmentHelper) {
        this.videoFragmentHelper = videoFragmentHelper;
    }
}
