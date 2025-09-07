package com.lcworld.haiwainet.ui.home.holder

import android.content.Context
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import butterknife.BindView
import butterknife.ButterKnife
import butterknife.OnClick
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.lcworld.haiwainet.R
import com.lcworld.haiwainet.framework.spfs.UserData
import com.lcworld.haiwainet.framework.util.GlideUtil
//import com.lcworld.haiwainet.framework.util.SensorsUtils
import com.lcworld.haiwainet.framework.util.StringUtil
import com.lcworld.haiwainet.framework.widget.RoundAngleImageView
import com.lcworld.haiwainet.receiver.MessageEvent
import com.lcworld.haiwainet.ui.circle.activitiy.FindCircleActivtiy
import com.lcworld.haiwainet.ui.circle.bean.CircleBean
import com.lcworld.haiwainet.ui.home.adapter.HorBaseViewAdapter
import com.lcworld.haiwainet.ui.home.bean.WrapContent
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdBean
import com.lcworld.haiwainet.ui.utils.BlurTransformation
import com.lcworld.haiwainet.ui.utils.TransitIntent
import kotlinx.android.synthetic.main.item_special_image_multiple.view.*
import org.greenrobot.eventbus.EventBus

public class HorCircleHodler(itemView: View, var context: Context, adapter: HorBaseViewAdapter?) :
    BaseViewHolder(itemView) {

    private var newsInfo: AdBean? = null

    @BindView(R.id.hor_circle_img)
    lateinit var horCircleImg: RoundAngleImageView

    @BindView(R.id.hor_circle_title)
    lateinit var horCircleTitle: TextView
    @BindView(R.id.hor_circle_content)
    lateinit var horCircleContent: TextView

    @BindView(R.id.hor_discussions_num)
    lateinit var horDiscussionsNum: TextView

    @BindView(R.id.hor_join_circle)
    lateinit var horJoinCircle: TextView

    @BindView(R.id.iv_bg)
    lateinit var ivBg: ImageView


    init {
        ButterKnife.bind(this, itemView)
    }

    @OnClick(R.id.lin_jump_detail, R.id.hor_join_circle)
    fun onclick(view: View) {
        when (view.id) {
            R.id.lin_jump_detail -> jumpCircleDetail()
            R.id.hor_join_circle -> joinDiscuss()
        }
    }

    private fun jumpFindCircle() {
        TransitIntent.intentFindCircleActivtiy(null, FindCircleActivtiy.commendCirlceId, 0, false)
    }

    private fun jumpCircleDetail() {
        TransitIntent.intentCircleDetailActivtiy(StringUtil.setIntText(newsInfo?.fileCode))
    }

    private fun joinDiscuss() {

        if (UserData.getNowToken() != null) {
//            SensorsUtils.tabClick("+")
            var circleBean= CircleBean()
            circleBean.id = newsInfo?.fileCode
            circleBean.circleName = newsInfo?.title
            circleBean.cover = newsInfo?.horizontal
            EventBus.getDefault()
                .post(MessageEvent<Any?>(MessageEvent.PUBLISH_CIRCLE, circleBean))
        } else {
            TransitIntent.intentLoginActivity(context, null)
        }

    }

    override fun setData(content: WrapContent?, position: Int) {

        if (content is AdBean) {
            newsInfo = content
        }
        if (newsInfo == null) {
            return
        }
        horCircleTitle.text = StringUtil.setStrText(newsInfo?.title)
        horCircleContent.text = StringUtil.setStrText(newsInfo?.advertText)
        horDiscussionsNum.text = StringUtil.setDiscussionNum(newsInfo?.likeCount) + "人喜欢"
        GlideUtil.showImage(newsInfo?.horizontal, horCircleImg)
        Glide.with(context)
            .load(newsInfo?.horizontal)
            .apply(RequestOptions.bitmapTransform(BlurTransformation(25, 4)))
            .into(ivBg)
    }

    override fun setData(payloads: MutableList<Any>?) {
    }


}