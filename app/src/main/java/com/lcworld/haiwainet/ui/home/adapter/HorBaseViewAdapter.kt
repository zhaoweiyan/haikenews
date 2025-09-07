package com.lcworld.haiwainet.ui.home.adapter

import android.content.Context
import android.graphics.Typeface
import android.os.Bundle
import android.text.SpannableString
import android.text.Spanned
import android.text.TextUtils
import android.text.style.RelativeSizeSpan
import android.text.style.StyleSpan
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.lcworld.haiwainet.R
import com.lcworld.haiwainet.contant.Constants
import com.lcworld.haiwainet.framework.spfs.UserData
import com.lcworld.haiwainet.framework.util.LogUtils
import mvp.cn.common.MvpView
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness
import com.lcworld.haiwainet.ui.home.bean.WrapContent
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean
//import com.lcworld.haiwainet.framework.util.SensorsUtils
import com.lcworld.haiwainet.framework.util.StringUtil
import com.lcworld.haiwainet.framework.util.ToastUtil
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdBean
import com.lcworld.haiwainet.ui.utils.TransitIntent
import com.lcworld.haiwainet.ui.home.busines.SensorViewWebNewsDetailEvent
import com.lcworld.haiwainet.ui.home.holder.*

/**
 * 推荐横滑所有列表adapter的基类，每增加一种类型，在这个类中添加，具体的数据填充交给holder
 */
class HorBaseViewAdapter(
    var context: Context,
    var channelId: String?,
    var lists: List<AdBean>?
) : RecyclerView.Adapter<BaseViewHolder>() {
    var searchText = ""
    var business: ContentServiceBusiness? = null
    var showTopAndBottom = false
        private set


    override fun getItemCount(): Int {
        return if (lists == null) {
            0
        } else lists!!.size
    }


    override fun getItemViewType(position: Int): Int {
        return getItemType(position)
    }

    /**
     * 条目类型
     *
     * @param position
     * @return
     */
    private fun getItemType(position: Int): Int {
        val adBean: AdBean? = lists?.get(position)
        return lists?.get(position)!!.contentDetailsType
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BaseViewHolder {
        return when (viewType) {
            ContentDetailsType.NEWS,
            ContentDetailsType.ATLAS,
            ContentDetailsType.UGC,
            ContentDetailsType.OUT_LINK,
            -> HorImg1Holder(
                LayoutInflater.from(
                    context
                ).inflate(R.layout.item_hor_home_news_image1_text, parent, false),
                context,
                this
            )
            ContentDetailsType.VIDEO,
            ContentDetailsType.SMALL_VIDEO,
            -> HorVideoHolder(
                LayoutInflater.from(
                    context
                ).inflate(R.layout.item_hor_home_news_image1_text, parent, false),
                context,
                this
            )
            ContentDetailsType.SPECIAL,
            -> HorSpecialHolder(
                LayoutInflater.from(
                    context
                ).inflate(R.layout.item_hor_home_news_image1_text, parent, false),
                context,
                this
            )
            ContentDetailsType.CIRCLE -> HorCircleHodler(
                LayoutInflater.from(
                    context
                ).inflate(R.layout.item_hor_circle_text, parent, false),
                context,
                this
            )

            ContentDetailsType.TOPIC -> HorTopicHodler(
                LayoutInflater.from(
                    context
                ).inflate(R.layout.item_hor_topic_text, parent, false),
                context,
                this
            )

            else -> HorImg1Holder(
                LayoutInflater.from(context)
                    .inflate(R.layout.item_hor_home_news_image1_text, parent, false),
                context,
                this
            )
        }
    }

    override fun onBindViewHolder(holder: BaseViewHolder, position: Int) {
        holder.setData(getData(position), position)
    }

    /**
     * 获取包装数据
     *
     * @param position
     * @return
     */
    protected open fun getData(position: Int): WrapContent? {
        return if (lists != null && lists!![position] == null) {
            AdBean()
        } else lists?.get(position)
    }

    fun setSearchTextLight(tvTitle: TextView, title: String?) {
        if (TextUtils.isEmpty(searchText)) {
            tvTitle.text = title
        } else {
            tvTitle.text = StringUtil.setTextColor(title, "#1E87FF", searchText)
        }
    }

    fun setData(adbeanList: List<AdBean>?) {
        this.lists = adbeanList;
    }

}