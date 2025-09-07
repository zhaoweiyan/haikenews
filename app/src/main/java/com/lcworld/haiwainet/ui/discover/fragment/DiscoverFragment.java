package com.lcworld.haiwainet.ui.discover.fragment;

import android.Manifest;
import android.app.Activity;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.base.BaseMvpFragment;
import com.lcworld.haiwainet.framework.bean.SensorsShareBean;
import com.lcworld.haiwainet.framework.spfs.SharePreferenceUtils;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.SensorsUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.MyProgressDialog;
import com.lcworld.haiwainet.framework.widget.jzvd.ListVideoStdView;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.circle.bean.CircleBean;
import com.lcworld.haiwainet.ui.discover.adapter.DiscoverAdapter;
import com.lcworld.haiwainet.ui.home.WrapContentLinearLayoutManager;
import com.lcworld.haiwainet.ui.home.bean.AdVertIdBean;
import com.lcworld.haiwainet.ui.home.bean.ChildChannelBean;
import com.lcworld.haiwainet.ui.home.bean.VideoBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdContentBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdVertBean;
import com.lcworld.haiwainet.ui.home.holder.VideoHolder;
import com.lcworld.haiwainet.ui.nearby.model.DiscoverModel;
import com.lcworld.haiwainet.ui.nearby.modelimpl.DiscoverImpl;
import com.lcworld.haiwainet.ui.nearby.presenter.DiscoverPresenter;
import com.lcworld.haiwainet.ui.nearby.view.DiscoverBannerView;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse;
import com.lcworld.haiwainet.framework.widget.smartrefreash.CustomSmartRefreshLayout;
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

