package com.lcworld.haiwainet.ui.home.fragment;


import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.Gson;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.ali.AdAliBean;
import com.lcworld.haiwainet.ali.AdvertOutBean;
import com.lcworld.haiwainet.ali.BaseAdBean;
import com.lcworld.haiwainet.ali.OkHttpClientAd;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.base.BaseFragment;
import com.lcworld.haiwainet.framework.bean.SensorsShareBean;
import com.lcworld.haiwainet.framework.util.DeviceUtils;
import com.lcworld.haiwainet.framework.util.LogUtils;
//import com.lcworld.haiwainet.framework.util.SensorsUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.jzvd.ListVideoStdView;
import com.lcworld.haiwainet.framework.widget.smartrefreash.CustomSmartRefreshLayout;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.home.WrapContentLinearLayoutManager;
import com.lcworld.haiwainet.ui.home.adapter.NewsInfoAdapter;
import com.lcworld.haiwainet.ui.home.bean.VideoBean;
import com.lcworld.haiwainet.ui.home.holder.RecommendAdAliHolder;
import com.lcworld.haiwainet.ui.home.holder.VideoHolder;
import com.lcworld.haiwainet.ui.home.model.OtherNewsModel;
import com.lcworld.haiwainet.ui.home.modelimpl.OtherNewsImpl;
import com.lcworld.haiwainet.ui.home.presenter.OtherNewsPresenter;
import com.lcworld.haiwainet.ui.home.view.OtherNewsView;
import com.lcworld.haiwainet.ui.home.view.ScrollAutoPlayListener;
import com.lcworld.haiwainet.ui.main.MainActivity;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.nio.charset.Charset;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import cn.jzvd.Jzvd;
import cn.jzvd.JzvdStd;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 首页-其他类型
 */
public class OtherFragment extends BaseFragment<OtherNewsModel, OtherNewsView, OtherNewsPresenter> implements OtherNewsView, OnRefreshLoadMoreListener {

    protected Activity activity;
    protected RecyclerView lvNews;
    protected NewsInfoAdapter adapter;
    private ArrayList<BaseSearchBean> mList = new ArrayList<>();
    protected String channelId;   //频道id
    protected String channelName;   //频道id
    protected CustomSmartRefreshLayout smartRefreshLayout;
    protected int currentPage = 1;
    protected String contentType = Constants.TYPE_ARTICLE + "," + Constants.TYPE_ALTAS + "," + Constants.TYPE_VIDEO + "," + Constants.TYPE_OUTLINK + "," + Constants.TYPE_FREASH + "," + Constants.TYPE_SMALL_VIDEO;
    protected String circleId;
    private String mediaId;
    private String mediaType;
    private boolean isShowAttentionButton = true;
    private ScrollAutoPlayListener scrollAutoPlayListener;
    protected LinearLayout linsRoot;
    private BaseSearchBean recommendAdAliBean;
    private String isAdvertAliHuiChuanVisible = "0";
    private String advertOutId;

