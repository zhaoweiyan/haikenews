package com.lcworld.haiwainet.ui.home.fragment;


import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
//import com.lcworld.haiwainet.framework.util.SensorsUtils;
import com.lcworld.haiwainet.framework.widget.MyLinearLayout;
import com.lcworld.haiwainet.framework.widget.ReportDialog;
import com.lcworld.haiwainet.framework.widget.dialog.SearchTypePopup;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.home.activity.SearchActivity;
import com.lcworld.haiwainet.ui.home.adapter.NewsInfoAdapter;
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
 * 描述 综合新鲜事
 */
public class SearchTopicFragment extends SearchBaseFragment<SearchNewsModel, SearchNewsView, SearchNewsPresenter> implements SearchNewsView, View.OnClickListener {


    @BindView(R.id.lv_content)
    RecyclerView lvContent;
    @BindView(R.id.smart_refresh_layout)
    RefreshLayout smartRefreshLayout;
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

    private NewsInfoAdapter adapter;
    private List<BaseSearchBean> mList;

    private int currPage = 1;  //当前页
    private String searchText;  //搜索的文本
    private String searchType = "话题";  //搜索的文本
    private String orderBy = "1";  //过滤条件，1为按时间排序，2为按位置排序

    private SearchTypePopup searchPop;

    private boolean showProgressDialog = true;


    private Boolean isHistory = false;
    private Boolean isRecommend = false;

    String contentType = Constants.TYPE_TOPIC;

    public static SearchTopicFragment getInstance(Bundle bundle) {
        SearchTopicFragment fragment = new SearchTopicFragment();
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    protected void onFragmentFirstVisible() {
        super.onFragmentFirstVisible();
        dealLogicAfterInits();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container) {
        mView = inflater.inflate(R.layout.fra_home_search_topic, container, false);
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
        llType.setOnClickListener(this);
        ivArrowTop.setVisibility(View.VISIBLE);
        ivArrowBottom.setVisibility(View.GONE);
        smartRefreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(RefreshLayout refreshLayout) {
                showProgressDialog = false;
                searchData();
            }

            @Override
            public void onRefresh(RefreshLayout refreshLayout) {
                showProgressDialog = false;
                currPage = 1;
                searchData();
            }
        });
        initData();
    }

    @Override
    public void dealLogicAfterInits() {
        super.dealLogicAfterInits();
    }

    public void initData() {
        mList = new ArrayList<>();
        adapter = new NewsInfoAdapter(mActivity, mList, this);
        lvContent.setLayoutManager(new LinearLayoutManager(mActivity));
        lvContent.setAdapter(adapter);


    }


    public void clearContent() {
        llType.setVisibility(View.GONE);
        lvContent.setVisibility(View.GONE);
        scrollViewIsVisibile(View.VISIBLE);
        isHistory = false;
        isRecommend = false;
    }


    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.ll_type:
                showSearchPop();
                break;
        }
    }

    private void showSearchPop() {
        if (searchPop == null) {
            searchPop = new SearchTypePopup(mActivity, new SearchTypePopup.SelectCallBack() {
                @Override
                public void onSelected(String type) {
                    showProgressDialog = true;
                    currPage = 1;
                    orderBy = type;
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
        searchPop.showAsDropDown(llType);
    }

    /**
     * 搜索内容
     */
    public void searchContent(String text, boolean isHistory, boolean isRecommend) {
        searchText = text;
        currPage = 1;
        this.isHistory = isHistory;
        this.isRecommend = isRecommend;
        searchData();
    }

    /**
     * 搜索请求
     */
    private void searchData() {
        if (!TextUtils.isEmpty(searchText)) {
            String historyId = searchHistory(searchText);
            if (showProgressDialog) {
                showProgressDialog();
            }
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

            getPresenter().queryOtherNews(currPage, contentType, searchText, sort, baseSwitch);
        }

    }

    @Override
    public void setData(List<BaseSearchBean> list) {
        smartRefreshLayout.finishRefresh();
        smartRefreshLayout.finishLoadMore(10);

        if (list != null) {
            if (currPage == 1) {
                //如果是第一页则先清空之前集合数据
                mList.clear();
            }
            if (list.size() >= Constants.PAGE_SIZE) {
                //如果请求的当前页数据满足10条，则允许继续上拉加载
                currPage++;
                smartRefreshLayout.setEnableLoadMore(true);
            } else {
                //如果请求的当前页数据不满10条，则禁止上拉加载
                smartRefreshLayout.setEnableLoadMore(false);
            }
            mList.addAll(list);
            adapter.setSearchText(searchText);
            adapter.setSearchType(searchType);
            adapter.notifyDataSetChanged();
        }

        if (mList == null || mList.size() <= 0) {
            tvNoData.setVisibility(View.VISIBLE);
            lvContent.setVisibility(View.GONE);
        } else {
            tvNoData.setVisibility(View.GONE);
            lvContent.setVisibility(View.VISIBLE);
        }

//        boolean hasResult;
//        if (list != null && list.size() != 0) {
//            hasResult = true;
//        } else {
//            hasResult = false;
//        }
//        SensorsUtils.sendSearchRequest(searchText, hasResult, isHistory, isRecommend, "新鲜事");

        lvContent.setVisibility(View.VISIBLE);
        scrollViewIsVisibile(View.GONE);
        if (searchPop != null && searchPop.isShowing()) {
            if ("1".equals(orderBy)) {
                tvType.setText("最新发布");
            } else {
                tvType.setText("离我最近");
            }
            searchPop.dismiss();
        }
    }

    @Override
    public void setNewUninterested() {

    }

    @Override
    public void setHaikeData(List<SearchHaikeHaoBean> list) {

    }


    @Override
    public void stopRefresh() {

    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
//        if (requestCode == TO_MORE && resultCode == Constants.RESULT_REPORT) {
//            String topicId = data.getStringExtra("topicId");
//            if (reportDialog == null) {
//                reportDialog = new ReportDialog(mActivity);
//            }
//            reportDialog.show(ReportDialog.TYPE_COMMON, topicId);
//        }
    }


    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessage(MessageEvent event) {
        if (event != null) {
//            if (event.getCode() == MessageEvent.REFRE_SEARCH_TOPICLIST_LIKE) {
//                smartRefreshLayout.autoRefresh();
//            }
        }
    }

    @Override
    public void onDestroy() {
        EventBus.getDefault().unregister(this);
        super.onDestroy();
    }
}
