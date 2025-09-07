package com.lcworld.haiwainet.ui.video.fragment;


import static com.lcworld.haiwainet.framework.application.SoftApplication.getPlayService;

import android.app.Activity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.base.BaseFragment;
import com.lcworld.haiwainet.framework.bean.SensorsShareBean;
import com.lcworld.haiwainet.framework.livedata.BaseViewModel;
import com.lcworld.haiwainet.framework.livedata.ItemLiveData;
import com.lcworld.haiwainet.framework.livedata.ItemViewModel;
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.SensorsUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.receiver.StickyEvent;
import com.lcworld.haiwainet.ui.circle.bean.CircleBean;
import com.lcworld.haiwainet.ui.home.WrapContentLinearLayoutManager;
import com.lcworld.haiwainet.ui.home.adapter.BaseViewAdapter;
import com.lcworld.haiwainet.ui.home.bean.VideoBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdContentBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdVertBean;
import com.lcworld.haiwainet.ui.home.holder.VideoHolder;
import com.lcworld.haiwainet.ui.home.model.RecommendModel;
import com.lcworld.haiwainet.ui.home.modelimpl.RecommendImpl;
import com.lcworld.haiwainet.ui.home.presenter.RecommendPresenter;
import com.lcworld.haiwainet.ui.home.view.RecommendView;
import com.lcworld.haiwainet.ui.home.view.ScrollAutoPlayListener;
import com.lcworld.haiwainet.ui.main.MainActivity;
import com.lcworld.haiwainet.ui.main.audio.PlayService;
import com.lcworld.haiwainet.ui.video.adapter.RecommendVideoAdapter;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.framework.widget.smartrefreash.CustomSmartRefreshLayout;
import com.lcworld.haiwainet.ui.video.bean.RecommendInfo;
import com.lcworld.haiwainet.ui.video.bean.TopCircleCardBean;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import cn.jzvd.Jzvd;
import cn.jzvd.JzvdStd;

/**
 * 作者 Zhao
 * 日期 2019/10/22.
 * 描述 视频-推荐
 */
public class RecommendVideoFragment extends BaseFragment<RecommendModel, RecommendView, RecommendPresenter> implements RecommendView, OnRefreshLoadMoreListener {
    private RecommendVideoAdapter adapter;
    private ArrayList<BaseSearchBean> mList = new ArrayList<>();
    private MainActivity activity;
    protected int RECOMMEND_CODE = 2;
    private final int REFRESH = 0;
    private final int LOAD_MORE = 1;

    @BindView(R.id.smart_refresh_layout)
    CustomSmartRefreshLayout smartRefreshLayout;
    @BindView(R.id.recycler)
    RecyclerView lvContent;
    private ScrollAutoPlayListener scrollAutoPlayListener;

