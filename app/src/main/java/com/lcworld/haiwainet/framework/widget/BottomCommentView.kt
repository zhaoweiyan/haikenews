package com.lcworld.haiwainet.framework.widget

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.content.Context
import android.graphics.Color
import android.text.TextUtils
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import butterknife.ButterKnife
import butterknife.OnClick
import com.airbnb.lottie.LottieComposition
import com.lcworld.haiwainet.R
import com.lcworld.haiwainet.contant.Constants
import com.lcworld.haiwainet.framework.bean.CommentRequestBean
import com.lcworld.haiwainet.framework.bean.LikeRequestBean
import com.lcworld.haiwainet.framework.bean.PublishCommentBean
import com.lcworld.haiwainet.framework.spfs.UserData
import com.lcworld.haiwainet.framework.util.AppUtils
//import com.lcworld.haiwainet.framework.util.SensorsUtils
import com.lcworld.haiwainet.framework.util.StringUtil
import com.lcworld.haiwainet.framework.util.ToastUtil
import com.lcworld.haiwainet.framework.util.UNBDLocationUtil
import com.lcworld.haiwainet.framework.widget.dialog.VideoCommentPop
import com.lcworld.haiwainet.framework.widget.video.SmallVideoDetailsPopWindow
import com.lcworld.haiwainet.ui.haike.view.EditTextDialog
import com.lcworld.haiwainet.ui.home.adapter.NewsSplashItemAdapter
import com.lcworld.haiwainet.ui.home.bean.NewsFlashBean
import com.lcworld.haiwainet.ui.home.fragment.DetailFlashDialogFragment
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness
import com.lcworld.haiwainet.ui.nearby.listener.CommentListener
import com.lcworld.haiwainet.ui.nearby.listener.LikeListener
import com.lcworld.haiwainet.ui.utils.TransitIntent
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean
import kotlinx.android.synthetic.main.bottom_comment_view.view.*
import kotlinx.android.synthetic.main.layout_bottom_flash.view.*

