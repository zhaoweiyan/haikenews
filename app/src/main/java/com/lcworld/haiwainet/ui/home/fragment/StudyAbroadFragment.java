package com.lcworld.haiwainet.ui.home.fragment;

import android.os.Bundle;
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
//import com.lcworld.haiwainet.framework.util.SensorsUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.jzvd.ListVideoStdView;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.home.adapter.StudyAbroadAdapter;
import com.lcworld.haiwainet.ui.home.bean.ChildChannelBean;
import com.lcworld.haiwainet.ui.home.bean.VideoBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdContentBean;
import com.lcworld.haiwainet.ui.home.holder.VideoHolder;
import com.lcworld.haiwainet.ui.home.model.StudyAbroadModel;
import com.lcworld.haiwainet.ui.home.modelimpl.StudyAbroadImpl;
import com.lcworld.haiwainet.ui.home.presenter.StudyAbroadPresenter;
import com.lcworld.haiwainet.ui.home.view.ScrollAutoPlayListener;
import com.lcworld.haiwainet.ui.home.view.StudyAbroadView;
import com.lcworld.haiwainet.ui.main.MainActivity;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.framework.widget.smartrefreash.CustomSmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;

import cn.jzvd.Jzvd;
import mvp.cn.common.DoClickRefreshMvpView;

/**
 * 留学频道
 */
public class StudyAbroadFragment extends BaseFragment<StudyAbroadModel, StudyAbroadView, StudyAbroadPresenter> implements StudyAbroadView, OnRefreshLoadMoreListener, DoClickRefreshMvpView {
    private CustomSmartRefreshLayout smartRefreshLayout;
    private RecyclerView recyclerView;
    private String channelId;
    private int pageNo = 1;
    private List<BaseSearchBean> mList = new ArrayList<>();
    private StudyAbroadAdapter adapter;
    private String contentType = Constants.TYPE_ARTICLE + "," + Constants.TYPE_ALTAS + "," + Constants.TYPE_VIDEO + "," + Constants.TYPE_OUTLINK + "," + Constants.TYPE_FREASH + "," + Constants.TYPE_SMALL_VIDEO;
    private ScrollAutoPlayListener scrollAutoPlayListener;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container) {
        Bundle bundle = getArguments();
        if (bundle != null) {
            channelId = bundle.getString(Constants.KEY_COLUMNID);
        }
        return LayoutInflater.from(mActivity).inflate(R.layout.fragment_study_abroad, null, false);
    }

    @Override
    public void initView(View view) {
        EventBus.getDefault().register(this);
        smartRefreshLayout = view.findViewById(R.id.smart_refresh_layout);
        smartRefreshLayout.setOnRefreshLoadMoreListener(this);
        recyclerView = view.findViewById(R.id.recycler);
        recyclerView.setLayoutManager(new LinearLayoutManager(mActivity));
        BaseSearchBean baseSearchBean1 = new BaseSearchBean();
        baseSearchBean1.setContentType("7");
        BaseSearchBean baseSearchBean2 = new BaseSearchBean();
        baseSearchBean2.setContentType("8");
        BaseSearchBean baseSearchBean3 = new BaseSearchBean();
        baseSearchBean3.setContentType("9");
        mList.clear();
        mList.add(baseSearchBean1);
        mList.add(baseSearchBean2);
        mList.add(baseSearchBean3);
        adapter = new StudyAbroadAdapter(mActivity, mList, null, this);
        recyclerView.setAdapter(adapter);
        recyclerView.addOnChildAttachStateChangeListener(new RecyclerView.OnChildAttachStateChangeListener() {
            @Override
            public void onChildViewAttachedToWindow(View view) {
            }

            @Override
            public void onChildViewDetachedFromWindow(View view) {
                RecyclerView.ViewHolder childViewHolder = recyclerView.getChildViewHolder(view);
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
        if (scrollAutoPlayListener == null) {
            scrollAutoPlayListener = new ScrollAutoPlayListener(mActivity,false);
        }
        scrollAutoPlayListener.onScrollStateLisnter(state -> {
            if (state == RecyclerView.SCROLL_STATE_DRAGGING) {
                if (mActivity instanceof MainActivity) {
                    ((MainActivity) mActivity).startTipAnimation();
                }
            } else if (state == RecyclerView.SCROLL_STATE_IDLE) {
                if (mActivity instanceof MainActivity) {
                    ((MainActivity) mActivity).finishTipAnimation();
                }
            }
        });
        recyclerView.addOnScrollListener(scrollAutoPlayListener);
    }

    @Override
    public void dealLogicAfterInits() {
        pageNo = 1;
        smartRefreshLayout.autoRefresh();
    }

    @Override
    public StudyAbroadModel createModel() {
        return new StudyAbroadImpl();
    }

    @Override
    public StudyAbroadPresenter createPresenter() {
        return new StudyAbroadPresenter();
    }

    @Override
    public void setData(List<BaseSearchBean> list) {
        if (list != null && list.size() > 0) {
            if (pageNo == 1) {
                if (mList.size() >= 3) {
                    mList.subList(mList.size() - 3, mList.size()).clear();
                }
            }
            mList.addAll(list);
            adapter.notifyDataSetChanged();
        }
    }

    @Override
    public void stopRefresh() {
        if (smartRefreshLayout.isLoading()) {
            smartRefreshLayout.finishLoadMore(10);
        }
        if (smartRefreshLayout.isRefreshing()) {
            smartRefreshLayout.finishRefresh();
        }
        scrollAutoPlayListener.stopLoadMore(true);
        if (mActivity instanceof MainActivity && pageNo == 1) {
            ((MainActivity) mActivity).finishRefreshAnimation();
        }
    }

    @Override
    public void setAdData(AdContentBean data) {
        if (data != null) {
            mList.get(0).setAdContentBean(data);
            adapter.notifyItemChanged(0);
        }
    }

    @Override
    public void setChildChannel(List<ChildChannelBean> data) {
        if (data != null && data.size() > 0) {
            mList.get(1).setChildChannel(data);
            adapter.notifyItemChanged(1);
        }
    }

    @Override
    public void setMoocsData(List<BaseSearchBean> list) {
        mList.get(2).setMoocs(list);
        adapter.notifyItemChanged(2);
    }

    @Override
    public void onLoadMore(RefreshLayout refreshLayout) {
        pageNo++;
        getPresenter().queryData(pageNo, contentType, channelId, "");
    }

    @Override
    public void onRefresh(RefreshLayout refreshLayout) {
        pageNo = 1;
        getPresenter().queryData(pageNo, contentType, channelId, "");
        getPresenter().banner();
        getPresenter().childChannel(channelId);
        getPresenter().queryMoocs("1209744292889980930");
        if (mActivity instanceof MainActivity) {
            ((MainActivity) mActivity).startRefreshAnimation();
        }
    }

    @Override
    public void doClickRefresh() {
        recyclerView.scrollToPosition(0);
        smartRefreshLayout.autoRefresh();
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
        EventBus.getDefault().unregister(this);
        super.onDestroyView();
    }
}
