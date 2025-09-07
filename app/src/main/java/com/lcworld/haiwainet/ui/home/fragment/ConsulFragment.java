package com.lcworld.haiwainet.ui.home.fragment;

import android.Manifest;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.base.BaseMvpFragment;
import com.lcworld.haiwainet.framework.bean.SensorsShareBean;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.LogUtils;
//import com.lcworld.haiwainet.framework.util.SensorsUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.jzvd.ListVideoStdView;
import com.lcworld.haiwainet.framework.widget.smartrefreash.CustomSmartRefreshLayout;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.home.adapter.ConsulAdapter;
import com.lcworld.haiwainet.ui.home.bean.ChildChannelBean;
import com.lcworld.haiwainet.ui.home.bean.SecurityReminderBean;
import com.lcworld.haiwainet.ui.home.bean.VideoBean;
import com.lcworld.haiwainet.ui.home.holder.VideoHolder;
import com.lcworld.haiwainet.ui.home.modelimpl.ConsulImpl;
import com.lcworld.haiwainet.ui.home.modelimpl.ConsulModel;
import com.lcworld.haiwainet.ui.home.presenter.ConsulPresenter;
import com.lcworld.haiwainet.ui.home.view.ConsulView;
import com.lcworld.haiwainet.ui.main.MainActivity;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;
import com.luck.picture.lib.permissions.RxPermissions;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import cn.jzvd.Jzvd;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import mvp.cn.common.DoClickRefreshMvpView;

/**
 * Created by 刘永祥
 */

public class ConsulFragment extends BaseMvpFragment<ConsulModel, ConsulView, ConsulPresenter> implements ConsulView, DoClickRefreshMvpView, OnRefreshLoadMoreListener {
    @BindView(R.id.rv_discover)
    RecyclerView rvDiscover;
    @BindView(R.id.smart_refresh_layout)
    CustomSmartRefreshLayout smartRefreshLayout;
    Unbinder unbinder;
    private List<BaseSearchBean> mList = new ArrayList<>();
    private ConsulAdapter consulAdapter;
    private int pageNum = 1;
    private boolean isRefresh;
    private BaseSwitch baseSwitch;
    private BaseSearchBean baseSearchBean;
    private BaseSearchBean baseSearchBean1;
    protected String contentType = Constants.TYPE_ARTICLE;
    protected String contentTypeMore = Constants.TYPE_ARTICLE + "," + Constants.TYPE_ALTAS + "," + Constants.TYPE_VIDEO + "," + Constants.TYPE_OUTLINK + "," + Constants.TYPE_FREASH + "," + Constants.TYPE_SMALL_VIDEO;
    private RxPermissions rxPermissions;
    private boolean isHasAd;
    private String channelCode;
    private String columnId;
    private String tixingUrl;

