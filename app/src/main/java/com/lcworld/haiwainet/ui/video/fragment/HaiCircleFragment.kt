package com.lcworld.haiwainet.ui.video.fragment

import android.os.Handler
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.viewpager.widget.ViewPager.OnPageChangeListener
import butterknife.OnClick
import com.flyco.tablayout.listener.OnTabSelectListener
import com.lcworld.haiwainet.R
import com.lcworld.haiwainet.framework.adapter.MyFragmentStatePagerAdapter
import com.lcworld.haiwainet.framework.base.BaseFragment
import com.lcworld.haiwainet.framework.util.LogUtils
import com.lcworld.haiwainet.ui.circle.fragment.MyCircleNewsFragment
import com.lcworld.haiwainet.ui.home.adapter.HomeFragmentStatePagerAdapter
import com.lcworld.haiwainet.ui.home.bean.TopChannelBean
import com.lcworld.haiwainet.ui.main.model.TestModel
import com.lcworld.haiwainet.ui.main.modelimpl.TestImpl
import com.lcworld.haiwainet.ui.main.presenter.TestPresenter
import com.lcworld.haiwainet.ui.main.view.TestView
import kotlinx.android.synthetic.main.fra_hai_circle.*
import mvp.cn.common.DoClickRefreshMvpView
import kotlin.random.Random


class HaiCircleFragment : BaseFragment<TestModel, TestView, TestPresenter>(), TestView,
    DoClickRefreshMvpView {

    private lateinit var pagerAdapter: MyFragmentStatePagerAdapter
    val circleFragments: MutableList<Fragment> = ArrayList()

    override fun onCreateView(inflater: LayoutInflater?, container: ViewGroup?): View {
        mView = inflater?.inflate(R.layout.fra_hai_circle, container, false)
        return mView
    }

    override fun createPresenter(): TestPresenter {
        return TestPresenter()
    }

    override fun createModel(): TestModel {
        return TestImpl()
    }

    override fun initView(view: View?) {

    }

    override fun dealLogicAfterInits() {
        initViewPager()
    }


    private fun initViewPager() {
        circleFragments.clear()
        val commonFragment1 =
            MyCircleNewsFragment.newInstance(mActivity)
        val commonFragment2 =
            MyCircleNewsFragment.newInstance(mActivity)

        if (commonFragment1 != null) {
            circleFragments.add(commonFragment1)
        }
        if (commonFragment2 != null) {
            circleFragments.add(commonFragment2)
        }
        pagerAdapter =
            MyFragmentStatePagerAdapter(context, circleFragments, childFragmentManager)
//        viewpage.offscreenPageLimit = 1
//        viewpage.adapter = pagerAdapter
//        viewpage.currentItem = 0
            for (i in 0 until circleFragments.size) {
                LogUtils.d(circleFragments[i].toString())
            }

        /**
         * 禁滑先放着，万一不禁滑不能行呢
         */
//        viewpage.setOnTouchListener{ _, _ ->
//             true
//        }
    }

    @OnClick(R.id.tv_all, R.id.tv_like_circle)
    fun click(view: View) {
        when (view.id) {
            R.id.tv_all -> changeCircle(0)
            R.id.tv_like_circle -> changeCircle(1)
        }
    }

    private fun changeCircle(clickPage: Int) {
//        if (viewpage.currentItem == clickPage) {
//            doClickRefresh()
//        } else {
//            if (clickPage == 0) {
//                viewpage.currentItem = 0
//                tv_all.background =
//                    ContextCompat.getDrawable(mActivity, R.drawable.shape_white_circle)
//                tv_like_circle.background =
//                    ContextCompat.getDrawable(mActivity, R.color.transparent)
//            } else {
//                viewpage.currentItem = 1

//            }
//        }
    }

    override fun doClickRefresh() {
//        tv_all.text = "全部" + Random.nextInt(100)
//        if (circleFragments != null && circleFragments.size > 0 && circleFragments.size > viewpage.currentItem) {
//            val fragment: Fragment = circleFragments[0]
//            if (fragment != null) {
//                (fragment as DoClickRefreshMvpView).doClickRefresh()
//            }
//        }

    }

}