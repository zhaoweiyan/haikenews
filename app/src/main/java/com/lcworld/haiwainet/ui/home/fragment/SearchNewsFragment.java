package com.lcworld.haiwainet.ui.home.fragment;


import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
//import com.lcworld.haiwainet.framework.util.SensorsUtils;
import com.lcworld.haiwainet.framework.widget.NoScrollViewPager;
import com.lcworld.haiwainet.framework.widget.dialog.SearchTypePopup;
import com.lcworld.haiwainet.framework.widget.smartrefreash.CustomSmartRefreshLayout;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.home.WrapContentLinearLayoutManager;
import com.lcworld.haiwainet.ui.home.activity.SearchActivity;
import com.lcworld.haiwainet.ui.home.adapter.SearchNewsInfoAdapter;
import com.lcworld.haiwainet.ui.home.bean.SearchHaikeHaoBean;
import com.lcworld.haiwainet.ui.home.model.SearchNewsModel;
import com.lcworld.haiwainet.ui.home.modelimpl.SearchNewsImpl;
import com.lcworld.haiwainet.ui.home.presenter.SearchNewsPresenter;
import com.lcworld.haiwainet.ui.home.view.SearchNewsView;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;


/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 综合新闻
 */
public class SearchNewsFragment extends SearchBaseFragment<SearchNewsModel, SearchNewsView, SearchNewsPresenter> implements SearchNewsView, View.OnClickListener, OnRefreshLoadMoreListener {


    @BindView(R.id.lv_content)
    RecyclerView lvContent;
    @BindView(R.id.smart_refresh_layout)
    CustomSmartRefreshLayout smartRefreshLayout;
    @BindView(R.id.ll_type)
    LinearLayout llType;
    @BindView(R.id.tv_type)
    TextView tvType;
    @BindView(R.id.iv_arrow_top)
    ImageView ivArrowTop;
    @BindView(R.id.iv_arrow_bottom)
    ImageView ivArrowBottom;
    @BindView(R.id.tv_no_data)
    TextView tvNoData;
    private boolean mIsRefreshing;

    private SearchTypePopup searchTypePop;
    private SearchNewsInfoAdapter adapter;
    private List<BaseSearchBean> mList;
    private int currPage = 1;  //当前页
    private String searchText;  //搜索的文本
    private String orderBy = "1";  //过滤条件，1为按时间排序，2为按位置排序

    private Boolean isHistory = false;
    private Boolean isRecommend = false;
    String contentType = Constants.TYPE_ARTICLE + "," + Constants.TYPE_ALTAS + "," + Constants.TYPE_VIDEO + "," + Constants.TYPE_OUTLINK + "," + Constants.TYPE_SMALL_VIDEO + "," + Constants.TYPE_FREASH + "," + Constants.TYPE_SPECIAL;
    private String searchContent;
    private int tableNum;
    private NoScrollViewPager viewPager;
    private String searchType = "综合";

    /**
     * @param tableNum 1，综合 2，资讯 3，视频 4.新鲜事
     * @return
     */
    public static SearchNewsFragment getInstance(int tableNum) {
        SearchNewsFragment fragment = new SearchNewsFragment();
        Bundle bundle = new Bundle();
        bundle.putInt(SearchActivity.TABLE_NUM, tableNum);
        fragment.setArguments(bundle);
        return fragment;
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container) {
        mView = inflater.inflate(R.layout.fra_home_search, container, false);
        return mView;
    }

    @Override
    public SearchNewsPresenter createPresenter() {
        return new SearchNewsPresenter();
    }

    @Override
    public SearchNewsModel createModel() {
        return new SearchNewsImpl();
    }

    @Override
    public void initView(View view) {
        super.initView(view);
        EventBus.getDefault().register(this);
        initData();
        initLisnter();
    }



    @Override
    public void dealLogicAfterInits() {
        super.dealLogicAfterInits();
        Bundle keywordBundle; //新闻详情页面关键词传过来的搜索词
        keywordBundle = mActivity.getIntent().getExtras();
        if (keywordBundle != null) {
            if (keywordBundle.getInt("currentPage") == 0) {
                String keyword = keywordBundle.getString("keyword");
                isRecommend = true;
                searchContent(keyword, isHistory, isRecommend);
            }
        }
    }


