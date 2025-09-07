package com.lcworld.haiwainet.ui.home.holder

import android.content.Context
import android.view.View
import butterknife.BindView
import butterknife.ButterKnife
import butterknife.OnClick
import com.lcworld.haiwainet.R
import com.lcworld.haiwainet.framework.util.AppUtils
import com.lcworld.haiwainet.framework.util.DensityUtils
import com.lcworld.haiwainet.framework.util.ScreenUtil
import com.lcworld.haiwainet.framework.widget.video.SpecialCardView
import com.lcworld.haiwainet.ui.home.adapter.BaseViewAdapter
import com.lcworld.haiwainet.ui.home.bean.WrapContent
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean
import kotlinx.android.synthetic.main.item_haicircle_mylike.*

class SpecialVideoHolder(itemView: View, var mContext: Context, var adapter: BaseViewAdapter) :
    BaseViewHolder(itemView) {

    @BindView(R.id.subject_card_view1)
    lateinit var specialCardView1: SpecialCardView

    @BindView(R.id.subject_card_view2)
    lateinit var specialCardView2: SpecialCardView

    @BindView(R.id.subject_card_view3)
    lateinit var specialCardView3: SpecialCardView

    init {
        ButterKnife.bind(this, itemView)
        initView(itemView);
    }

    private fun initView(itemView: View) {
        val threeImageWidth =
            (AppUtils.getScreenWidth(mContext) - DensityUtils.dip2px(mContext, 48f)) / 3
        val params1 = specialCardView1.layoutParams
        params1.width = threeImageWidth
        specialCardView1.layoutParams = params1
        val params2 = specialCardView2.layoutParams
        params2.width = threeImageWidth
        specialCardView2.layoutParams = params2
        val params3 = specialCardView3.layoutParams
        params3.width = threeImageWidth
        specialCardView3.layoutParams = params3
        /**
         * 背景图片大小总是无法适应适配率，所以使用了专题卡片的高度去设置背景图大小（背景图就是整体view的大小） 20240712 禅道14768
         */
        val params4 = itemView.layoutParams
        val with = (AppUtils.getScreenWidth(mContext) - DensityUtils.dip2px(mContext, 48f)) / 3;
        params4.height = with * 146 / 109 + ScreenUtil.dip2px(mContext, 26f + 16f+20)
        itemView.layoutParams = params4
    }


    @OnClick(R.id.lin_change)
    fun click(view: View) {
        when (view.id) {
            R.id.lin_change -> {
                if (adapter.onSearchHaikeListener != null) {
                    adapter.onSearchHaikeListener.onSearchHaike()
                }
            }
        }
    }

    /**
     * 根据需求和讨论结果，这里的专题specialList必然会有值
     */
    override fun setData(content: WrapContent?, position: Int) {

        var specialList = (content as? BaseSearchBean)?.specialList as? MutableList<BaseSearchBean>
        if (specialList?.isNotEmpty() == true) {

            if (specialList[0] != null) {
                specialCardView1.setData(specialList[0], adapter)
            }
            if (specialList[1] != null) {
                specialCardView2.setData(specialList[1], adapter)
            }
            if (specialList[2] != null) {
                specialCardView3.setData(specialList[2], adapter)
            }

        }

    }


    override fun setData(payloads: MutableList<Any>?) {

    }
}