package com.lcworld.haiwainet.framework.widget.dialog

import android.app.Activity
import android.os.Build
import android.os.Bundle
import android.text.TextUtils
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.FragmentManager
import androidx.recyclerview.widget.LinearLayoutManager
import butterknife.ButterKnife
import butterknife.OnClick
import com.lcworld.haiwainet.R
import com.lcworld.haiwainet.contant.Constants
import com.lcworld.haiwainet.framework.bean.CommentRequestBean
import com.lcworld.haiwainet.framework.bean.PublishCommentBean
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack
import com.lcworld.haiwainet.framework.spfs.UserData
import com.lcworld.haiwainet.framework.util.ScreenUtil
import com.lcworld.haiwainet.framework.util.StringUtil
import com.lcworld.haiwainet.framework.util.UNBDLocationUtil
import com.lcworld.haiwainet.ui.attention.adapter.VisionCommentExpandAdp
import com.lcworld.haiwainet.ui.comment.CExpandableListView
import com.lcworld.haiwainet.ui.haike.view.EditTextDialog
import com.lcworld.haiwainet.ui.home.bean.CommentListBean
import com.lcworld.haiwainet.ui.home.bean.CommentListBean.DataBean.ReplyListBean
import com.lcworld.haiwainet.ui.home.bean.NewsFlashBean
import com.lcworld.haiwainet.ui.home.bean.ReplyCommentBean
import com.lcworld.haiwainet.ui.login.bean.UserBean
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch
import kotlinx.android.synthetic.main.comment_sheet_dialog.cel_comment
import kotlinx.android.synthetic.main.comment_sheet_dialog.lins_root
import kotlinx.android.synthetic.main.comment_sheet_dialog.lll_no_comment
import kotlinx.android.synthetic.main.comment_sheet_dialog.rl_bottom
import kotlinx.android.synthetic.main.comment_sheet_dialog.tv_comment_num
import kotlinx.android.synthetic.main.have_no_comment.ll_no_comment

class CommentBottomSheetDialog(
    val mContext: AppCompatActivity,
    val business: ContentServiceBusiness,
    var baseSearchBean: BaseSearchBean,
    val positionI: Int
) : BaseBottomSheetDialog() {


    private var visionCommentExpandAdp: VisionCommentExpandAdp? = null
    var mEditTextDialog: EditTextDialog? = null

    private var dataList: List<CommentListBean.DataBean>? = null
    private var dataMoreList: ArrayList<CommentListBean.DataBean>? = null
    private var pageNum = 1
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.comment_sheet_dialog, container)
    }

    init {
        dataMoreList = ArrayList<CommentListBean.DataBean>()
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initView(view)
    }

    private fun initView(view: View) {
        ButterKnife.bind(this, view)
        initPup() //mEditTextDialog  下面这个方法initExpandableListView用到了这个，所以在上面
        initExpandableListView()
        rl_bottom?.initBottomComment(
            baseSearchBean,
            business,
            positionI,
            mEditTextDialog,
            null,
            null
        )
    }


    /**
     * 初始化评论和回复列表
     */
    private fun initExpandableListView() {
        cel_comment?.setGroupIndicator(null)
        cel_comment.setLoadingMoreEnabled(true)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            cel_comment.isNestedScrollingEnabled = true
        }
