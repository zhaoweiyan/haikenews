package com.lcworld.haiwainet.ui.circle.fragment

import android.graphics.Typeface
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import butterknife.BindView
import cn.jzvd.Jzvd
import com.lcworld.haiwainet.R
import com.lcworld.haiwainet.contant.Constants
import com.lcworld.haiwainet.event.LikeCircleEvent
import com.lcworld.haiwainet.framework.base.BaseFragment
import com.lcworld.haiwainet.framework.spfs.UserData
import com.lcworld.haiwainet.framework.util.LogUtils
import com.lcworld.haiwainet.framework.util.StringUtil
import com.lcworld.haiwainet.ui.circle.adapter.AllCircleNewsAdapter
import com.lcworld.haiwainet.ui.circle.adapter.BaseCircleAdapter
import com.lcworld.haiwainet.ui.circle.adapter.LikeCircleAdapter
import com.lcworld.haiwainet.ui.circle.bean.CircleBean
import com.lcworld.haiwainet.ui.circle.model.MyCircleNewsImpl
import com.lcworld.haiwainet.ui.circle.model.MyCircleNewsModel
import com.lcworld.haiwainet.ui.circle.presenter.MyCircleNewsPresenter
import com.lcworld.haiwainet.ui.circle.view.MyCircleNewsView
import com.lcworld.haiwainet.ui.home.WrapContentLinearLayoutManager
import com.lcworld.haiwainet.ui.home.adapter.BaseViewAdapter
import com.lcworld.haiwainet.ui.utils.TransitIntent
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean
import com.scwang.smartrefresh.layout.SmartRefreshLayout
import com.scwang.smartrefresh.layout.api.RefreshLayout
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener
import org.greenrobot.eventbus.EventBus
import org.greenrobot.eventbus.Subscribe

