package com.lcworld.haiwainet.ui.circle.adapter

import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.lcworld.haiwainet.R
import com.lcworld.haiwainet.contant.Constants
import com.lcworld.haiwainet.event.LikeCircleEvent
import com.lcworld.haiwainet.framework.util.AppUtils
import com.lcworld.haiwainet.framework.util.DensityUtils
import com.lcworld.haiwainet.framework.util.GlideUtil
import com.lcworld.haiwainet.framework.util.ScreenUtil
import com.lcworld.haiwainet.framework.util.StringUtil
import com.lcworld.haiwainet.ui.circle.bean.CircleBean
import com.lcworld.haiwainet.ui.login.bean.UserBean
import com.lcworld.haiwainet.ui.utils.TransitIntent
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean
import kotlinx.android.synthetic.main.item_all_circle_news.view.*
import org.greenrobot.eventbus.EventBus


class AllCircleNewsHolder(
    var mContext: Context,
    itemView: View,
    var allCircleNewsAdapter: AllCircleNewsAdapter,
) :
    RecyclerView.ViewHolder(itemView) {

    private lateinit var mCircleBean: CircleBean
    private var newsList = mutableListOf<BaseSearchBean>()

    init {
        initView()
        initNewsListener()
        initCircleListener()
    }

    private fun initView() {

        val threeImageWidth =
            (AppUtils.getScreenWidth(mContext) - DensityUtils.dip2px(mContext, 48f)) / 3
        val threeImageHeight = threeImageWidth

        val params1 = itemView.image_1.layoutParams
        params1.width = threeImageWidth
        params1.height = threeImageHeight
        val params2 = itemView.image_2.layoutParams
        params2.width = threeImageWidth
        params2.height = threeImageHeight
        val params3 = itemView.image_3.layoutParams
        params3.width = threeImageWidth
        params3.height = threeImageHeight
        itemView.image_1.layoutParams = params1
        itemView.image_2.layoutParams = params2
        itemView.image_3.layoutParams = params3



        val paramslin1 = itemView.text_1.layoutParams
        val paramslin2 = itemView.text_2.layoutParams
        val paramslin3 = itemView.text_3.layoutParams
        paramslin1.width = threeImageWidth
        paramslin2.width = threeImageWidth
        paramslin3.width = threeImageWidth

        itemView.text_1.layoutParams = paramslin1
        itemView.text_2.layoutParams = paramslin2
        itemView.text_3.layoutParams = paramslin3
        var dp5: Int = DensityUtils.dip2px(mContext, 5f)
        var dp1: Int = DensityUtils.dip2px(mContext, 1f)
        itemView.text_1.setPadding(dp5, 0, dp1, 0)
        itemView.text_2.setPadding(dp5, 0, dp1, 0)
        itemView.text_3.setPadding(dp5, 0, dp1, 0)
    }

    private fun initCircleListener() {

        itemView.lin_circle.setOnClickListener {
            TransitIntent.intentCircleDetailActivtiy(mCircleBean?.id)
        }

        itemView.iv_like.setOnClickListener {
            if (allCircleNewsAdapter != null && allCircleNewsAdapter.getBusiness() != null) {
                toLikeCircle()
            }
        }

    }

    private fun initNewsListener() {
        for (i in 0 until 3) {
            /**
             * 精简代码
             */
            var imgName = "image_" + (i + 1)
            var resIdimg: Int =
                mContext.resources.getIdentifier(imgName, "id", mContext.packageName)
            val imgview: ImageView = itemView.findViewById(resIdimg)
            imgview.setOnClickListener {
                intoDetail(i, newsList)
            }

            var texName = "text_" + (i + 1)
            var resIdtext: Int =
                mContext.resources.getIdentifier(texName, "id", mContext.packageName)
            val textView: TextView = itemView.findViewById(resIdtext)
            textView.setOnClickListener {
                intoDetail(i, newsList)
            }
        }

    }

    private fun intoDetail(i: Int, newsList: MutableList<BaseSearchBean>) {
        if (newsList != null && newsList.size > 0) {
            val bean = newsList[i]
            val bundle = Bundle()
            bundle.putString("id", bean?.id)
            bundle.putString("outLinkUrl", bean?.shareUrl)
            bundle.putString("title", bean?.title)
            bundle.putString("describe", bean?.summary)
            bundle.putString("publish_time", null)
            if (bean?.cover != null && bean.cover.size > 0) {
                bundle.putString("icon", bean.cover[0])
            }
            TransitIntent.intentDetails(bean?.contentType, bundle)
        }
    }

    private fun toLikeCircle() {
        if (mCircleBean == null || allCircleNewsAdapter == null || allCircleNewsAdapter.getBusiness() == null) return
        allCircleNewsAdapter.getBusiness()?.collect(
            StringUtil.setStrText(mCircleBean?.id), Constants.TYPE_CIRCLE,
            if (mCircleBean!!.isLike == 0) 1 else 0, { type ->
                mCircleBean?.isLike = type
                EventBus.getDefault().post(
                    LikeCircleEvent(
                        mCircleBean?.id,
                        mCircleBean!!.isLike
                    )
                )
            }, mCircleBean?.mediaId, mCircleBean?.mediaType, mCircleBean?.pgcId
        )
    }

    fun setData(position: Int, circleBean: CircleBean?) {
        if (position == 0) {
            itemView.lin_root.setPadding(0, ScreenUtil.dip2px(mContext, 22f), 0, 0)
        } else {
            itemView.lin_root.setPadding(0, ScreenUtil.dip2px(mContext, 16f), 0, 0)
        }
        if (circleBean != null) {
            mCircleBean = circleBean
            GlideUtil.showImage(circleBean.cover, itemView.image_circle_avatar)
            itemView.tv_circle_name.text = StringUtil.setStrText(circleBean.circleName)
            likeUserAvatar(mContext, circleBean)
            likeIcon(circleBean)
            newsCover(mContext, circleBean)
            newsTitle(mContext)
        }

    }


    private fun likeIcon(circleBean: CircleBean) {

        if (circleBean.isLike == 0) itemView.iv_like.setImageResource(R.mipmap.icon_circle_unlike) else itemView.iv_like.setImageResource(
            R.mipmap.icon_circle_like
        )

        itemView.tv_like_num.text =
            "等" + StringUtil.setDiscussionNum(circleBean.likeCount) + "人喜欢"
    }

    fun setData(payloads: MutableList<Any>?) {
        val dataBundle = payloads!![0] as Bundle
        if (dataBundle != null) {
            val isLike = dataBundle.getInt("like_circle", 0)
            if (mCircleBean != null) {
                val refreshCircleBean = StringUtil.refreshCircleBean(mCircleBean, isLike)
                likeUserAvatar(mContext, refreshCircleBean)
                likeIcon(refreshCircleBean)
            }
        }
    }

    /**
     * 喜欢圈子的人的头像
     */
    private fun likeUserAvatar(mContext: Context, circleBean: CircleBean) {
        var likeUser: MutableList<UserBean> = circleBean.likeUser
        if (likeUser != null && likeUser.size > 0) {
            if (likeUser.size > 3) {
                likeUser = likeUser.subList(0, 3)
            }
            itemView.lin_user.visibility = View.VISIBLE
            when (likeUser.size) {
                1 -> {
                    itemView.rl_user_2.visibility = View.GONE
                    itemView.rl_user_3.visibility = View.GONE
                }

                2 -> {
                    itemView.rl_user_2.visibility = View.VISIBLE
                    itemView.rl_user_3.visibility = View.GONE
                }

                3 -> {
                    itemView.rl_user_2.visibility = View.VISIBLE
                    itemView.rl_user_3.visibility = View.VISIBLE
                }

                else -> {
                    likeUser = likeUser.subList(0, 3)
                    itemView.rl_user_2.visibility = View.VISIBLE
                    itemView.rl_user_3.visibility = View.VISIBLE
                }
            }
            for (i in 0 until likeUser.size) {
                /**
                 * 精简代码
                 */
                var imageName = "iv_user_" + (i + 1)
                var resId: Int =
                    mContext.resources.getIdentifier(imageName, "id", mContext.packageName)
                val imageView: ImageView = itemView.findViewById(resId)
                GlideUtil.showImage(likeUser[i].icon, imageView)
            }
        } else {
            itemView.lin_user.visibility = View.GONE
        }
    }

    /**
     * 关联圈子的内容的封面图
     * 当封面图为空的时候，也隐藏对应的控件
     */
    private fun newsCover(mContext: Context, circleBean: CircleBean) {
        newsList = circleBean.contents
        if (newsList != null && newsList.size > 0) {
            itemView.lin_news.visibility = View.VISIBLE
            when (newsList.size) {
                1 -> {
                    itemView.image_2.visibility = View.GONE
                    itemView.image_3.visibility = View.GONE
                    itemView.text_2.visibility = View.GONE
                    itemView.text_3.visibility = View.GONE
                }

                2 -> {
                    itemView.image_2.visibility = View.VISIBLE
                    itemView.image_3.visibility = View.GONE
                    itemView.text_2.visibility = View.VISIBLE
                    itemView.text_3.visibility = View.GONE
                }

                3 -> {
                    itemView.image_2.visibility = View.VISIBLE
                    itemView.image_3.visibility = View.VISIBLE
                    itemView.text_2.visibility = View.VISIBLE
                    itemView.text_3.visibility = View.VISIBLE
                }

                else -> {
                    newsList = newsList.subList(0, 3)
                    itemView.image_2.visibility = View.VISIBLE
                    itemView.image_3.visibility = View.VISIBLE
                    itemView.text_2.visibility = View.VISIBLE
                    itemView.text_3.visibility = View.VISIBLE
                }
            }
            for (i in 0 until newsList.size) {
                /**
                 * 精简代码
                 */
                var imageName = "image_" + (i + 1)
                var resId: Int =
                    mContext.resources.getIdentifier(imageName, "id", mContext.packageName)
                val imageView: ImageView = itemView.findViewById(resId)
                if (newsList[i] != null && newsList[i].cover != null && newsList[i].cover.size > 0) {
                    imageView.visibility = View.VISIBLE
                    val cover0 = newsList[i].cover[0]
                    GlideUtil.showImage(cover0, imageView)
                } else {
                    imageView.visibility = View.GONE
                }
            }
        } else {
            itemView.lin_news.visibility = View.GONE
        }

    }

    private fun newsTitle(mContext: Context) {
        if (newsList != null && newsList.size > 0) {
            for (i in 0 until newsList.size) {
                /**
                 * 精简代码
                 */
                var textName = "text_" + (i + 1)
                var resId: Int =
                    mContext.resources.getIdentifier(textName, "id", mContext.packageName)
                val textView: TextView = itemView.findViewById(resId)
                if (newsList[i] != null) {
                    textView.text = StringUtil.setStrText(newsList[i].title)
                } else {
                    textView.text = ""
                }
            }
        }
    }


}