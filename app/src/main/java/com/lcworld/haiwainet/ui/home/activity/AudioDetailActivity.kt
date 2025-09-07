package com.lcworld.haiwainet.ui.home.activity

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.drawable.BitmapDrawable
import android.graphics.drawable.ColorDrawable
import android.os.Handler
import android.text.TextUtils
import android.view.MotionEvent
import android.view.View
import android.view.WindowManager
import android.view.animation.AccelerateDecelerateInterpolator
import android.view.animation.AccelerateInterpolator
import android.widget.PopupWindow.OnDismissListener
import android.widget.Toast
import butterknife.ButterKnife
import butterknife.OnClick
import cn.jzvd.JZDataSource
import cn.jzvd.JZMediaSystem
import cn.jzvd.JZUtils
import cn.jzvd.Jzvd
import cn.jzvd.JzvdStd
import com.airbnb.lottie.LottieComposition
import com.alibaba.android.arouter.facade.annotation.Route
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions.bitmapTransform
import com.bumptech.glide.request.target.SimpleTarget
import com.bumptech.glide.request.transition.Transition
import com.lcworld.haiwainet.R
import com.lcworld.haiwainet.contant.Constants
import com.lcworld.haiwainet.framework.application.SoftApplication.getPlayService
import com.lcworld.haiwainet.framework.base.BaseActivity
import com.lcworld.haiwainet.framework.bean.LikeRequestBean
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper
import com.lcworld.haiwainet.framework.spfs.UserData
import com.lcworld.haiwainet.framework.util.AppUtils
import com.lcworld.haiwainet.framework.util.ScreenUtil
//import com.lcworld.haiwainet.framework.util.SensorsUtils
import com.lcworld.haiwainet.framework.util.StringUtil
import com.lcworld.haiwainet.framework.util.ToastUtil
import com.lcworld.haiwainet.framework.util.VideoUtil
import com.lcworld.haiwainet.framework.widget.dialog.SmallVideoCommentPop
import com.lcworld.haiwainet.framework.widget.itface.IitemClick
import com.lcworld.haiwainet.framework.widget.jzvd.ChangeUiListener
import com.lcworld.haiwainet.framework.widget.share.MoreShareDialog
import com.lcworld.haiwainet.framework.widget.video.AudioPopW
import com.lcworld.haiwainet.framework.widget.video.AudioSpeedPopW
import com.lcworld.haiwainet.receiver.MessageEvent
import com.lcworld.haiwainet.ui.main.audio.PlayService
import com.lcworld.haiwainet.ui.main.model.TestModel
import com.lcworld.haiwainet.ui.main.modelimpl.TestImpl
import com.lcworld.haiwainet.ui.main.presenter.TestPresenter
import com.lcworld.haiwainet.ui.main.view.TestView
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness
import com.lcworld.haiwainet.ui.nearby.listener.LikeListener
import com.lcworld.haiwainet.ui.utils.BlurTransformation
import com.lcworld.haiwainet.ui.utils.ConstantUtils
import com.lcworld.haiwainet.ui.utils.StatusBarUtil
import com.lcworld.haiwainet.ui.utils.TransitIntent
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean
import com.lcworld.haiwainet.ui.video.inteface.AttentionListener
import kotlinx.android.synthetic.main.activity_audio.img_bg
import kotlinx.android.synthetic.main.activity_audio.iv_before
import kotlinx.android.synthetic.main.activity_audio.iv_favorite
import kotlinx.android.synthetic.main.activity_audio.iv_img
import kotlinx.android.synthetic.main.activity_audio.iv_left_ten
import kotlinx.android.synthetic.main.activity_audio.iv_like
import kotlinx.android.synthetic.main.activity_audio.iv_next
import kotlinx.android.synthetic.main.activity_audio.iv_right_ten
import kotlinx.android.synthetic.main.activity_audio.iv_start_play
import kotlinx.android.synthetic.main.activity_audio.jzvd_audio
import kotlinx.android.synthetic.main.activity_audio.lin_audio_list
import kotlinx.android.synthetic.main.activity_audio.lin_audio_speed
import kotlinx.android.synthetic.main.activity_audio.lin_comment
import kotlinx.android.synthetic.main.activity_audio.lin_like
import kotlinx.android.synthetic.main.activity_audio.media_view
import kotlinx.android.synthetic.main.activity_audio.rl_top
import kotlinx.android.synthetic.main.activity_audio.tv_comment
import kotlinx.android.synthetic.main.activity_audio.tv_like
import kotlinx.android.synthetic.main.activity_audio.tv_speed
import kotlinx.android.synthetic.main.activity_audio.tv_title
import org.greenrobot.eventbus.EventBus
import org.greenrobot.eventbus.Subscribe
import org.greenrobot.eventbus.ThreadMode

