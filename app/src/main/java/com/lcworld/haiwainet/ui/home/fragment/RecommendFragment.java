package com.lcworld.haiwainet.ui.home.fragment;


import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.aliyun.svideo.common.utils.ScreenUtils;
import com.google.gson.Gson;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.cache.LitePalUtils;
import com.lcworld.haiwainet.framework.base.BaseFragment;
import com.lcworld.haiwainet.framework.bean.SensorsShareBean;
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper;
import com.lcworld.haiwainet.framework.util.LogUtils;
//import com.lcworld.haiwainet.framework.util.SensorsUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.receiver.StickyEvent;
import com.lcworld.haiwainet.ui.circle.bean.CircleBean;
import com.lcworld.haiwainet.ui.home.HomeFragment;
import com.lcworld.haiwainet.ui.home.WrapContentLinearLayoutManager;
import com.lcworld.haiwainet.ui.home.adapter.BaseViewAdapter;
import com.lcworld.haiwainet.ui.home.adapter.RecommendAdapter;
import com.lcworld.haiwainet.ui.home.bean.VideoBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdContentBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdVertBean;
import com.lcworld.haiwainet.ui.home.busines.TipAnimate;
import com.lcworld.haiwainet.ui.home.holder.HorRecommendHodler;
import com.lcworld.haiwainet.ui.home.holder.RecommendAdHolder;
import com.lcworld.haiwainet.ui.home.holder.VideoHolder;
import com.lcworld.haiwainet.ui.home.model.RecommendModel;
import com.lcworld.haiwainet.ui.home.modelimpl.RecommendImpl;
import com.lcworld.haiwainet.ui.home.presenter.RecommendPresenter;
import com.lcworld.haiwainet.ui.home.view.RecommendView;
import com.lcworld.haiwainet.ui.home.view.ScrollAutoPlayListener;
import com.lcworld.haiwainet.ui.main.MainActivity;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.framework.widget.smartrefreash.CustomSmartRefreshLayout;
import com.lcworld.haiwainet.ui.video.bean.RecommendInfo;
import com.lcworld.haiwainet.ui.video.bean.TopCircleCardBean;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.footer.ClassicsFooter;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import cn.jzvd.Jzvd;
import cn.jzvd.JzvdStd;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 首页-推荐
 */
public class RecommendFragment extends BaseFragment<RecommendModel, RecommendView, RecommendPresenter> implements RecommendView, OnRefreshLoadMoreListener {
    private RecyclerView lvContent;
    private CustomSmartRefreshLayout smartRefreshLayout;
    private RecommendAdapter adapter;
    private LinkedList<BaseSearchBean> mList = new LinkedList<>();
    private MainActivity activity;
    protected int RECOMMEND_CODE = 1;
    public static final int REFRESH = 0;
    private final int LOAD_MORE = 1;
    private final ExecutorService singleThreadExecutor = Executors.newSingleThreadExecutor();
    private Run runnable = new Run();
    private Gson gson = new Gson();
    private String countryCode;
    private BaseSearchBean refreshBean, bannerBean;
    private BaseSearchBean recommendAdBeanTop,recommendAdBeanRandom;
    private ScrollAutoPlayListener scrollAutoPlayListener;
    private TextView tvRefreshTip;

    private String linkUrl = null;
    private int currentPage = 1;
    private String lastTime = "0";
    private String lastRefreshCode = null;
    private List<BaseSearchBean> topBaseBean;
    private int adPosition = 0;
    private HomeFragment homeFragment;
    /**
     * advertRandomHasData随机位置广告是否有数据，advertRandomIsAdd 随机位置广告是否已经插入到信息流
     */
    private boolean advertRandomHasData = false, advertRandomIsAdd = false;

    public RecommendFragment(HomeFragment homeFragment) {
        this.homeFragment = homeFragment;
    }