    private int currentPage = 1;
    private String lastTime = "0";
    private int subjectPageNo = 1;
    private VideoFragment videoFragment;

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
        updateLiveData();
        return mView;
    }


    @Override
    public RecommendPresenter createPresenter() {
        return new RecommendPresenter();
    }

    @Override
    public RecommendModel createModel() {
        return new RecommendImpl();
    }

    @Override
    public void initView(View view) {
        EventBus.getDefault().register(this);
        smartRefreshLayout.setOnRefreshLoadMoreListener(this);
        if (mList != null && mList.size() > 0) {
            mList.clear();
        }

        /**
         * 顶部圈子
         */
        BaseSearchBean circleBean = new BaseSearchBean();
        circleBean.setContentType("18");
        mList.add(circleBean);
        /**
         * 轮播图
         */
        BaseSearchBean bannerBean = new BaseSearchBean();
        bannerBean.setContentType("4");
        mList.add(bannerBean);
        /**
         * 精品节目---专题
         */
        BaseSearchBean specialBean = new BaseSearchBean();
        specialBean.setContentType("19");
        mList.add(specialBean);

        adapter = new RecommendVideoAdapter(mActivity, mList, lvContent, this);
        lvContent.setLayoutManager(new WrapContentLinearLayoutManager(activity));
        lvContent.setAdapter(adapter);
        adapter.showTopAndBottom(true, false);
        adapter.showVideoBottom(true);
        setSpecialListener();


        lvContent.addOnChildAttachStateChangeListener(new RecyclerView.OnChildAttachStateChangeListener() {
            @Override
            public void onChildViewAttachedToWindow(View view) {
            }

            @Override
            public void onChildViewDetachedFromWindow(View view) {
                /**
                 * 不需要再监听，因为不再随着滑动而播放
                 */
//                RecyclerView.ViewHolder childViewHolder = lvContent.getChildViewHolder(view);
//                if (childViewHolder instanceof VideoHolder) {
//                    VideoHolder videoHolder = (VideoHolder) childViewHolder;
//                    ListVideoStdView jzvd = videoHolder.jzvdStd;
//                    BaseSearchBean newsInfo = videoHolder.getNewsInfo();
//                    if (jzvd != null && Jzvd.CURRENT_JZVD != null &&
//                            jzvd.jzDataSource.containsTheUrl(Jzvd.CURRENT_JZVD.jzDataSource.getCurrentUrl())) {
//
//                        if (Jzvd.CURRENT_JZVD != null && Jzvd.CURRENT_JZVD.screen != Jzvd.SCREEN_FULLSCREEN) {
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
//                            if (newsInfo.getVideo() != null && newsInfo.getVideo().get(0) != null) {
//                                VideoBean videoBean = newsInfo.getVideo().get(0);
//                                int playCompletionTimes = videoHolder.getPlayCompletionTimes();
//                                long currentPositionWhenPlaying = jzvd.getCurrentPositionWhenPlaying();
//                                String playCount = newsInfo.getPlayCount();
//                                String length = videoBean.getLength();
//                                SensorsUtils.videoEnd(shareBean, newsInfo.getChannel(), newsInfo.getChannelTitle(), Double.parseDouble(TextUtils.isEmpty(length) ? "0" : length), Integer.parseInt(TextUtils.isEmpty(playCount) ? "0" : playCount), playCompletionTimes, currentPositionWhenPlaying);
//                            }
//                            Jzvd.releaseAllVideos();
//                        }
//                    }
//                }
            }
        });
        if (scrollAutoPlayListener == null) {
            scrollAutoPlayListener = new ScrollAutoPlayListener(mActivity,false);
        }
        lvContent.addOnScrollListener(scrollAutoPlayListener);

    }


    @Override
    public void dealLogicAfterInits() {
        smartRefreshLayout.autoRefresh();
    }


    private void request(int action) {
        if (action == REFRESH) {
            subjectPageNo = 1;
            getPresenter().getRecommendVideoTop();
            getPresenter().banner(2);
            getSpecialVideo(subjectPageNo);
        }

        getPresenter().recommendVideo(currentPage, lastTime, RECOMMEND_CODE, action);

    }

    /**
     * 按照返回的页码去更新专题
     */
    private void setSpecialListener() {
        if (adapter == null) {
            return;
        }
        adapter.setonSearchHaikeListener(() -> {
            BaseSearchBean subjectBean = mList.get(2);
            if ("19".equals(subjectBean.getContentType())) {
                if (subjectBean.getSpecialList() != null
                        && subjectBean.getSpecialList().size() > 0
                        && subjectBean.getSpecialList().get(0) != null
                        && subjectBean.getSpecialList().get(0).getRecommendInfo() != null) {
                    getSpecialVideo(subjectBean.getSpecialList().get(0).getRecommendInfo().getCurrent());
                }
            }
        });
        /**
         * 隐藏，二期放出来
         */
//        adapter.setOnCheckedListener((isCheck, position) -> {
//            if (videoFragment != null && mList.get(position) != null) {
//                BaseSearchBean searchBean = mList.get(position);
//                videoFragment.playAudio(searchBean);
//                for (int i = 3; i < mList.size(); i++) {
//                    BaseSearchBean bean = mList.get(i);
//                    if (i == position) {
//                        bean.isPlay = isCheck;
//                    } else {
//                        bean.isPlay = false;
//                    }
//                }
//                adapter.notifyDataSetChanged();
//            }
//        });
    }

    private void getSpecialVideo(int subjectPageNo) {
        getPresenter().getSpecialVideo(subjectPageNo, 3);
    }

    @Override
    public void getTopCircleSucc(TopCircleCardBean topCircleCardBean) {
        BaseSearchBean baseSearchBean = mList.get(0);
        if ("18".equals(baseSearchBean.getContentType())) {
            baseSearchBean.setTopCircleCardBean(topCircleCardBean);
        }
        adapter.notifyItemChanged(0);
    }

    @Override
    public void getSpecialVideoSucc(List<BaseSearchBean> baseSearchBean) {
        BaseSearchBean subjectBean = mList.get(2);
        if ("19".equals(subjectBean.getContentType())) {
            subjectBean.setSpecialList(baseSearchBean);
            adapter.notifyItemChanged(2);
        }
    }

    @Override
    public void setData(List<BaseSearchBean> data, int action) {
//        下拉刷新清理之前的数据
        if (data != null && data.size() > 0 && data.get(data.size() - 1) != null && data.get(data.size() - 1).getRecommendInfo() != null) {
            RecommendInfo recommendInfo = data.get(data.size() - 1).getRecommendInfo();
            currentPage = recommendInfo.getCurrent();
            lastTime = StringUtil.setIntText(recommendInfo.getLastTime());

            List<BaseSearchBean> list = data;
            if (action == REFRESH) {
                mList.subList(3, mList.size()).clear();
                //插入新的新闻
                for (int i = 0; i < list.size(); i++) {
                    mList.add(3, list.get(list.size() - i - 1));
                }
            } else if (action == LOAD_MORE) {
                //底部追加新闻
                mList.addAll(list);
            }
            adapter.notifyItemRangeChanged(3, mList.size() - 3);
        }
    }


    @Override
    public void stopRefresh(int action) {
        if (smartRefreshLayout.isRefreshing()) {
            smartRefreshLayout.finishRefresh();
        }
        if (smartRefreshLayout.isLoading()) {
            smartRefreshLayout.finishLoadMore(10);
        }
    }

    @Override
    public void setAdData(AdContentBean data) {
        stopRefresh(REFRESH);
        BaseSearchBean baseSearchBean = mList.get(1);
        if ("4".equals(baseSearchBean.getContentType())) {
            baseSearchBean.setContentType("4");
            baseSearchBean.setAdContentBean(data);
            adapter.notifyItemChanged(1);
        }
    }

    @Override
    public void setAdDataFail() {

    }

    @Override
    public void setAdVertDataTop(AdVertBean adVertBean) {

    }

    @Override
    public void setAdVertDataRandom(AdVertBean adVertBean) {

    }

    @Override
    public void setAdVertDataTopFail() {

    }

    @Override
    public void setAdVertDataRandomFail() {

    }


    @Override
    public void setTopDataFail() {

    }

    @Override
    public void setTopData(List<BaseSearchBean> data) {

    }

    @Override
    public void setAdPaper(AdVertBean adVertBean) {

    }


    private void updateLiveData() {
        ItemViewModel viewModel = BaseViewModel.getViewModel(getViewModelStore());
        viewModel.getListLiveData().observe(mActivity, new Observer<List<BaseSearchBean>>() {
            @Override
            public void onChanged(List<BaseSearchBean> mBaseBean) {
                new Thread(new Runnable() {
                    @Override
                    public void run() {
                        /**
                         * 这里报过异常，因为mList的第一条是横滑的条目，所以没有id，这里不再从0开始，从1开始
                         */
                        if (mBaseBean == null) return;
                        if (mList == null || mList.size() <= 3) return;
                        for (BaseSearchBean mBean : mBaseBean) {
                            for (int i = 3; i < mList.size(); i++) {
                                if (StringUtil.setIntText(mList.get(i).getId()).equals(StringUtil.setIntText(mBean.getId()))) {
                                    mList.set(i, mBean);
                                }
                            }
                        }
                        mActivity.runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                if (adapter != null)
                                    adapter.notifyItemRangeChanged(3, mList.size() - 3);
                                if (viewModel != null) viewModel.removeAll();
                            }
                        });
                    }
                }).start();
            }
        });
    }


    @Override
    public void onPause() {
        super.onPause();
    }

    @Override
    public void onLoadMore(RefreshLayout refreshLayout) {
        request(LOAD_MORE);
    }

    @Override
    public void onRefresh(RefreshLayout refreshLayout) {
        request(REFRESH);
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

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessage(MessageEvent event) {
        if (event != null) {
            if (event.getCode() == MessageEvent.GUANZHU_SUCC) {
                StringUtil.setMessageEventGuanzhu(event, mList, adapter);
            }
            if (event.getCode() == MessageEvent.LIVE_APPOINTMENT_SUCC) {
                smartRefreshLayout.autoRefresh();
            }
        }
    }

    @Override
    public void onDestroyView() {
        EventBus.getDefault().removeStickyEvent(new StickyEvent());
        EventBus.getDefault().unregister(this);
        super.onDestroyView();
    }

    public BaseSearchBean getFirstVideo() {
        if (mList != null && mList.size() > 3 && mList.get(3) != null) {
            return mList.get(3);
        } else {
            return null;
        }
    }

    public void setSupperFragment(VideoFragment videoFragment) {
        this.videoFragment = videoFragment;
    }
}
