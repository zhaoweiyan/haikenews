package com.lcworld.haiwainet.ui.circle.activitiy

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.content.Context
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import butterknife.OnClick
import cn.jzvd.Jzvd
import com.alibaba.android.arouter.facade.annotation.Route
import com.aliyun.apsara.alivclittlevideo.constants.LittleVideoParamConfig
import com.aliyun.svideo.common.utils.ToastUtils
import com.aliyun.svideo.recorder.activity.AlivcSvideoRecordActivity
import com.aliyun.svideo.recorder.bean.AlivcRecordInputParam
import com.flyco.tablayout.listener.OnTabSelectListener
import com.google.android.material.appbar.AppBarLayout
import com.lcworld.haiwainet.R
import com.lcworld.haiwainet.contant.Constants
import com.lcworld.haiwainet.event.LikeCircleEvent
import com.lcworld.haiwainet.framework.adapter.MyFragmentStatePagerAdapter
import com.lcworld.haiwainet.framework.application.SoftApplication
import com.lcworld.haiwainet.framework.application.SoftApplication.getPlayService
import com.lcworld.haiwainet.framework.base.BaseActivity
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper
import com.lcworld.haiwainet.framework.spfs.UserData
import com.lcworld.haiwainet.framework.util.DensityUtils
import com.lcworld.haiwainet.framework.util.GlideCacheUtil
import com.lcworld.haiwainet.framework.util.GlideUtil
import com.lcworld.haiwainet.framework.util.ImageUtils
import com.lcworld.haiwainet.framework.util.SensorsUtils
import com.lcworld.haiwainet.framework.util.StringUtil
import com.lcworld.haiwainet.framework.widget.CircleImageView
import com.lcworld.haiwainet.framework.widget.dialog.PublishDailog
import com.lcworld.haiwainet.framework.widget.dialog.PublishNoticeDialog
import com.lcworld.haiwainet.framework.widget.share.MoreShareDialog
import com.lcworld.haiwainet.receiver.MessageEvent
import com.lcworld.haiwainet.ui.circle.bean.AttentionCircleBean
import com.lcworld.haiwainet.ui.circle.bean.BannerBean
import com.lcworld.haiwainet.ui.circle.bean.CircleBean
import com.lcworld.haiwainet.ui.circle.fragment.CommonFragment
import com.lcworld.haiwainet.ui.circle.model.CircleDetailImpl
import com.lcworld.haiwainet.ui.circle.model.CircleDetailModel
import com.lcworld.haiwainet.ui.circle.presenter.CircleDetailPresenter
import com.lcworld.haiwainet.ui.circle.view.CircleDetailView
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdBean
import com.lcworld.haiwainet.ui.huodong.widget.CommonDialog
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness
import com.lcworld.haiwainet.ui.utils.ClockInAnimator
import com.lcworld.haiwainet.ui.utils.ConstantUtils
import com.lcworld.haiwainet.ui.utils.TransitIntent
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean
import com.youth.banner.BannerConfig
import com.youth.banner.loader.ImageLoaderInterface
import kotlinx.android.synthetic.main.activity_circle_detail.*
import org.greenrobot.eventbus.EventBus
import org.greenrobot.eventbus.Subscribe
import org.greenrobot.eventbus.ThreadMode


