package com.lcworld.haiwainet.ui.home.manager.controller.component;

import static xyz.doikki.videoplayer.util.PlayerUtils.stringForTime;

import android.app.Activity;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.os.Build;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.ScreenUtil;
import com.lcworld.haiwainet.ui.home.adapter.PagerVideo2Adapter;
import com.lcworld.haiwainet.ui.home.manager.TimeListManager;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import xyz.doikki.videoplayer.controller.ControlWrapper;
import xyz.doikki.videoplayer.controller.IControlComponent;
import xyz.doikki.videoplayer.player.VideoView;
import xyz.doikki.videoplayer.util.PlayerUtils;

/**
 * 点播底部控制栏
 */
public class BaseVodControlView extends FrameLayout implements IControlComponent, View.OnClickListener, SeekBar.OnSeekBarChangeListener {

    protected ControlWrapper mControlWrapper;
    private final TextView mTotalTime, mCurrTime;
    private final ImageView mFullScreen, mImgFullScreen, mPlayButton, ivVideoMuteBottom, ivVideoVoiceTop;
    private final RelativeLayout mBottomContainer;
    private final SeekBar mVideoProgress;
    private SeekBar mVideoProgress2;
    private final ProgressBar mBottomProgress;
    private LinearLayout linControlerLive, linControler;
    private boolean mIsDragging;

    private boolean isFullScreen = false;

    private BaseSearchBean item;

    public BaseVodControlView(@NonNull Context context) {
        super(context);
    }

