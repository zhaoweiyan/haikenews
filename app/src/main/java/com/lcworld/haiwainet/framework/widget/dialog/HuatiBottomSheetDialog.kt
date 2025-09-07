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
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack
import com.lcworld.haiwainet.framework.util.StringUtil
import com.lcworld.haiwainet.ui.main.adapter.NewHuatiAdapter
import com.lcworld.haiwainet.ui.main.bean.HuatiBean
import com.lcworld.haiwainet.ui.main.bean.SearchHuatiResponse
import com.scwang.smartrefresh.layout.api.RefreshLayout
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener
import kotlinx.android.synthetic.main.dialog_huati.*
import kotlinx.android.synthetic.main.dialog_title.*
import kotlinx.android.synthetic.main.dialog_search.*

class HuatiBottomSheetDialog(val mContext: Context) : BaseBottomSheetDialog() {


    private var isFirst: Boolean = true;
    private var adapter: NewHuatiAdapter? = null
    private var current = 1
    private val huatiBeanList: MutableList<HuatiBean> = mutableListOf()
    private var mLayoutManager: LinearLayoutManager? = null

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
        mLayoutManager = LinearLayoutManager(activity, LinearLayoutManager.VERTICAL, false)
        lv_huati.layoutManager = mLayoutManager
        samrt_refresh.isNestedScrollingEnabled = false   //解决滑动冲突
        adapter = NewHuatiAdapter(huatiBeanList, mContext)
        lv_huati.adapter = adapter
        StringUtil.setTypeFaceBold(tv_title, mContext)

        initLisnter()
    }

    private fun initLisnter() {
        samrt_refresh.setOnRefreshLoadMoreListener(object : OnRefreshLoadMoreListener {
            override fun onLoadMore(refreshLayout: RefreshLayout) {
                current++
                if (et_search != null)
                    searchData(et_search.text.toString())
            }

            override fun onRefresh(refreshLayout: RefreshLayout) {
                current = 1
                if (et_search != null)
                    searchData(et_search.text.toString())
            }
        })

        adapter?.setOnSelectHuati {
            iSelectHuatiListner?.onSelectHuati(it)
            et_search?.setText("")
            if (behavior?.state != BottomSheetBehavior.STATE_HIDDEN) {
                behavior?.state = BottomSheetBehavior.STATE_HIDDEN
            }
        }
        iv_clear.setOnClickListener {
                et_search?.text?.clear()
        }
        et_search.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                current = 1
                if (et_search != null) {

                    if (TextUtils.isEmpty(et_search.text)) {
                        iv_clear.setVisibility(View.GONE)
                        searchData("")
                    } else {
                        iv_clear.setVisibility(View.VISIBLE)
                        searchData(et_search.text.toString())
                    }
                }
            }
        })
        iv_close.setOnClickListener {
            if (et_search != null)
                et_search.setText("")
            behavior?.setState(BottomSheetBehavior.STATE_HIDDEN)
        }


    }


    fun show(supportFragmentManager: FragmentManager) {
        show(supportFragmentManager, "")
        isFirst = true;
        searchData("")
    }

    private fun searchData(searchText: String) {
        if (isFirst) {
            setTextClear()
        }
        RetrofitUtils.searchHuati(searchText, 10, current)
            .subscribe(object : RxSubscriberCallBack<SearchHuatiResponse?>(null) {
                override fun onFailed(message: String) {
                    isFirst = false;
                }

                override fun onSuccess(t: SearchHuatiResponse?) {
                    isFirst = false;
                    if (t != null) {
                        setData(t.data)
                    }
                }
            })
    }

    private fun setData(list: MutableList<HuatiBean>) {
        if (samrt_refresh != null) {
            samrt_refresh.finishLoadMore()
            samrt_refresh.finishRefresh()
        }
        if (et_search != null)
            adapter?.setSearchText(et_search.text.toString())

        if (current == 1) {
            //如果是第一页则先清空之前集合数据
            huatiBeanList.clear()
        }
        if (list != null && list.size > 0) {
            if (list.size < 10) {
                if (samrt_refresh != null)
                    samrt_refresh.isEnableLoadMore = false
            } else {
                if (samrt_refresh != null)
                    samrt_refresh.isEnableLoadMore = true
            }
            huatiBeanList.addAll(list)
        }
        adapter?.notifyDataSetChanged()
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