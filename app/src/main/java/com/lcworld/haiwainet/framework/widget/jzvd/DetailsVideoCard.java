package com.lcworld.haiwainet.framework.widget.jzvd;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;

import com.lcworld.haiwainet.R;

import cn.jzvd.Jzvd;

public class DetailsVideoCard extends DetailsVideo {
    public DetailsVideoCard(Context context) {
        super(context);
    }

    public DetailsVideoCard(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override
    public int getLayoutId() {
        return R.layout.jz_video_layout_standard_card;
    }

    @Override
    public void updateStartImage() {
        if (state == STATE_PLAYING) {
            startButton.setVisibility(VISIBLE);
            startButton.setImageResource(R.drawable.jz_click_selector_card);
        } else if (state == STATE_ERROR) {
        } else if (state == STATE_AUTO_COMPLETE) {
            startButton.setVisibility(VISIBLE);
            startButton.setImageResource(R.drawable.jz_click_play_selector_card);
        } else {
            startButton.setImageResource(R.drawable.jz_click_play_selector_card);
        }
    }

}