    public BaseVodControlView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public BaseVodControlView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }


    {
        setVisibility(VISIBLE);
        LayoutInflater.from(getContext()).inflate(getLayoutId(), this, true);
        linControlerLive = findViewById(R.id.lin_controler_live);
        linControler = findViewById(R.id.lin_controler);
        mFullScreen = findViewById(R.id.fullscreen);
        mImgFullScreen = findViewById(R.id.img_fullscreen);
        ivVideoMuteBottom = findViewById(R.id.iv_video_mute_bottom);
        ivVideoVoiceTop = findViewById(R.id.iv_video_voice_top);
        mFullScreen.setOnClickListener(this);
        mImgFullScreen.setOnClickListener(this);
        ivVideoMuteBottom.setOnClickListener(this);
        ivVideoVoiceTop.setOnClickListener(this);
        mBottomContainer = findViewById(R.id.bottom_container);
        mVideoProgress = findViewById(R.id.seekBar);
        mVideoProgress.setOnSeekBarChangeListener(this);
        mTotalTime = findViewById(R.id.total_time);
        mCurrTime = findViewById(R.id.curr_time);
        mPlayButton = findViewById(R.id.iv_play);
        mPlayButton.setOnClickListener(this);
        mBottomProgress = findViewById(R.id.bottom_progress);

        ivVideoVoiceTop.setSelected(false);
        ivVideoMuteBottom.setSelected(false);
        //5.1以下系统SeekBar高度需要设置成WRAP_CONTENT
        if (Build.VERSION.SDK_INT <= Build.VERSION_CODES.LOLLIPOP_MR1) {
            mVideoProgress.getLayoutParams().height = ViewGroup.LayoutParams.WRAP_CONTENT;
            if (mVideoProgress2 != null)
                mVideoProgress2.getLayoutParams().height = ViewGroup.LayoutParams.WRAP_CONTENT;
        }
    }


    public void fullScreenClicked(boolean canClicked) {
        if (mFullScreen != null) {
            mFullScreen.setClickable(canClicked);
            mImgFullScreen.setClickable(canClicked);
        }
    }

    protected int getLayoutId() {
        return R.layout.dkplayer_layout_base_vod_control_view;
    }


    @Override
    public void attach(@NonNull ControlWrapper controlWrapper) {
        mControlWrapper = controlWrapper;
    }

    @Override
    public View getView() {
        return this;
    }

    /**
     * 点击界面显示时间进度条
     * 任何时候，都是竖屏显示mBottomProgress，横屏显示mBottomContainer
     *
     * @param isVisible true 代表要显示， false 代表要隐藏----隐藏和现实屏幕上面的所有东西（包括进度条和标题等等）
     * @param anim      显示和隐藏的动画，是一个补间Alpha动画
     */
    @Override
    public void onVisibilityChanged(boolean isVisible, Animation anim) {
        LogUtils.d("isvisible=" + isVisible + " isFullScreen= " + isFullScreen);
        if (isFullScreen && isVisible && anim != null) {
            mBottomContainer.startAnimation(anim);
        }
        mBottomContainer.setVisibility(isVisible ? VISIBLE : GONE);
        mBottomProgress.setVisibility(GONE);
    }

    @Override
    public void onPlayStateChanged(int playState) {
        switch (playState) {
            case VideoView.STATE_IDLE:
            case VideoView.STATE_PLAYBACK_COMPLETED:
                setVisibility(GONE);
                mBottomProgress.setProgress(0);
                mBottomProgress.setSecondaryProgress(0);
                mVideoProgress.setProgress(0);
                mVideoProgress.setSecondaryProgress(0);
                if (mVideoProgress2 != null) {
                    mVideoProgress2.setProgress(0);
                    mVideoProgress2.setSecondaryProgress(0);
                }
                break;
            case VideoView.STATE_START_ABORT:
            case VideoView.STATE_PREPARING:
            case VideoView.STATE_PREPARED:
            case VideoView.STATE_ERROR:
                setVisibility(GONE);
                break;
            /**
             * 任何时候，都是竖屏显示mBottomProgress，横屏显示mBottomContainer
             */
            case VideoView.STATE_PLAYING:
                mPlayButton.setSelected(true);
                LogUtils.d("mControlWrapper.isShowing()=" + mControlWrapper.isShowing() + " isFullScreen= " + isFullScreen);
                if (isFullScreen) {
                    mBottomProgress.setVisibility(GONE);
                    if (mControlWrapper.isShowing()) {
                        mBottomContainer.setVisibility(VISIBLE);
                    } else {
                        mBottomContainer.setVisibility(GONE);
                    }
                } else {
                    mBottomContainer.setVisibility(GONE);
                }
                setVisibility(VISIBLE);
                //开始刷新进度
                mControlWrapper.startProgress();
                break;
            case VideoView.STATE_PAUSED:
                mPlayButton.setSelected(false);
                break;
            case VideoView.STATE_BUFFERING:
                mPlayButton.setSelected(mControlWrapper.isPlaying());
                // 停止刷新进度
                mControlWrapper.stopProgress();
                break;
            case VideoView.STATE_BUFFERED:
                mPlayButton.setSelected(mControlWrapper.isPlaying());
                //开始刷新进度
                mControlWrapper.startProgress();
                break;
        }
    }

    /**
     * 这里控制全屏（横屏）和非全屏（非横屏）的显示view
     * 任何时候，都是竖屏显示mBottomProgress，横屏显示mBottomContainer
     */
    @Override
    public void onPlayerStateChanged(int playerState) {
        switch (playerState) {
            case VideoView.PLAYER_NORMAL:
                isFullScreen = false;
                mBottomContainer.setVisibility(GONE);
                mBottomProgress.setVisibility(GONE);
                mFullScreen.setSelected(false);
                mImgFullScreen.setSelected(false);
                break;
            case VideoView.PLAYER_FULL_SCREEN:
                isFullScreen = true;
                mBottomContainer.setVisibility(VISIBLE); //注释，因为这个控件刚进入全屏的时候是隐藏的
                mBottomProgress.setVisibility(GONE);
                mFullScreen.setSelected(true);
                mImgFullScreen.setSelected(true);
                break;
        }

        Activity activity = PlayerUtils.scanForActivity(getContext());
        if (activity != null && mControlWrapper.hasCutout()) {
            int orientation = activity.getRequestedOrientation();
            int cutoutHeight = mControlWrapper.getCutoutHeight();
            if (orientation == ActivityInfo.SCREEN_ORIENTATION_PORTRAIT) {
                mBottomContainer.setPadding(0, 0, 0, 0);
                mBottomProgress.setPadding(0, 0, 0, 0);
            } else if (orientation == ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE) {
                mBottomContainer.setPadding(cutoutHeight, 0, 0, 0);
                mBottomProgress.setPadding(cutoutHeight, 0, 0, 0);
            } else if (orientation == ActivityInfo.SCREEN_ORIENTATION_REVERSE_LANDSCAPE) {
                mBottomContainer.setPadding(0, 0, cutoutHeight, 0);
                mBottomProgress.setPadding(0, 0, cutoutHeight, 0);
            }
        }
    }

    @Override
    public void setProgress(int duration, int position) {
        if (mIsDragging) {
            return;
        }

        if (mVideoProgress != null) {
            if (duration > 0) {
                mVideoProgress.setEnabled(true);
                int pos = (int) (position * 1.0 / duration * mVideoProgress.getMax());
                mVideoProgress.setProgress(pos);
                mBottomProgress.setProgress(pos);
            } else {
                mVideoProgress.setEnabled(false);
            }
            int percent = mControlWrapper.getBufferedPercentage();
            if (percent >= 95) { //解决缓冲进度不能100%问题
                mVideoProgress.setSecondaryProgress(mVideoProgress.getMax());
                mBottomProgress.setSecondaryProgress(mBottomProgress.getMax());
            } else {
                mVideoProgress.setSecondaryProgress(percent * 10);
                mBottomProgress.setSecondaryProgress(percent * 10);
            }
        }

        if (mVideoProgress2 != null) {
            if (duration > 0) {
                mVideoProgress2.setEnabled(true);
                int pos = (int) (position * 1.0 / duration * mVideoProgress2.getMax());
                mVideoProgress2.setProgress(pos);
            } else {
                mVideoProgress2.setEnabled(false);
            }
            int percent = mControlWrapper.getBufferedPercentage();
            if (percent >= 95) { //解决缓冲进度不能100%问题
                mVideoProgress2.setSecondaryProgress(mVideoProgress2.getMax());
            } else {
                mVideoProgress2.setSecondaryProgress(percent * 10);
            }
        }

        if (mTotalTime != null)
            mTotalTime.setText(stringForTime(duration));
        if (mCurrTime != null)
            mCurrTime.setText(stringForTime(position));
    }

    @Override
    public void onLockStateChanged(boolean isLocked) {
        onVisibilityChanged(!isLocked, null);
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.fullscreen || id == R.id.img_fullscreen) {
            toggleFullScreen();
        } else if (id == R.id.iv_play) {
            mControlWrapper.togglePlay();
        } else if (id == R.id.iv_video_mute_bottom) {
            if (v.isSelected()) {
                ivVideoMuteBottom.setSelected(false);
                mControlWrapper.setMute(false);
            } else {
                ivVideoMuteBottom.setSelected(true);
                mControlWrapper.setMute(true);
            }
        } else if (id == R.id.iv_video_voice_top) {
            if (v.isSelected()) {
                ivVideoVoiceTop.setSelected(false);
                mControlWrapper.setMute(false);
            } else {
                ivVideoVoiceTop.setSelected(true);
                mControlWrapper.setMute(true);
            }
        } else if (id == R.id.fl_circle) {
            if (item != null && item.getRelatedCircle() != null && item.getRelatedCircle().size() > 0 && item.getRelatedCircle().get(0) != null) {
                TransitIntent.intentCircleDetailActivtiy(item.getRelatedCircle().get(0).getId());
                Activity activity = PlayerUtils.scanForActivity(getContext());
                if (activity != null && mControlWrapper != null && mControlWrapper.isFullScreen()) {
                    activity.setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
                    mControlWrapper.stopFullScreen();
                }
            }
        }
    }

    /**
     * 横竖屏切换
     */
    private void toggleFullScreen() {
        Activity activity = PlayerUtils.scanForActivity(getContext());
        mControlWrapper.toggleFullScreen(activity);
        // 下面方法会根据适配宽高决定是否旋转屏幕
//        mControlWrapper.toggleFullScreenByVideoSize(activity);
    }

    @RequiresApi(api = Build.VERSION_CODES.Q)
    @Override
    public void onStartTrackingTouch(SeekBar seekBar) {
//        seekBar.setThumb(getContext().getResources().getDrawable(R.drawable.tiktok_bottom_seek_poster_drag));
        // 根据进度计算新高度
        int newHeight = ScreenUtil.dip2px(getContext(), 15);
        // 设置新高度
        ViewGroup.LayoutParams layoutParams = seekBar.getLayoutParams();
        layoutParams.height = newHeight;
        seekBar.setLayoutParams(layoutParams);
        seekBar.setMaxHeight(ScreenUtil.dip2px(getContext(), 6));
        mIsDragging = true;
        mControlWrapper.stopProgress();
        mControlWrapper.stopFadeOut();
    }

    @RequiresApi(api = Build.VERSION_CODES.Q)
    @Override
    public void onStopTrackingTouch(SeekBar seekBar) {
//        seekBar.setThumb(getContext().getResources().getDrawable(R.drawable.tiktok_bottom_seek_poster));
        // 根据进度计算新高度
        int newHeight = ScreenUtil.dip2px(getContext(), 6);
        // 设置新高度
        ViewGroup.LayoutParams layoutParams = seekBar.getLayoutParams();
        layoutParams.height = newHeight;
        seekBar.setLayoutParams(layoutParams);
        seekBar.setMaxHeight(1);
        long duration = mControlWrapper.getDuration();
        long newPosition = (duration * seekBar.getProgress()) / mVideoProgress.getMax();
        mControlWrapper.seekTo((int) newPosition);
        mIsDragging = false;
        mControlWrapper.startProgress();
        mControlWrapper.startFadeOut();
    }


    @Override
    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        if (!fromUser) {
            return;
        }

        long duration = mControlWrapper.getDuration();
        long newPosition = (duration * progress) / mVideoProgress.getMax();
        if (mCurrTime != null)
            mCurrTime.setText(stringForTime((int) newPosition));
    }

    public void setSeekBar(SeekBar seekBar2) {
        this.mVideoProgress2 = seekBar2;
        mVideoProgress2.setOnSeekBarChangeListener(this);
    }

    public void setIsLiveVertical(Boolean isLive, Boolean isVerticalVideo) {
        if (isLive) {
            mPlayButton.setVisibility(GONE);
            if (!isVerticalVideo) {
                linControlerLive.setVisibility(VISIBLE);
            } else {
                linControlerLive.setVisibility(GONE);
            }
            ivVideoVoiceTop.setVisibility(GONE);
            linControler.setVisibility(GONE);
        } else {
            if (!isVerticalVideo) {
                linControler.setVisibility(VISIBLE);
                linControlerLive.setVisibility(GONE);
                ivVideoVoiceTop.setVisibility(VISIBLE);
            } else {
                linControler.setVisibility(GONE);
                linControlerLive.setVisibility(GONE);
                ivVideoVoiceTop.setVisibility(GONE);
            }
        }
    }
}
