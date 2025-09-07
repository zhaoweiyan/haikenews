package com.lcworld.haiwainet.ui.video.fragment;


import android.app.Activity;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.base.BaseFragment;
import com.lcworld.haiwainet.framework.bean.SensorsShareBean;
import com.lcworld.haiwainet.framework.util.SensorsUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.jzvd.ListVideoStdView;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.receiver.StickyEvent;
import com.lcworld.haiwainet.ui.home.WrapContentLinearLayoutManager;
import com.lcworld.haiwainet.ui.home.adapter.LiveAdapter;
import com.lcworld.haiwainet.ui.home.bean.AppointmentBean;
import com.lcworld.haiwainet.ui.home.bean.VideoBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdContentBean;
import com.lcworld.haiwainet.ui.home.holder.LiveVideoHolder;
import com.lcworld.haiwainet.ui.home.model.LiveModel;
import com.lcworld.haiwainet.ui.home.modelimpl.LiveImpl;
import com.lcworld.haiwainet.ui.home.presenter.LivePresenter;
import com.lcworld.haiwainet.ui.home.view.LiveView;
import com.lcworld.haiwainet.ui.home.view.ScrollAutoPlayListener;
import com.lcworld.haiwainet.ui.main.MainActivity;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.framework.widget.smartrefreash.CustomSmartRefreshLayout;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;
import com.lcworld.haiwainet.ui.video.response.AttentionBean;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import cn.jzvd.Jzvd;
import cn.jzvd.JzvdStd;

/**
 * 作者 Zhao
 * 日期 2022/09/22.
 * 描述 视频-直播
 */
public class LiveFragment extends BaseFragment<LiveModel, LiveView, LivePresenter> implements LiveView, OnRefreshLoadMoreListener {
    private LiveAdapter adapter;
    private ArrayList<BaseSearchBean> mList = new ArrayList<>();
    private MainActivity activity;

    protected int currentPage = 1;

    @BindView(R.id.smart_refresh_layout)
    CustomSmartRefreshLayout smartRefreshLayout;
    @BindView(R.id.recycler)
    RecyclerView lvContent;
    private ScrollAutoPlayListener scrollAutoPlayListener;

