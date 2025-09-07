package com.lcworld.haiwainet.ui.circle.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.lcworld.haiwainet.R
import com.lcworld.haiwainet.ui.circle.bean.CircleBean
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness
import mvp.cn.common.MvpView


class AllCircleNewsAdapter(
    var mContext: Context,
    private var mAllList: MutableList<CircleBean>,
    mvpView: MvpView,
) : RecyclerView.Adapter<AllCircleNewsHolder>() {

    private var business: ContentServiceBusiness? = null

    init {
        if (business == null) {
            business = ContentServiceBusiness(mContext, mvpView)
        }
    }

    fun getBusiness(): ContentServiceBusiness? {
        return business
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AllCircleNewsHolder {
        return AllCircleNewsHolder(
            mContext,
            LayoutInflater.from(mContext).inflate(R.layout.item_all_circle_news, null)
            ,this
        )
    }

    override fun getItemCount(): Int {
        return if (mAllList.isNullOrEmpty()) 0 else mAllList.size
    }

    override fun onBindViewHolder(holder: AllCircleNewsHolder, position: Int) {
        val circleBean = mAllList?.get(position)
        holder.setData(position,circleBean)
    }

    override fun onBindViewHolder(
        holder: AllCircleNewsHolder,
        position: Int,
        payloads: MutableList<Any>,
    ) {
        super.onBindViewHolder(holder, position, payloads)
        if (payloads.isEmpty()) {
            super.onBindViewHolder(holder, position, payloads)
        } else {
            holder.setData(payloads)
        }
    }
}