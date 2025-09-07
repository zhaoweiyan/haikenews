package com.lcworld.haiwainet.framework.widget.jzvd;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.widget.customlive.JZDataSource;
import com.lcworld.haiwainet.framework.widget.customlive.Jzvd;
import com.lcworld.haiwainet.framework.widget.customlive.JzvdStd;
import com.lcworld.haiwainet.ui.utils.BlurTransformation;


/**
 * Author      : <Dr_dong>
 * Date        : 2018/10/24
 * Description :
 */
public class LiveJzvdStd extends JzvdStd implements View.OnClickListener {

    private StatusVideoListener statusVideoListener;
    public static boolean isLive;
    private boolean isVerticalVideo;
    /**
     * 底部PV量、播放进度条
     */
    public LinearLayout bottomProgress;

    /**
     * 点赞
     */
    public ImageView imgVideoMute;
    public ImageView imgFullScreen;
    public Space space;

    public LiveJzvdStd getJzvd2() {
        return jzvd2;
    }

    private LiveJzvdStd jzvd2;
    private TextView current, total;
    private Context mContext;

    public LiveJzvdStd(Context context) {
        super(context);
        this.mContext = context;
    }

    public LiveJzvdStd(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mContext = context;
    }

    @Override
    public int getLayoutId() {
        return R.layout.layout_live_video_player;
    }

    @Override
    public void init(Context context) {
        super.init(context);
        bottomProgress = findViewById(R.id.layout_bottom_progress);
        videoVoiceBtn = findViewById(R.id.iv_video_voice);
        imgVideoMute = findViewById(R.id.iv_video_mute);
        imgFullScreen = findViewById(R.id.img_fullscreen);
        current = findViewById(R.id.current);
        total = findViewById(R.id.total);
        space = findViewById(R.id.space);
//        textureViewContainer.setOnClickListener(this);
//        textureViewContainer.setOnTouchListener(this);
        videoVoiceBtn.setSelected(false);
        imgVideoMute.setSelected(false);
        imgFullScreen.setOnClickListener(this);
        videoVoiceBtn.setOnClickListener(this);
        imgVideoMute.setOnClickListener(this);
        Jzvd.FULLSCREEN_ORIENTATION = ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE;
    }

    public void setIsLive(boolean isLive, boolean isVerticalVideo) {
        LiveJzvdStd.isLive = isLive;
        this.isVerticalVideo = isVerticalVideo;
        if (isLive) {
            isVisibility = false;
            startButton.setVisibility(GONE);
            if (!isVerticalVideo) {
                imgVideoMute.setVisibility(VISIBLE);
                imgFullScreen.setVisibility(VISIBLE);
            }
            space.setVisibility(VISIBLE);
            bottomContainer.setVisibility(GONE);
            current.setVisibility(GONE);
            total.setVisibility(GONE);
            fullscreenButton.setVisibility(GONE);
            videoVoiceBtn.setVisibility(GONE);
//            bottomProgressBar.setVisibility(GONE);
            bottomProgress.setVisibility(INVISIBLE);
        } else {
            if (!isVerticalVideo) {
                bottomProgress.setVisibility(VISIBLE);
                videoVoiceBtn.setVisibility(VISIBLE);
                bottomContainer.setVisibility(VISIBLE);
            } else {
                bottomProgress.setVisibility(GONE);
                videoVoiceBtn.setVisibility(GONE);
                bottomContainer.setVisibility(GONE);
                fullscreenButton.setVisibility(GONE);
            }
            isVisibility = true;
        }
    }

    /**
     * 更新控制按钮图标
     */
    @Override
    public void updateStartImage() {
        if (!isLive) {
            if (state == STATE_PLAYING) {
                startButton.setVisibility(VISIBLE);
                startButton.setImageResource(R.drawable.icon_live_play_pause);
                replayTextView.setVisibility(INVISIBLE);
            } else if (state == STATE_ERROR) {
                startButton.setVisibility(INVISIBLE);
                replayTextView.setVisibility(INVISIBLE);
            } else if (state == STATE_AUTO_COMPLETE) {
                startButton.setVisibility(VISIBLE);
                startButton.setImageResource(R.drawable.ic_play_replay);
                replayTextView.setVisibility(VISIBLE);
            } else {
                startButton.setImageResource(R.drawable.icon_live_play_play);
                replayTextView.setVisibility(INVISIBLE);
            }
        }
    }

    public void setCover(String cover) {
        if (isVerticalVideo) {
            Glide.with(this)
                    .load(cover)
                    .apply(RequestOptions.bitmapTransform(new BlurTransformation(25, 15)))
                    .into(posterImageView);
        }else {
            Glide.with(this)
                    .load(cover)
                    .apply(RequestOptions.bitmapTransform(new BlurTransformation(5, 4)))
                    .into(posterImageView);
        }

    }