    @Override
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.activity = (MainActivity) activity;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container) {
        mView = inflater.inflate(R.layout.fra_home_recommend, container, false);
        if (mView != null) {
            ViewGroup parent = (ViewGroup) mView.getParent();
            if (parent != null) {
                parent.removeView(mView);
            }
        }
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

    public void notifyChange() {
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    @Override
    public void initView(View view) {
        tvRefreshTip = view.findViewById(R.id.tv_refresh_tip);
        smartRefreshLayout = view.findViewById(R.id.smart_refresh_layout);


        ClassicsFooter.REFRESH_FOOTER_LOADING = "内容加载中";
        ClassicsFooter.REFRESH_FOOTER_ALLLOADED = "暂无更多数据";
        ClassicsFooter.REFRESH_FOOTER_FINISH = "";
        smartRefreshLayout.setOnRefreshLoadMoreListener(this);
//        smartRefreshLayout.setReboundDuration(100);


        lvContent = view.findViewById(R.id.recycler);
        EventBus.getDefault().register(this);
        bannerBean = new BaseSearchBean();
        bannerBean.setContentType("3");
        //生命周期太长，页面都销毁了，他还有数据，所以在这里清零-weiyan
        if (mList != null && mList.size() > 0) {
            lastTime = "0";
            mList.clear();
        }
        /**
         * 2:刷新条目 3:banner  6:第一时间
         */
//        mList.add(bannerBean);
        refreshBean = new BaseSearchBean();
        refreshBean.setContentType("2");

        recommendAdBeanTop = new BaseSearchBean();
        recommendAdBeanTop.setContentType("17");
        recommendAdBeanRandom = new BaseSearchBean();
        recommendAdBeanRandom.setContentType("17");

        adapter = new RecommendAdapter(mActivity, mList, lvContent, this, "1", true);
        adapter.showTopAndBottom(false, false);
        adapter.showVideoBottom(false);
        lvContent.setLayoutManager(new WrapContentLinearLayoutManager(activity));

        /**
         * 20230519  置顶和推荐列表接口分开，并且不再缓存
         */
//        RecommendCache cache = LitePalUtils.getInstance().getRecommendCache();
//        if (cache != null && !TextUtils.isEmpty(cache.getJsonStr())) {
//            String cacheResponse = cache.getJsonStr();
//            if (cacheResponse != null) {
//                mList.addAll(constructNewsList(gson.fromJson(cacheResponse, new TypeToken<LinkedList<BaseSearchBean>>() {
//                }.getType()), 0, REFRESH));
//            }
//        }

        //去掉动画会让banner出现空白，但列表不会闪烁，加上动画会闪烁，但banner不会出现空白
//        lvContent.setItemAnimator(null);
        lvContent.setAdapter(adapter);
        initlisnter();
    }
    private Handler handler;
    private void initlisnter() {

        handler = new Handler(Looper.getMainLooper());
        lvContent.addOnChildAttachStateChangeListener(new RecyclerView.OnChildAttachStateChangeListener() {
            @Override
            public void onChildViewAttachedToWindow(View view) {
                RecyclerView.ViewHolder childViewHolder = lvContent.getChildViewHolder(view);
                if (childViewHolder instanceof RecommendAdHolder) {
                    RecommendAdHolder videoHolder = (RecommendAdHolder) childViewHolder;

                    videoHolder.startPlay();
                    final Runnable stayTimeRunnable = new Runnable() {
                        @Override
                        public void run() {
                                // 执行停留 3 秒后的操作，例如打印日志
                            videoHolder.validRead();
                        }
                    };
                    handler.postDelayed(stayTimeRunnable, 3000); // 延迟 3 秒
                    view.setTag(stayTimeRunnable);
                }
            }

            @Override
            public void onChildViewDetachedFromWindow(View view) {
                RecyclerView.ViewHolder childViewHolder = lvContent.getChildViewHolder(view);
                /**
                 * 不需要再监听，因为不再随着滑动而播放
                 */
//                if (childViewHolder instanceof VideoHolder) {
//                    VideoHolder videoHolder = (VideoHolder) childViewHolder;
//                    ListVideoStdView jzvd = videoHolder.jzvdStd;
//                    BaseSearchBean newsInfo = videoHolder.getNewsInfo();
//                    if (jzvd != null && Jzvd.CURRENT_JZVD != null && jzvd.jzDataSource != null &&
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
//                } else
                if (childViewHolder instanceof RecommendAdHolder) {
                    Jzvd.goOnPlayOnPause();
                }
                Runnable stayTimeRunnable = (Runnable) view.getTag();
                if (stayTimeRunnable!= null) {
                    handler.removeCallbacks(stayTimeRunnable);
                }
            }
        });
        if (scrollAutoPlayListener == null) {
            scrollAutoPlayListener = new ScrollAutoPlayListener(mActivity, false);
        }
        scrollAutoPlayListener.onScrollStateLisnter(new ScrollAutoPlayListener.ScrollStateLisnter() {
            @Override
            public void getScrollState(int state) {
                if (state == RecyclerView.SCROLL_STATE_DRAGGING) {
                    if (mActivity instanceof MainActivity) {
                        ((MainActivity) mActivity).startTipAnimation();
                    }
                } else if (state == RecyclerView.SCROLL_STATE_IDLE) {
                    if (mActivity instanceof MainActivity) {
                        ((MainActivity) mActivity).finishTipAnimation();
                    }
                }
            }
        });
        lvContent.addOnScrollListener(scrollAutoPlayListener);
    }

    public void setAdPlay() {
        if (lvContent != null) {
            RecyclerView.ViewHolder holder = lvContent.findViewHolderForAdapterPosition(adPosition);
            if (holder instanceof RecommendAdHolder) {
                if (holder != null) {
                    // 这里的 holder 是可见的
                    ((RecommendAdHolder) holder).startPlay();
                }
            }
        }

    }

    @Override
    public void dealLogicAfterInits() {
        smartRefreshLayout.autoRefresh();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessage(MessageEvent event) {
        if (event != null) {
            if (event.getCode() == MessageEvent.REFRE_REFRESH_RECOMMEND) {
                if (!TextUtils.isEmpty(event.getParam1())) {
                    countryCode = event.getParam1();
                }
                request();
            } else if (event.getCode() == MessageEvent.REFRE_NEWS_LIST) {
                request();
            } else if (event.getCode() == MessageEvent.GUANZHU_SUCC) {
                StringUtil.setMessageEventGuanzhu(event, mList, adapter);
            }
        }
    }

    private void request() {
        getPresenter().recommendTop(RECOMMEND_CODE);
            getPresenter().getAdvertPaper();
//        getPresenter().firstTime(System.currentTimeMillis() / 1000 - 3600);
    }

    /**
     * showType  1是话题和直播的置顶  ST002 置顶 ST003  快讯  ST004  热门  20230519单独处理置顶
     * 20230519  因为置顶和推荐列表的接口分开，所以，只去重，不再更换带这些个标签的数据
     * 不需要这些标签，只要是置顶的，都需要去掉
     *
     * @param data
     */
    public void addTopBaseSearch(List<BaseSearchBean> data) {

        for (int i = 0; i < data.size(); i++) {
            BaseSearchBean bean = data.get(i);
            String showType = bean.getShowType();
//                if ("ST002".equals(showType) || "ST003".equals(showType) || "ST004".equals(showType) || "ST005".equals(showType)) {
//            if ("ST002".equals(showType) || "ST005".equals(showType)) {
            cacheRemove.add(bean);
        }
    }

    /**
     * 数据加载提示
     */
    private void tipReommentLength(int recomLen, int action) {
        if (action == REFRESH && recomLen != 0) {
//            activity.setRefreshTip(recomLen, 0);  //更改加载了多少条的动画位置，解决禅道12606bug
            if (tvRefreshTip != null) {
                tvRefreshTip.setVisibility(View.VISIBLE);
                tvRefreshTip.setText("已为您加载了" + recomLen + "条新信息");
                TipAnimate.animateTip(mActivity, tvRefreshTip, 0, 12);
            }
        }
    }

    /**
     * 存放需要删除的bean，置顶、快讯、热门
     * 20230519  不再缓存
     */
    private List<BaseSearchBean> cacheRemove = new ArrayList<>();


    @Override
    public void getTopCircleSucc(TopCircleCardBean topCircleCardBean) {

    }

    @Override
    public void getSpecialVideoSucc(List<BaseSearchBean> baseSearchBean) {

    }

    @Override
    public void setData(List<BaseSearchBean> data, int action) {

        int recommendDataLength = 0;
        if (data != null && data.size() > 0 && data.get(0) != null && data.get(0).getRecommendInfo() != null) {
            RecommendInfo recommendInfo = data.get(0).getRecommendInfo();
            currentPage = recommendInfo.getCurrent();
            lastTime = StringUtil.setIntText(recommendInfo.getLastTime());
            String refreshCode = StringUtil.setStrText(recommendInfo.getRefreshCode());

            if (lastRefreshCode != null && !lastRefreshCode.equals(refreshCode)) {
                lastTime = "0";
                currentPage = 1;
            }
            lastRefreshCode = refreshCode;
            if ("0".equals(lastTime)) {
                mList.clear();
                currentPage = 1;
            }
            recommendDataLength = data.size();
        }

        if (action == REFRESH) {
            //            saveCache(gson.toJson(data));
            //先删除之前的置顶
            if (mList != null && mList.size() > 0) {
                for (int i = 0; i < cacheRemove.size(); i++) {
                    mList.remove(cacheRemove.get(i));
                }
            }
            cacheRemove.clear();

            if (topBaseBean != null && topBaseBean.size() > 0) {
                addTopBaseSearch(topBaseBean);
                if (data != null) {
                    data.addAll(0, topBaseBean);
                } else {
                    data = topBaseBean;
                }
            }

        }
        //去重并适配
        removeDuplicateList(data, action, recommendDataLength);
    }

    /**
     * 去重并适配
     *
     * @param list
     * @param action              去重的基本条件：
     *                            1、下拉时，置顶和新数据是互斥的，所以不需要针对新数据和置顶去去重
     *                            2、上拉出旧数据，下拉出新数据，和页数和lasttime都没关系
     *                            2、上拉只会出现旧数据，当置顶改为非置顶时，这条数据会作为新数据出现，只有下拉才会出现，所以不需要考虑上拉的数据和置顶的数据重复的情况
     *                            3、下拉刷新才会出现新数据，也可能有旧数据，所以放心大胆的将置顶和下拉的新数据放一起，不用担心重复
     *                            4、不管删除还是下线，都是isDelete=1，即这条数据没下线，需要放在置顶，那么推荐列表的这条数据的isDelete换成了1,按照线下处理
     * @param recommendDataLength
     */
    private void removeDuplicateList(List<BaseSearchBean> list, int action, int recommendDataLength) {
        if (list == null || list.size() <= 0) {
            if (mList != null && mList.size() > 1) {
                adapter.notifyItemRangeChanged(0, mList.size() - 1);
            } else {
                adapter.notifyDataSetChanged();
            }
            if (action == LOAD_MORE) {
                smartRefreshLayout.setNoMoreData(true);
                smartRefreshLayout.setEnableFooterFollowWhenLoadFinished(true);
            }
            return;
        }
        new Thread(new Runnable() {
            @Override
            public void run() {
                if (mList != null && mList.size() > 1) {
                    /**
                     * 从旧数据中找到新数据重复的数据，从旧数据中删除（这个时候新数据还没有插入到旧数据里）
                     */
                    for (BaseSearchBean bean : list) {
//                     检查distinctList中是否已经存在相同id的JavaBean
                        for (BaseSearchBean itemBean : mList) {
                            if (bean.getId() == null) break;
                            if (itemBean.getId() != null && bean.getId().equals(itemBean.getId())) {
                                mList.remove(itemBean);
                                break;
                            }
                        }
                    }
                }

                /**
                 * 旧数据插入新数据
                 */
                if (action == REFRESH) {
                    mList.remove(bannerBean);
                    mList.remove(refreshBean);
                    mList.remove(recommendAdBeanTop);
                    mList.remove(recommendAdBeanRandom);
                    if (recommendDataLength > 0 && mList.size() > 1) {
                        list.add(refreshBean);
                    }
                    mList.addAll(0, list);
                } else if (action == LOAD_MORE) {
                    //底部追加新闻
                    mList.addAll(list);
                    if (advertRandomHasData && !advertRandomIsAdd) {
                        if (bannerBean.getAdContentBean() != null && adPosition <= mList.size()) {
                            mList.add(adPosition, recommendAdBeanRandom);
                            advertRandomIsAdd=true;
                        } else if (bannerBean.getAdContentBean() == null && (adPosition - 1) <= mList.size()) {
                            mList.add(adPosition - 1, recommendAdBeanRandom);
                            advertRandomIsAdd=true;
                        }
                    }
                }

                int recommendLength = recommendDataLength;
                /**
                 * 删除下线的数据
                 */
                Iterator<BaseSearchBean> iterator = mList.iterator();
                while (iterator.hasNext()) {
                    BaseSearchBean element = iterator.next();
                    if (element != null && "1".equals(StringUtil.setStrText(element.getIsDelete()))) {
                        iterator.remove();
                        recommendLength--;
                    }
                }
                int finalRecommendLength = recommendLength;
                mActivity.runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        /**
                         * 提示更新了几条数据
                         */
                        tipReommentLength(finalRecommendLength, action);

                        if (adapter != null) {
//                            adapter.notifyItemRangeChanged(2, mList.size() - 1);
//                            if (mList.size() > 1) {
//                                adapter.notifyItemRangeChanged(1, mList.size() - 1);
//                            } else {
//                                adapter.notifyDataSetChanged();
//                            }
                            /**
                             * 在mList数据稳定后再请求广告插入
                             */
                            if (action == REFRESH) {
                                getPresenter().banner(1);
                            }

                        }
                    }
                });
            }
        }).start();
    }

    /**
     * 缓存数据
     *
     * @param mResponse
     */
    private void saveCache(String mResponse) {
        runnable.setResponse(mResponse);
        singleThreadExecutor.execute(runnable);
    }

    @Override
    public void onDestroyView() {
        EventBus.getDefault().removeStickyEvent(new StickyEvent());
        EventBus.getDefault().unregister(this);
        super.onDestroyView();
    }

    @Override
    public void stopRefresh(int action) {
        if (smartRefreshLayout.isRefreshing()) {
            smartRefreshLayout.finishRefresh();
        }
        if (smartRefreshLayout.isLoading()) {
            smartRefreshLayout.finishLoadMore();
        }
        if (mActivity instanceof MainActivity && action == REFRESH) {
            ((MainActivity) mActivity).finishRefreshAnimation();
        }
        scrollAutoPlayListener.stopLoadMore(true);
        if (mActivity instanceof MainActivity) {
            ((MainActivity) mActivity).finishTipAnimation();
        }

    }

    @Override
    public void setAdDataFail(){
        getPresenter().getAdvertTop();
    }

    @Override
    public void setAdData(AdContentBean data) {
        if (data != null && data.getContentMaterialList() != null && data.getContentMaterialList().size() > 0) {
            bannerBean.setAdContentBean(data);
            mList.add(0, bannerBean);
        } else {
            bannerBean.setAdContentBean(null);
        }

        getPresenter().getAdvertTop();
    }

    @Override
    public void setAdVertDataTop(AdVertBean adVertBean) {
        if (adVertBean != null) {
            AdContentBean adContentBean = StringUtil.adVertToAdContentBean(null, adVertBean);
            if (adContentBean != null && adContentBean.getContentMaterialList() != null && adContentBean.getContentMaterialList().size() > 0) {
                recommendAdBeanTop.setAdContentBean(adContentBean);
                if (adContentBean.position > 0) {
                    if (topBaseBean != null && topBaseBean.size() > 0) {
                        adPosition = adContentBean.position + topBaseBean.size();
                    } else {
                        adPosition = adContentBean.position;
                    }
                    /**
                     * bannerBean  判断轮播图是不是有
                     */
                    if (bannerBean.getAdContentBean() != null && adPosition <= mList.size()) {
                        mList.add(adPosition, recommendAdBeanTop);
                    } else if (bannerBean.getAdContentBean() == null && (adPosition - 1) <= mList.size()) {
                        mList.add(adPosition - 1, recommendAdBeanTop);
                    }
                }
            }
        }
        getPresenter().getAdvertRandom();
    }

    @Override
    public void setAdVertDataRandom(AdVertBean adVertBean) {
        if (adVertBean != null) {
            AdContentBean adContentBean = StringUtil.adVertToAdContentBean(null, adVertBean);
            if (adContentBean != null && adContentBean.getContentMaterialList() != null && adContentBean.getContentMaterialList().size() > 0) {
                recommendAdBeanRandom.setAdContentBean(adContentBean);
                if (adContentBean.position > 0) {
                    advertRandomHasData = true;
                    if (topBaseBean != null && topBaseBean.size() > 0) {
                        adPosition = adContentBean.position + topBaseBean.size();
                    } else {
                        adPosition = adContentBean.position;
                    }
                    if (bannerBean.getAdContentBean() != null && adPosition <= mList.size()) {
                        mList.add(adPosition, recommendAdBeanRandom);
                        advertRandomIsAdd = true;
                    } else if (bannerBean.getAdContentBean() == null && (adPosition - 1) <= mList.size()) {
                        mList.add(adPosition - 1, recommendAdBeanRandom);
                        advertRandomIsAdd = true;
                    } else {
                        advertRandomIsAdd = false;
                    }
                }else{
                    advertRandomHasData = false;
                }
            } else {
                advertRandomHasData = false;
            }
        } else {
            advertRandomHasData = false;
        }

        adapter.notifyDataSetChanged();

    }

    @Override
    public void setAdVertDataTopFail() {
        getPresenter().getAdvertRandom();
    }

    @Override
    public void setAdVertDataRandomFail() {
        adapter.notifyDataSetChanged();
    }


    @Override
    public void setTopDataFail() {
        getPresenter().recommendList(activity, currentPage, REFRESH, lastTime, RECOMMEND_CODE);
    }

    @Override
    public void setTopData(List<BaseSearchBean> data) {
        topBaseBean = data;
        getPresenter().recommendList(activity, currentPage, REFRESH, lastTime, RECOMMEND_CODE);
    }

    @Override
    public void setAdPaper(AdVertBean adVertBean) {
        if (homeFragment != null) {
            AdContentBean adContentBean = StringUtil.adVertToAdContentBean(null, adVertBean);
            homeFragment.setAdData(adContentBean);
        }
    }

    @Override
    public void onPause() {
        super.onPause();
    }

    @Override
    public void onLoadMore(RefreshLayout refreshLayout) {
        getPresenter().recommendList(activity, currentPage, LOAD_MORE, lastTime, RECOMMEND_CODE);
    }

    /**
     * 因为是推荐模式，为防止随时出现新数据，无法上拉加载，
     * 所以每次刷新的时候都放开，当再次请求数据无数据，再禁止上拉
     *
     * @param refreshLayout
     */
    @Override
    public void onRefresh(RefreshLayout refreshLayout) {
        if (mActivity instanceof MainActivity) {
            ((MainActivity) mActivity).startRefreshAnimation();
        }
        smartRefreshLayout.setNoMoreData(false);
        request();
    }

    @Override
    public void doClickRefresh() {
        lvContent.scrollToPosition(0);
        smartRefreshLayout.autoRefresh();
    }


    private class Run implements Runnable {
        private String mResponse;

        private void setResponse(String mResponse) {
            this.mResponse = mResponse;
        }

        @Override
        public void run() {
            if (mResponse != null) {
                LitePalUtils.getInstance().saveRecommendCache(mResponse);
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

    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (!isVisibleToUser) {
            JzvdStd.releaseAllVideos();
        } else {
            setAdPlay();
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        setAdPlay();
    }
}