class MyCircleNewsFragment :
    BaseFragment<MyCircleNewsModel, MyCircleNewsView, MyCircleNewsPresenter>(), MyCircleNewsView,
    OnRefreshLoadMoreListener {

    private var isMyLikeCircle: Boolean = false

    @JvmField
    @BindView(R.id.smart_refresh_layout)
    var mRefreshLayout: SmartRefreshLayout? = null

    @JvmField
    @BindView(R.id.tv_all_circle)
    var tvAllCircle: TextView? = null

    @JvmField
    @BindView(R.id.tv_like_circle)
    var tvLikeCircle: TextView? = null


    @JvmField
    @BindView(R.id.recycler)
    var mRecyclerView: RecyclerView? = null

    var topCircleBean: BaseSearchBean? = null

    var activity: AppCompatActivity? = null

    var newsInfoAdapter: BaseViewAdapter? = null
    var allCircleNewsAdapter: AllCircleNewsAdapter? = null

    private var mMyList: MutableList<BaseSearchBean> = mutableListOf()
    private var mAllList: MutableList<CircleBean> = mutableListOf()

    var mCurrentPage: Int = 1

    /**
     * 需求类型 图文-单图/三图/大图/无图、视频、小视频、新鲜事
     */
    var contentType: String =
        Constants.TYPE_ARTICLE + "," + Constants.TYPE_VIDEO + "," + Constants.TYPE_FREASH + "," + Constants.TYPE_SMALL_VIDEO + "," + Constants.TYPE_ALTAS

    companion object {
        @JvmStatic
        fun newInstance(
            mActivity: AppCompatActivity?,
        ): MyCircleNewsFragment {
            var fragment = MyCircleNewsFragment()
            fragment.activity = mActivity
            return fragment
        }

    }


    override fun onCreateView(inflater: LayoutInflater?, container: ViewGroup?): View {
        mView = inflater?.inflate(R.layout.fra_hai_circle, container, false)
        return mView
    }

    override fun createPresenter(): MyCircleNewsPresenter {
        return MyCircleNewsPresenter()
    }


    override fun createModel(): MyCircleNewsModel {
        return MyCircleNewsImpl()
    }

    override fun initView(view: View?) {
        if (!EventBus.getDefault().isRegistered(this)) EventBus.getDefault().register(this)

        mRefreshLayout?.setOnRefreshLoadMoreListener(this)
        mRefreshLayout?.setReboundDuration(100)
        mRefreshLayout?.isEnableRefresh = true
        mRecyclerView?.layoutManager = WrapContentLinearLayoutManager(activity)

        initAllAdapter()

        tvAllCircle?.setOnClickListener { allClick() }
        tvLikeCircle?.setOnClickListener { mylikeClick() }
    }

    override fun dealLogicAfterInits() {
        mCurrentPage = 1
        mRefreshLayout?.autoRefresh()
    }

    fun allClick() {
        mRefreshLayout?.finishRefresh(0)
        if (isMyLikeCircle) {
            initAllAdapter()
        }
        mRecyclerView?.scrollToPosition(0)
        mRefreshLayout?.autoRefresh()
    }

    fun mylikeClick() {
        mRefreshLayout?.finishRefresh()
        mRecyclerView?.scrollToPosition(0)
        if (UserData.getNowToken() != null) {
            if (!isMyLikeCircle) {
                initMyAdapter()
                request()
            } else {
                mRefreshLayout?.autoRefresh()
            }
        } else {
            TransitIntent.intentLoginActivity(mActivity, null)
        }

    }


    private fun initAllAdapter() {
        mAllList.clear()
        allCircleNewsAdapter = AllCircleNewsAdapter(mActivity, mAllList, this)
        mRecyclerView?.adapter = allCircleNewsAdapter
        isMyLikeCircle = false

        setTextTab(tvAllCircle, tvLikeCircle)
    }


    private fun initMyAdapter() {
        mMyList.clear()
        isMyLikeCircle = true
        /**
         * 18 顶部圈子
         */
        topCircleBean = BaseSearchBean()
        topCircleBean?.contentType = "18"
        mMyList.add(topCircleBean as BaseSearchBean)
        newsInfoAdapter = LikeCircleAdapter(mActivity, mMyList, this)
        mRecyclerView?.adapter = newsInfoAdapter


        newsInfoAdapter?.setonSearchHaikeListener {
            allClick()
        }
        newsInfoAdapter?.showTopAndBottom(true, false)
        setTextTab(tvLikeCircle, tvAllCircle)
    }

    private fun setTextTab(selectTextView: TextView?, unSelectTextView: TextView?) {

        selectTextView?.background =
            ContextCompat.getDrawable(mActivity, R.drawable.shape2_0096e0_90)
        selectTextView?.setTextColor(ContextCompat.getColor(mActivity, R.color.a0096e0))
        selectTextView?.typeface = Typeface.DEFAULT_BOLD

        unSelectTextView?.background =
            ContextCompat.getDrawable(mActivity, R.drawable.shape2_d8d8d8_80)
        unSelectTextView?.setTextColor(ContextCompat.getColor(mActivity, R.color.a19191B_50))
        unSelectTextView?.typeface = Typeface.DEFAULT
    }

    fun request() {
        if (!isMyLikeCircle) {
            presenter?.getAllCircle(mCurrentPage)
        } else {
            if (mCurrentPage == 1) presenter?.getMyCircle(1)
            presenter?.getCircleLike(mCurrentPage, 10, 1, "releaseTimeStamp", contentType)
        }

    }

    override fun getCircleLikeFail() {
        mRefreshLayout?.finishLoadMore(0)
        mRefreshLayout?.finishRefresh(0)
    }

    override fun getCircleLikeSucc(beanList: List<BaseSearchBean>) {
        mRefreshLayout?.finishLoadMore(0)
        mRefreshLayout?.finishRefresh(0)

        if (mCurrentPage == 1 && mMyList != null && mMyList.size > 1) {
            mMyList.subList(1, mMyList.size).clear()
        }

        if (StringUtil.listIsEmpty(beanList)) {
            newsInfoAdapter?.notifyDataSetChanged()
            mRefreshLayout?.setNoMoreData(true)
            mRefreshLayout?.setEnableFooterFollowWhenLoadFinished(true)
        } else {
            if (beanList != null) {
                mMyList.addAll(beanList)
            }
            /**
             * 使用notifyDataSetChanged刷新，不闪屏
             * newsInfoAdapter.notifyItemRangeChanged(1, mList.size - 1)总是闪屏，使用这个方法需要去掉动画recyclerview.setItemAnimator(null);
             * 去掉动画会让banner出现空白，但列表不会闪烁，加上动画会闪烁，但banner不会出现空白
             */
            newsInfoAdapter?.notifyDataSetChanged()
            if (beanList.size >= 10) {
                mRefreshLayout?.setNoMoreData(false)
            } else {
                mRefreshLayout?.setNoMoreData(true)
                mRefreshLayout?.setEnableFooterFollowWhenLoadFinished(true)
            }
        }
    }

    override fun getAllCircleNewsSucc(beanList: List<CircleBean>) {
        mRefreshLayout?.finishLoadMore(0)
        mRefreshLayout?.finishRefresh(0)

        if (mCurrentPage == 1) mAllList.clear()

        if (StringUtil.listIsEmpty(beanList)) {
            mRefreshLayout?.setNoMoreData(true)
            mRefreshLayout?.setEnableFooterFollowWhenLoadFinished(true)
        } else {
            if (beanList != null) {
                mAllList.addAll(beanList)
            }
            /**
             * 使用notifyDataSetChanged刷新，不闪屏
             * newsInfoAdapter.notifyItemRangeChanged(1, mList.size - 1)总是闪屏，使用这个方法需要去掉动画recyclerview.setItemAnimator(null);
             * 去掉动画会让banner出现空白，但列表不会闪烁，加上动画会闪烁，但banner不会出现空白
             */
            allCircleNewsAdapter?.notifyDataSetChanged()
            if (beanList.size >= 10) {
                mRefreshLayout?.setNoMoreData(false)
            } else {
                mRefreshLayout?.setNoMoreData(true)
                mRefreshLayout?.setEnableFooterFollowWhenLoadFinished(true)
            }
        }
    }

    override fun getAllCircleNewsFail() {

    }

    override fun onRefresh(refreshLayout: RefreshLayout?) {
        mCurrentPage = 1
        request()
    }

    override fun onLoadMore(refreshLayout: RefreshLayout?) {
        mCurrentPage++;
        request()
    }


    /**
     * 我的圈子有且只能有一条
     * 加完以后继续加热门圈子
     */
    override fun getMyCircleSucc(circleBean: List<CircleBean>) {
        val baseSearchBean = mMyList[0]
        if ("18" == baseSearchBean.contentType) {
            if (circleBean != null && circleBean.isNotEmpty()) {
                baseSearchBean.topCircleCardBean.likeCircle = circleBean[0]
            } else {
                baseSearchBean.topCircleCardBean.likeCircle = null
            }
        }
        presenter.getHotCircle(1)
    }

    override fun getHotCircleSucc(circleBean: List<CircleBean>) {
        val baseSearchBean = mMyList[0]
        if ("18" == baseSearchBean.contentType) {
            baseSearchBean.topCircleCardBean.circle =
                if (circleBean.size < 3) circleBean as MutableList<CircleBean> else circleBean.subList(
                    0,
                    3
                ) as MutableList<CircleBean>
        }
        newsInfoAdapter?.notifyItemChanged(0)
    }

    override fun getMyCircleFail() {

    }

    override fun doClickRefresh() {
        mRecyclerView?.scrollToPosition(0)
        mRefreshLayout?.autoRefresh()
    }


    override fun getHotCircleFail() {
        newsInfoAdapter?.notifyItemChanged(0)
    }


    override fun setUserVisibleHint(isVisibleToUser: Boolean) {
        super.setUserVisibleHint(isVisibleToUser)
        Jzvd.goOnPlayOnPause()
    }

    /**
     * 我喜欢的列表的圈子都是默认喜欢的，是红心，不用后端给字段
     */
    @Subscribe
    fun eventMessage(event: LikeCircleEvent) {
        if (isMyLikeCircle) {
            if (mMyList == null || mMyList.size <= 0) {
                return
            }
            if ("-1" == event.circleId) {
                mRefreshLayout?.autoRefresh()
            } else {
                for (i in mMyList.indices) {
                    var baseSearchBean = mMyList[i]
                    if (baseSearchBean.likeCircle != null && baseSearchBean.likeCircle.id != null && event.circleId == baseSearchBean.likeCircle.id) {
                        val dataBundle = Bundle()
                        dataBundle.putInt("like_circle", event.isLike)
                        baseSearchBean.isLike = event.isLike
                        newsInfoAdapter?.notifyItemChanged(i, dataBundle)
                    }

                }
            }

        } else {
            if (mAllList == null || mAllList.size <= 0) {
                return
            }
            for (i in mAllList.indices) {
                var circleBean = mAllList[i]
                if (event.circleId == circleBean.id) {
                    val dataBundle = Bundle()
                    dataBundle.putInt("like_circle", event.isLike)
                    circleBean.isLike = event.isLike
                    allCircleNewsAdapter?.notifyItemChanged(i, dataBundle)
                }
            }
        }

    }

    override fun onDestroy() {
        super.onDestroy()
        if (EventBus.getDefault().isRegistered(this))
            EventBus.getDefault().unregister(this)
    }

}