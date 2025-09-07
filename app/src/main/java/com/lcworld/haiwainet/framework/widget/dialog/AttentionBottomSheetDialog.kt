package com.lcworld.haiwainet.framework.widget.dialog

import android.content.Context
import android.os.Bundle
import android.text.Editable
import android.text.TextUtils
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.FragmentManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.lcworld.haiwainet.R
import com.lcworld.haiwainet.framework.network.BaseDataResponse
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper
import com.lcworld.haiwainet.framework.spfs.UserData
import com.lcworld.haiwainet.framework.util.StringUtil
import com.lcworld.haiwainet.ui.home.bean.SearchHaikeHaoBean
import com.lcworld.haiwainet.ui.home.response.SearchHaikeHaoResponse
import com.lcworld.haiwainet.ui.mine.adapter.SearchAttAdapter
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness
import com.lcworld.haiwainet.ui.utils.Utils
import com.lcworld.haiwainet.ui.video.response.AttentionBean
import com.scwang.smartrefresh.layout.api.RefreshLayout
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener
import kotlinx.android.synthetic.main.dialog_huati.*
import kotlinx.android.synthetic.main.dialog_search.*
import kotlinx.android.synthetic.main.dialog_title.*

class AttentionBottomSheetDialog(val mContext: Context) : BaseBottomSheetDialog() {


    private var isFirst: Boolean = true;
    private lateinit var searchText: String
    private var adapter: SearchAttAdapter? = null
    private var current = 1
    private val huatiBeanList: MutableList<Any> = mutableListOf()
    private var mLayoutManager: LinearLayoutManager? = null

    private var hasMyAttData = true

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.dialog_huati, container)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initView()
    }

    private fun initView() {
        val business = ContentServiceBusiness(context, null)
        mLayoutManager = LinearLayoutManager(activity, LinearLayoutManager.VERTICAL, false)
        lv_huati.layoutManager = mLayoutManager
        samrt_refresh.isNestedScrollingEnabled = false   //解决滑动冲突
        adapter = SearchAttAdapter(huatiBeanList, business, context, "")
        lv_huati.adapter = adapter
        tv_title.text = "联系人"
        et_search.hint = "搜索用户昵称"
        tv_no.text = "暂无数据"
        StringUtil.setTypeFaceBold(tv_title, mContext)
        iv_clear.visibility = View.GONE
        initLisnter()
    }

    private fun initLisnter() {
        samrt_refresh.setOnRefreshLoadMoreListener(object : OnRefreshLoadMoreListener {
            override fun onLoadMore(refreshLayout: RefreshLayout) {
                current++
                getAttData()
            }

            override fun onRefresh(refreshLayout: RefreshLayout) {
                current = 1
                getAttData()
            }
        })

        adapter?.setOnSelectHuati {
            if (et_search != null)
                et_search.setText("")
            iSelectHuatiListner?.onSelectHuati(it)
            if (behavior?.state != BottomSheetBehavior.STATE_HIDDEN) {
                behavior?.state = BottomSheetBehavior.STATE_HIDDEN
            }
        }
        iv_clear.setOnClickListener {
            if (et_search != null)
                et_search.text.clear()
        }
        et_search.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                current = 1
                if (TextUtils.isEmpty(et_search.getText())) {
                    hasMyAttData = true
                    getAttData()
                } else {
                    hasMyAttData = false
                    getAttData()
                }
            }
        })
        iv_close.setOnClickListener {
            if (et_search != null)
                et_search.setText("")
            behavior?.setState(BottomSheetBehavior.STATE_HIDDEN)
        }
    }

    private fun getAttData() {
        tv_no.visibility = View.GONE
        lv_huati.visibility = View.VISIBLE
        if (isFirst) {
            setTextClear()
        }
        if (hasMyAttData) {
            iv_clear.visibility = View.GONE
            searchAtt()
        } else {
            iv_clear.visibility = View.VISIBLE
            if (et_search != null)
                searchMedia(et_search.text.toString())
        }
    }


    fun show(supportFragmentManager: FragmentManager) {
        show(supportFragmentManager, "")
        isFirst = true;
        searchAtt()
    }

    private fun searchMedia(searchText: String) {
        hasMyAttData = false;
        this.searchText = searchText
        RetrofitUtils.getBaseAppInstance().searchMedia("pgc,ugc", searchText, current)
            .subscribe(object : RxSubscriberCallBack<SearchHaikeHaoResponse?>(null) {
                override fun onFailed(message: String) {}
                override fun onSuccess(t: SearchHaikeHaoResponse?) {
                    isFirst = false;
                    if (t != null) {
                        setMedia(t.data)
                    }
                }
            })
    }


    private fun searchAtt() {
        if(UserData.getUserInfo()==null){
            return
        }
        hasMyAttData = true;
        RetrofitUtils.getAttention(
            UserData.getUserInfo().mediaId,
            UserData.getUserInfo().mediaId,
            UserData.getUserInfo().mediaType,
            current
        ).subscribe(object : RxSubscriberCallBack<BaseDataResponse<List<AttentionBean>>?>(null) {
            override fun onFailed(message: String) {
                isFirst = false;
            }

            override fun onSuccess(t: BaseDataResponse<List<AttentionBean>>?) {
                isFirst = false;
                setMyAtt(t?.data)
            }
        })
    }

    private fun setMyAtt(list: List<AttentionBean>?) {
        if (samrt_refresh != null) {
            samrt_refresh.finishLoadMore()
            samrt_refresh.finishRefresh()
        }
        if (current == 1) {
            huatiBeanList.clear()
        }
        if (list != null && list.isNotEmpty()) {
            hasMyAttData = true
            huatiBeanList.addAll(list)
            if (list.size < 10) {
                if (samrt_refresh != null)
                    samrt_refresh.isEnableLoadMore = false
            } else {
                if (samrt_refresh != null)
                    samrt_refresh.isEnableLoadMore = true
            }
            adapter?.hasMyAtt(hasMyAttData)
            adapter?.notifyDataSetChanged()
        } else {
            hasMyAttData = false
            if (current == 1) {
                searchMedia("")
            }
        }

    }


    private fun setMedia(list: MutableList<SearchHaikeHaoBean>) {
        if (samrt_refresh != null) {
            samrt_refresh.finishLoadMore()
            samrt_refresh.finishRefresh()
        }
        if (current == 1) {
            huatiBeanList.clear()
        }
        if (list != null && list.isNotEmpty()) {
            huatiBeanList.addAll(list)
            if (samrt_refresh != null) {
                samrt_refresh.isEnableLoadMore = list.size >= 10
            }
            adapter?.setSearchText(searchText)
        }
        adapter?.hasMyAtt(hasMyAttData)
        adapter?.notifyDataSetChanged()
        if (tv_no == null || lv_huati == null) {
            return
        }

        if (huatiBeanList == null || huatiBeanList.size <= 0) {
            tv_no.visibility = View.VISIBLE
            lv_huati.visibility = View.GONE
        } else {
            tv_no.visibility = View.GONE
            lv_huati.visibility = View.VISIBLE
        }
    }

    override fun getHeight(): Int {
        return resources.displayMetrics.heightPixels - 100
    }

    override fun setTextClear() {
        if (et_search != null) {
            et_search.text.clear()
        }
    }


}