    @Override
    public void setAllControlsVisiblity(int topCon, int bottomCon, int startBtn, int loadingPro, int thumbImg, int bottomPro, int retryLayout) {
        if (isVerticalVideo) {
            if (isLive) {
                startBtn = GONE;
            }
            bottomPro = GONE;
        } else if (isLive || (jzvd2 != null && isLive)) {
            startBtn = GONE;
            bottomPro = GONE;
        }
        super.setAllControlsVisiblity(topCon, bottomCon, startBtn, loadingPro, thumbImg, bottomPro, retryLayout);
        /*底部操作区显示 关联 播放器外“播放次数”及“时长”是否可见*/
        if (isVisibility && !isVerticalVideo) {
            bottomProgress.setVisibility(VISIBLE);
        } else {
            bottomProgress.setVisibility(GONE);
        }
    }

    private boolean isVisibility = true;

    public void setBottomProgressVisibility(boolean visibility) {
        this.isVisibility = visibility;
    }

//    @Override
//    public void dissmissControlView() {
//        if (state != STATE_NORMAL
//                && state != STATE_ERROR
//                && state != STATE_AUTO_COMPLETE) {
//            post(() -> {
//                bottomContainer.setVisibility(View.INVISIBLE);
//                topContainer.setVisibility(View.INVISIBLE);
//                startButton.setVisibility(View.INVISIBLE);
//                if (clarityPopWindow != null) {
//                    clarityPopWindow.dismiss();
//                }
//                if (screen != SCREEN_TINY) {
//                    if (!isLive) {
//                        if (!isVerticalVideo) {
//                            bottomProgressBar.setVisibility(View.VISIBLE);
//                        } else {
//                            bottomProgressBar.setVisibility(View.GONE);
//                        }
//                    } else {
//                        bottomProgressBar.setVisibility(View.GONE);
//                    }
//                }
//            });
//        }
//    }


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

    }

    @Override
    public boolean onTouch(View v, MotionEvent event) {
        gestureDetector.onTouchEvent(event);
        return super.onTouch(v, event);
    }

    public DoubleClickListener doubleClickListener;

    public void setDoubleClickListener(DoubleClickListener doubleClickListener) {
        this.doubleClickListener = doubleClickListener;
    }

    public interface DoubleClickListener {
        void doubleClick();
    }

    private GestureDetector gestureDetector = new GestureDetector(mContext, new GestureDetector.SimpleOnGestureListener() {
        @Override
        public boolean onDoubleTap(MotionEvent e) {
            if (doubleClickListener != null) {
                isDoubleTap = true;
//                doubleClickListener.doubleClick();
            }
            return super.onDoubleTap(e);
        }

        @Override
        public boolean onSingleTapUp(MotionEvent e) {
            isDoubleTap = false;
            return super.onSingleTapUp(e);
        }
    });

    @Override
    public void onStatePreparing() {
        super.onStatePreparing();
        if (statusVideoListener != null) {
            statusVideoListener.videoStatusListener(-1);
        }
    }

    /**
     * 播放完
     */
    @Override
    public void onStateAutoComplete() {
        super.onStateAutoComplete();
        if (statusVideoListener != null) {
            statusVideoListener.videoStatusListener(-2);
        }
    }

    /**
     * 控制 点击播放器 时间进度等按钮显示5s后消失
     */
//    @Override
//    public void startDismissControlViewTimer() {
//        cancelDismissControlViewTimer();
//        DISMISS_CONTROL_VIEW_TIMER = new Timer();
//        mDismissControlViewTimerTask = new DismissControlViewTimerTask();
//        DISMISS_CONTROL_VIEW_TIMER.schedule(mDismissControlViewTimerTask, 5000);
//        new Handler().postDelayed(new Runnable() {
//            public void run() {
//                dissmissControlView();
//            }
//        }, 5000);
//    }

    @Override
    public void onClick(View v) {
        super.onClick(v);
        int i = v.getId();
        if (i == R.id.img_fullscreen) {
            if (state == STATE_AUTO_COMPLETE) return;
            if (screen == SCREEN_FULLSCREEN) {
                //quit fullscreen
                backPress();
                imgFullScreen.setSelected(false);
            } else {
                gotoFullscreen();
                imgFullScreen.setSelected(true);
                startDismissControlViewTimer();
            }
        } else if (i == R.id.iv_video_mute) {
            if (v.isSelected()) {
                imgVideoMute.setSelected(false);
                mediaInterface.setVolume(1f, 1f);
            } else {
                imgVideoMute.setSelected(true);
                mediaInterface.setVolume(0f, 0f);
            }
        } else if (i == R.id.iv_video_voice) {
            if (v.isSelected()) {
                videoVoiceBtn.setSelected(false);
                mediaInterface.setVolume(1f, 1f);
            } else {
                videoVoiceBtn.setSelected(true);
                mediaInterface.setVolume(0f, 0f);
            }
        }
    }

    @Override
    public void setUp(JZDataSource jzDataSource, int screen, boolean isVerticalVideo, boolean isLive) {
        super.setUp(jzDataSource, screen, isVerticalVideo, isLive);
        /*替换全屏按钮图标*/
        if (!isLive) {
            fullscreenButton.setImageResource(R.mipmap.icon_full_screen);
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
}