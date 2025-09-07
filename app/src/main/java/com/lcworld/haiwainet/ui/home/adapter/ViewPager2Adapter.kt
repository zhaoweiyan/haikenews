package com.lcworld.haiwainet.ui.home.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.lcworld.haiwainet.R
import com.lcworld.haiwainet.framework.util.GlideUtil
import com.lcworld.haiwainet.framework.util.StringUtil
import com.lcworld.haiwainet.ui.circle.bean.CircleBean
import com.lcworld.haiwainet.ui.utils.TransitIntent
import kotlinx.android.synthetic.main.pager_item.view.*

class ViewPager2Adapter(private var circleBeanList: List<CircleBean>?) :
    RecyclerView.Adapter<ViewPager2Adapter.ViewHolder>() {


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.pager_item, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(circleBeanList?.get(position) ?: CircleBean())
    }

    override fun getItemCount(): Int =

        if (circleBeanList?.isNotEmpty() == true) circleBeanList!!.size else 0

    fun setData(circleBeanList: List<CircleBean>?) {
        this.circleBeanList = circleBeanList
        notifyDataSetChanged()
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        fun bind(circleBean: CircleBean) {
            GlideUtil.showImage(circleBean.cover, itemView.cover_image)
            itemView.circle_title.text = StringUtil.setStrText(circleBean.circleName)
            itemView.setOnClickListener { TransitIntent.intentCircleDetailActivtiy(circleBean?.id) }
        }
    }
}