//        //默认展开所有回复
        visionCommentExpandAdp = VisionCommentExpandAdp(
            mContext,
            cel_comment,
            null,
            ll_no_comment,
            null,
            tv_comment_num,
            business,
            lins_root,
            mEditTextDialog,
            baseSearchBean.contentType,
            true
        )
        visionCommentExpandAdp?.setTextNumVisible(true)
        cel_comment?.setAdapter(visionCommentExpandAdp)
        cel_comment.setmLoadingListener(object : CExpandableListView.LoadingListener {
            override fun onLoadMore() {
                if (dataList?.size == 10) {
                    pageNum++
                    requstCommentPageSearch(pageNum)
                }
            }

            override fun onRefresh() {}
        })
    }


    fun initPup() {
        mEditTextDialog = EditTextDialog.getEditTextDialogInstance()
            .initView(mContext, lins_root, null, null, true)
            .setMyOnClickListener { text, isHasChild, replyObject, replyCommentObject, position ->
                if (replyObject != null && replyObject is ReplyListBean) {
                    replyReplyComment(replyObject, text, position)
                } else if (isHasChild && replyObject == null) {
                    replyComment(text, replyCommentObject, position)
                } else if (text.equals("0x000")) {
                    if (rl_bottom != null) {
                        rl_bottom.sendFlashComment(baseSearchBean)
                    }
                } else {
                    if (rl_bottom != null) {
                        rl_bottom.addComment(text, Constants.COMMENT_TYPE_NORMAL)
                    }
                }
            }
    }

    private fun replyReplyComment(replyListBean: ReplyListBean, text: String, position: Int) {
        val commentId = dataMoreList?.get(position)?.id
        val requestBean = CommentRequestBean.getInstance()
        requestBean.content = text
        if (baseSearchBean == null) {
            return
        }
        requestBean.contentType = baseSearchBean.contentType
        requestBean.commentId = commentId
        requestBean.address = baseSearchBean.address
        val isAuthor = if (StringUtil.isUser(baseSearchBean)) 1 else 0
        requestBean.isAuthor = isAuthor
        requestBean.parentId = replyListBean.id
        requestBean.relatedId = baseSearchBean.id
        requestBean.relatedTitle = baseSearchBean.title
        if (baseSearchBean.cover != null && baseSearchBean.cover.size > 0) {
            requestBean.relatedCover = baseSearchBean.cover[0]
        }
        requestBean.relatedMediaId = baseSearchBean.mediaId
        requestBean.relatedMediaType = baseSearchBean.mediaType
        requestBean.relatedPgcId = baseSearchBean.pgcId
        requestBean.toMediaId = replyListBean.mediaId
        requestBean.toMediaIcon = replyListBean.mediaIcon
        requestBean.toMediaName = replyListBean.mediaName
        requestBean.toPgcId = replyListBean.pgcId
        requestBean.toMediaType = replyListBean.mediaType
        requestBean.toMediaIsAuthor = replyListBean.isAuthor
        val locations = UNBDLocationUtil.getInstance().getLocations(mContext)
        if (locations != null) {
            requestBean.longitude = locations.longitude
            requestBean.latitude = locations.latitude
            requestBean.address =
                UNBDLocationUtil.getInstance()
                    .convertAddress(mContext, locations.latitude, locations.longitude)
        }
        RetrofitUtils.getBaseAppInstance().commentReplies(requestBean)
            .subscribe(object : RxSubscriberCallBack<ReplyCommentBean?>(null) {
                override fun onFailed(message: String) {}
                override fun onSuccess(replyCommentBean: ReplyCommentBean?) {
                    val data = replyCommentBean?.data
                    var commentCount =
                        Integer.valueOf(StringUtil.setIntText(baseSearchBean.getCommentCount()))
                    ++commentCount
                    baseSearchBean.setCommentCount(commentCount.toString())
                    setCommentNum(commentCount.toString() + "")
                    val createTime = data?.createTime
                    val isAuthor = if (StringUtil.isUser(baseSearchBean)) "1" else "0"
                    if (UserData.getUserInfo() != null) {
                        val name = UserData.getUserInfo().name
                        val mediaType = UserData.getUserInfo().mediaType
                        val mediaId = UserData.getUserInfo().mediaId
                        val mediaIcon = UserData.getUserInfo().icon
                        val isIdentification = UserData.getUserInfo().isIdentification
                        var fromIsIdentification = 0
                        if (!TextUtils.isEmpty(isIdentification)) {
                            fromIsIdentification =
                                Integer.valueOf(StringUtil.setIntText(isIdentification))
                        }
                        if (replyCommentBean != null && data != null && createTime != null) {
                            val replyListBean = ReplyListBean(
                                StringUtil.setStrText(data.address),
                                createTime,
                                data.content,
                                isAuthor,
                                name,
                                mediaIcon,
                                mediaId,
                                mediaType,
                                data.toMediaName,
                                data.toMediaIcon,
                                data.toMediaId,
                                data.toMediaIsAuthor,
                                data.toMediaType,
                                data.id,
                                fromIsIdentification,
                                false,
                                data.parentId
                            )
                            visionCommentExpandAdp!!.addTheReplyData(replyListBean, position)
                        }
                    }
                }
            })
    }

    private fun replyComment(text: String, replyCommentObject: Any?, position: Int) {
        val commentId = dataMoreList?.get(position)?.id
        val requestBean = CommentRequestBean.getInstance()
        requestBean.content = text
        if (baseSearchBean == null) {
            return
        }
        requestBean.contentType = baseSearchBean.contentType
        requestBean.commentId = commentId
        requestBean.address = baseSearchBean.address
        val isAuthor = if (StringUtil.isUser(baseSearchBean)) 1 else 0
        requestBean.isAuthor = isAuthor
        requestBean.parentId = ""
        requestBean.relatedId = baseSearchBean.id
        requestBean.relatedTitle = baseSearchBean.title
        if (baseSearchBean.cover != null && baseSearchBean.cover.size > 0) {
            requestBean.relatedCover = baseSearchBean.cover[0]
        }
        val locations = UNBDLocationUtil.getInstance().getLocations(mContext)
        if (locations != null) {
            requestBean.longitude = locations.longitude
            requestBean.latitude = locations.latitude
            requestBean.address =
                UNBDLocationUtil.getInstance()
                    .convertAddress(mContext, locations.latitude, locations.longitude)
        }
        requestBean.relatedMediaId = baseSearchBean.mediaId
        requestBean.relatedMediaType = baseSearchBean.mediaType
        requestBean.relatedPgcId = baseSearchBean.pgcId
        if (replyCommentObject != null && replyCommentObject is CommentListBean.DataBean) {
            requestBean.toMediaName = replyCommentObject.mediaName
            requestBean.toMediaId = replyCommentObject.mediaId
            requestBean.toPgcId = replyCommentObject.pgcId
            requestBean.toMediaType = replyCommentObject.mediaType
            requestBean.toContent = replyCommentObject.content
        }
        requestBean.toMediaIsAuthor = null
        RetrofitUtils.getBaseAppInstance().commentReplies(requestBean)
            .subscribe(object : RxSubscriberCallBack<ReplyCommentBean?>(null) {
                override fun onFailed(message: String) {}
                override fun onSuccess(replyCommentBean: ReplyCommentBean?) {

                    val data = replyCommentBean?.data
                    var commentCount =
                        Integer.valueOf(StringUtil.setIntText(baseSearchBean.getCommentCount()))
                    ++commentCount
                    baseSearchBean.setCommentCount(commentCount.toString())
                    setCommentNum(commentCount.toString() + "")
                    val createTime = data?.createTime
                    val isAuthor = if (StringUtil.isUser(baseSearchBean)) "1" else "0"
                    if (UserData.getUserInfo() != null) {
                        val name = UserData.getUserInfo().name
                        val mediaType = UserData.getUserInfo().mediaType
                        val mediaId = UserData.getUserInfo().mediaId
                        val mediaIcon = UserData.getUserInfo().icon
                        val isIdentification = UserData.getUserInfo().isIdentification
                        var fromIsIdentification = 0
                        if (!TextUtils.isEmpty(isIdentification)) {
                            fromIsIdentification =
                                Integer.valueOf(StringUtil.setIntText(isIdentification))
                        }
                        if (replyCommentBean != null && data != null && createTime != null) {
                            val replyListBean = ReplyListBean(
                                StringUtil.setStrText(data.address),
                                createTime,
                                data.content,
                                isAuthor,
                                name,
                                mediaIcon,
                                mediaId,
                                mediaType,
                                data.toMediaName,
                                data.toMediaIcon,
                                data.toMediaId,
                                data.toMediaIsAuthor,
                                data.toMediaType,
                                data.id,
                                fromIsIdentification,
                                false,
                                data.parentId
                            )
                            visionCommentExpandAdp!!.addTheReplyData(replyListBean, position)
                        }
                    }
                }
            })
    }

    fun commentSuccess(commentBean: PublishCommentBean, commentType: String) {
        val userBean: UserBean
        if (UserData.getNowToken() != null) {
            userBean = UserData.getUserInfo()
        } else {
            val sgc = UserData.getSgcLoginInfo()
            userBean = UserBean()
            userBean.name = sgc.mediaName
            userBean.icon = sgc.icon
            userBean.isIdentification = ""
        }
        val country = commentBean.address
        val upCount = Integer.valueOf(StringUtil.setIntText(commentBean.upNum))
        val mediaId = commentBean.mediaId
        val isAuthor = if (StringUtil.isUser(baseSearchBean)) "1" else "0"
        val mediaName = userBean.name
        val mediaType = commentBean.mediaType
        val content = commentBean.content
        val mediaIcon = userBean.icon
        val createTime = commentBean.createTime
        val id = commentBean.id
        val isIdentification = userBean.isIdentification
        var fromIsIdentification = 0
        if (!TextUtils.isEmpty(isIdentification)) {
            fromIsIdentification = Integer.valueOf(StringUtil.setIntText(isIdentification))
        }
        val dataBean = CommentListBean.DataBean(
            StringUtil.setStrText(country),
            upCount,
            createTime,
            content,
            isAuthor,
            mediaName,
            mediaType,
            mediaId,
            mediaIcon,
            fromIsIdentification,
            id,
            commentType
        )
        if (commentType == Constants.COMMENT_TYPE_FLASH) {
            dataBean.auditStatus = "AUDIT-01"
        }
        dataMoreList!!.add(0, dataBean)
        visionCommentExpandAdp!!.setDataList(dataMoreList)
        val size = dataMoreList!!.size
        for (i in 0 until size) {
            cel_comment.expandGroup(i)
        }
        lll_no_comment.visibility = View.GONE
        var commentCount =
            Integer.valueOf(StringUtil.setIntText(baseSearchBean.getCommentCount()))
        ++commentCount
        setCommentNum(commentCount.toString())
        baseSearchBean.setCommentCount(commentCount.toString())
        cel_comment.loadNoMore()

    }

    fun setBackgroundAlpha(backgroundAlpha: Float) {
        val lp = mContext.window.attributes
        lp.alpha = backgroundAlpha
        mContext.window.attributes = lp
    }

    fun show(supportFragmentManager: FragmentManager) {
        show(supportFragmentManager, "")
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            cel_comment?.isNestedScrollingEnabled = true
        }
        cel_comment?.setLoadingMoreEnabled(true)

        if (dataMoreList != null) {
            dataMoreList?.clear()
            if (visionCommentExpandAdp != null) visionCommentExpandAdp?.setDataList(dataMoreList)
        }
        pageNum = 1
        requstCommentPageSearch(pageNum)
    }

    /**
     * 获取评论列表
     */
    private fun requstCommentPageSearch(pageNum: Int) {
        val baseSwitch = BaseSwitch()
        baseSwitch.replySwitch = true
        baseSwitch.commentSwitch = true
        baseSwitch.upSwitch = true
        baseSwitch.countSwitch = true
        RetrofitUtils.commentSearch(
            baseSwitch,
            Constants.TYPE_COMMENT,
            "",
            "",
            pageNum.toString(),
            "10",
            baseSearchBean.id,
            "",
            baseSearchBean.contentType
        ).subscribe(object : RxSubscriberCallBack<CommentListBean?>(null) {
            override fun onFailed(message: String) {}
            override fun onSuccess(commentListBean: CommentListBean?) {
                setCommentListData(commentListBean)
            }
        })
    }

    private fun setCommentListData(commentListBean: CommentListBean?) {
        if (commentListBean?.code != null) {
            dataList = commentListBean.data
            if (pageNum == 1) {
                dataMoreList!!.clear()
            }
            if (dataList == null || dataList!!.size == 0) {
                if (pageNum == 1) {
                    cel_comment!!.setNoreGone()
                } else {
                    cel_comment!!.loadNoMore()
                }
            } else if (dataList!!.size < 10) {
                cel_comment!!.loadNoMore()
            } else {
                cel_comment!!.setLoading()
                if (Build.VERSION.SDK_INT < Build.VERSION_CODES.LOLLIPOP) {
                    cel_comment.loadMoreAction()
                }
            }
            if (dataList != null && dataList!!.size > 0) {
                dataMoreList!!.addAll(dataList!!)
            }
            if (dataMoreList != null && dataMoreList!!.size > 0) {
                lll_no_comment.setVisibility(View.GONE)
            } else {
                lll_no_comment.setVisibility(View.VISIBLE)
            }
            visionCommentExpandAdp!!.setBaseSearchBean(baseSearchBean)
            visionCommentExpandAdp!!.setDataList(dataMoreList)
            val size = dataMoreList!!.size
            setCommentNum(StringUtil.setDiscussionNum(baseSearchBean.getCommentCount()))
            for (i in 0 until size) {
                cel_comment.expandGroup(i)
            }
        }
    }

    fun setCommentNum(commentCount: String) {
        baseSearchBean?.setCommentCount(commentCount + "")
        tv_comment_num.text = "评论（${StringUtil.setDiscussionNum(commentCount)}）"
        rl_bottom.setCommentNum(baseSearchBean)
        iSelectHuatiListner?.onSelectHuati(baseSearchBean)
    }

    override fun onStart() {
        super.onStart()
        dialog?.setCanceledOnTouchOutside(true)
        dialog?.setOnDismissListener {  }
    }

    @OnClick(R.id.iv_small_video_details_close, R.id.tv_publish_comment)
    fun onClick(mView: View?) {
        when (mView?.id) {
//            R.id.iv_small_video_details_close -> behavior?.state = BottomSheetBehavior.STATE_HIDDEN
            R.id.iv_small_video_details_close -> dismiss()
            R.id.tv_publish_comment -> rl_bottom?.sendComment(baseSearchBean, mView)
        }

    }

    public fun onSelectHuati(searchBean: BaseSearchBean) {
        iSelectHuatiListner?.onSelectHuati(searchBean)
        this.baseSearchBean = searchBean
    }

    public fun onSelectHuati(position: Int) {
        iSelectHuatiListner?.onSelectHuati(position)
    }


    override fun getHeight(): Int {
        return resources.displayMetrics.heightPixels - resources.displayMetrics.widthPixels * 9 / 16
    }

    fun setFlashComment(flashBeans: MutableList<NewsFlashBean>) {
        rl_bottom.setFlashComment(mContext, flashBeans)
    }
}