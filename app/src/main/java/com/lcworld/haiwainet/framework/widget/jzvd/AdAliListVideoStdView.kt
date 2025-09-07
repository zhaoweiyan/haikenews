package com.lcworld.haiwainet.framework.widget.jzvd

import android.content.Context
import android.media.AudioManager
import android.util.AttributeSet
import android.view.WindowManager
import cn.jzvd.JZUtils
import com.lcworld.haiwainet.R
import com.lcworld.haiwainet.ali.AdContentBean
import com.lcworld.haiwainet.contant.Constants
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdBean
import com.lcworld.haiwainet.ui.home.holder.RecommendAdAliHolder
import com.lcworld.haiwainet.ui.home.holder.RecommendAdHolder

class AdAliListVideoStdView(context: Context?, attrs: AttributeSet?) :
    ListVideoStdView(context, attrs) {

    private lateinit var adBean: AdContentBean
    private lateinit var recommendAdHolder: RecommendAdAliHolder

    override fun clickPoster() {
        recommendAdHolder.jumpToAd()
    }
    //    override fun getLayoutId(): Int {
//        return R.layout.jz_video_layout_ad
//    }
    fun setClick(recommendAdAliHolder: RecommendAdAliHolder, adBean: AdContentBean) {
        this.recommendAdHolder=recommendAdAliHolder;
        this.adBean=adBean;
    }
    override fun getLayoutId(): Int {
        return R.layout.jz_video_layout_ad
    }
    /**
     * 重写reset，将缓存时间设置为1000ms。应该是管用的
     */
    override fun reset() {
        if (state == STATE_PLAYING || state == STATE_PAUSE) {
            val position = currentPositionWhenPlaying
            JZChildUtils.saveProgress(context, jzDataSource.currentUrl, position)
        }
        cancelProgressTimer()
        dismissBrightnessDialog()
        dismissProgressDialog()
        dismissVolumeDialog()
        onStateNormal()
        textureViewContainer.removeAllViews()

        val mAudioManager =
            applicationContext.getSystemService(Context.AUDIO_SERVICE) as AudioManager
        mAudioManager.abandonAudioFocus(onAudioFocusChangeListener)
        JZUtils.scanForActivity(context).window.clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        if (mediaInterface != null) mediaInterface.release()
    }
    override fun clickSurfaceContainer() {
        recommendAdHolder.jumpToAd()
    }

    override fun setAllControlsVisiblity(
        topCon: Int,
        bottomCon: Int,
        startBtn: Int,
        loadingPro: Int,
        posterImg: Int,
        bottomPro: Int,
        retryLayout: Int,
    ) {

        topContainer.visibility = GONE;
        bottomContainer.visibility = GONE;
        startButton.visibility = GONE;
        loadingProgressBar.visibility = GONE;
        posterImageView.visibility = posterImg;
        bottomProgressBar.visibility = GONE;
        mRetryLayout.visibility = GONE;
        fullscreenButton.visibility = GONE;
    }

    override fun dissmissControlView() {
        bottomContainer.visibility = GONE
        topContainer.visibility = GONE
        startButton.visibility = GONE
        bottomProgressBar.visibility = GONE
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