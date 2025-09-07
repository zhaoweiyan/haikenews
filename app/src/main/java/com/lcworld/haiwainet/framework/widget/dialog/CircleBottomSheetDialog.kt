package com.lcworld.haiwainet.framework.widget.dialog

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.FragmentManager
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.lcworld.haiwainet.R
import com.lcworld.haiwainet.contant.Constants
import com.lcworld.haiwainet.framework.network.BaseDataResponse
import com.lcworld.haiwainet.framework.network.BaseResponse
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack
import com.lcworld.haiwainet.framework.spfs.UserData
import com.lcworld.haiwainet.framework.util.StringUtil
import com.lcworld.haiwainet.framework.util.ToastUtil
import com.lcworld.haiwainet.ui.circle.adapter.CircleTableAdapter
import com.lcworld.haiwainet.ui.circle.adapter.FindCircleAdapter
import com.lcworld.haiwainet.ui.circle.bean.CircleBean
import com.lcworld.haiwainet.ui.utils.TransitIntent
import com.scwang.smartrefresh.layout.api.RefreshLayout
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener
import kotlinx.android.synthetic.main.dialog_title.iv_close
import kotlinx.android.synthetic.main.dialog_title.tv_title
import kotlinx.android.synthetic.main.find_circle_activity.list_table
import kotlinx.android.synthetic.main.find_circle_activity.lv_circle
import kotlinx.android.synthetic.main.find_circle_activity.samrt_refresh
import kotlinx.android.synthetic.main.find_circle_activity.tv_no_circle