@Route(path = ConstantUtils.ACTIVITY_CIRCLE_DETAIL)
class CircleDetailActivity :
    BaseActivity<CircleDetailModel, CircleDetailView, CircleDetailPresenter>(),
    CircleDetailView,
    AppBarLayout.OnOffsetChangedListener {

    private var commonFragment1: CommonFragment? = null
    private var commonFragment2: CommonFragment? = null
    private var commonFragment3: CommonFragment? = null
    private var moreShareDialog: MoreShareDialog? = null
    private var currentView: View? = null
    private var clockInAnimator: ClockInAnimator? = null
    private var circleBean: CircleBean? = null
    private var circleId: String? = null
    private var isStart = false
    private var business: ContentServiceBusiness? = null

    companion object {
        @kotlin.jvm.JvmField
        var CIRCLE_ID: String? = "circleId"
    }

    override fun onCreate() {
        setContentView(R.layout.activity_circle_detail)
    }

    override fun createPresenter(): CircleDetailPresenter {
        return CircleDetailPresenter()
    }

    override fun createModel(): CircleDetailModel {
        return CircleDetailImpl()
    }

    override fun initView() {
        showMusicControl()
        EventBus.getDefault().register(this)
        StringUtil.setTypeFaceBold(tv_name, this)
        StringUtil.setTypeFaceBold(tv_name_top, this)
        getPre()
        setStatusbar()
        initLisnter()
        initViewPager()
        publishNotice()
        business = ContentServiceBusiness(this, this)
        //打卡动画
        clockInAnimator = ClockInAnimator(this)
        clockInAnimator?.attach2Window()

        publish_lottie.addAnimatorListener(object : AnimatorListenerAdapter() {
            override fun onAnimationEnd(animation: Animator) {
                super.onAnimationEnd(animation)
                lin_injoin.visibility = View.VISIBLE
                rl_progress.visibility = View.GONE
                lin_injoin.isEnabled = true
            }
        })


    }


    override fun dealLogicAfterInits() {
        getPresenter().getCircleDetail(circleId)
        when (viewpage?.currentItem) {
            0 -> {
                commonFragment1?.refreshData()
            }

            1 -> {
                commonFragment2?.refreshData()
            }

            2 -> {
                commonFragment3?.refreshData()
            }
        }
    }

    private fun getPre() {

        val bundle = intent.extras
        if (bundle?.getString(CIRCLE_ID) != null) {
            circleId = bundle?.getString(CIRCLE_ID)
        }
    }

    private fun setStatusbar() {
        mImmersionBar.fitsSystemWindows(false).statusBarColor(R.color.transparent)
            .statusBarDarkFont(false).init()
    }

    private fun initLisnter() {
        appbar.addOnOffsetChangedListener(this)
    }

    private fun initViewPager() {
        if (circleId == null) return
        slid_tab?.setIndicatorMargin(0f, 40f, 0f, 0f)
        slid_tab?.setImgIndicator(R.mipmap.indicator)
        val fragments = ArrayList<Fragment>()
        commonFragment1 =
            circleId?.let {
                CommonFragment.newInstance(this, it, CommonFragment.ISAll)
            }
        commonFragment2 =
            circleId?.let { CommonFragment.newInstance(this, it, CommonFragment.ISNew) }
        commonFragment3 =
            circleId?.let { CommonFragment.newInstance(this, it, CommonFragment.ISHOT) }

        if (commonFragment1 != null) {
            commonFragment1?.let { fragments.add(it) }
        }
        if (commonFragment2 != null) {
            commonFragment2?.let { fragments.add(it) }
        }
        if (commonFragment3 != null) {
            commonFragment3?.let { fragments.add(it) }
        }

        val titles = arrayOfNulls<String>(3)
        titles[0] = "全部"
        titles[1] = "最新 "
        titles[2] = "最热 "
        var haikeViewPager = MyFragmentStatePagerAdapter(this, fragments, supportFragmentManager)
        viewpage.offscreenPageLimit = 1
        viewpage.adapter = haikeViewPager
        haikeViewPager.setTitles(titles)
        slid_tab.setViewPager(viewpage)
        viewpage.currentItem = 0

        slid_tab.setOnTabSelectListener(object : OnTabSelectListener {

            override fun onTabSelect(position: Int) {
                if (fragments != null && fragments[position] != null && fragments[position] is CommonFragment) {
                    (fragments[position] as CommonFragment).refreshData()
                }

            }

            override fun onTabReselect(position: Int) {
                if (fragments != null && fragments[position] != null && fragments[position] is CommonFragment) {
                    (fragments[position] as CommonFragment).refreshData()
                }
            }
        })
    }

    /**
     *
     * 使用eventBus
     * 海友圈列表接收
     *  @Subscribe
     *     fun eventMessage(event: JoinCircleEvent) {
     *         if (mAllCircleList == null || mAllCircleList.size <= 0) {
     *             return
     *         }
     *         for (i in mAllCircleList.indices) {
     *             val circleBean = mAllCircleList[i]
     *             if (event != null && event.circleId == circleBean.id) {
     *                 circleBean.clockIn = circleBean.clockIn +1
     *                 circleAdapter?.notifyItemChanged(i)
     *             }
     *         }
     *
     *     }
     *     点击喜欢卡片后的数据
     */
    private fun toLikeCircle() {
        if (circleBean == null) return
        business?.collect(
            StringUtil.setStrText(circleBean?.id), Constants.TYPE_CIRCLE,
            if (circleBean!!.isLike == 0) 1 else 0, { type ->

                val refreshCircleBean = StringUtil.refreshCircleBean(circleBean, type)

                refreshCircleBean?.let { setLike(it) }
                EventBus.getDefault().post(
                    LikeCircleEvent(
                        circleBean?.id,
                        circleBean!!.isLike
                    )
                )
            }, circleBean?.mediaId, circleBean?.mediaType, circleBean?.pgcId


        )
    }

    private fun publishNotice() {
        if (SharedPrefHelper.getInstance(this).firstInCircle) {
            var publishNoticeDialog = PublishNoticeDialog(this)
            publishNoticeDialog.show()
            publishNoticeDialog.setAnimal()
            Handler().postDelayed(
                Runnable {
                    try {
                        if (publishNoticeDialog.isShowing) {
                            publishNoticeDialog.dismiss()
                            publishNoticeDialog.cancleAnimal()
                        }
                        SharedPrefHelper.getInstance(this).saveFirstInCircle()
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }


                },
                5000
            )
        }

    }

    private fun intoBigImage() {
        val images = ArrayList<String>()
        circleBean?.cover?.let { images.add(it) }
        TransitIntent.intentScaleImageDetailAty(this, images, 0)
    }

    private fun shareCircle() {
        if (moreShareDialog == null) {
            moreShareDialog = MoreShareDialog(this)
        }
        moreShareDialog?.setOnlyTop(true)
        val mShareList = mutableListOf<String>()
        mShareList.add(MoreShareDialog.REQUEST_DATA)
        mShareList.add(MoreShareDialog.COPY_URL)
        moreShareDialog?.setShareVisible(mShareList)

        val baseSearchBean = BaseSearchBean()
        baseSearchBean.id = circleBean?.id
        baseSearchBean.title = circleBean?.circleName
        val cover: MutableList<String> = ArrayList()
        circleBean?.cover?.let { cover.add(it) }
        baseSearchBean.cover = cover
        baseSearchBean.summary = circleBean!!.brief
        baseSearchBean.setShareUrl(circleBean!!.shareUrl)
        baseSearchBean.contentType = Constants.TYPE_CIRCLE
        moreShareDialog?.setShareContent(baseSearchBean, null)
        moreShareDialog?.setShareClickListener { shareWay ->
            if (shareWay == MoreShareDialog.REQUEST_DATA) {
                dealLogicAfterInits()
            }
        }

        moreShareDialog?.show()
    }

    private fun joinCircle(view: View) {
        if (UserData.getUserInfo() == null) {
            TransitIntent.intentLoginActivity(this, null)
            return
        }
        currentView = view
        circleBean?.let { getPresenter().joinCircle(it.id, "0") }

    }

    private fun circleBrief() {
        if (circleBean == null) return
        CommonDialog.Builder(this)
            .setTitle("简介")
            .setSubTitle(StringUtil.setStrText(circleBean?.brief))
            .setLeftBtnText("确认").builder().show()
    }

    private fun circleNotice() {
        if (circleBean == null) return
        CommonDialog.Builder(this)
            .setTitle("公告")
            .setSubTitle(StringUtil.setStrText(circleBean?.notice))
            .setLeftBtnText("确认").builder().show()
    }

    @OnClick(
        R.id.iv_back,
        R.id.iv_share,

        R.id.iv_status_top,
        R.id.tv_status,
        R.id.tv_content,
        R.id.lin_notice,
        R.id.iv_publish_top,
        R.id.lin_injoin,
        R.id.iv_avatar,
        R.id.iv_is_like
    )
    fun click(view: View) {
        when (view.id) {
            R.id.iv_back -> finish()
            R.id.iv_share -> shareCircle()
            R.id.tv_status, R.id.iv_status_top -> joinCircle(view)
            R.id.tv_content -> circleBrief()
            R.id.lin_notice -> circleNotice()
            R.id.iv_publish_top, R.id.lin_injoin -> intoRecord()
            R.id.iv_avatar -> intoBigImage()
            R.id.iv_is_like -> toLikeCircle()
        }
    }


    private fun intoRecord() {
//        SensorsUtils.tabClick("+")
        if (UserData.getNowToken() != null) {
            val dialog =
                PublishDailog(this, R.style.dialog_style, object : PublishDailog.MyCallBack {
                    override fun novelty() {
                        intentFresh()
                    }

                    override fun huodong() {}
                    override fun video() {
                        intentVideo()
                    }

                    override fun dismiss() {}
                })
            dialog.show()
            dialog.setActivityIsVisible(false)
        } else {
            TransitIntent.intentLoginActivity(this, null)
        }
    }

    /**
     * CNAME
     * 跳转发布新鲜事
     */
    private fun intentFresh() {
        if (getPlayService() != null && getPlayService().isPlaying()) {
            getPlayService().pause()
        }
        val bundle = Bundle()
        bundle.putString("type", "0")
        if (circleBean != null) {
            bundle.putSerializable("circleBean", circleBean)
        }
        TransitIntent.intentRefreshActivity(this, bundle)
    }

    /**
     * 跳转发布小视频
     */
    private fun intentVideo() {
        if (getPlayService() != null && getPlayService().isPlaying()) {
            getPlayService().pause()
        }
        // 打开视频录制,短视频sdk，暂时只支持api 18以上的版本
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR2) {
            jumpToRecorder()
        } else {
            ToastUtils.show(this, "手机版本过低，暂不支持录制")
        }
    }

    /**
     * 跳转到视频录制界面, 不经过视频参数设置, 参数取默认值
     * 在[LittleVideoParamConfig.Recorder]
     * 中进行配置
     */
    private fun jumpToRecorder() {
        val recordInputParam = AlivcRecordInputParam.Builder()
            .setResolutionMode(LittleVideoParamConfig.Recorder.RESOLUTION_MODE)
            .setRatioMode(LittleVideoParamConfig.Recorder.RATIO_MODE)
            .setMaxDuration(LittleVideoParamConfig.Recorder.MAX_DURATION)
            .setMinDuration(LittleVideoParamConfig.Recorder.MIN_DURATION)
            .setVideoQuality(LittleVideoParamConfig.Recorder.VIDEO_QUALITY)
            .setGop(LittleVideoParamConfig.Recorder.GOP)
            .setVideoCodec(LittleVideoParamConfig.Recorder.VIDEO_CODEC)
            .build()
        UserData.setCircleBean(circleBean)
        AlivcSvideoRecordActivity.startRecord(this, recordInputParam)
        overridePendingTransition(R.anim.bottom_open, R.anim.bottom_open_in)
    }

    override fun getCircleDetailSucc(circleBean: CircleBean?) {
        if (circleBean != null) {
            this.circleBean = circleBean
            GlideUtil.showImage(circleBean.background, iv_bg)
            GlideUtil.showImage(circleBean.cover, iv_avatar)
            val circleName = StringUtil.setStrText(circleBean.circleName);

            tv_name.text = circleName
            if (circleName.length > 15) {
                tv_name_top.text = circleName.substring(0, 12) + "..."
            } else {
                tv_name_top.text = circleName
            }


            if ("1" == circleBean.isIdentification) {
                iv_vip.visibility = View.VISIBLE
                tv_nickname.text = "  认证：${StringUtil.setStrText(circleBean.mediaName)}  发起"
            } else {
                iv_vip.visibility = View.GONE
                tv_nickname.text = "${circleBean.mediaName}  发起"
            }

            setInjoinSum(circleBean)

            tv_content.text = StringUtil.setStrText(circleBean.brief)
            tv_notice.text = StringUtil.setStrText(circleBean.notice)
            if ("1" == StringUtil.setStrText(circleBean.noticeSwitch)) {
                lin_notice.visibility = View.VISIBLE
            } else {
                lin_notice.visibility = View.GONE
            }


            setLike(circleBean);
            setBanner(circleBean)
        }

    }

    /**
     * 显示喜欢卡片的数据
     */
    private fun setLike(circleBean: CircleBean) {

        iv_is_like.setImageResource(if (circleBean?.isLike == 0) R.mipmap.icon_circle_unlike else R.mipmap.icon_circle_like)
        tv_like_count.text =
            StringUtil.setDiscussionNum(circleBean?.likeCount) + "人喜欢"

        lin_like.removeAllViews()
        if (circleBean?.likeUser != null && circleBean.likeUser.size > 0) {
            var likeUser = circleBean.likeUser
            if (likeUser.size > 5) {
                likeUser = likeUser.subList(0, 5)
            }
            for (i in 0 until likeUser.size) {
                val view = CircleImageView(this)
                GlideUtil.showImage(likeUser[i].icon, view)
                // 指定点的大小
                val size: Int = DensityUtils.dip2px(this, 24f)
                val layoutParams = LinearLayout.LayoutParams(size, size)

                val linearLayout = LinearLayout(this)
                // 指定点的大小
                val sizeLin: Int = DensityUtils.dip2px(this, 26f)
                val layoutParamsLin = LinearLayout.LayoutParams(sizeLin, sizeLin)
                linearLayout.background = resources.getDrawable(R.drawable.shape_ffffff)
                linearLayout.gravity = Gravity.CENTER
                linearLayout.addView(view, layoutParams)
                // 添加到线性布局中
                lin_like.addView(linearLayout, layoutParamsLin)

                // 将当前 ImageView 的上边距设置为负值，使其向上移动一半的高度
                if (i > 0) {
                    layoutParamsLin.setMargins(
                        DensityUtils.dip2px(this, -12f),
                        0,
                        0,
                        0
                    )
                    linearLayout.layoutParams = layoutParamsLin
                }
            }
        }


    }

    override fun attentionCircleSucc(attentionCircleBean: AttentionCircleBean?) {
        if (attentionCircleBean != null) {
            circleBean?.isConcern = attentionCircleBean.status
            if ("1" == attentionCircleBean.status) {
                currentView?.let { clockInAnimator?.startAnimation(it) }
            }
        }
        circleBean?.clockIn = ((circleBean?.clockIn ?: "0").toLong() + 1).toString()
        setInjoinSum(circleBean)

    }

    private fun setInjoinSum(circleBean: CircleBean?) {
        tv_count.text = StringUtil.setLongNum(
            circleBean?.clockIn.toString()
        ) + "打卡"


    }

    private var images = mutableListOf<String>()

    private fun setBanner(circleBean: CircleBean) {
        if (circleBean == null) {
            return
        }
        val materialList = circleBean.banners
        if (materialList != null && materialList.size > 0) {
            banner.visibility = View.VISIBLE
            images.clear()
            for (i in materialList.indices) {
                if (materialList[i].coverUrl != null) images.add(materialList[i].coverUrl)
            }
            banner.setImages(images)
            banner.setOnBannerListener { position: Int ->
                val bannerBean = materialList[position]
                intoDetailPage(bannerBean)
            }
            if (!isStart) {
                isStart = true
                val viewPager = banner.viewPager
                ImageUtils.setImageHeightWidth(this, viewPager, 16 / 9f)
                banner.setImageLoader(GlideImageLoader())
                banner.setBannerStyle(BannerConfig.CIRCLE_INDICATOR)
                banner.isAutoPlay(false)
                banner.setDelayTime(100)
                banner.setIndicatorGravity(BannerConfig.CENTER)
            }
            banner.start()
            banner.setcurrent(1) //这个是为了可以滑动，不与recycleview冲突

        } else {

            banner.visibility = View.GONE
        }
    }

    /**
     * 20230629 中原，宇鹏，将outlink映射给accessUrl
     */
    private fun intoDetailPage(bannerBean: BannerBean?) {
        var adBean = AdBean()
        adBean.contentType = bannerBean?.contentType
        adBean.fileCode = bannerBean?.contentCode
        adBean.accessUrl = bannerBean?.outLink
        TransitIntent.intoDetailPage(this, adBean)
    }

    class GlideImageLoader : ImageLoaderInterface<RelativeLayout?> {

        override fun displayImage(context: Context?, path: Any?, relativeLayout: RelativeLayout?) {
            val imageView = relativeLayout?.findViewById<ImageView>(R.id.rai_banner)

            relativeLayout?.findViewById<RelativeLayout>(R.id.rl_title)?.visibility = View.GONE
            relativeLayout?.findViewById<TextView>(R.id.tv_tag)?.visibility = View.GONE
            GlideUtil.showImage(path as String, imageView)
        }

        override fun createImageView(context: Context): RelativeLayout {
            return LayoutInflater.from(context)
                .inflate(R.layout.item_banner_layout, null) as RelativeLayout
        }
    }


    var isScrolling = false
    var previousVerticalOffset = 0
    override fun onOffsetChanged(appBarLayout: AppBarLayout?, verticalOffset: Int) {
        var absVerticalOffset: Int = Math.abs(verticalOffset)
        var totalScrollRange: Int? = appBarLayout?.totalScrollRange
        var rate =
            java.lang.Float.intBitsToFloat(absVerticalOffset) / java.lang.Float.intBitsToFloat(
                totalScrollRange!!
            )
        if (rate > 0.10) {
            toolbar.alpha = rate * 2
        } else {
            toolbar.alpha = 0f
        }

        if (rate > 0.80) {
            rl_bg.alpha = 1 - rate
        } else {
            rl_bg.alpha = 1f
        }
        /**
         * 发布按钮随着滑动隐藏出现，暂时注释，海客新闻不一定用
         */
//        if (appBarLayout != null) {
//
//            if ((verticalOffset == 0)) {
//                iv_publish.visibility = View.VISIBLE
//            } else if ((abs(verticalOffset) >= appBarLayout.totalScrollRange)) {
//                //超出界面，交给recycleview滑动事件
//            } else if (previousVerticalOffset == verticalOffset) {
//                iv_publish.visibility = View.VISIBLE
//            } else {
//                // AppBarLayout 正在滑动
//                iv_publish.visibility = View.GONE
//            }
//        }

        previousVerticalOffset = verticalOffset;
    }


    @Subscribe(threadMode = ThreadMode.MAIN)
    fun onMessage(event: MessageEvent<*>?) {
        if (event != null) {
            if (event.code == MessageEvent.Publish_Progress) {
                val param3 = event.param3
                when (param3) {
                    -1 -> {
                        lin_injoin.visibility = View.VISIBLE
                        rl_progress.visibility = View.GONE
                        progress_circle.progress = 0
                        lin_injoin.isEnabled = true
                        tv_publish_state.text = resources.getText(R.string.publish_failed)
                    }

                    0 -> {
                        rl_progress.visibility = View.GONE
                        lin_injoin.visibility = View.VISIBLE
                        lin_injoin.isEnabled = true
                        tv_publish_state.text = resources.getText(R.string.publishing)
                    }

                    -1000 -> {
                        rl_progress.visibility = View.VISIBLE
                        progress_circle.visibility = View.GONE
                        lin_injoin.visibility = View.GONE
                        publish_lottie.visibility = View.VISIBLE
                        publish_lottie.playAnimation()
                        progress_circle.progress = 0
                        lin_injoin.isEnabled = false
                        tv_publish_state.text = resources.getText(R.string.publish_succ)
                    }

                    in 1..100 -> {
                        lin_injoin.isEnabled = false
                        rl_progress.visibility = View.VISIBLE
                        lin_injoin.visibility = View.GONE
                        publish_lottie.visibility = View.GONE
                        progress_circle.visibility = View.VISIBLE
                        progress_circle.progress = param3
                        tv_publish_state.text = resources.getText(R.string.publishing)
                    }
                }
            } else if (event.code == MessageEvent.Publish_Cover) {
                val param1 = event.param1
                GlideUtil.showImage(param1, publish_cover)
            }
        }
    }

    override fun onPause() {
        super.onPause()
        try {
            Jzvd.goOnPlayOnPause() //  为了不在点击其他地方的时候视频依然播放，不用这句用下面这句释放视频
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        EventBus.getDefault().unregister(this)
    }

}