    public void initData() {
        mList = new ArrayList<>();
        adapter = new SearchNewsInfoAdapter(mActivity, mList, this);
        lvContent.setLayoutManager(new WrapContentLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false));
        lvContent.setAdapter(adapter);
        lvContent.setOnTouchListener(
                new View.OnTouchListener() {
                    @Override
                    public boolean onTouch(View v, MotionEvent event) {
                        if (mIsRefreshing) {
                            return true;
                        } else {
                            return false;
                        }
                    }
                }
        );
        if (getArguments() != null) {
            searchContent = getArguments().getString(SearchActivity.SEARCH_CONTENT);
            tableNum = getArguments().getInt(SearchActivity.TABLE_NUM, -1);
            setContentType(tableNum);
        }
        ivArrowTop.setVisibility(View.VISIBLE);
        ivArrowBottom.setVisibility(View.GONE);
    }

    private void initLisnter() {
        llType.setOnClickListener(this);
        smartRefreshLayout.setOnRefreshLoadMoreListener(this);

        adapter.setonSearchHaikeListener(() -> {
            if (viewPager != null) {
                viewPager.setCurrentItem(4);
            }
        });
    }


    /**
     * @param tableNum 1，综合 2，资讯 3，视频 4.新鲜事
     */
    private void setContentType(int tableNum) {
        switch (tableNum) {
            case 0:
                contentType = Constants.TYPE_ARTICLE + "," + Constants.TYPE_ALTAS + "," + Constants.TYPE_VIDEO + "," + Constants.TYPE_OUTLINK + "," + Constants.TYPE_SMALL_VIDEO + "," + Constants.TYPE_FREASH + "," + Constants.TYPE_SPECIAL;
                searchType = "综合";
                if (mList != null && mList.size() > 0) {
                    mIsRefreshing = true;
                    mList.clear();
                    mIsRefreshing = false;
                }
                break;
            case 1:
                contentType = Constants.TYPE_ARTICLE + "," + Constants.TYPE_ALTAS;
                searchType = "资讯";
                break;
            case 2:
                contentType = Constants.TYPE_VIDEO;
                searchType = "视频";
                break;
            case 3:
                contentType = Constants.TYPE_FREASH;
                searchType = "新鲜事";
                break;
        }
    }

    public void clearContent() {
        if (llType != null)
            llType.setVisibility(View.GONE);
        if (lvContent != null)
            lvContent.setVisibility(View.GONE);
        scrollViewIsVisibile(View.VISIBLE);
        isHistory = false;
        isRecommend = false;
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.ll_type:
                showSearchTypePop();
                break;
        }
    }

    private void showSearchTypePop() {
        if (searchTypePop == null) {
            searchTypePop = new SearchTypePopup(mActivity, new SearchTypePopup.SelectCallBack() {
                @Override
                public void onSelected(String type) {
                    orderBy = type;
                    currPage = 1;
                    searchData();
                }

                @Override
                public void dismiss() {
                    ivArrowTop.setVisibility(View.VISIBLE);
                    ivArrowBottom.setVisibility(View.GONE);
                }
            }, llType);
        }
        ivArrowTop.setVisibility(View.GONE);
        ivArrowBottom.setVisibility(View.VISIBLE);
        searchTypePop.showAsDropDown(llType);
    }

    /**
     * 搜索内容
     */
    public void searchContent(String text, boolean isHistory, boolean isRecommend) {
        if(lvContent!=null) lvContent.scrollToPosition(0);
        searchText = text;
        currPage = 1;
        this.isHistory = isHistory;
        this.isRecommend = isRecommend;
        searchData();
    }

    public void setSearchType(String searchType) {
        this.searchType = searchType;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessage(MessageEvent event) {
        if (event != null) {
            if (event.getCode() == MessageEvent.LOGIN_SUCC_) {
                smartRefreshLayout.autoRefresh();
            }
        }
    }

    /**
     * 搜索请求
     */
    private void searchData() {
        if (tableNum == 0) {
            searchHaikeData();
        } else {
            searchContentData();
        }
    }

    private void searchHaikeData() {
        if (!TextUtils.isEmpty(searchText) && getPresenter() != null) {
            getPresenter().searchHaiKeHao("pgc", searchText, currPage);
        }
    }

    private void searchContentData() {
        if (!TextUtils.isEmpty(searchText)) {
            BaseSwitch baseSwitch = new BaseSwitch();
            baseSwitch.isFollowSwitch = true;
            baseSwitch.isBlackSwitch = true;
            baseSwitch.countSwitch = true;
            baseSwitch.upSwitch = true;
            baseSwitch.collectSwitch = true;
            baseSwitch.commentSwitch = true;
            String sort = "releaseTime";
            if ("1".equals(orderBy)) {
                sort = "releaseTime";
            } else {
                sort = "distance";
            }
            if (getPresenter() != null) {
                getPresenter().queryOtherNews(currPage, contentType, searchText, sort, baseSwitch);
            }
        }
    }

    @Override
    public void setData(List<BaseSearchBean> list) {
        llType.setVisibility(View.GONE);
        if (tableNum != 0) {
            if (currPage == 1) {
                mIsRefreshing = true;
                mList.clear();
                mIsRefreshing = false;
                adapter.notifyDataSetChanged();
            }
        }
        boolean hasResult;
        if (list != null && list.size() != 0) {
            mList.addAll(list);
            hasResult = true;
        } else {
            hasResult = false;
        }
        //是否显示暂无数据--历史搜索--搜索结果
        scrollViewIsVisibile(View.GONE);
        if (mList == null || mList.size() <= 0) {
            tvNoData.setVisibility(View.VISIBLE);
            lvContent.setVisibility(View.GONE);
        } else {
            tvNoData.setVisibility(View.GONE);
            lvContent.setVisibility(View.VISIBLE);
//            SensorsUtils.sendSearchRequest(searchText, hasResult, isHistory, isRecommend, searchType);
            adapter.setSearchText(searchText);
            adapter.setSearchType(searchType);
        }

        adapter.setData(mList);
        //放置历史
        searchHistory(searchText);

        if (list != null && list.size() != 0) {
            if (list.size() < 10) {
                smartRefreshLayout.setEnableLoadMore(false);
            } else {
                smartRefreshLayout.setEnableLoadMore(true);
            }
        } else {
        }
        if (searchTypePop != null && searchTypePop.isShowing()) {
            if ("1".equals(orderBy)) {
                tvType.setText("最新发布");
            } else {
                tvType.setText("离我最近");
            }
            searchTypePop.dismiss();
        }
    }

    @Override
    public void setNewUninterested() {
        currPage = 1;
        searchData();
    }

    @Override
    public void setHaikeData(List<SearchHaikeHaoBean> list) {
        if (currPage == 1) {
            mIsRefreshing = true;
            mList.clear();
            mIsRefreshing = false;
        }
        if (list != null && list.size() > 0) {
            BaseSearchBean haikeBean = new BaseSearchBean();
            haikeBean.setContentType("14");
            haikeBean.setHaikeData(list.get(0));
            mList.add(haikeBean);
        }
        searchContentData();
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
    }

    @Override
    public void stopRefresh() {
        smartRefreshLayout.finishRefresh();
        smartRefreshLayout.finishLoadMore(10);
    }

    @Override
    public void onDestroyView() {
        this.dismissProgressDialog();
        EventBus.getDefault().unregister(this);
        super.onDestroyView();
    }


    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
//        if (getUserVisibleHint()) {
//            if (adapter != null) {
//                adapter.notifyDataSetChanged();
//            }
//        }
    }

    @Override
    public void onPause() {
        super.onPause();
    }

    @Override
    public void onLoadMore(RefreshLayout refreshLayout) {
        currPage++;
        searchContentData();
    }

    @Override
    public void onRefresh(RefreshLayout refreshLayout) {

        currPage = 1;
        searchData();
    }

    public void setViewPager(NoScrollViewPager viewpage) {
        this.viewPager = viewpage;
    }
}
