package com.lcworld.haiwainet.ui.home.holder

import android.content.Context
import android.graphics.Rect
import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import butterknife.BindView
import butterknife.ButterKnife
import butterknife.OnClick
import com.lcworld.haiwainet.R
import com.lcworld.haiwainet.framework.util.LogUtils
import com.lcworld.haiwainet.framework.util.ScreenUtil
import com.lcworld.haiwainet.framework.util.StringUtil
import com.lcworld.haiwainet.ui.home.adapter.BaseViewAdapter
import com.lcworld.haiwainet.ui.home.adapter.HorBaseViewAdapter
import com.lcworld.haiwainet.ui.home.bean.WrapContent
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdBean
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean
import kotlinx.android.synthetic.main.item_special_image_multiple.view.*

public class HorRecommendHodler(
    itemView: View,
    context: Context,
    var baseViewAdapter: BaseViewAdapter,
) :
    BaseViewHolder(itemView) {

    private var horBaseViewAdapter: HorBaseViewAdapter


    @BindView(R.id.line)
    lateinit var viewLine: View

    @BindView(R.id.spacing)
    lateinit var space: View

    @BindView(R.id.lins_root)
    lateinit var linsRoot: LinearLayout


    @BindView(R.id.recycler_view)
    lateinit var mRecyclerView: RecyclerView

    private var newsInfo: BaseSearchBean? = null
    private var positionI = 0
    private var promotionList: List<AdBean>? = null

    init {

        ButterKnife.bind(this, itemView)

        mRecyclerView.layoutManager = LinearLayoutManager(
            context,
            LinearLayoutManager.HORIZONTAL,
            false
        )

        horBaseViewAdapter = HorBaseViewAdapter(context, "1", promotionList)

        val dp16 = ScreenUtil.dip2px(context, 16f)
        val dp8 = ScreenUtil.dip2px(context, 8f)
        mRecyclerView.addItemDecoration(object : RecyclerView.ItemDecoration() {
            override fun getItemOffsets(
                outRect: Rect,
                view: View,
                parent: RecyclerView,
                state: RecyclerView.State,
            ) {
                super.getItemOffsets(outRect, view, parent, state)
                val layoutManager = parent.layoutManager as LinearLayoutManager?
                val p = layoutManager!!.getPosition(view)
                if (p == 0) {
                    outRect.left = dp16
                }
                outRect.right = dp8
            }
        })
        mRecyclerView.setAdapter(horBaseViewAdapter)
    }

    override fun setData(content: WrapContent?, position: Int) {
        newsInfo = content as BaseSearchBean?
        promotionList = newsInfo?.promotionList
        positionI = position
        baseViewAdapter.setDivide(position, viewLine, space, linsRoot, this)
        horBaseViewAdapter.setData(promotionList)
        mRecyclerView.layoutManager?.scrollToPosition(0)
        horBaseViewAdapter.notifyDataSetChanged()
    }

    override fun setData(payloads: MutableList<Any>?) {
    }


}