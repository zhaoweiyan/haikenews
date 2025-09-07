package com.lcworld.haiwainet.ui.home.manager.controller.component;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.mediainfoview.TikTokMediaInfoView;
import com.lcworld.haiwainet.ui.home.manager.IOnClickTikTokCallBack;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.inteface.AttentionListener;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import xyz.doikki.videoplayer.controller.ControlWrapper;
import xyz.doikki.videoplayer.controller.IControlComponent;
import xyz.doikki.videoplayer.player.VideoView;
import xyz.doikki.videoplayer.util.PlayerUtils;

/**
 * 播放器顶部标题栏
 */
public class TitleView extends FrameLayout implements IControlComponent {

    private ControlWrapper mControlWrapper;
    @BindView(R.id.title_container)
    LinearLayout mTitleContainer;
    @BindView(R.id.view_top)
    View viewTop;
    @BindView(R.id.back)
    LinearLayout back;
    @BindView(R.id.title)
    TextView mTitle;
    @BindView(R.id.tiktok_mediainfo)
    TikTokMediaInfoView tiktokMediainfo;
    private int position = -1;
    private IOnClickTikTokCallBack iOnClickTikTokCallBack;
    private BaseSearchBean baseSearchBean;
    private ContentServiceBusiness business;
    private AttentionListener attentionListener;

    public TitleView(@NonNull Context context) {
        super(context);
    }

    public TitleView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public TitleView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    {
        setVisibility(GONE);
        View view = LayoutInflater.from(getContext()).inflate(R.layout.dkplayer_layout_title_view, this, true);
        ButterKnife.bind(view);
        AppUtils.setViewHeight(viewTop, AppUtils.getStatusBarHeight(getContext())/2);
    }


    @OnClick({R.id.back, R.id.iv_more})
    void click(View view) {
        switch (view.getId()) {
            case R.id.back:
                Activity activity = PlayerUtils.scanForActivity(getContext());
                if (activity != null && mControlWrapper.isFullScreen()) {
                    activity.setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
                    mControlWrapper.stopFullScreen();
                }
                break;
            case R.id.iv_more:
                if (iOnClickTikTokCallBack != null && baseSearchBean != null) {
                    iOnClickTikTokCallBack.shareMoreClick(baseSearchBean, position);
                }
                break;
        }
    }

    public void setTitle(String title) {
        mTitle.setText(title);
    }

    public void setOnMoreShareLisnter(IOnClickTikTokCallBack iOnClickTikTokCallBack) {
        this.iOnClickTikTokCallBack = iOnClickTikTokCallBack;
    }

    @Override
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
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
     * 点击界面显示时间进度条和顶部标题
     */

    @Override
    public void onVisibilityChanged(boolean isVisible, Animation anim) {
        //只在全屏时才有效
        if (!mControlWrapper.isFullScreen()) return;
        if (isVisible) {
            if (getVisibility() == GONE) {
                setVisibility(VISIBLE);
                if (anim != null) {
                    startAnimation(anim);
                }
            }
        } else {
            if (getVisibility() == VISIBLE) {
                setVisibility(GONE);
                if (anim != null) {
                    startAnimation(anim);
                }
            }
        }
    }

    @Override
    public void onPlayStateChanged(int playState) {
        //只在全屏时才有效
        if (!mControlWrapper.isFullScreen()) return;
        switch (playState) {
            case VideoView.STATE_IDLE:
            case VideoView.STATE_START_ABORT:
            case VideoView.STATE_PREPARING:
            case VideoView.STATE_PREPARED:
            case VideoView.STATE_ERROR:
            case VideoView.STATE_PLAYBACK_COMPLETED:
                setVisibility(GONE);
                break;
        }
    }

    /**
     * 这里控制全屏（横屏）和非全屏（非横屏）的显示view
     */
    @Override
    public void onPlayerStateChanged(int playerState) {
        if (playerState == VideoView.PLAYER_FULL_SCREEN) {
            if (mControlWrapper.isShowing() && !mControlWrapper.isLocked()) {
                setVisibility(VISIBLE);
            }
            mTitle.setSelected(true);
        } else {
            setVisibility(GONE);
            mTitle.setSelected(false);
        }

        Activity activity = PlayerUtils.scanForActivity(getContext());
        if (activity != null && mControlWrapper.hasCutout()) {
            int orientation = activity.getRequestedOrientation();
            int cutoutHeight = mControlWrapper.getCutoutHeight();
            if (orientation == ActivityInfo.SCREEN_ORIENTATION_PORTRAIT) {
                mTitleContainer.setPadding(0, 0, 0, 0);
            } else if (orientation == ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE) {
                mTitleContainer.setPadding(cutoutHeight, 0, 0, 0);
            } else if (orientation == ActivityInfo.SCREEN_ORIENTATION_REVERSE_LANDSCAPE) {
                mTitleContainer.setPadding(0, 0, cutoutHeight, 0);
            }
        }
    }

    @Override
    public void setProgress(int duration, int position) {

    }


    @Override
    public void onLockStateChanged(boolean isLocked) {
        if (isLocked) {
            setVisibility(GONE);
        } else {
            setVisibility(VISIBLE);
        }
    }

    public void setData(BaseSearchBean item, int position, ContentServiceBusiness business) {
        if (item == null) return;
        this.position = position;
        this.baseSearchBean = item;
        this.business = business;
        tiktokMediainfo.setControlWrapper(mControlWrapper);
        setTitle(StringUtil.setStrText(item.getTitle()));
        setMedia(item);
    }

    public void setMedia(BaseSearchBean baseSearchBean) {
        if (tiktokMediainfo != null) {
            tiktokMediainfo.setMedia(baseSearchBean, business, position);
            tiktokMediainfo.setAttentionListner((position, type) -> {
                if (attentionListener != null) attentionListener.attention(position, type);
            });
        }
    }

    public void setAttentionListner(AttentionListener attentionListner) {
        this.attentionListener = attentionListner;
    }

    private static class BatteryReceiver extends BroadcastReceiver {
        private final ImageView pow;

        public BatteryReceiver(ImageView pow) {
            this.pow = pow;
        }

        @Override
        public void onReceive(Context context, Intent intent) {
            Bundle extras = intent.getExtras();
            if (extras == null) return;
            int current = extras.getInt("level");// 获得当前电量
            int total = extras.getInt("scale");// 获得总电量
            int percent = current * 100 / total;
            pow.getDrawable().setLevel(percent);
        }
    }
}