    @Override
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.activity = activity;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container) {
        mView = inflater.inflate(R.layout.fra_home_other, container, false);
        return mView;
    }

    @Override
    public OtherNewsPresenter createPresenter() {
        return new OtherNewsPresenter();
    }

    @Override
    public OtherNewsModel createModel() {
        return new OtherNewsImpl();
    }

    @Override
    public void initView(View view) {
        getPre();
        EventBus.getDefault().register(this);
        linsRoot = view.findViewById(R.id.lins_root);
        lvNews = view.findViewById(R.id.recycler);
        smartRefreshLayout = view.findViewById(R.id.smart_refresh_layout);
        smartRefreshLayout.setOnRefreshLoadMoreListener(this);
        adapter = new NewsInfoAdapter(mActivity, mList, this, channelId);
        adapter.setShowAttentionButton(isShowAttentionButton);
        setVideoBottom();
        lvNews.setLayoutManager(new WrapContentLinearLayoutManager(mActivity));
        lvNews.setAdapter(adapter);

//        if (StringUtil.isNotNull(channelId)) {
//            OtherNewsCache cache = LitePalUtils.getInstance().getOtherNewsCache(channelId);
//            if (cache != null && !TextUtils.isEmpty(cache.getJsonStr())) {
//                Gson gson = new Gson();
//                BaseSearchResponse response = gson.fromJson(cache.getJsonStr(), BaseSearchResponse.class);
//                if (response != null && response.getData() != null && response.getData().size() > 0) {
//                    mList.clear();
//                    mList.addAll(response.getData());
//                    adapter.notifyDataSetChanged();
//                }
//            }
//        }


        if (scrollAutoPlayListener == null) {
            scrollAutoPlayListener = new ScrollAutoPlayListener(mActivity, false);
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

        setListner();
        //生命周期太长，页面都销毁了，他还有数据，所以在这里清零-weiyan
        if (mList != null && mList.size() > 0) {
            mList.clear();
        }

        recommendAdAliBean = new BaseSearchBean();
        recommendAdAliBean.setContentType("20");
    }

    protected void getPre() {
        Bundle bundle = getArguments();
        if (bundle != null) {
            channelId = bundle.getString(Constants.KEY_COLUMNID);
            channelName = bundle.getString(Constants.KEY_COLUMNNAME);
            mediaId = bundle.getString("mediaId");
            mediaType = bundle.getString("mediaType");
            isShowAttentionButton = bundle.getBoolean("isShowAttentionButton", true);
            if (bundle.getString("contentType") != null) {
                contentType = bundle.getString("contentType");
            }
        }
    }

    protected void setVideoBottom() {
        adapter.showTopAndBottom(StringUtil.isNotNull(mediaType), StringUtil.isNotNull(mediaType));
        adapter.showVideoBottom(false);
        if (StringUtil.isNotNull(contentType) && StringUtil.isNotNull(mediaId)) {
            adapter.showOnlyBoldOrThinDivide(true);
        }
    }

    @Override
    public void dealLogicAfterInits() {
        smartRefreshLayout.autoRefresh();
    }

    @Override
    public void setData(List<BaseSearchBean> data) {
        if (currentPage == 1) {
            mList.clear();
        }
        if (data != null && data.size() > 0) {
            if (data.size() < 10) {
                smartRefreshLayout.setNoMoreData(true);
            } else {
                smartRefreshLayout.setNoMoreData(false);
            }
        }
        mList.addAll(data);
        scrollAutoPlayListener.setBaseSearchBean(mList);
        adapter.notifyDataSetChanged();
        if (currentPage == 1) {
            if (getUserVisibleHint() && scrollAutoPlayListener != null) {
                scrollAutoPlayListener.onScrollStateChanged(lvNews, 0);
            }
        }
        if (currentPage == 2 && isAdvertAliHuiChuanVisible.equals("1") && advertOutId != null) {
            getAliAd();
        }
    }

    @Override
    public void setAdvertOut(AdvertOutBean advertOutBean) {
        if (advertOutBean == null) return;
        isAdvertAliHuiChuanVisible = advertOutBean.type;
        advertOutId = advertOutBean.android;
    }

    private void getAliAd() {

        Charset utf8 = Charset.forName("UTF-8");

        // 创建一个线程池
        ExecutorService executorService = Executors.newSingleThreadExecutor();
        executorService.submit(() -> {
            byte[] result = OkHttpClientAd.sendPost(DeviceUtils.INSTANCE.getAdAliUrl(), DeviceUtils.INSTANCE.getRequest(mActivity, advertOutId), 10000, 5000, 3000);
            if (result != null) {
                byte[] response = new byte[result.length - 16];
                System.arraycopy(result, 16, response, 0, response.length);
                String responseStr = new String(response, utf8);
                Gson gson = new Gson();
                BaseAdBean baseAdBean = gson.fromJson(responseStr, BaseAdBean.class);
                if (baseAdBean != null && baseAdBean.getSlot_ad() != null && baseAdBean.getSlot_ad().get(0) != null && baseAdBean.getSlot_ad().get(0).getAd() != null && baseAdBean.getSlot_ad().get(0).getAd().get(0) != null) {
                    AdAliBean adAliBean = baseAdBean.getSlot_ad().get(0).getAd().get(0);
                    setSuccess(adAliBean);
                }
            }
        });
        executorService.shutdown();
    }


    private void setSuccess(AdAliBean adAliBean) {
        if (adAliBean == null) {
            return;
        }
        getActivity().runOnUiThread(new Runnable() {
            @Override
            public void run() {
                if (recommendAdAliBean != null && mList != null && mList.size() > 10) {
                    recommendAdAliBean.setAdAliContentBean(adAliBean);
                    mList.add(10, recommendAdAliBean);
                    adapter.notifyDataSetChanged();
                }
            }
        });

        String wnurl = adAliBean.getWnurl();
        String AUCTION_ID = DeviceUtils.INSTANCE.getAUCTION_ID();
        String AUCTION_PRICE = adAliBean.getAd_content().getDsp_bid_price();
        if (wnurl != null && adAliBean.getAd_content() != null && adAliBean.getAd_content().getDsp_bid_price() != null) {
            String replacedUrl = wnurl.replace("${AUCTION_ID}", AUCTION_ID).replace("${AUCTION_PRICE}", AUCTION_PRICE);
            /**
             * 竟胜反馈打点
             * 请求成功响应的是空字符串，不需要去里面找code
             */
            OkHttpClientAd.sendGet(replacedUrl, 10000, 5000);
            /**
             * 展现反馈打点vurls
             */
            List<String> vurls = adAliBean.getVurl();

            long stm = 0;
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                stm = Instant.now().getEpochSecond();
            }
            if (vurls != null && vurls.size() > 0) {
                List<String> processedUrls = new ArrayList<>();
                for (String vurl : vurls) {
                    String processedUrl = vurl.replace("{TS}", String.valueOf(stm));
                    processedUrls.add(processedUrl);
                }
                OkHttpClientAd.sendVurls(processedUrls, 10000, 5000);
            }
        }
    }


    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessage(MessageEvent event) {
        if (event != null) {
            if (event.getCode() == MessageEvent.REFRE_NEWS_LIST) {
                currentPage = 1;
                request();
            } else if (event.getCode() == MessageEvent.DELETE_SUCC_ALL) {
                String videoId = event.getParam1();
                if (mList != null && mList.size() > 0) {
                    Iterator<BaseSearchBean> iterator = mList.iterator();
                    while (iterator.hasNext()) {
                        if (videoId.equals(StringUtil.setIntText(iterator.next().getId()))) {
                            iterator.remove();
                        }
                    }
                    adapter.notifyDataSetChanged();
                }

            } else if (event.getCode() == MessageEvent.GUANZHU_SUCC) {
                StringUtil.setMessageEventGuanzhu(event, mList, adapter);
            }
        }
    }

    /**
     *
     */
    protected void request() {
//        UserBean userInfo = UserData.getUserInfo();
//        if (userInfo != null) {
//            if (userInfo.getMediaId().equals(mediaId)) {
//                getPresenter().getMySmallVideo(currentPage, contentType);
//                return;
//            }
//        }
        BaseSwitch baseSwitch = new BaseSwitch();
        baseSwitch.setAllTrue();
        if (StringUtil.setStrText(contentType).equals(Constants.TYPE_SPECIAL)) {
            getPresenter().queryOtherNews(currentPage, contentType, channelId, "", "", "releaseTime", mediaId, mediaType, baseSwitch);
        } else {
            /**
             * 20240112  应勇哥需求，createTime改成releaseTime，推荐列表和关注频道列表不需要改
             */
            getPresenter().queryOtherNews(currentPage, contentType, channelId, "", "", "releaseTime", mediaId, mediaType, baseSwitch);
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
        if (mActivity instanceof MainActivity && currentPage == 1) {
            ((MainActivity) mActivity).finishRefreshAnimation();
        }
    }

    @Override
    public void onLoadMore(RefreshLayout refreshLayout) {
        currentPage++;
        request();
    }

    @Override
    public void onRefresh(RefreshLayout refreshLayout) {
        currentPage = 1;
        request();
        getPresenter().advertOut(channelId);
        if (mActivity instanceof MainActivity) {
            ((MainActivity) mActivity).startRefreshAnimation();
        }
    }

    @Override
    public void doClickRefresh() {
        lvNews.scrollToPosition(0);
//        SensorsUtils.channelClick(channelId, channelName);

        smartRefreshLayout.autoRefresh();
    }


    /**
     * 不可见时即请求
     */
    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (!isVisibleToUser) {
            JzvdStd.releaseAllVideos();
        } else {
            if (scrollAutoPlayListener != null && lvNews != null) {
                scrollAutoPlayListener.onScrollStateChanged(lvNews, 0);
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
        } else {
            if (scrollAutoPlayListener != null && lvNews != null) {
                scrollAutoPlayListener.onScrollStateChanged(lvNews, 0);
            }
        }

    }

    private void setListner() {
        lvNews.addOnScrollListener(scrollAutoPlayListener);
        lvNews.addOnChildAttachStateChangeListener(new RecyclerView.OnChildAttachStateChangeListener() {
            @Override
            public void onChildViewAttachedToWindow(View view) {
                RecyclerView.ViewHolder childViewHolder = lvNews.getChildViewHolder(view);
                if (childViewHolder instanceof RecommendAdAliHolder) {
                    RecommendAdAliHolder videoHolder = (RecommendAdAliHolder) childViewHolder;
                    videoHolder.startPlay();
                }
            }

            @Override
            public void onChildViewDetachedFromWindow(View view) {
                RecyclerView.ViewHolder childViewHolder = lvNews.getChildViewHolder(view);
                if (childViewHolder instanceof RecommendAdAliHolder) {
                    Jzvd.goOnPlayOnPause();
                }

                if (childViewHolder instanceof VideoHolder) {
                    VideoHolder videoHolder = (VideoHolder) childViewHolder;
                    ListVideoStdView jzvd = videoHolder.jzvdStd;
                    BaseSearchBean newsInfo = videoHolder.getNewsInfo();
                    try {
                        if (jzvd != null && Jzvd.CURRENT_JZVD != null &&
                                jzvd.jzDataSource.containsTheUrl(Jzvd.CURRENT_JZVD.jzDataSource.getCurrentUrl())) {

                            if (Jzvd.CURRENT_JZVD != null && Jzvd.CURRENT_JZVD.screen != Jzvd.SCREEN_FULLSCREEN) {
//                                long publishTime;
//                                if (TextUtils.isEmpty(newsInfo.getCreateTimeStamp())) {
//                                    publishTime = 0;
//                                } else {
//                                    publishTime = Long.parseLong(newsInfo.getCreateTimeStamp());
//                                }
//                                SensorsShareBean shareBean = SensorsUtils.getShareBean(newsInfo.getCreateTime(), publishTime, newsInfo.getId(), newsInfo.getTitle(), newsInfo.getContentType(), newsInfo.getChannel(), newsInfo.getChannelTitle(), newsInfo.getCategory());
//                                shareBean.setAuthor_mediaId(newsInfo.getMediaId());
//                                shareBean.setAuthor_pgcId(newsInfo.getPgcId());
//                                shareBean.setAuthor_type(newsInfo.getMediaType());
//                                shareBean.setAuthor_medianame(newsInfo.getMediaName());
//                                if (newsInfo.getVideo() != null && newsInfo.getVideo().get(0) != null) {
//                                    VideoBean videoBean = newsInfo.getVideo().get(0);
//                                    int playCompletionTimes = videoHolder.getPlayCompletionTimes();
//                                    long currentPositionWhenPlaying = jzvd.getCurrentPositionWhenPlaying();
//                                    String playCount = newsInfo.getPlayCount();
//                                    String length = videoBean.getLength();
//                                    SensorsUtils.videoEnd(shareBean, newsInfo.getChannel(), newsInfo.getChannelTitle(), Double.parseDouble(TextUtils.isEmpty(length) ? "0" : length), Integer.parseInt(TextUtils.isEmpty(playCount) ? "0" : playCount), playCompletionTimes, currentPositionWhenPlaying);
//                                }
                                Jzvd.releaseAllVideos();
                            }

                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                }
            }
        });
    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }
}