    @Override
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.mActivity = (BaseActivity) activity;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container) {
        mView = inflater.inflate(R.layout.fra_consul, container, false);
        unbinder = ButterKnife.bind(this, mView);
        EventBus.getDefault().register(this);
        rxPermissions = new RxPermissions(getActivity());
        final LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        linearLayoutManager.setOrientation(LinearLayoutManager.VERTICAL);
        rvDiscover.setLayoutManager(linearLayoutManager);
        consulAdapter = new ConsulAdapter(mActivity, null, this);
        consulAdapter.showTopAndBottom(false, false);
        consulAdapter.showVideoBottom(false);
        consulAdapter.showOnlyBoldOrThinDivide(false);
        rvDiscover.setAdapter(consulAdapter);
        baseSwitch = new BaseSwitch();
//        baseSwitch.replySwitch = true;
//        baseSwitch.commentSwitch = true;
//        baseSwitch.collectSwitch = true;
//        baseSwitch.upSwitch = true;
//        baseSwitch.isFollowSwitch = true;
//        baseSwitch.countSwitch = true;
        baseSwitch.setAllTrue();
        Bundle bundle = getArguments();
        if (bundle != null) {
            channelCode = bundle.getString(Constants.KEY_CHANNELCODE);
            columnId = bundle.getString(Constants.KEY_COLUMNID);
            tixingUrl = bundle.getString(Constants.KEY_TIXING_URL);
        }
        LogUtils.d("hidden=21=");
//        requstQueryPageAllTypePermissions(pageNum);//用不到位置权限
        requstQueryPageAllType(pageNum);
        baseSearchBean = new BaseSearchBean();
        baseSearchBean.setContentType("8");
        baseSearchBean1 = new BaseSearchBean();
        baseSearchBean1.setContentType("15");
        mList.clear();
        mList.add(baseSearchBean);
        mList.add(baseSearchBean1);
        rvDiscover.addOnChildAttachStateChangeListener(new RecyclerView.OnChildAttachStateChangeListener() {
            @Override
            public void onChildViewAttachedToWindow(View view) {
            }

            @Override
            public void onChildViewDetachedFromWindow(View view) {
                RecyclerView.ViewHolder childViewHolder = rvDiscover.getChildViewHolder(view);
                if (childViewHolder instanceof VideoHolder) {
                    VideoHolder videoHolder = (VideoHolder) childViewHolder;
                    ListVideoStdView jzvd = videoHolder.jzvdStd;
                    BaseSearchBean newsInfo = videoHolder.getNewsInfo();
                    if (jzvd != null && Jzvd.CURRENT_JZVD != null &&
                            jzvd.jzDataSource.containsTheUrl(Jzvd.CURRENT_JZVD.jzDataSource.getCurrentUrl())) {

                        if (Jzvd.CURRENT_JZVD != null && Jzvd.CURRENT_JZVD.screen != Jzvd.SCREEN_FULLSCREEN) {
//                            long publishTime;
//                        if (TextUtils.isEmpty(newsInfo.getCreateTimeStamp())) {
//                            publishTime = 0;
//                        } else {
//                            publishTime = Long.parseLong(newsInfo.getCreateTimeStamp());
//                        }
//                        SensorsShareBean shareBean = SensorsUtils.getShareBean(newsInfo.getCreateTime(), publishTime, newsInfo.getId(), newsInfo.getTitle(), newsInfo.getContentType(), newsInfo.getChannel(), newsInfo.getChannelTitle(), newsInfo.getCategory());
//                        shareBean.setAuthor_mediaId(newsInfo.getMediaId());
//                        shareBean.setAuthor_pgcId(newsInfo.getPgcId());
//                        shareBean.setAuthor_type(newsInfo.getMediaType());
//                        shareBean.setAuthor_medianame(newsInfo.getMediaName());
//
//                        if (newsInfo.getVideo() != null && newsInfo.getVideo().get(0) != null) {
//                            VideoBean videoBean = newsInfo.getVideo().get(0);
//                            int playCompletionTimes = videoHolder.getPlayCompletionTimes();
//                            long currentPositionWhenPlaying = jzvd.getCurrentPositionWhenPlaying();
//                            String playCount = newsInfo.getPlayCount();
//                            String length = videoBean.getLength();
//                            SensorsUtils.videoEnd(shareBean, newsInfo.getChannel(), newsInfo.getChannelTitle(), Double.parseDouble(TextUtils.isEmpty(length) ? "0" : length), Integer.parseInt(TextUtils.isEmpty(playCount) ? "0" : playCount), playCompletionTimes, currentPositionWhenPlaying);
//                        }
                        Jzvd.releaseAllVideos();
                    }}
                }
            }
        });

        return mView;
    }

    private void requstQueryPageAllType(int pageNum) {

        if (StringUtil.setStrText(contentTypeMore).equals(Constants.TYPE_SPECIAL)) {
            presenter.queryOtherNews(pageNum, contentTypeMore, channelCode, "", "", "releaseTime", "", "", baseSwitch);
        } else {
            presenter.queryOtherNews(pageNum, contentTypeMore, channelCode, "", "", "createTime", "", "", baseSwitch);
        }
    }

    @Override
    public void initView(View view) {
        if (presenter != null) {
            presenter.consulChannel(channelCode);
            presenter.securityReminder(contentType, columnId, "", baseSwitch);
//            {"contentUpReturnSwitch":true,"contentCollectReturnSwitch":true,"columnId":"1422011583072178177","sort":"releaseTime","mediaIsFollowReturnSwitch":true,"contentCountReturnSwitch":true,"commentReturnSwitch":true,"current":1,"productCode":"PRD001","size":3,"filterBlackSwitch":true,"mediaIsBlackReturnSwitch":true,"replyReturnSwitch":true,"contentType":"CT001,CT002,CT004"}
        }
    }

    @Override
    public void dealLogicAfterInits() {
        smartRefreshLayout.setEnableLoadMore(true);
        smartRefreshLayout.setOnRefreshLoadMoreListener(this);
    }


    @Override
    public ConsulPresenter createPresenter() {
        return new ConsulPresenter();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        unbinder.unbind();
        EventBus.getDefault().unregister(this);
    }

    @Override
    public ConsulModel createModel() {
        return new ConsulImpl();
    }

    @Override
    public ConsulView createView() {
        return this;
    }

    @Override
    public void setChannelData(List<ChildChannelBean> data) {
        if (data != null && data.size() > 0) {
            mList.get(0).setChildChannel(data);
            consulAdapter.setData(mList);
        }
    }

    @Override
    public void setSecurityReminderData(List<SecurityReminderBean.DataBean> data) {
        mList.get(1).setTixingUrl(tixingUrl);
        mList.get(1).setTitle("安全提醒");
        mList.get(1).setSecurityReminderlData(data);
        consulAdapter.setData(mList);
    }

    @Override
    public void setData(List<BaseSearchBean> list) {
        stopRefresh();
        if (isRefresh && pageNum == 1) {
            mList.clear();
            mList.add(baseSearchBean);
            mList.add(baseSearchBean1);
        }
        if (list != null && list.size() > 0) {
            if (list.size() < 10) {
                smartRefreshLayout.setEnableLoadMore(false);
            } else {
                smartRefreshLayout.setEnableLoadMore(true);
            }
            mList.addAll(list);
        }
        consulAdapter.setData(mList);
    }

    @Override
    public void stopRefresh() {
        if (smartRefreshLayout.isLoading()) {
            smartRefreshLayout.finishLoadMore(10);
        }
        if (smartRefreshLayout.isRefreshing()) {
            smartRefreshLayout.finishRefresh();
        }
        if (mActivity instanceof MainActivity) {
            ((MainActivity) mActivity).finishRefreshAnimation();
        }
    }

    @Override
    public boolean nbtstat() {
        boolean bln = AppUtils.hasNetwork(mActivity);
        if (!bln) {
            showToast("请检查网络");
            stopRefresh();
        }
        return bln;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessage(MessageEvent event) {
        if (event != null) {
            if (event.getCode() == MessageEvent.LOGIN_SUCC_ || event.getCode() == MessageEvent.LOGIN_LOGOUT) {
                isRefresh = true;
                mList.clear();
                pageNum = 1;
                mList.add(baseSearchBean);
                mList.add(baseSearchBean1);
                requstQueryPageAllType(pageNum);
            } else if (event.getCode() == MessageEvent.GUANZHU_SUCC) {
                StringUtil.setMessageEventGuanzhu(event, mList, consulAdapter);
            }
        }
    }

    @Override
    public void doClickRefresh() {
        if (rvDiscover != null) {
            rvDiscover.scrollToPosition(0);
            smartRefreshLayout.autoRefresh();
        }

    }

    @Override
    public void onLoadMore(RefreshLayout refreshLayout) {
        ++pageNum;
        requstQueryPageAllType(pageNum);
    }

    @Override
    public void onRefresh(RefreshLayout refreshLayout) {
        isRefresh = true;
        pageNum = 1;
        if (presenter != null) {
            presenter.consulChannel(channelCode);
            presenter.securityReminder(contentType, columnId, "", baseSwitch);
        }
        requstQueryPageAllType(pageNum);
    }
}
