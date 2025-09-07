package com.lcworld.haiwainet.ui.home.manager;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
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
import xyz.doikki.videoplayer.render.IRenderView;
import xyz.doikki.videoplayer.render.TextureRenderView;
import xyz.doikki.videoplayer.util.PlayerUtils;

/**
 * 主要是设置16:9时候的播放位置，需要稍微靠上点
 */
public class DkVideoView extends VideoView {
    public DkVideoView(@NonNull Context context) {
        super(context);
    }

    public DkVideoView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public DkVideoView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public TextureRenderView getRanderView() {
        if (mRenderView instanceof TextureRenderView) {
            return (TextureRenderView) mRenderView;
        } else {
            return null;
        }
    }
}






























