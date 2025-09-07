package com.lcworld.haiwainet.ui.circle.fragment

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import butterknife.BindView
import cn.jzvd.Jzvd
import com.lcworld.haiwainet.R
import com.lcworld.haiwainet.contant.Constants
import com.lcworld.haiwainet.framework.base.BaseFragment
import com.lcworld.haiwainet.framework.livedata.BaseViewModel
import com.lcworld.haiwainet.framework.livedata.ItemViewModel
import com.lcworld.haiwainet.framework.util.StringUtil
import com.lcworld.haiwainet.ui.circle.adapter.BaseAllCircleAdapter
import com.lcworld.haiwainet.ui.circle.adapter.BaseCircleAdapter
import com.lcworld.haiwainet.ui.circle.model.CommonImpl
import com.lcworld.haiwainet.ui.circle.model.CommonModel
import com.lcworld.haiwainet.ui.circle.presenter.CommonPresenter
import com.lcworld.haiwainet.ui.circle.view.CommonView
import com.lcworld.haiwainet.ui.home.adapter.BaseViewAdapter
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean
import com.scwang.smartrefresh.layout.SmartRefreshLayout
import com.scwang.smartrefresh.layout.api.RefreshLayout
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener

class CommonFragment : BaseFragment<CommonModel, CommonView, CommonPresenter>(), CommonView,
    OnRefreshLoadMoreListener {

    @JvmField
    @BindView(R.id.smart_refresh_layout)
    var mRefreshLayout: SmartRefreshLayout? = null

    @JvmField
    @BindView(R.id.recycler)
    var mRecyclerView: RecyclerView? = null


    var activity: AppCompatActivity? = null
    var circleId: String = ""
    var sort: String? = ISAll

    var newsInfoAdapter: BaseViewAdapter? = null

    private var mList: MutableList<BaseSearchBean> = mutableListOf()

    var mCurrentPage: Int = 1
    var contentType: String =
        Constants.TYPE_VIDEO + "," + Constants.TYPE_SMALL_VIDEO + "," + Constants.TYPE_ARTICLE+ "," + Constants.TYPE_ALTAS+ "," + Constants.TYPE_FREASH

    companion object {
        @JvmStatic
        fun newInstance(
            mActivity: AppCompatActivity?,
            circleId: String,
            sort: String,
        ): CommonFragment {
            var fragment = CommonFragment()
            fragment.activity = mActivity
            fragment.circleId = circleId
            fragment.sort = sort
            return fragment
        }


        var ISAll: String = "isTop,releaseTimeStamp"
        var ISNew: String = "releaseTimeStamp"
        var ISHOT: String = "priority,releaseTimeStamp"
    }


    override fun onCreateView(inflater: LayoutInflater?, container: ViewGroup?): View {
        mView = inflater?.inflate(R.layout.fra_home_other, container, false)
        return mView
    }

    override fun createPresenter(): CommonPresenter {
        return CommonPresenter()
    }


    override fun createModel(): CommonModel {
        return CommonImpl()
    }

    override fun initView(view: View?) {
//        if (!EventBus.getDefault().isRegistered(this)) {
//            EventBus.getDefault().register(this)
//        }
        initAdapter()
        updateLiveData()

    }

    override fun dealLogicAfterInits() {
        mCurrentPage = 1
        request()
    }

    private fun initAdapter() {
        newsInfoAdapter =
            if (sort == ISAll) {
                BaseAllCircleAdapter(
                    activity,
                    mList,
                    this
                )
            } else {
                BaseCircleAdapter(
                    activity,
                    mList,
                    this
                )
            }

        mRefreshLayout?.setOnRefreshLoadMoreListener(this)
        mRefreshLayout?.setReboundDuration(100)
        mRefreshLayout?.isEnableRefresh = true
        mRecyclerView?.layoutManager = LinearLayoutManager(activity)
        newsInfoAdapter?.showTopAndBottom(true, false)
        mRecyclerView?.adapter = newsInfoAdapter

    }


    private fun updateLiveData() {
        val viewModel: ItemViewModel = BaseViewModel.getViewModel(viewModelStore)
        viewModel.listLiveData.observe(this, object : Observer<List<BaseSearchBean>> {
            override fun onChanged(mBaseBean: List<BaseSearchBean>?) {
                Thread(Runnable {
                    /**
                     * 这里报过异常，因为mList的第一条是横滑的条目，所以没有id，这里不再从0开始，从1开始
                     */
                    if (mBaseBean == null) return@Runnable
                    if (mList == null || mList.size <= 0) return@Runnable
                    for (mBean in mBaseBean) {
                        for (i in 0 until mList.size) {
                            if (StringUtil.setIntText(mList[i].id) == StringUtil.setIntText(mBean.id)
                            ) {
                                mList[i] = mBean
                            }
                        }
                    }
                    mActivity.runOnUiThread {
                        newsInfoAdapter?.notifyDataSetChanged()
                        if (viewModel != null) viewModel.removeAll()
                    }
                }).start()
            }
        })
    }

    fun request() {
        sort?.let {
            presenter.getCircleRelate(
                mCurrentPage,
                10,
                0,
                0,
                it,
                contentType,
                circleId
            )
        }
    }

    override fun loadDataFail() {
        mRefreshLayout?.finishLoadMore(0)
        mRefreshLayout?.finishRefresh(0)
    }

    override fun loadDataSuccess(beanList: List<BaseSearchBean>) {
        mRefreshLayout?.finishLoadMore(0)
        mRefreshLayout?.finishRefresh(0)

        if (mCurrentPage == 1) {
            mList.clear()
        }

        if (StringUtil.listIsEmpty(beanList)) {
            mRefreshLayout?.setNoMoreData(true)
            mRefreshLayout?.setEnableFooterFollowWhenLoadFinished(true)
        } else {
            if (beanList != null) {
                mList.addAll(beanList)
            }
            newsInfoAdapter?.notifyDataSetChanged()
            if (beanList.size >= 10) {
                mRefreshLayout?.setNoMoreData(false)
            } else {
                mRefreshLayout?.setNoMoreData(true)
                mRefreshLayout?.setEnableFooterFollowWhenLoadFinished(true)
            }
        }
    }

    override fun onRefresh(refreshLayout: RefreshLayout?) {
        mCurrentPage = 1
        request()
    }

    override fun onLoadMore(refreshLayout: RefreshLayout?) {
        mCurrentPage++;
        request()
    }

    fun refreshData() {
        mRecyclerView?.scrollToPosition(0)
        mRefreshLayout?.autoRefresh()
    }

    override fun setUserVisibleHint(isVisibleToUser: Boolean) {
        super.setUserVisibleHint(isVisibleToUser)
        Jzvd.goOnPlayOnPause()
    }

    override fun onDestroy() {
        super.onDestroy()
//        EventBus.getDefault().unregister(this)
    }
}