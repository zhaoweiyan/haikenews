package com.lcworld.hai

import android.content.Context
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import butterknife.BindView
import butterknife.ButterKnife
import com.lcworld.haiwainet.R
import com.lcworld.haiwainet.framework.widget.video.HotCircleCardView
import com.lcworld.haiwainet.framework.widget.video.LiveCardView
import com.lcworld.haiwainet.framework.widget.video.MyCircleCardView
import com.lcworld.haiwainet.ui.home.adapter.BaseViewAdapter
import com.lcworld.haiwainet.ui.home.bean.WrapContent
import com.lcworld.haiwainet.ui.home.holder.BaseViewHolder
import com.lcworld.haiwainet.ui.video.adapter.RecommendVideoAdapter
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean
import kotlinx.android.synthetic.main.item_haicircle_mylike.*

class HaiCircleMyLikeHolder(itemView: View, context: Context, var adapter: BaseViewAdapter) :
    BaseViewHolder(itemView) {

    @BindView(R.id.lin_unlike_circle)
    lateinit var linUnlikeCircle: LinearLayout

    @BindView(R.id.lin_like_circle)
    lateinit var linLikeCircle: LinearLayout


    @BindView(R.id.hot_card)
    lateinit var hotCircleCardView: HotCircleCardView

    @BindView(R.id.view_space)
    lateinit var viewSpace: View

    @BindView(R.id.my_card)
    lateinit var myCircleCardView: MyCircleCardView

    @BindView(R.id.live_card)
    lateinit var liveCardView: LiveCardView

    /**
     * 右侧占位
     */
    @BindView(R.id.view_place)
    lateinit var viewPlace: View

    init {
        ButterKnife.bind(this, itemView)
        initListner()
    }

    private fun initListner() {
        linUnlikeCircle.visibility = View.GONE
        linUnlikeCircle.setOnClickListener {
            if (adapter.onSearchHaikeListener != null) {
                adapter.onSearchHaikeListener.onSearchHaike()
            }
        }
    }

    /**
     * 当是视频列表顶部圈子：
     * 1、你还没喜欢的圈子的布局隐藏
     * 2、最右边占位隐藏
     * 3、热门圈子和直播只要有一个隐藏，则喜欢的圈子隐藏，两个都隐藏，则喜欢的圈子也隐藏
     * 当是海友圈顶部圈子：
     *
     */
    override fun setData(content: WrapContent?, position: Int) {
        var topCircleCardBean = (content as? BaseSearchBean)?.topCircleCardBean

        topCircleCardBean?.let { hotCircleCardView.setData(it.circle) }
        topCircleCardBean?.let { liveCardView.setData(it.live) }
        myCircleCardView.setData(topCircleCardBean?.likeCircle ?: null, adapter)

        val hotCircle = topCircleCardBean?.circle
        val liveBean = topCircleCardBean?.live
        val likeCircle = topCircleCardBean?.likeCircle

        if (adapter is RecommendVideoAdapter) {
            linUnlikeCircle.visibility = View.GONE
            linLikeCircle.visibility = View.VISIBLE
            viewPlace.visibility = View.GONE
            myCircleCardView.visibility = View.GONE
            viewSpace.visibility = View.VISIBLE
            if (hotCircle != null && hotCircle.size > 0) {
                hotCircleCardView.visibility = View.VISIBLE
            } else {
                hotCircleCardView.visibility = View.GONE
            }

            if (liveBean != null && liveBean.size > 0) {
                liveCardView.visibility = View.VISIBLE
            } else {
                liveCardView.visibility = View.GONE
            }

            if (hotCircleCardView.visibility == View.GONE || liveCardView.visibility == View.GONE) {
                if (hotCircleCardView.visibility == View.GONE && liveCardView.visibility == View.GONE) {
                    myCircleCardView.visibility = View.GONE
                } else {
                    /**
                     * 视频列表的喜欢圈子必然是有值的
                     */
                    myCircleCardView.visibility = View.VISIBLE
                }
            } else {
                myCircleCardView.visibility = View.GONE
            }
        } else {
            liveCardView.visibility = View.GONE
            viewSpace.visibility = View.GONE
            if (likeCircle != null) {
                linUnlikeCircle.visibility = View.GONE
                linLikeCircle.visibility = View.VISIBLE
                if (likeCircle.id != null) {
                    myCircleCardView.visibility = View.VISIBLE
                } else {
                    myCircleCardView.visibility = View.GONE
                }
                if (hotCircle != null && hotCircle.size > 0) {
                    hotCircleCardView.visibility = View.VISIBLE
                    viewPlace.visibility = View.GONE
                } else {
                    hotCircleCardView.visibility = View.GONE
                    viewPlace.visibility = View.VISIBLE
                }
            } else {
                linUnlikeCircle.visibility = View.VISIBLE
                linLikeCircle.visibility = View.GONE
            }
        }

    }


    override fun setData(payloads: MutableList<Any>?) {

    }
}