class BottomCommentView @JvmOverloads constructor(
    var mContext: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : LinearLayout(mContext, attrs, defStyleAttr) {


    private var mActivity: AppCompatActivity? = null
    private var flashBeans: MutableList<NewsFlashBean>? = null

    /**
     *  lateinit你确定在使用该属性之前它一定会被初始化,所以一般不用他
     */
    private var positionI: Int = -1
    private var business: ContentServiceBusiness? = null
    private var mAdapter: NewsSplashItemAdapter? = null
    private var videoCommentPop: VideoCommentPop? = null
    private var smallVideoCommentPop: SmallVideoDetailsPopWindow? = null
    private var searchBean: BaseSearchBean? = null
    var mEditTextDialog: EditTextDialog? = null
    private var flashComments: List<NewsFlashBean> = java.util.ArrayList()

    init {
        val view = LayoutInflater.from(mContext).inflate(R.layout.bottom_comment_view, this, true)
        ButterKnife.bind(this, view)
        initLisnter(view)
        initFlashAdapter()
    }

    private fun initFlashAdapter() {
        rv_flash_comment?.layoutManager = LinearLayoutManager(
            mContext,
            LinearLayoutManager.HORIZONTAL,
            false
        )
        mAdapter = NewsSplashItemAdapter(mContext, flashComments, true)
        rv_flash_comment.adapter = mAdapter

        mAdapter?.setOnItemClick { o: Any?, _: Int ->
            if (o is NewsFlashBean) {
                addComment(o.id, Constants.COMMENT_TYPE_FLASH)
            }
        }
    }

    fun initBottomComment(
        baseSearchBean: BaseSearchBean,
        business: ContentServiceBusiness,
        positionI: Int,
        mEditTextDialog: EditTextDialog?,
        videoCommentPop: VideoCommentPop?,
        smallVideoCommentPop: SmallVideoDetailsPopWindow?
    ) {
        this.searchBean = baseSearchBean
        this.business = business
        this.positionI = positionI
        this.mEditTextDialog = mEditTextDialog

        this.videoCommentPop = videoCommentPop
        this.smallVideoCommentPop = smallVideoCommentPop

        if (baseSearchBean != null) {
            setCollect(baseSearchBean)
            updateLikeView()
            setCommentNum(baseSearchBean)
        }
    }

    private fun initLisnter(view: View) {
        iv_favorite.addAnimatorListener(object : AnimatorListenerAdapter() {
            override fun onAnimationStart(animation: Animator) {}
            override fun onAnimationEnd(animation: Animator) {
                updateLikeView()
            }
        })

    }

    @OnClick(
        R.id.tv_small_video_comment, R.id.iv_collect, R.id.ll_comment,
        R.id.rl_favorite, R.id.ll_share, R.id.lin_flash_comment
    )
    fun onClick(mView: View?) {
        when (mView?.id) {
            R.id.ll_comment,
            R.id.tv_small_video_comment -> sendComment(searchBean, mView)

            R.id.iv_collect -> collect(searchBean)
            R.id.rl_favorite -> {
                if (AppUtils.isFastClickNoToast()) {
                    getLike(searchBean)
                }
            }

            R.id.ll_share -> {
                videoCommentPop?.onSelectHuati(positionI)
                smallVideoCommentPop?.onSelectHuati(positionI)
            }

            R.id.lin_flash_comment -> sendFlashComment(searchBean)
        }

    }

    public fun sendFlashComment(searchBean: BaseSearchBean?) {
        if (searchBean != null && flashBeans != null) {
            val detailFlashDialogFragment = DetailFlashDialogFragment.newInstance(
                mContext,
                searchBean.id,
                flashBeans
            ).apply {
                setOnItemClick { o, _ ->
                    if (o is NewsFlashBean) {
                        if (o != null) {
                            addComment(o.id, Constants.COMMENT_TYPE_FLASH)
                        }
                    }
                }
            }
            mActivity?.supportFragmentManager
                ?.let { detailFlashDialogFragment.show(it, "flash_comment") }
        }

    }

    /**
     * 收藏
     */
    fun collect(searchBean: BaseSearchBean?) {
        if (searchBean == null) {
            return
        }
        business?.collect(
            StringUtil.setStrText(searchBean.id),
            searchBean.contentType,
            if (searchBean.isCollect) 0 else 1,
            { type: Int ->
                searchBean.isCollect = type != 0
//                val shareBean = SensorsUtils.getFavoriteBean(
//                    type.toString(),
//                    searchBean.createTimeStamp.toLong(),
//                    searchBean.id,
//                    searchBean.title,
//                    searchBean.contentType,
//                    searchBean.channel,
//                    searchBean.channelTitle,
//                    searchBean.category,
//                    searchBean.mediaId,
//                    searchBean.pgcId,
//                    searchBean.mediaType,
//                    searchBean.mediaName
//                )
//                SensorsUtils.favorite(shareBean)
                setCollect(searchBean)
                this.searchBean = searchBean
                videoCommentPop?.onSelectHuati(searchBean)
                smallVideoCommentPop?.onSelectHuati(searchBean)
            },
            searchBean.mediaId,
            searchBean.mediaType,
            searchBean.pgcId
        )
    }

    private fun getLike(searchBean: BaseSearchBean?) {

        if (searchBean == null) {
            return
        }
        val up = 1
        iv_favorite.visibility = View.VISIBLE
        iv_like.visibility = View.INVISIBLE
        LottieComposition.Factory.fromFileSync(
            mContext,
            "middle_like.json"
        )?.let {
            iv_favorite.setComposition(
                it
            )
        }
        val likeOrCommentBean = LikeRequestBean.getInstance(searchBean, positionI)
        business?.like(likeOrCommentBean,
            LikeListener { type: Int, _: Int ->
                searchBean.isUp = type != 0
                if (type == 1) {
                    searchBean.setUpCount(
                        (searchBean.getUpCount().toLong() + 1).toString() + ""
                    )
                } else {
                    searchBean.setUpCount(
                        (searchBean.getUpCount().toLong() - 1).toString() + ""
                    )
                }

                val upCountStr = searchBean?.getUpCount()
                val upCount = upCountStr?.toLongOrNull() ?: 0
                if (upCountStr.isNullOrEmpty() || upCount < 1) {
                    searchBean?.setUpCount("0")
                }

                if (!iv_favorite.isAnimating) {
                    updateLikeView()
                }
                this.searchBean = searchBean
                videoCommentPop?.onSelectHuati(searchBean)
                smallVideoCommentPop?.onSelectHuati(searchBean)
            } as LikeListener)
        iv_favorite.playAnimation()

    }

    fun sendComment(baseSearchBean: BaseSearchBean?, mView: View) {
        if (mEditTextDialog == null) {
            return
        }
        if (UserData.getNowToken() == null) {
            if (baseSearchBean != null) {
                TransitIntent.intentLoginActivity(mContext, baseSearchBean.contentType)
            } else {
                TransitIntent.intentLoginActivity(mContext, null)
            }
            return
        }
        EditTextDialog.setIsHasChild(false)
        mEditTextDialog!!.initView(mContext, mView, null, null, true)
        mEditTextDialog!!.showDialog()
        mEditTextDialog?.setFlashCommentListener(
            flashComments
        ) { text: String? ->
            addComment(
                text,
                Constants.COMMENT_TYPE_FLASH
            )
        }
    }

    fun addComment(text: String?, commentType: String) {
        val requestBean = CommentRequestBean.getInstance()
        requestBean.content = text
        if (searchBean == null) {
            return
        }
        if (commentType == Constants.COMMENT_TYPE_NORMAL && StringUtil.setStrText(searchBean?.commentSwitch) == "0") {
            ToastUtil.showShort("当前内容不支持评论")
            return
        }
        if (commentType == Constants.COMMENT_TYPE_FLASH && StringUtil.setStrText(searchBean?.flashSwitch) != "1") {
            ToastUtil.showShort("当前内容不支持发布闪评")
            return
        }

        requestBean.contentType = searchBean?.contentType
        requestBean.relatedId = searchBean?.id
        requestBean.relatedType = searchBean?.contentType
        requestBean.relatedTitle = searchBean?.title
        if (searchBean?.cover != null && searchBean?.cover?.isEmpty() == true) {
            requestBean.relatedCover = searchBean?.cover?.get(0)
        }
        requestBean.relatedMediaId = searchBean?.mediaId
        requestBean.relatedMediaType = searchBean?.mediaType
        requestBean.relatedPgcId = searchBean?.pgcId
        val isAuthor = if (StringUtil.isUser(searchBean)) 1 else 0
        requestBean.isAuthor = isAuthor
        val locations = UNBDLocationUtil.getInstance().getLocations(mContext)
        if (locations != null) {
            requestBean.longitude = locations.longitude
            requestBean.latitude = locations.latitude
            requestBean.address =
                UNBDLocationUtil.getInstance()
                    .convertAddress(mContext, locations.latitude, locations.longitude)
        }
        if (commentType == Constants.COMMENT_TYPE_FLASH) {
            if (UserData.getNowToken() != null) {
                requestBean.mediaId = UserData.getUserInfo().mediaId
                requestBean.mediaType = UserData.getUserInfo().mediaType
            } else if (UserData.getSgcLoginInfo() != null) {
                requestBean.mediaId = UserData.getSgcLoginInfo().mediaId
                requestBean.mediaType = UserData.getSgcLoginInfo().mediaType
            }
            requestBean.productCode = Constants.PRODUCTCODE
            requestBean.sourceType = Constants.SOURCETYPE
            requestBean.flashCommentId = text
            business?.sendFlashComment(requestBean, -1, object : CommentListener {
                override fun comment(commentBean: PublishCommentBean, position: Int) {
                    videoCommentPop?.commentSuccess(commentBean, commentType)
                    smallVideoCommentPop?.commentSuccess(searchBean)
                }

                override fun deleteComment(position: Int) {}
            })
        } else {
            business?.sendComment(requestBean, -1, object : CommentListener {
                override fun comment(commentBean: PublishCommentBean, position: Int) {
                    videoCommentPop?.commentSuccess(commentBean, commentType)
                    smallVideoCommentPop?.commentSuccess(searchBean)
                }

                override fun deleteComment(position: Int) {}
            })
        }

    }

    private fun updateLikeView() {
        if (searchBean == null) return

        val upCountStr = searchBean?.getUpCount()
        val upCount = upCountStr?.toLongOrNull() ?: 0
        if (upCountStr.isNullOrEmpty() || upCount < 1) {
            searchBean?.setUpCount("0")
        }

        if (searchBean?.upSwitch != null && searchBean?.upSwitch == "0") {
            rl_favorite.visibility = View.GONE
        }
        if (!TextUtils.isEmpty(searchBean?.getUpCount())) {
            if ("0" == searchBean?.getUpCount()) {
                tv_like_num.text = "点赞"
            } else {
                tv_like_num.text = StringUtil.getRoundNumber(searchBean?.getUpCount())
            }
        } else {
            tv_like_num.text = "点赞"
        }
        iv_like.visibility = View.VISIBLE
        iv_favorite.visibility = View.INVISIBLE
        iv_like.isSelected = searchBean?.isUp == true
        if (searchBean?.isUp == true) {
            tv_like_num.setTextColor(Color.parseColor("#FF3E35"))
        } else {
            tv_like_num.setTextColor(Color.parseColor("#515666"))
        }
    }

    fun setCommentNum(baseSearchBean: BaseSearchBean) {
        searchBean = baseSearchBean
        tv_comment_num_bottom.text = "${StringUtil.setDiscussionNum(baseSearchBean?.commentCount)}"
    }

    fun setCollect(searchBean: BaseSearchBean) {
        iv_collect?.isSelected = searchBean?.isCollect == true
    }

    fun setFlashComment(mActivity: AppCompatActivity, flashBeans: MutableList<NewsFlashBean>) {
        this.mActivity = mActivity
        this.flashBeans = flashBeans
        if(searchBean!=null&&StringUtil.setStrText(searchBean?.flashSwitch) != "1"){
            rl_flash?.visibility = View.GONE
        }else{
            if (flashBeans != null && flashBeans.isNotEmpty()) {
                rl_flash?.visibility = View.VISIBLE
                if (flashBeans.size > 5) {
                    this.flashComments = flashBeans.subList(0, 5)
                } else {
                    this.flashComments = flashBeans
                }
                mAdapter?.setData(flashComments)
            } else {
                rl_flash?.visibility = View.GONE
            }
        }

    }
}