    @Override
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.activity = (MainActivity) activity;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container) {
        mView = inflater.inflate(R.layout.include_refresh_recyclerview, container, false);
        if (mView != null) {
            ViewGroup parent = (ViewGroup) mView.getParent();
            if (parent != null) {
                parent.removeView(mView);
            }
        }
        ButterKnife.bind(this, mView);
        return mView;
    }

    @Override
    public LivePresenter createPresenter() {
        return new LivePresenter();
    }

    @Override
    public LiveModel createModel() {
        return new LiveImpl();
    }

    @Override
    public void initView(View view) {
        EventBus.getDefault().register(this);
        smartRefreshLayout.setOnRefreshLoadMoreListener(this);

        BaseSearchBean bannerBean = new BaseSearchBean();
        bannerBean.setContentType("16");
        mList.add(bannerBean);

        adapter = new LiveAdapter(activity, mList, this);
        lvContent.setLayoutManager(new WrapContentLinearLayoutManager(activity));
        lvContent.setAdapter(adapter);
        adapter.showTopAndBottom(true, false);
        adapter.showVideoBottom(true);


        setListner();


    }


    @Override
    public void dealLogicAfterInits() {
        smartRefreshLayout.autoRefresh();
    }

    private void request() {
        BaseSwitch baseSwitch = new BaseSwitch();
        baseSwitch.countSwitch = true;
        baseSwitch.isFollowSwitch = true;
        baseSwitch.countSwitch = true;//返回内容各种统计数量开关
        baseSwitch.upSwitch = true;//返回内容是否点赞开关
        baseSwitch.remindSwitch = true;
        getPresenter().queryLiveNews(currentPage, 10, Constants.TYPE_LIVE, "", baseSwitch, false);
    }


    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessage(MessageEvent event) {
        if (event != null) {
            if (event.getCode() == MessageEvent.GUANZHU_SUCC) {
                StringUtil.setMessageEventGuanzhu(event, mList, adapter);
            }
        }
    }

    @Override
    public void onDestroyView() {
        EventBus.getDefault().removeStickyEvent(new StickyEvent());
        EventBus.getDefault().unregister(this);
        super.onDestroyView();
    }


    @Override
    public void setData(List<BaseSearchBean> data, boolean onlyUpdate) {

        if (currentPage == 1) {
            mList.subList(1, mList.size()).clear();
        }
        if (data != null && data.size() > 0) {
            mList.addAll(data);
            scrollAutoPlayListener.setBaseSearchBean(mList);
            adapter.notifyItemRangeChanged(1, mList.size() - 1);
            if (data.size() < 10) {
                smartRefreshLayout.setNoMoreData(true);
            } else {
                smartRefreshLayout.setNoMoreData(false);
            }
        } else {
            adapter.notifyItemRangeChanged(1, mList.size() - 1);
        }
        /**
         * 延迟执行的目的是为了第一行第一个直播能够在下拉刷新后也能播放 20240606
         */
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                if (currentPage == 1) {
                    if (getUserVisibleHint() && scrollAutoPlayListener != null) {
                        scrollAutoPlayListener.onScrollStateChanged(lvContent, 0);
                    }
                }
            }
        }, 300);

    }

    @Override
    public void appointmentSuccess(AppointmentBean.DataBean data) {

    }

    @Override
    public void followSuccess(AttentionBean data) {

    }

    @Override
    public void upLiveSuccess(String relatedId, int type) {

    }

    @Override
    public void stopRefresh() {
        if (smartRefreshLayout.isLoading()) {
            smartRefreshLayout.finishLoadMore(10);
        }
        if (smartRefreshLayout.isRefreshing()) {
            smartRefreshLayout.finishRefresh();
        }
    }


    @Override
    public void setAdData(AdContentBean data) {
        stopRefresh();
        BaseSearchBean bannerBean = mList.get(0);
        if ("16".equals(bannerBean.getContentType())) {
            if (data != null && data.getContentMaterialList() != null && data.getContentMaterialList().size() > 0) {
                bannerBean.setAdContentBean(data);
            }
            adapter.notifyItemChanged(0);
        }
        request();
    }

    @Override
    public void setAdDataFail() {
    }


    @Override
    public void onPause() {
        super.onPause();
    }

    @Override
    public void onLoadMore(RefreshLayout refreshLayout) {
        currentPage++;
        request();
    }

    @Override
    public void onRefresh(RefreshLayout refreshLayout) {
        currentPage = 1;
        getPresenter().banner(10011);
    }

    @Override
    public void doClickRefresh() {
        lvContent.scrollToPosition(0);
        smartRefreshLayout.autoRefresh();
    }

    /**
     * 可见时即请求
     */
    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (!isVisibleToUser) {
            JzvdStd.releaseAllVideos();
        } else {
            if (scrollAutoPlayListener != null && lvContent != null) {
                scrollAutoPlayListener.onScrollStateChanged(lvContent, 0);
            }
        }
    }

    @Override
    public void onHiddenChanged(boolean hidden) {
        if (hidden) {
            try {
                Jzvd.releaseAllVideos();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

    }

    private void setListner() {

        lvContent.addOnChildAttachStateChangeListener(new RecyclerView.OnChildAttachStateChangeListener() {
            @Override
            public void onChildViewAttachedToWindow(View view) {
            }

            @Override
            public void onChildViewDetachedFromWindow(View view) {
                RecyclerView.ViewHolder childViewHolder = lvContent.getChildViewHolder(view);
                if (childViewHolder instanceof LiveVideoHolder) {
                    LiveVideoHolder videoHolder = (LiveVideoHolder) childViewHolder;

                    ListVideoStdView jzvd;
                    ListVideoStdView jzvdHor = videoHolder.jzvdLiveHor;
                    ListVideoStdView jzvdVer = videoHolder.jzvdLiveVertical;

                    BaseSearchBean newsInfo = videoHolder.getNewsInfo();
                    boolean isVerticalVideo = StringUtil.setStrText(newsInfo.getScreenType()).equals("2");
                    if (isVerticalVideo) {
                        jzvd = jzvdVer;
                    } else {
                        jzvd = jzvdHor;
                    }
//                    if ("4".equals(StringUtil.setStrText(newsInfo.getLiveStatus())) && jzvd != null && Jzvd.CURRENT_JZVD != null && jzvd.jzDataSource != null &&
//                            jzvd.jzDataSource.containsTheUrl(Jzvd.CURRENT_JZVD.jzDataSource.getCurrentUrl())) {
                    if ("4".equals(StringUtil.setStrText(newsInfo.getLiveStatus()))) {
                        jzvd.setVisibility(View.GONE);
                    }
                }
            }
        });
        if (scrollAutoPlayListener == null) {
            scrollAutoPlayListener = new ScrollAutoPlayListener(mActivity, true);
        }
        lvContent.addOnScrollListener(scrollAutoPlayListener);
    }
}
