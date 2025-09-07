package com.lcworld.haiwainet.framework.widget.jzvd;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.manager.VideoEventManager;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;

import cn.jzvd.JZDataSource;
import cn.jzvd.Jzvd;
import cn.jzvd.JzvdStd;

public class CustomerVideoJzvdStd extends JzvdStd {
    protected   Context mContext;
    private int radius;
    private int leftTopRadius;
    private int rightTopRadius;
    private int rightBottomRadius;
    private int leftBottomRadius;

    public CustomerVideoJzvdStd(Context context) {
        super(context);
        mContext=context;
    }

    public CustomerVideoJzvdStd(Context context, AttributeSet attrs) {
        super(context, attrs);
        initAttrs(context, attrs);
        mContext=context;
    }

    @Override
    public void init(Context context) {
        super.init(context);
        mContext=context;
        StringUtil.setTypeFaceBold(titleTextView, context);
        Jzvd.setVideoImageDisplayType(Jzvd.VIDEO_IMAGE_DISPLAY_TYPE_ADAPTER);
    }

    void initAttrs(Context context, AttributeSet attrs) {
        TypedArray a = context.obtainStyledAttributes(attrs, R.styleable.JzvdStdRound);
        radius = a.getDimensionPixelSize(R.styleable.JzvdStdRound_radius, 0);
        leftTopRadius = a.getDimensionPixelSize(R.styleable.JzvdStdRound_left_top_radius, 0);
        rightTopRadius = a.getDimensionPixelSize(R.styleable.JzvdStdRound_right_top_radius, 0);
        rightBottomRadius = a.getDimensionPixelSize(R.styleable.JzvdStdRound_right_bottom_radius, 0);
        leftBottomRadius = a.getDimensionPixelSize(R.styleable.JzvdStdRound_left_bottom_radius, 0);
    }

    @Override
    public int getLayoutId() {
        return R.layout.jz_video_layout_standard;
    }

    @Override
    public void updateStartImage() {
        super.updateStartImage();
        if (state == STATE_PLAYING) {
            startButton.setImageResource(R.mipmap.video_stop_btn);
        } else if (state == STATE_PAUSE) {
            startButton.setImageResource(R.mipmap.video_play_btn);
        }
    }

    public void setRadius(int radius) {
        this.radius = radius;
        invalidate();
    }

    public void setLeftTopRadius(int leftTopRadius) {
        this.leftTopRadius = leftTopRadius;
        invalidate();
    }


    public void setRightTopRadius(int rightTopRadius) {
        this.rightTopRadius = rightTopRadius;
        invalidate();
    }


    public void setRightBottomRadius(int rightBottomRadius) {
        this.rightBottomRadius = rightBottomRadius;
        invalidate();
    }

    public void setLeftBottomRadius(int leftBottomRadius) {
        this.leftBottomRadius = leftBottomRadius;
        invalidate();
    }

    public void setPlayVisible(int isPlay) {
        startButton.setVisibility(isPlay);
    }

    @Override
    public void changeUiToComplete() {
        super.changeUiToComplete();
        replayTextView.setVisibility(INVISIBLE);
    }

    @Override
    public void setScreenNormal() {
        super.setScreenNormal();
        fullscreenButton.setImageResource(R.mipmap.full_screen_icon);
    }


    @Override
    public void setScreenFullscreen() {
        super.setScreenFullscreen();
        fullscreenButton.setImageResource(R.mipmap.exit_full);
        changeStartButtonSize((int)mContext.getResources().getDimension(R.dimen.dp50));
    }

    @Override
    public void setUp(JZDataSource jzDataSource, int screen) {
        super.setUp(jzDataSource, screen);
        if (screen == SCREEN_FULLSCREEN) {
            fullscreenButton.setImageResource(R.mipmap.exit_full);
        } else if (screen == SCREEN_NORMAL) {
            fullscreenButton.setImageResource(R.mipmap.full_screen_icon);
        }
    }

    @Override
    public void startVideo() {
        super.startVideo();
    }


    @Override
    protected void dispatchDraw(Canvas canvas) {
        Path path = new Path();
        if (radius > 0) {
            path.addRoundRect(new RectF(0, 0, getMeasuredWidth(), getMeasuredHeight()),
                    radius, radius, Path.Direction.CW);
        } else {
            path.addRoundRect(new RectF(0, 0, getMeasuredWidth(), getMeasuredHeight()),
                    new float[]{leftTopRadius, leftTopRadius, rightTopRadius, rightTopRadius,
                            rightBottomRadius, rightBottomRadius, leftBottomRadius, leftBottomRadius},
                    Path.Direction.CW);
            canvas.setDrawFilter(new PaintFlagsDrawFilter(0,
                    Paint.ANTI_ALIAS_FLAG | Paint.FILTER_BITMAP_FLAG));
        }
        canvas.clipPath(path);
        super.dispatchDraw(canvas);
    }

    @Override
    public void clickBack() {
        super.clickBack();
    }
}
