package com.lcworld.haiwainet.ui.home.holder

import android.content.Context
import android.graphics.Rect
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import butterknife.BindView
import butterknife.ButterKnife
import butterknife.OnClick
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.lcworld.haiwainet.R
import com.lcworld.haiwainet.framework.spfs.UserData
import com.lcworld.haiwainet.framework.util.GlideUtil
import com.lcworld.haiwainet.framework.util.ScreenUtil
//import com.lcworld.haiwainet.framework.util.SensorsUtils
import com.lcworld.haiwainet.framework.util.StringUtil
import com.lcworld.haiwainet.framework.widget.RoundAngleImageView
import com.lcworld.haiwainet.framework.widget.dialog.PublishDailog
import com.lcworld.haiwainet.framework.widget.edit.bean.TagTopic
import com.lcworld.haiwainet.receiver.MessageEvent
import com.lcworld.haiwainet.ui.circle.bean.CircleBean
import com.lcworld.haiwainet.ui.home.adapter.BaseViewAdapter
import com.lcworld.haiwainet.ui.home.adapter.HorBaseViewAdapter
import com.lcworld.haiwainet.ui.home.bean.WrapContent
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdBean
import com.lcworld.haiwainet.ui.utils.BlurTransformation
import com.lcworld.haiwainet.ui.utils.TransitIntent
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean

import kotlinx.android.synthetic.main.item_special_image_multiple.view.*
import org.greenrobot.eventbus.EventBus

public class HorTopicHodler(itemView: View, var context: Context, adapter: HorBaseViewAdapter?) :
    BaseViewHolder(itemView) {

    private var newsInfo: AdBean? = null

    @BindView(R.id.hor_topic_img)
    lateinit var horTopicImg: RoundAngleImageView

    @BindView(R.id.hor_topic_content)
    lateinit var horTopicContent: TextView

    @BindView(R.id.hor_discussions_num)
    lateinit var horDiscussionsNum: TextView

    @BindView(R.id.hor_join_topic)
    lateinit var horJoinTopic: TextView
    @BindView(R.id.iv_bg)
    lateinit var ivBg: ImageView

    init {
        ButterKnife.bind(this, itemView)
    }

    @OnClick(R.id.lin_jump_detail, R.id.hor_join_topic)
    fun onclick(view: View) {
        when (view.id) {
            R.id.lin_jump_detail -> jumpTopicDetail()
            R.id.hor_join_topic -> joinDiscuss()
        }
    }

    private fun jumpTopicDetail() {
        intoDetailPage(context, newsInfo,null)
    }

    private fun joinDiscuss() {
        if (UserData.getNowToken() != null) {
//            SensorsUtils.tabClick("+")
            val tagTopic = TagTopic(newsInfo?.title, newsInfo?.fileCode)
            TransitIntent.intentRefreshResultActivity(tagTopic)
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
        horTopicContent.text = StringUtil.setStrText(newsInfo?.title)
        horDiscussionsNum.text = StringUtil.setDiscussionNum(newsInfo?.participateNum) + "条讨论"
        if(StringUtil.isNotNull(newsInfo?.horizontal)){
            GlideUtil.showImage(newsInfo?.horizontal, horTopicImg)
        }else{
            horTopicImg.setImageResource(R.mipmap.huati_moren)
        }
        Glide.with(context)
            .load(newsInfo?.horizontal)
            .apply(RequestOptions.bitmapTransform(BlurTransformation(25, 4)))
            .into(ivBg)
    }

    override fun setData(payloads: MutableList<Any>?) {
    }


}