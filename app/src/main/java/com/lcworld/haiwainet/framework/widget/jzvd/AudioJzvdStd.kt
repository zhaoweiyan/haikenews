package com.lcworld.haiwainet.framework.widget.jzvd

import android.content.Context
import android.util.AttributeSet
import android.widget.SeekBar
import cn.jzvd.JZUtils
import com.lcworld.haiwainet.R

class AudioJzvdStd(context: Context?, attrs: AttributeSet?) : CustomerVideoJzvdStd(context, attrs) {

    override fun getLayoutId(): Int {
        return R.layout.jz_audio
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
        topContainer.visibility = GONE
        bottomContainer.visibility = VISIBLE
        startButton.visibility = GONE
        loadingProgressBar.visibility = GONE
        posterImageView.visibility = GONE
        bottomProgressBar.visibility = GONE
        mRetryLayout.visibility = GONE
        fullscreenButton.visibility = GONE;
    }

    override fun dissmissControlView() {
        if (state != STATE_NORMAL && state != STATE_ERROR && state != STATE_AUTO_COMPLETE) {
            post {
                bottomContainer.visibility = VISIBLE
                topContainer.visibility = GONE
                startButton.visibility = GONE
                bottomProgressBar.visibility = GONE
            }
        }

    }

    override fun onProgress(progress: Int, position: Long, duration: Long) {
        mCurrentPosition = position
        if (!mTouchingProgressBar) {
            if (seekToManulPosition != -1) {
                seekToManulPosition = if (seekToManulPosition > progress) {
                    return
                } else {
                    -1 //这个关键帧有没有必要做
                }
            } else {
                progressBar.progress = progress
            }
        }
        if (position != 0L) currentTimeTextView.text = JZUtils.stringForTime(position)
        if (duration != 0L) totalTimeTextView.text = JZUtils.stringForTime(duration)
    }

    /**
     * 音频要求播放完就停止在当前页面和状态，所以将onCompletion这个父类里面的所有释放的操作不再释放，解决了完成时进度条拖动不再有用等问题
     *
     * 播放状态 STATE_AUTO_COMPLETE不再起作用
     */
    override fun onCompletion() {
        onStateAutoComplete()
    }
    override fun onStateAutoComplete() {
//        super.onStateAutoComplete()
        if (changeUiListener != null) {
            changeUiListener!!.show()
        }
        if (changeUiListener != null) {
            changeUiListener!!.complete()
        }
    }


    private var changeUiListener: ChangeUiListener? = null

    fun setChangeUiListener(changeUiListener: ChangeUiListener?) {
        this.changeUiListener = changeUiListener
    }

    /**
     * 这个里面放置播放大图标的变化，防止音频播放完成再次拖回来的时候，播放图标不再变化
     */
    override fun onStopTrackingTouch(seekBar: SeekBar?) {
        super.onStopTrackingTouch(seekBar)
        changeUiListener?.startPlay()
    }
}