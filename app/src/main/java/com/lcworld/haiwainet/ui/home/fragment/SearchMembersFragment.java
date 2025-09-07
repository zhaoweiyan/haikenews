package com.lcworld.haiwainet.ui.home.fragment;


import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
//import com.lcworld.haiwainet.framework.util.SensorsUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.dialog.SearchTypePopup;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.home.bean.SearchHaikeHaoBean;
import com.lcworld.haiwainet.ui.home.model.SearchHaikeHaoModel;
import com.lcworld.haiwainet.ui.home.modelimpl.SearchHaikeHaoImpl;
import com.lcworld.haiwainet.ui.home.presenter.SearchHaikeHaoPresenter;
import com.lcworld.haiwainet.ui.home.view.SearchHaikeHaoView;
import com.lcworld.haiwainet.ui.login.bean.UserBean;
import com.lcworld.haiwainet.ui.mine.adapter.MyAttAdapter;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.framework.widget.smartrefreash.CustomSmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.OnRefreshLoadmoreListener;
import com.scwang.smartrefresh.layout.api.RefreshLayout;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;


/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 综合用户
 */
public class SearchMembersFragment extends SearchBaseFragment<SearchHaikeHaoModel, SearchHaikeHaoView, SearchHaikeHaoPresenter> implements SearchHaikeHaoView, View.OnClickListener, OnRefreshLoadmoreListener {

    @BindView(R.id.lv_content)
    ListView lvContent;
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
    @BindView(R.id.smartrefresh_layout)
    CustomSmartRefreshLayout smartrefreshLayout;

    private MyAttAdapter adapter;
    private List<Object> mList;

    private int currPage = 1;  //当前页
    private String searchText;  //搜索的文本
    private String orderBy = "1";  //过滤条件，1为按时间排序，2为按位置排序
    private SearchTypePopup searchTypePop;


    private Boolean isHistory = false;
    private Boolean isRecommend = false;

    private ContentServiceBusiness business;

    public static SearchMembersFragment getInstance(Bundle bundle) {
        SearchMembersFragment fragment = new SearchMembersFragment();
        if (bundle != null) {
            fragment.setArguments(bundle);
        }
        return fragment;
    }


    @Override
    protected void onFragmentFirstVisible() {
        super.onFragmentFirstVisible();
        dealLogicAfterInits();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container) {
        setLazyLoad(false);
        mView = inflater.inflate(R.layout.fra_home_search_user, container, false);
        return mView;
    }

    @Override
    public SearchHaikeHaoPresenter createPresenter() {
        return new SearchHaikeHaoPresenter();
    }

    @Override
    public SearchHaikeHaoImpl createModel() {
        return new SearchHaikeHaoImpl();
    }

    @Override
    public void initView(View view) {
        super.initView(view);
        EventBus.getDefault().register(this);

        llType.setOnClickListener(this);
        ivArrowTop.setVisibility(View.VISIBLE);
        ivArrowBottom.setVisibility(View.GONE);

        smartrefreshLayout.setEnableLoadMore(true);
        smartrefreshLayout.setOnRefreshLoadmoreListener(this);

        initData();
    }

    @Override
    public void dealLogicAfterInits() {
        super.dealLogicAfterInits();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessage(MessageEvent event) {
        if (event != null) {
            if (event.getCode() == MessageEvent.LOGIN_SUCC_) {
                currPage = 1;
                searchData();
            } else if (event.getCode() == MessageEvent.GUANZHU_SUCC) {
                try {
                    if (event.getObject() instanceof UserBean) {
                        UserBean userBean = (UserBean) event.getObject();
                        for (Object obj : mList) {
                            if (obj instanceof SearchHaikeHaoBean && StringUtil.isSame(userBean, (SearchHaikeHaoBean) obj)) {
                                ((SearchHaikeHaoBean) obj).setFollowType(event.getParam3() + "");
                            }
                        }
                        adapter.notifyDataSetChanged();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public void initData() {
        business = new ContentServiceBusiness(activity, getMvpView());
        mList = new ArrayList<>();
        adapter = new MyAttAdapter(mList, business, activity, "话题");
        lvContent.setAdapter(adapter);
        adapter.setClickBack(false);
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
                showSearchTypePop();
                break;
        }
    }

    private void showSearchTypePop() {
        if (searchTypePop == null) {
            searchTypePop = new SearchTypePopup(mActivity, new SearchTypePopup.SelectCallBack() {
                @Override
                public void onSelected(String type) {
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
        searchTypePop.showAsDropDown(llType);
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

    public void searchData() {
        if (!TextUtils.isEmpty(searchText) && getPresenter() != null) {
            String historyId = searchHistory(searchText);
            getPresenter().searchHaiKeHao("ugc,pgc", searchText, currPage);
        }

    }

    @Override
    public void setData(List<SearchHaikeHaoBean> list) {

        llType.setVisibility(View.GONE);
        stop();

        if (list != null && list.size() <= Constants.PAGE_SIZE) {
            smartrefreshLayout.setNoMoreData(false);
        } else {
            smartrefreshLayout.setNoMoreData(true);
        }
        if (currPage == 1) {
            mList.clear();
        }
        boolean hasResult;
        if (list != null && list.size() != 0) {
            mList.addAll(list);
            hasResult = true;
        } else {
            hasResult = false;
        }
        if (mList == null || mList.size() <= 0) {
            tvNoData.setVisibility(View.VISIBLE);
            lvContent.setVisibility(View.GONE);
        } else {
            tvNoData.setVisibility(View.GONE);
            lvContent.setVisibility(View.VISIBLE);
//            SensorsUtils.sendSearchRequest(searchText, hasResult, isHistory, isRecommend, "用户");
            adapter.setSearchText(searchText);
        }
        adapter.notifyDataSetChanged();
        scrollViewIsVisibile(View.GONE);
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

    }

    @Override
    public void onDestroyView() {
        EventBus.getDefault().unregister(this);
        super.onDestroyView();
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
    }

    public void stopRefresh() {
        stop();
    }

    @Override
    public void onLoadmore(RefreshLayout refreshLayout) {
        currPage++;
        searchData();
    }

    @Override
    public void onRefresh(RefreshLayout refreshLayout) {
        currPage = 1;
        smartrefreshLayout.setEnableLoadMore(true);
        searchData();
    }

    public void stop() {
        smartrefreshLayout.finishRefresh();
        smartrefreshLayout.finishLoadMore(10);
    }
}