@Route(path = ConstantUtils.ACTIVITY_HOME_AUDIODETAILSACTIVITY)
class AudioDetailActivity : BaseActivity<TestModel?, TestView?, TestPresenter?>(),
    TestView, ChangeUiListener {

    private var position: Int=0;
    private lateinit var mMediaHandler: Handler
    private var isfrom: Int? = 0              //0来自视频  1来自挂件
    private var isComplete: Boolean? = false
    private var ivOneRatio: Int? = 0
    private var audioSpeedPop: AudioSpeedPopW? = null
    private var audioPop: AudioPopW? = null
    private var baseSearchBean: BaseSearchBean? = null
    private var mJzDataSource: JZDataSource? = null
    private var mList: MutableList<BaseSearchBean>? = null
    private var moreShareDialog: MoreShareDialog? = null
    private var business: ContentServiceBusiness? = null

    companion object {
        @JvmField
        var EXTRA_BASESEARCHBEAN_LIST: String = "extra_baseSearchBean_list"
        @JvmField
        var EXTRA_BASESEARCHBEAN_POSITION: String = "extra_baseSearchBean_position"
    }

    override fun onCreate() {
        setContentView(R.layout.activity_audio)
        ButterKnife.bind(this)
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this)
        }
        if (intent != null) {
            val serializableExtra = intent.getSerializableExtra(EXTRA_BASESEARCHBEAN_LIST)
            position = intent.getIntExtra(EXTRA_BASESEARCHBEAN_POSITION,0)
            if (serializableExtra != null) {
                mList =
                    serializableExtra as MutableList<BaseSearchBean>
                isfrom = 0;
            } else {
                mList = SharedPrefHelper.getInstance(this).audioList
                isfrom = 1
            }
        } else {
            mList = SharedPrefHelper.getInstance(this).audioList
            isfrom = 1
        }

    }


    private fun setStatusBar() {

        val statusBarHeight = StatusBarUtil.getStatusBarHeight(this)
        rl_top.setPadding(0, statusBarHeight, 0, 0)
        window?.setFlags(
            WindowManager.LayoutParams.FLAG_HARDWARE_ACCELERATED,
            WindowManager.LayoutParams.FLAG_HARDWARE_ACCELERATED
        )
        mImmersionBar?.fitsSystemWindows(false)
            ?.statusBarColor(R.color.transparent)
            ?.statusBarDarkFont(false)
            ?.init()
    }

    override fun createModel(): TestModel? {
        return TestImpl()
    }

    override fun createPresenter(): TestPresenter? {
        return TestPresenter()
    }

    override fun initView() {
        setStatusBar()
        mMediaHandler = Handler()
        if (mList == null) return
        baseSearchBean = if (isfrom == 0) {
            mList?.get(position)
        } else {
            SharedPrefHelper.getInstance(this).audioBean
        }
        business = ContentServiceBusiness(this, this)
    }

    override fun dealLogicAfterInits() {
        setFont()
        setTouchListner()
        initSetting(true)
    }

    private fun setFont() {
        StringUtil.setTypeFaceBold(tv_title, this)
    }

    private fun initSetting(isOnCreat: Boolean) {
        if (baseSearchBean == null) {
            return
        }

        SharedPrefHelper.getInstance(this).setAudio(baseSearchBean, mList)
        /**
         * 高斯模糊切换白屏，以后解决吧
         */
        setImageView(baseSearchBean)

        initUI()

        jzvd_audio.setChangeUiListener(this)

        setVideo(isOnCreat, baseSearchBean)

        tv_title?.text = baseSearchBean?.title

        setUserTop(baseSearchBean)

        setSpeed()

        setComment(baseSearchBean)

        updateLikeView(baseSearchBean)

    }


    @OnClick(
        R.id.img_back,
        R.id.iv_start_play,
        R.id.iv_before,
        R.id.iv_next,
        R.id.iv_left_ten,
        R.id.iv_right_ten,
        R.id.lin_audio_list,
        R.id.lin_audio_speed,
        R.id.img_more,
        R.id.lin_like,
        R.id.lin_goto_video,
        R.id.lin_comment
    )
    public fun click(view: View?) {
        when (view?.id) {
            R.id.img_back -> finish()
            R.id.iv_start_play -> playOrPause()
            R.id.iv_before -> beforeAudio()
            R.id.iv_next -> nextAudio()
            R.id.iv_right_ten -> rightTen()
            R.id.iv_left_ten -> leftTen()
            R.id.lin_audio_list -> audioListPopWin()
            R.id.lin_audio_speed -> audioSpeedPopWind()
            R.id.img_more -> showMoreDialog(false)
            R.id.lin_like -> {
                if (AppUtils.isFastClickNoToast()) {
                    getLike()
                }
            }

            R.id.lin_goto_video -> gotoVideo()
            R.id.lin_comment -> getComment()
        }
    }


    /**
     * 点赞状态livedata
     */
    override fun onChanged(mBaseBean: MutableList<BaseSearchBean>?) {
        super.onChanged(mBaseBean)
        if (mBaseBean == null) return
        if (baseSearchBean == null) return
        for (mBean in mBaseBean) {
            if (StringUtil.setIntText(baseSearchBean?.id) == StringUtil.setIntText(mBean?.id)) {
                getIndexInfo()?.let { mList?.set(it, mBean) }
                baseSearchBean = mBean
                if (iv_favorite != null && !iv_favorite.isAnimating) {
                    updateLikeView(baseSearchBean)
                }
            }
        }
    }

    private fun setTouchListner() {
        iv_before.setOnTouchListener { _, event ->
            when (event!!.action) {
                MotionEvent.ACTION_DOWN -> {
                    iv_before.setImageResource(R.mipmap.audio_before_touch)
                    true
                }

                MotionEvent.ACTION_UP -> {
                    iv_before.setImageResource(R.mipmap.audio_before)
                    iv_before.performClick()
                    true
                }

                else -> false
            }
        }
        iv_next.setOnTouchListener { _, event ->
            when (event!!.action) {
                MotionEvent.ACTION_DOWN -> {
                    iv_next.setImageResource(R.mipmap.audio_next_touch)
                    true
                }

                MotionEvent.ACTION_UP -> {
                    iv_next.setImageResource(R.mipmap.audio_next)
                    iv_next.performClick()
                    true
                }

                else -> false
            }
        }
        iv_left_ten.setOnTouchListener { _, event ->
            when (event!!.action) {
                MotionEvent.ACTION_DOWN -> {
                    iv_left_ten.setImageResource(R.mipmap.audio_left_ten_touch)
                    true
                }

                MotionEvent.ACTION_UP -> {
                    iv_left_ten.setImageResource(R.mipmap.audio_left_ten)
                    iv_left_ten.performClick()
                    true
                }

                else -> false
            }
        }
        iv_right_ten.setOnTouchListener { _, event ->
            when (event!!.action) {
                MotionEvent.ACTION_DOWN -> {
                    iv_right_ten.setImageResource(R.mipmap.audio_right_ten_touch)
                    true
                }

                MotionEvent.ACTION_UP -> {
                    iv_right_ten.setImageResource(R.mipmap.audio_right_ten)
                    iv_right_ten.performClick()
                    true
                }

                else -> false
            }
        }

        iv_favorite.addAnimatorListener(object : AnimatorListenerAdapter() {
            override fun onAnimationStart(animation: Animator) {}
            override fun onAnimationEnd(animation: Animator) {
                updateLikeView(baseSearchBean)
            }
        })

    }

    private fun gotoVideo() {
        TransitIntent.intentVideoDetailActivity(baseSearchBean?.id, baseSearchBean?.contentType)
        finish()
    }

    private fun initUI() {
        if (mList == null || mList!!.isEmpty()) {
            return
        }
        val currentPosition = getIndexInfo()
        if (currentPosition != null && currentPosition <= 0) {
            iv_before.setImageResource(R.mipmap.audio_before_unclick)
            iv_before.isEnabled = false;
        } else {
            iv_before.setImageResource(R.mipmap.audio_before)
            iv_before.isEnabled = true;
        }

        if (currentPosition != null && currentPosition >= (mList!!.size - 1)) {
            iv_next.setImageResource(R.mipmap.audio_next_unclike)
            iv_next.isEnabled = false;
        } else {
            iv_next.setImageResource(R.mipmap.audio_next)
            iv_next.isEnabled = true
        }
    }

    private fun beforeAudio() {
        if (mList == null || mList!!.isEmpty()) {
            return
        }
        val currentPosition = getIndexInfo()
        if (currentPosition != null && currentPosition > 0) {
            baseSearchBean = mList?.get(currentPosition - 1)
            initSetting(false)
        }
    }

    private fun nextAudio() {
        if (mList == null || mList!!.isEmpty()) {
            return
        }
        var currentPosition = getIndexInfo()

        if (currentPosition != null && currentPosition < (mList!!.size - 1)) {
            baseSearchBean = mList?.get(currentPosition + 1)
            initSetting(false)
        }
    }


    private fun audioListPopWin() {
        audioPop = AudioPopW(this)
        audioPop?.setImageView(iv_img)
        audioPop!!.setData(mList, baseSearchBean)
        audioPop!!.show(lin_audio_list)
        audioPop!!.setOnItemClick(object : IitemClick {
            override fun onItemClick(obj: Any?) {
                if (obj is BaseSearchBean) {
                    baseSearchBean = obj as BaseSearchBean
                    initSetting(false)
                }
            }
        })

    }

    private fun showAnimatorUp() {
        if (iv_img == null) return
        var duration = 180L

        // 创建x轴缩放动画，从1.0f缩放到0.74f，并使用AccelerateDecelerateInterpolator插值器
        val scaleXAnimator: ObjectAnimator =
            ObjectAnimator.ofFloat<View>(iv_img, View.SCALE_X, 1.0f, 0.74f)
        scaleXAnimator.duration = duration
        scaleXAnimator.interpolator = AccelerateDecelerateInterpolator()

        // 创建y轴缩放动画，从1.0f缩放到0.74f，并使用AccelerateInterpolator插值器
        val scaleYAnimator: ObjectAnimator =
            ObjectAnimator.ofFloat<View>(iv_img, View.SCALE_Y, 1.0f, 0.74f)
        scaleYAnimator.duration = duration
        scaleYAnimator.interpolator = AccelerateInterpolator()
        // 将y轴的旋转点设置为视图的底部位置
        iv_img.pivotY = 0f
        iv_img.pivotX = (iv_img.width / 2).toFloat()

        // 创建向上平移动画，并使用AccelerateInterpolator插值器
        val translationYAnimator: ObjectAnimator =
            ObjectAnimator.ofFloat<View>(
                iv_img,
                View.TRANSLATION_Y,
                0f,
                -ScreenUtil.dip2px(this, 10f).toFloat()
            )
        translationYAnimator.duration = duration
        translationYAnimator.interpolator = AccelerateInterpolator()
        // 创建动画集合，将x轴和y轴的动画添加进去
        val animatorSet = AnimatorSet()
        animatorSet.playTogether(scaleXAnimator, scaleYAnimator, translationYAnimator)
        // 在动画结束后，更新 pivotX
        animatorSet.addListener(object : AnimatorListenerAdapter() {
            override fun onAnimationEnd(animation: Animator) {
                super.onAnimationEnd(animation)
                iv_img.pivotX = (iv_img.width / 2).toFloat()
            }
        })

        // 启动动画
        animatorSet.start()

    }

    private fun showAnimatorDown() {
        if (iv_img == null) return
        var duration = 180L
        // 创建x轴缩放动画，从1.0f缩放到0.5f，并使用AccelerateDecelerateInterpolator插值器
        val scaleXAnimator: ObjectAnimator =
            ObjectAnimator.ofFloat<View>(iv_img, View.SCALE_X, 0.74f, 1.0f)
        scaleXAnimator.duration = duration
        scaleXAnimator.interpolator = AccelerateDecelerateInterpolator()

        // 创建y轴缩放动画，从1.0f缩放到0.5f，并使用AccelerateInterpolator插值器
        val scaleYAnimator: ObjectAnimator =
            ObjectAnimator.ofFloat<View>(iv_img, View.SCALE_Y, 0.74f, 1.0f)
        scaleYAnimator.duration = duration
        scaleYAnimator.interpolator = AccelerateInterpolator()
        // 将y轴的旋转点设置为视图的底部位置
        iv_img.pivotY = 0f
        iv_img.pivotX = (iv_img.width / 2).toFloat()

        // 创建向上平移动画，并使用AccelerateInterpolator插值器
        val translationYAnimator: ObjectAnimator =
            ObjectAnimator.ofFloat<View>(
                iv_img,
                View.TRANSLATION_Y,
                -ScreenUtil.dip2px(this, 10f).toFloat(),
                0f
            )
        translationYAnimator.duration = duration
        translationYAnimator.interpolator = AccelerateInterpolator()
        // 创建动画集合，将x轴和y轴的动画添加进去
        val animatorSet = AnimatorSet()
        animatorSet.playTogether(scaleXAnimator, scaleYAnimator, translationYAnimator)
        // 启动动画
        animatorSet.start()

    }

    private fun setSpeed() {
        tv_speed.text = 1.0f.toString() + "X"
        if (audioSpeedPop != null) {
            audioSpeedPop?.initSpeed()
        }
    }


    private fun setImageView(baseSearchBean: BaseSearchBean?) {
        if (baseSearchBean?.cover != null && baseSearchBean.cover[0] != null) {
            val cover = baseSearchBean.cover[0]
            var ratio = 0
            if (baseSearchBean.video != null) {
                val videoBean = baseSearchBean.video
                val videoWidth = StringUtil.setIntText(videoBean[0]?.width).toInt()
                val videoHeight = StringUtil.setIntText(videoBean[0]?.height).toInt()
                if (videoWidth < videoHeight) {
                    ratio = 1
                }
            }
            if (ratio == 0) {
                if (ivOneRatio != 0) {
                    val layoutParams = iv_img.layoutParams
                    layoutParams.width =
                        ScreenUtil.getScreenWidth(this@AudioDetailActivity) - ScreenUtil.dip2px(
                            this,
                            32f
                        )
                    layoutParams.height = ScreenUtil.dip2px(this, 200f)
                    iv_img.layoutParams = layoutParams
                    ivOneRatio = 0
                }
            } else {
                if (ivOneRatio != 1) {
                    val layoutParams = iv_img.layoutParams
                    layoutParams.width = ScreenUtil.dip2px(this, 150f)
                    layoutParams.height = ScreenUtil.dip2px(this, 200f)
                    iv_img.layoutParams = layoutParams
                    ivOneRatio = 1
                }
            }


            Glide.with(this)
                .load(cover)
                .placeholder(ColorDrawable(Color.TRANSPARENT))
                .error(ColorDrawable(Color.TRANSPARENT))
                .into(iv_img)
            /**
             * 实现截取网络图片并使用Glide加载这部分图片实现高斯模糊背景
             * 截取是因为完整高斯模糊，切换时候会白屏
             */
            Glide.with(this)
                .asBitmap()
                .load(cover)
                .into(object : SimpleTarget<Bitmap?>() {
                    override fun onResourceReady(
                        resource: Bitmap,
                        transition: Transition<in Bitmap?>?,
                    ) {
                        // 在子线程中截取图片并进行高斯模糊处理
                        Thread {

                            // 截取图片
                            val x = resource.width / 4
                            val y = resource.height / 4
                            val width = resource.width / 4
                            val height = resource.height / 4
                            val croppedBitmap =
                                Bitmap.createBitmap(resource, x, y, width, height)

                            // 进行高斯模糊处理
                            var blurredBitmap: Bitmap? = null
                            try {
                                blurredBitmap = Glide.with(this@AudioDetailActivity)
                                    .asBitmap()
                                    .load(croppedBitmap)
                                    .apply(bitmapTransform(BlurTransformation(25, 10)))
                                    .submit()
                                    .get()
                            } catch (e: java.lang.Exception) {
                                e.printStackTrace()
                            }
                            // 将处理后的图片设置为背景
                            if (blurredBitmap != null) {
                                img_bg.post {
                                    img_bg.background = BitmapDrawable(
                                        resources,
                                        blurredBitmap
                                    )
                                }
                            }
                        }.start()
                    }
                })

        }

    }


    private fun audioSpeedPopWind() {

        if (audioSpeedPop == null) {
            audioSpeedPop = AudioSpeedPopW(this)
        }
        audioSpeedPop?.show(lin_audio_speed)
        audioSpeedPop?.setSpeedChangeListener(object : AudioSpeedPopW.SpeedChangeListener {
            override fun speedChange(speed: Float) {
                changeSpeed(speed)
            }
        })
    }

    /**
     * 改变播放倍速
     *
     * @param speed
     */
    private fun changeSpeed(speed: Float) {
        val `object` = arrayOf<Any>(speed)
        jzvd_audio?.mediaInterface?.setSpeed(speed)
        if (mJzDataSource!!.objects == null) {
            mJzDataSource!!.objects = `object`
        }
        mJzDataSource!!.objects[0] = `object`
        Toast.makeText(this, "正在以" + speed + "X倍速播放", Toast.LENGTH_SHORT).show()
        tv_speed.text = speed.toString() + "X"
    }

    private fun rightTen() {
        //总时间长度
        val duration: Long = jzvd_audio.duration
        //当前时间
        val currentPositionWhenPlaying: Long = jzvd_audio.currentPositionWhenPlaying
        //快进（10S）
        val fastForwardProgress = currentPositionWhenPlaying + 10 * 1000
        if (duration > fastForwardProgress) {
            jzvd_audio.mediaInterface.seekTo(fastForwardProgress)
        } else {
            jzvd_audio.mediaInterface.seekTo(duration)
        }
    }

    private fun leftTen() {
        //当前时间
        //当前时间
        val quickRetreatCurrentPositionWhenPlaying: Long = jzvd_audio.currentPositionWhenPlaying
        //快退（10S）
        val quickRetreatProgress = quickRetreatCurrentPositionWhenPlaying - 10 * 1000
        if (quickRetreatProgress > 0) {
            jzvd_audio.mediaInterface.seekTo(quickRetreatProgress)
        } else {
            jzvd_audio.mediaInterface.seekTo(0)
        }

    }

    private fun playOrPause() {
        if (mJzDataSource == null || mJzDataSource?.urlsMap!!.isEmpty() || mJzDataSource?.currentUrl == null) {
            Toast.makeText(
                this,
                resources.getString(cn.jzvd.R.string.no_url),
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        if (isComplete == true) {
            isComplete = false
            if (jzvd_audio.currentTimeTextView.text.toString() == jzvd_audio.totalTimeTextView.text.toString()) {
                nextAudio()
                return
            }
        }
        when (jzvd_audio.state) {
            Jzvd.STATE_NORMAL -> {
                if (!mJzDataSource?.currentUrl.toString()
                        .startsWith("file") && !mJzDataSource?.currentUrl.toString()
                        .startsWith("/") &&
                    !JZUtils.isWifiConnected(this) && !Jzvd.WIFI_TIP_DIALOG_SHOWED
                ) { //这个可以放到std中
                    jzvd_audio?.showWifiDialog()
                    return
                }
                jzvd_audio?.startVideo()
                iv_start_play.setImageResource(R.mipmap.audio_pause)
            }

            Jzvd.STATE_PLAYING -> {
                jzvd_audio?.mediaInterface?.pause()
                jzvd_audio?.onStatePause()
                iv_start_play.setImageResource(R.mipmap.audio_play)
            }

            Jzvd.STATE_PAUSE -> {
                jzvd_audio?.mediaInterface?.start()
                jzvd_audio?.onStatePlaying()
                iv_start_play.setImageResource(R.mipmap.audio_pause)
            }

            Jzvd.STATE_AUTO_COMPLETE -> {
                jzvd_audio?.startVideo()
                iv_start_play.setImageResource(R.mipmap.audio_pause)
            }
        }

    }


    private fun setVideo(isOnCreat: Boolean, baseSearchBean: BaseSearchBean?) {
        val videoBean = baseSearchBean?.video?.get(0)
        if (StringUtil.isNotNull(videoBean?.url) || StringUtil.isNotNull(videoBean?.audioUrl)) {
            mJzDataSource =
                JZDataSource(
                    VideoUtil.getAudioUrl(baseSearchBean),
                    StringUtil.setStrText(baseSearchBean?.title)
                )
            jzvd_audio?.setUp(mJzDataSource, JzvdStd.SCREEN_NORMAL, JZMediaSystem::class.java)
            jzvd_audio?.startVideo()
            iv_start_play.setImageResource(R.mipmap.audio_pause)

            if (isfrom == 1 && isOnCreat) {
                Handler().postDelayed({
                    jzvd_audio?.mediaInterface?.seekTo(getPlayService().currentPositionWhenPlaying)
                }, 500)

            }
        }
    }


    private fun updateLikeView(baseSearchBean: BaseSearchBean?) {
        if ((baseSearchBean?.upSwitch ?: "") == "0") {
            lin_like.visibility = View.INVISIBLE
        } else {
            lin_like.visibility = View.VISIBLE
        }
        if (!TextUtils.isEmpty(baseSearchBean?.getUpCount())) {
            if ("0" == baseSearchBean?.getUpCount()) {
                tv_like.text = "点赞"
            } else {
                tv_like.text = StringUtil.setWString(baseSearchBean?.getUpCount())
            }
        } else {
            tv_like.text = "点赞"
        }
        iv_like.visibility = View.VISIBLE
        iv_favorite.visibility = View.GONE

        if (baseSearchBean?.isUp == true) {
            iv_like.setImageResource(R.mipmap.audio_like)
            tv_like.setTextColor(Color.parseColor("#FF3E35"))
        } else {
            iv_like.setImageResource(R.mipmap.audio_unlike)
            tv_like.setTextColor(Color.parseColor("#8D8D8D"))
        }
    }


    private fun setComment(baseSearchBean: BaseSearchBean?) {
        val commentCount = StringUtil.setIntText(
            baseSearchBean?.getCommentCount()
        ).toInt()
        if (commentCount > 0) {
            tv_comment.text = StringUtil.setWString(commentCount)
        } else {
            tv_comment.text = "评论"
        }
    }

    /**
     * 设置评论数展示
     */
    private fun setComment() {
        setComment(baseSearchBean)
    }

    private fun setUserTop(bean: BaseSearchBean?) {
        setMediaView(bean)
        media_view.getAttentionView()?.setOnClickListener {
            if (UserData.getNowToken() != null) {
                requestAttention()
            } else {
                TransitIntent.intentLoginActivity(this, Constants.TYPE_VIDEO)
            }
        }
    }

    private fun setMediaView(bean: BaseSearchBean?) {
        media_view?.setMedia(bean)
        setAttention(baseSearchBean)
    }


    fun getIndexInfo(): Int {
        var position = 0
        if (baseSearchBean != null) {
            for (i in mList?.indices ?: return 0) {
                if (mList!![i].id == baseSearchBean!!.id) {
                    position = i
                    break
                }
            }
        }
        return position
    }

    private fun showMoreDialog(haveTop: Boolean) {
        if (baseSearchBean == null) return
        if (moreShareDialog == null) {
            moreShareDialog = MoreShareDialog(this)
        }
        val mShareList: MutableList<String> = ArrayList()
        mShareList.add(MoreShareDialog.COLLECT)
        mShareList.add(MoreShareDialog.COMMENT)
        if ((baseSearchBean?.upSwitch ?: "") != "0") {
            mShareList.add(MoreShareDialog.LIKE)
        }
        mShareList.add(MoreShareDialog.REPORT)
        mShareList.add(MoreShareDialog.SPEED)
        mShareList.add(MoreShareDialog.COPY_URL)
        moreShareDialog?.setShareVisible(mShareList)

        moreShareDialog?.setShareClickListener { shareWay ->
            when (shareWay) {
                MoreShareDialog.SPEED -> audioSpeedPopWind()
                MoreShareDialog.COLLECT -> collect()
                MoreShareDialog.COMMENT -> Handler().postDelayed({ getComment() }, 100)
                MoreShareDialog.LIKE -> if (AppUtils.isFastClickNoToast()) {
                    getLike()
                }
            }
        }
        moreShareDialog?.setShareContent(baseSearchBean, business)
        moreShareDialog?.show()
    }

    /**
     * 因为是连续点赞，所以不需要判断点赞状态展示动画
     */
    fun getLike() {
        if (baseSearchBean == null) return

        var up = 1

        iv_favorite.visibility = View.VISIBLE
        iv_like.visibility = View.GONE
        LottieComposition.Factory.fromFileSync(
            this,
            "ui_like.json"
        )?.let {
            iv_favorite?.setComposition(
                it
            )
        }
        iv_favorite.playAnimation()

        val likeOrCommentBean = LikeRequestBean.getInstance()
        likeOrCommentBean.channel_id = baseSearchBean?.channel //新鲜事没有频道id

        likeOrCommentBean.channel_name = baseSearchBean?.channelTitle
        likeOrCommentBean.content = baseSearchBean?.content
        likeOrCommentBean.category = baseSearchBean?.category //新鲜事没有关键词

        likeOrCommentBean.contentType = Constants.TYPE_VIDEO
        likeOrCommentBean.relationId = baseSearchBean?.id //文章id

        likeOrCommentBean.position = -1
        likeOrCommentBean.type = up
        likeOrCommentBean.likeType = "icon"
        likeOrCommentBean.relatedMediaId = baseSearchBean?.mediaId
        likeOrCommentBean.relatedMediaType = baseSearchBean?.mediaType
        likeOrCommentBean.relatedPgcId = baseSearchBean?.pgcId
        likeOrCommentBean.contentTitle = baseSearchBean?.title
        likeOrCommentBean.publishTime =
            StringUtil.setIntText(baseSearchBean?.createTimeStamp).toLong()
        likeOrCommentBean.mediaId = baseSearchBean?.mediaId
        likeOrCommentBean.mediaType = baseSearchBean?.mediaType
        likeOrCommentBean.pgcId = baseSearchBean?.pgcId
        likeOrCommentBean.mediaNam = baseSearchBean?.mediaName
        business?.like(likeOrCommentBean,
            LikeListener { type, _ ->

                var position = 0
                for (i in mList!!.indices) {
                    if (mList!![i].id.equals(baseSearchBean?.id)) {
                        position = i
                    }
                }
                baseSearchBean?.isUp = type != 0

                position?.let { mList?.set(it, baseSearchBean!!) }

                if (type == 1) {
                    baseSearchBean?.setUpCount(
                        (StringUtil.setIntText(baseSearchBean?.getUpCount())
                            .toInt() + 1).toString()
                    )
                } else {
                    baseSearchBean?.setUpCount(
                        (StringUtil.setIntText(baseSearchBean?.getUpCount())
                            .toInt() - 1).toString()
                    )
                }
                viewModel?.addItem(baseSearchBean)
            })
    }

    private fun getComment() {

        if (StringUtil.setStrText(baseSearchBean?.commentSwitch) == "0") {
            ToastUtil.showShort("当前内容不支持评论")
            return
        }
        if (baseSearchBean != null && business != null) {
            var smallVideoCommentPop = SmallVideoCommentPop(this, business, baseSearchBean)
            smallVideoCommentPop.show(lin_comment)

            showAnimatorUp()

            smallVideoCommentPop.setOnDismissListener(OnDismissListener {
                showAnimatorDown()
                setComment()
            })
        }

    }


    /**
     * 注释下，方便下次出现收藏状态没有变化时提醒
     * 这里经常出现{"code":200,"message":"请勿重复收藏！"} 这种返回值
     * 是因为后端状态不同步导致的，应该code不等于200，跟后端沟通，不好改
     */
    fun collect() {
        if (baseSearchBean == null) return
        business?.collect(
            StringUtil.setStrText(baseSearchBean?.id), Constants.TYPE_VIDEO,
            if (baseSearchBean?.isCollect == true) 0 else 1, { type ->
//                val shareBean = baseSearchBean?.createTimeStamp?.let {
//                    SensorsUtils.getFavoriteBean(
//                        type.toString(),
//                        it.toLong(),
//                        StringUtil.setStrText(baseSearchBean?.id),
//                        baseSearchBean?.title,
//                        baseSearchBean?.contentType,
//                        baseSearchBean?.channel,
//                        baseSearchBean?.channelTitle,
//                        baseSearchBean?.category,
//                        baseSearchBean?.mediaId,
//                        baseSearchBean?.pgcId,
//                        baseSearchBean?.mediaType,
//                        baseSearchBean?.mediaName
//                    )
//                }
//                SensorsUtils.favorite(shareBean)
                var position = getIndexInfo()
                baseSearchBean?.isCollect = type != 0
                position?.let { mList?.set(it, baseSearchBean!!) }
                viewModel.addItem(baseSearchBean)
            }, baseSearchBean?.mediaId, baseSearchBean?.mediaType, baseSearchBean?.pgcId


        )
    }

    fun requestAttention() {
        val followType = baseSearchBean!!.getFollowType()
        business!!.attention(
            baseSearchBean!!.mediaId,
            baseSearchBean!!.pgcId,
            followType,
            baseSearchBean!!.mediaType,
            0,
            AttentionListener { _, type ->
                baseSearchBean!!.setFollowType(type)
                EventBus.getDefault().post(
                    MessageEvent<Any?>(
                        MessageEvent.GUANZHU_SUCC,
                        StringUtil.setIntText(type).toInt(),
                        baseSearchBean
                    )
                )
                setAttention(baseSearchBean)
            })
    }

    fun setAttention(baseSearchBean: BaseSearchBean?) {
        if (baseSearchBean?.getFollowType() == null || "0" == baseSearchBean?.getFollowType() || "3" == baseSearchBean?.getFollowType()) {
            media_view.getAttentionView()?.setImageResource(R.mipmap.audio_unattation)
        } else {
            media_view.getAttentionView()?.setImageResource(R.mipmap.audio_attation)
        }
    }

    override fun dismiss() {
    }

    override fun show() {
    }

    /**
     * 这个里面放置播放大图标的变化，防止音频播放完成再次拖回来的时候，播放图标不再变化
     */
    override fun startPlay() {
        if (isComplete == true) {
            isComplete = false
            if (jzvd_audio.currentTimeTextView.text.toString() != jzvd_audio.totalTimeTextView.text.toString()) {
                iv_start_play?.setImageResource(R.mipmap.audio_pause)
            }
        }
    }

    override fun onPlayPause() {

    }

    /**
     * 为防止评论等弹窗忽然被dismiss，所以不再自动播放下一首
     */
    override fun complete() {
        iv_start_play.setImageResource(R.mipmap.audio_play)
        isComplete = true;
//        if ((mList?.indexOf(baseSearchBean!!)) == (mList!!.size - 1)) {
//            jzvd_audio?.startVideo()
//        } else {
//            nextAudio()
//        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public fun onMessage(event: MessageEvent<*>?) {
        if (event != null) {
            when (event.code) {
                MessageEvent.GUANZHU_SUCC -> {
                    baseSearchBean = StringUtil.getMessageEventGuanzhuDetail(event, baseSearchBean)
                    setMediaView(baseSearchBean)
                }
            }
        }
    }

    override fun onBackPressed() {
        if (Jzvd.backPress()) {
            return
        }
        super.onBackPressed()
    }


    override fun onResume() {
        super.onResume()
        //使用goOnPlayOnResume的话，无法自动开始播放
        jzvd_audio?.startVideo()
        iv_start_play.setImageResource(R.mipmap.audio_pause)

    }

    override fun onPause() {
        super.onPause()
        audioWidowPlay()
        try {
            Jzvd.goOnPlayOnPause()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun audioWidowPlay() {
        /**
         * 挂件
         */
        PlayService.updateAppAudioBean(baseSearchBean)
        SharedPrefHelper.getInstance(this).saveIsShowPlayControl(true)
        getPlayService().play(baseSearchBean)
        getPlayService().seekToInAdvance(jzvd_audio.currentPositionWhenPlaying)
    }

    override fun onDestroy() {
        super.onDestroy()
        try {
            Jzvd.releaseAllVideos()
        } catch (e: Exception) {
            e.printStackTrace()
        }
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this)
        }
    }
}