public class DiscoverFragment extends BaseMvpFragment<DiscoverModel, DiscoverBannerView, DiscoverPresenter> implements DiscoverBannerView, DoClickRefreshMvpView, OnRefreshLoadMoreListener {
    @BindView(R.id.rv_top)
    RelativeLayout rvTop;
    @BindView(R.id.rv_discover)
    RecyclerView rvDiscover;
    Unbinder unbinder;
    @BindView(R.id.view_bar)
    View viewBar;
    @BindView(R.id.tv_title)
    TextView tvTitle;
    @BindView(R.id.smart_refresh_layout)
    CustomSmartRefreshLayout smartRefreshLayout;
    private List<BaseSearchBean> mList = new ArrayList<>();
    private DiscoverAdapter discoverAdapter;
    private int pageNum = 1;
    private boolean isRefresh;
    private BaseSwitch baseSwitch;
    //    private BaseSearchBean baseSearchBean;
    private BaseSearchBean baseSearchBean1;
    protected String contentType = Constants.TYPE_ARTICLE + "," + Constants.TYPE_ALTAS + "," +
            Constants.TYPE_VIDEO + "," + Constants.TYPE_OUTLINK + "," + Constants.TYPE_FREASH + "," + Constants.TYPE_SMALL_VIDEO;
    private boolean isHasAd;
    private MyProgressDialog loadingDia;
    @Override
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.mActivity = (BaseActivity) activity;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container) {
        mView = inflater.inflate(R.layout.fra_discover, container, false);
        unbinder = ButterKnife.bind(this, mView);
        EventBus.getDefault().register(this);
        StringUtil.setTypeFaceBold(tvTitle, getActivity());
        if (Build.VERSION.SDK_INT >= 19) {
            viewBar.setLayoutParams(new RelativeLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT,
                    AppUtils.getStatusBarHeight(mActivity)));
        }
        final LinearLayoutManager linearLayoutManager = new WrapContentLinearLayoutManager(getActivity());
        linearLayoutManager.setOrientation(LinearLayoutManager.VERTICAL);
        rvDiscover.setLayoutManager(linearLayoutManager);
        discoverAdapter = new DiscoverAdapter(mActivity, null, this);
        discoverAdapter.showTopAndBottom(true, false);
        discoverAdapter.showOnlyBoldOrThinDivide(true);
        rvDiscover.setAdapter(discoverAdapter);

        baseSwitch = new BaseSwitch();
        baseSwitch.replySwitch = true;
        baseSwitch.commentSwitch = true;
        baseSwitch.collectSwitch = true;
        baseSwitch.upSwitch = true;
        baseSwitch.isFollowSwitch = true;
        baseSwitch.countSwitch = true;
        presenter.banner();
        baseSearchBean1 = new BaseSearchBean();
        baseSearchBean1.setContentType("11");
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
//                            if (TextUtils.isEmpty(newsInfo.getCreateTimeStamp())) {
//                                publishTime = 0;
//                            } else {
//                                publishTime = Long.parseLong(newsInfo.getCreateTimeStamp());
//                            }
//                            SensorsShareBean shareBean = SensorsUtils.getShareBean(newsInfo.getCreateTime(), publishTime, newsInfo.getId(), newsInfo.getTitle(), newsInfo.getContentType(), newsInfo.getChannel(), newsInfo.getChannelTitle(), newsInfo.getCategory());
//                            shareBean.setAuthor_mediaId(newsInfo.getMediaId());
//                            shareBean.setAuthor_pgcId(newsInfo.getPgcId());
//                            shareBean.setAuthor_type(newsInfo.getMediaType());
//                            shareBean.setAuthor_medianame(newsInfo.getMediaName());
//
//                            if (newsInfo.getVideo() != null && newsInfo.getVideo().get(0) != null) {
//                                VideoBean videoBean = newsInfo.getVideo().get(0);
//                                int playCompletionTimes = videoHolder.getPlayCompletionTimes();
//                                long currentPositionWhenPlaying = jzvd.getCurrentPositionWhenPlaying();
//                                String playCount = newsInfo.getPlayCount();
//                                String length = videoBean.getLength();
//                                SensorsUtils.videoEnd(shareBean, newsInfo.getChannel(), newsInfo.getChannelTitle(), Double.parseDouble(TextUtils.isEmpty(length) ? "0" : length), Integer.parseInt(TextUtils.isEmpty(playCount) ? "0" : playCount), playCompletionTimes, currentPositionWhenPlaying);
//                            }
                            Jzvd.releaseAllVideos();
                        }
                    }
                }
            }
        });

        return mView;
    }

    private void requstQueryPageAllType(int pageNum) {
        baseSwitch = new BaseSwitch();
        baseSwitch.commentSwitch = true;
        baseSwitch.upSwitch = true;
        baseSwitch.collectSwitch = true;
        baseSwitch.isFollowSwitch = true;
        baseSwitch.isBlackSwitch = true;
        baseSwitch.countSwitch = true;
        baseSwitch.replySwitch = true;
        /**
         * 20240314  宇鹏和张威商量，用固定1006
         */
        presenter.queryAllType(getActivity(), pageNum, contentType, "1006", "", "", "releaseTime", "", "", baseSwitch);
    }

    @Override
    public void initView(View view) {

    }

    @Override
    public void dealLogicAfterInits() {
        smartRefreshLayout.setEnableLoadMore(true);
        smartRefreshLayout.setOnRefreshLoadMoreListener(this);
        showLoading();
    }
    /**
     * 显示加载进度对话框
     */
    public void showLoading() {
        if (loadingDia == null) {
            loadingDia = new MyProgressDialog(mActivity);
        }
        if (!loadingDia.isShowing()) {
            loadingDia.show();
        }
    }

    /**
     * 隐藏加载进度对话框
     */
    public void dismissLoading() {
//        if (this.isFinishing()) {
//            return;
//        }
        if (loadingDia != null && loadingDia.isShowing()) {
            loadingDia.dismiss();
        }
    }

    @Override
    public DiscoverPresenter createPresenter() {
        return new DiscoverPresenter();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        unbinder.unbind();
        EventBus.getDefault().unregister(this);
    }

    @Override
    public DiscoverModel createModel() {
        return new DiscoverImpl();
    }

    @Override
    public DiscoverBannerView createView() {
        return this;
    }


    @Override
    public void setDetailsData(BaseSearchResponse baseSearchResponse) {
        stopRefresh();
        dismissLoading();
        if (pageNum == 1 && isRefresh) {
            mList.clear();
            if (isHasAd) {
                mList.add(baseSearchBean1);
            }
            isRefresh = false;
        }
        List<BaseSearchBean> dataList = baseSearchResponse.getData();
        if (dataList != null && dataList.size() > 0) {
            if (dataList.size() < 10) {
                smartRefreshLayout.setEnableLoadMore(false);
            } else {
                smartRefreshLayout.setEnableLoadMore(true);
            }
            mList.addAll(dataList);
        }
        discoverAdapter.setData(mList);

    }

    @Override
    public void setAdData(AdContentBean data) {
        if (data != null&&data.getContentMaterialList()!=null) {
            if (data.getContentMaterialList().size() > 0) {
                if (!isHasAd) {
                    mList.add(0, baseSearchBean1);
                }
                isHasAd = true;
                mList.get(0).setAdContentBean(data);
//                discoverAdapter.setData(mList);
            } else {
                if (isHasAd) {
                    isHasAd = false;
                    mList.remove(0);
//                    discoverAdapter.setData(mList);
                }
            }
        }
        presenter.getAdVert(2);

    }

    @Override
    public void setAdVertData(AdVertBean adVertBean) {
        if (adVertBean != null) {
            if (isHasAd) {
                AdContentBean adContentBean = mList.get(0).getAdContentBean();
                adContentBean = StringUtil.adVertToAdContentBean(adContentBean, adVertBean);
                mList.get(0).setAdContentBean(adContentBean);
            }
        }
        discoverAdapter.notifyItemChanged(0);
        requstQueryPageAllType(pageNum);
    }

    @Override
    public void setAdVertDataFail() {
        discoverAdapter.notifyItemChanged(0);
        requstQueryPageAllType(pageNum);
    }

    @Override
    public void setAdDataFail() {
        setAdData(null);
        dismissLoading();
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
                BaseSearchBean baseSearchBean = new BaseSearchBean();
                baseSearchBean.setContentType("8");
                BaseSearchBean baseSearchBean1 = new BaseSearchBean();
                baseSearchBean1.setContentType("11");
                if (isHasAd) {
                    mList.add(baseSearchBean1);
                }
                mList.add(baseSearchBean);
                presenter.banner();
            } else if (event.getCode() == MessageEvent.GUANZHU_SUCC) {
                StringUtil.setMessageEventGuanzhu(event, mList, discoverAdapter);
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
        presenter.banner();
    }
}