class CircleBottomSheetDialog(val mContext: Context) : BaseBottomSheetDialog(),
    OnRefreshLoadMoreListener {


    private var findCircleAdapter: FindCircleAdapter? = null
    private val circleList: MutableList<CircleBean> = mutableListOf()

    private val onePage = 1
    private var currentPage = 1
    var myCirlceId = "myCirlceId"
    var commendCirlceId = "commendCirlceId"
    private var parentId = "-1"


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View? {
        return inflater.inflate(R.layout.dialog_find_circle, container)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initView()
        setLeftList(mutableListOf())
        getCircleLeftRight(onePage, commendCirlceId)
    }

    private fun initView() {
        tv_title.text = "发现圈子"
        StringUtil.setTypeFaceBold(tv_title, mContext)
        samrt_refresh.setOnRefreshLoadMoreListener(this)
        samrt_refresh.isEnableRefresh = false
        initAdapter()
    }

    private fun initAdapter() {

        findCircleAdapter = FindCircleAdapter(circleList, mContext)

        lv_circle.adapter = findCircleAdapter
        /**
         * 游客可以喜欢 20240528
         */
        findCircleAdapter!!.setCircleLisner { _, circleBean ->
//            if (UserData.getNowToken() == null) {
//                TransitIntent.intentLoginActivity(activity, null)
//            } else {
            RetrofitUtils.getBaseAppInstance().newsCollection(
                circleBean.id,
                Constants.TYPE_CIRCLE,
                if (circleBean.isLike == 0) 1 else 0,
                circleBean.mediaId,
                circleBean.mediaType,
                circleBean.pgcId
            )
                .subscribe(object :
                    RxSubscriberCallBack<BaseResponse>(null) {
                    override fun onFailed(message: String) {}
                    override fun onSuccess(t: BaseResponse) {
                        val isCollect = circleBean.isLike == 0
                        if (isCollect) {
                            ToastUtil.showShort("操作成功")
                        } else {
                            ToastUtil.showShort("取消成功")
                        }
                        injoinCircleSucc(circleBean.id, if (circleBean.isLike == 0) 1 else 0)
                    }
                })
//            }
        }

        lv_circle.setOnItemClickListener { _, _, position, _ ->
            val circleBean = circleList[position]
            iSelectHuatiListner?.onSelectHuati(circleBean)
            if (behavior?.state != BottomSheetBehavior.STATE_HIDDEN) {
                behavior?.state = BottomSheetBehavior.STATE_HIDDEN
            }
        }

        iv_close.setOnClickListener {
            /**
             *  behavior!!.isHideable = true  设置为false，无法拖拽，且BottomSheetBehavior.STATE_HIDDEN会闪退
             */
            behavior?.setState(BottomSheetBehavior.STATE_HIDDEN)
        }
    }

    private fun injoinCircleSucc(contentCode: String, isLikeCircle: Int) {
        for (circleBean in circleList) {
            if (contentCode == circleBean.id) {
                circleBean.isLike = isLikeCircle
                findCircleAdapter!!.setCircleBeanList(circleList)
                break
            }
        }
    }


    fun show(supportFragmentManager: FragmentManager) {
        show(supportFragmentManager, "")
    }

    /**
     * 20240417  左边只留我的和全部圈子
     */
    private fun getCircleLeftRight(pageNo: Int, parentId: String) {
        this.parentId = parentId
        if (myCirlceId == parentId) {
            if (UserData.getNowToken() == null) {
                TransitIntent.intentLoginActivity(activity, null)
            } else {
                getMyCircle()
            }
        } else if (commendCirlceId == parentId) {
            getAllCircle(pageNo)
        }
    }


    private fun getAllCircle(pageNo: Int) {
        RetrofitUtils.getBaseAppInstance().getAllCircle("", pageNo, 20)
            .subscribe(object : RxSubscriberCallBack<BaseDataResponse<List<CircleBean>>?>(null) {
                override fun onFailed(message: String) {}
                override fun onSuccess(t: BaseDataResponse<List<CircleBean>>?) {
                    setRightList(t?.data)
                }
            })
    }

    private fun getMyCircle() {

        RetrofitUtils.getBaseAppInstance().getMyCircle(1, 20)
            .subscribe(object : RxSubscriberCallBack<BaseDataResponse<List<CircleBean>>?>(null) {
                override fun onFailed(message: String) {}
                override fun onSuccess(t: BaseDataResponse<List<CircleBean>>?) {
                    setRightList(t?.data)
                }
            })
    }

    private fun getCircle(pageNo: Int, pageSize: Int, parentId: String) {
        if ("-1" == parentId) {
            setLeftList(mutableListOf())
        } else {
            RetrofitUtils.getCircle(pageNo, pageSize, parentId)
                .subscribe(object :
                    RxSubscriberCallBack<BaseDataResponse<List<CircleBean>>?>(null) {
                    override fun onFailed(message: String) {}
                    override fun onSuccess(t: BaseDataResponse<List<CircleBean>>?) {
//                        if ("-1" == parentId) {
//                            setLeftList(t?.data as MutableList<CircleBean>?)
//                        } else {
                        setRightList(t?.data)
//                        }
                    }
                })
        }
    }

    /**
     * 20240417  推荐圈子改成全部圈子
     */
    private fun setLeftList(circleBeanList: MutableList<CircleBean>?) {
        val commendcircleBean = CircleBean()
        commendcircleBean.id = commendCirlceId
        commendcircleBean.circleName = "全部圈子"
        circleBeanList?.add(0, commendcircleBean)


        val mycircleBean = CircleBean()
        mycircleBean.id = myCirlceId
        mycircleBean.circleName = "我的"
        circleBeanList?.add(0, mycircleBean)

        val circleTableAdapter = CircleTableAdapter(circleBeanList, mContext)
        list_table.adapter = circleTableAdapter

        circleTableAdapter.setPosition(1)
        getCircleLeftRight(currentPage, commendCirlceId)

        list_table.setOnItemClickListener { _, _, position: Int, _ ->
            currentPage = onePage
            circleTableAdapter.setPosition(position)
            val circleBean = circleBeanList?.get(position)
            if (circleBean?.id == myCirlceId && UserData.getNowToken() == null) {

                tv_no_circle.text = "还没有关注圈子";  //20210903  勇哥，东贺----未登录跳转登录页
                lv_circle.visibility = View.GONE;
                tv_no_circle.visibility = View.VISIBLE;
                TransitIntent.intentLoginActivity(activity, null)
            } else {
                if (circleBean != null) {
                    getCircleLeftRight(currentPage, circleBean.id)
                }
            }
        }
    }

    /**
     * 右边数据
     *
     * @param circleBeanList
     */
    private fun setRightList(circleBeanList: List<CircleBean>?) {
        samrt_refresh.finishLoadMore()
        if (currentPage == onePage) {
            circleList.clear()
        }
        if (circleBeanList != null && circleBeanList.isNotEmpty()) {
            circleList.addAll(circleBeanList)
        }
        findCircleAdapter?.notifyDataSetChanged()
        if (circleList != null && circleList.size > 0) {
            lv_circle.visibility = View.VISIBLE
            tv_no_circle.visibility = View.GONE
        } else {
            lv_circle.visibility = View.GONE
            tv_no_circle.visibility = View.VISIBLE
            if (myCirlceId == parentId) {
                tv_no_circle.text = "还没有关注圈子"
            } else {
                tv_no_circle.text = "还没有圈子"
            }
        }
        samrt_refresh.isEnableLoadMore = circleBeanList?.size!! >= 20
    }

    override fun getHeight(): Int {
        return resources.displayMetrics.heightPixels - 100
    }

    override fun onRefresh(refreshLayout: RefreshLayout?) {

    }

    override fun onLoadMore(refreshLayout: RefreshLayout?) {
        currentPage++
        getCircleLeftRight(currentPage, parentId)
    }


}