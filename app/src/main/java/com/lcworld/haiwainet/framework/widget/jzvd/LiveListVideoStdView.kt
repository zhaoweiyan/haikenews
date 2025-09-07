package com.lcworld.haiwainet.framework.widget.jzvd

import android.content.Context
import android.util.AttributeSet
import cn.jzvd.R

class LiveListVideoStdView(context: Context?, attrs: AttributeSet?) :
    ListVideoStdView(context, attrs) {


    init {

    }

    override fun setAllControlsVisiblity(
        topCon: Int,
        bottomCon: Int,
        startBtn: Int,
        loadingPro: Int,
        posterImg: Int,
        bottomPro: Int,
        retryLayout: Int
    ) {

        topContainer.visibility=topCon;
        bottomContainer.visibility = bottomCon;
        startButton.visibility = GONE;
        loadingProgressBar.visibility = GONE;
        posterImageView.visibility = posterImg;
        bottomProgressBar.visibility = VISIBLE;
        mRetryLayout.visibility = retryLayout;
        fullscreenButton.visibility=GONE;
    }

    override fun updateStartImage() {
        when (state) {
            STATE_PLAYING -> {
                startButton.visibility = INVISIBLE;
                startButton.setImageResource(com.lcworld.haiwainet.R.drawable.jz_click_selector)
                replayTextView.visibility = INVISIBLE;
            }
            STATE_ERROR -> {
                startButton.visibility = INVISIBLE;
                replayTextView.visibility = INVISIBLE;
            }
            STATE_AUTO_COMPLETE -> {
                startButton.visibility = INVISIBLE
                startButton.setImageResource(R.drawable.jz_click_replay_selector)
                replayTextView.visibility = INVISIBLE;
            }
            STATE_PAUSE -> {
                startButton.setImageResource(R.drawable.jz_click_play_selector)
                startButton.visibility = INVISIBLE;
                replayTextView.visibility = INVISIBLE;
            }
        }
    }
}