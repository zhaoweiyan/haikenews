package com.lcworld.haiwainet.ui.home.holder

import android.content.Context
import android.view.View
import com.lcworld.haiwainet.ui.home.adapter.HorBaseViewAdapter
import com.lcworld.haiwainet.ui.home.bean.WrapContent

class HorSpecialHolder(itemView: View?, context: Context?, adapter: HorBaseViewAdapter?) :
    HorImg1Holder(itemView, context, adapter) {

    override fun setData(content: WrapContent?, position: Int) {
        super.setData(content, position)
        horSpecialTag.visibility = View.VISIBLE
    }

    override fun setData(payloads: MutableList<Any>?) {
    }
}