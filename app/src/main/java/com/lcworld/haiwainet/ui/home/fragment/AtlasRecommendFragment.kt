package com.lcworld.haiwainet.ui.home.fragment

import android.graphics.Rect
import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.lcworld.haiwainet.R
import com.lcworld.haiwainet.framework.base.BaseFragment
import com.lcworld.haiwainet.framework.util.AppUtils
import com.lcworld.haiwainet.framework.util.GlideUtil
import com.lcworld.haiwainet.framework.util.ScreenUtil
import com.lcworld.haiwainet.framework.util.StringUtil
import com.lcworld.haiwainet.ui.home.activity.ShowImagesActivity
import com.lcworld.haiwainet.ui.home.model.AtlasRecommendModel
import com.lcworld.haiwainet.ui.home.modelimpl.AtlasRecommendImpl
import com.lcworld.haiwainet.ui.home.presenter.AtlasRecommendPresenter
import com.lcworld.haiwainet.ui.home.view.AtlasRecommendView
import com.lcworld.haiwainet.ui.utils.TransitIntent
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean
import kotlinx.android.synthetic.main.fragment_atlas_recommend.view.*
import kotlinx.android.synthetic.main.recycler_item_atlas_recommend.view.*

class AtlasRecommendFragment : BaseFragment<AtlasRecommendModel, AtlasRecommendView, AtlasRecommendPresenter>(), AtlasRecommendView {

    private val ivBack by lazy { mView.iv_back }
    private val viewTopBar by lazy { mView.view_top_bar }

    private val gvAtlas by lazy { mView.gv_atlas }

    private val llSeeAgain by lazy { mView.ll_see_again }

    private val tvAgin by lazy { mView.tv_again }
    private val tvTopText by lazy { mView.tv_top_text }

    private val contentCode: String by lazy { arguments?.getString("contentCode", "") ?: "" }
    private val list: MutableList<BaseSearchBean> = mutableListOf()
    private var adapter: RecyclerView.Adapter<RecyclerView.ViewHolder>? = null
    override fun onCreateView(inflater: LayoutInflater?, container: ViewGroup?): View {
        mView = inflater?.inflate(R.layout.fragment_atlas_recommend, container, false)
        return mView
    }

    override fun createPresenter(): AtlasRecommendPresenter {
        return AtlasRecommendPresenter()
    }

    override fun createModel(): AtlasRecommendModel {
        return AtlasRecommendImpl()
    }

    override fun initView(view: View?) {

        StringUtil.setTypeFaceBold(tvAgin, mActivity)
        StringUtil.setTypeFaceBiao(tvTopText, mActivity)
        if (Build.VERSION.SDK_INT >= 19) {
            viewTopBar.layoutParams = android.widget.LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT,
                    AppUtils.getStatusBarHeight(mActivity))
        }
        adapter = gvAtlas.run {
            layoutManager = GridLayoutManager(mActivity, 2)
            addItemDecoration(object : RecyclerView.ItemDecoration() {
                override fun getItemOffsets(outRect: Rect, view: View, parent: RecyclerView, state: RecyclerView.State) {
                    super.getItemOffsets(outRect, view, parent, state)
                    if (parent.getChildAdapterPosition(view) and 1 == 0) {
                        outRect.set(ScreenUtil.dip2px(mActivity, 16f), ScreenUtil.dip2px(mActivity, 8f), ScreenUtil.dip2px(mActivity, 1.5f), ScreenUtil.dip2px(mActivity, 12f))
                    } else {
                        outRect.set(ScreenUtil.dip2px(mActivity, 1.5f), ScreenUtil.dip2px(mActivity, 8f), ScreenUtil.dip2px(mActivity, 16f), ScreenUtil.dip2px(mActivity, 12f))
                    }
                }
            })
            adapter = object : RecyclerView.Adapter<MyHolder>() {
                override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyHolder {
                    return MyHolder(LayoutInflater.from(mActivity).inflate(R.layout.recycler_item_atlas_recommend, parent, false))
                }

                override fun onBindViewHolder(holder: MyHolder, position: Int) {
                    holder.setData(position)
                }

                override fun getItemCount(): Int {
                    return list.size
                }
            }
            adapter
        }
        ivBack.setOnClickListener {
            mActivity.finish()
        }
        llSeeAgain.setOnClickListener {
            (mActivity as ShowImagesActivity).turnToFirstPage()
        }
    }

    inner class MyHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        init {
            itemView.setOnClickListener {
                val bundle = Bundle()
                bundle.putString("id", list[po].id)
                bundle.putString("mediaId",list[po].mediaId)
                bundle.putString("pgcId", list[po].pgcId)
                bundle.putString("mediaType", list[po].mediaType)
                TransitIntent.intentAlias(bundle)
                mActivity.finish()
            }
        }

        private var po = 0
        fun setData(position: Int) {
            po = position
            GlideUtil.showImage(list[position].cover[0], itemView.iv_content)
            StringUtil.setTypeFaceBiao(itemView.tv_title, mActivity)
            itemView.tv_title.text = list[position].title
        }
    }

    override fun dealLogicAfterInits() {
        presenter.getRecommend("CT002", contentCode)
    }

    override fun setData(data: MutableList<BaseSearchBean>) {
        list.clear()
        list.addAll(data)
        adapter?.notifyDataSetChanged()
    }

    override fun onError() {
        TODO("Not yet implemented")
    }
}

