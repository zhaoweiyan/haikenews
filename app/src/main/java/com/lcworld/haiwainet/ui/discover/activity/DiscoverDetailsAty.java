package com.lcworld.haiwainet.ui.discover.activity;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.widget.smartrefreash.CustomSmartRefreshLayout;
import com.lcworld.haiwainet.ui.circle.bean.CircleBean;
import com.lcworld.haiwainet.ui.discover.adapter.DiscoverAdapter;
import com.lcworld.haiwainet.ui.home.bean.ChildChannelBean;
import com.lcworld.haiwainet.ui.nearby.model.DiscoverModel;
import com.lcworld.haiwainet.ui.nearby.modelimpl.DiscoverImpl;
import com.lcworld.haiwainet.ui.nearby.presenter.DiscoverDetailsPresenter;
import com.lcworld.haiwainet.ui.nearby.view.DiscoverView;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import cn.jzvd.Jzvd;

/**
 * 发现-领事服务
 */
@Route(path = ConstantUtils.ACTIVITY_DISCOVER_DISCOVERDETAILSATY)
public class DiscoverDetailsAty extends BaseActivity<DiscoverModel, DiscoverView, DiscoverDetailsPresenter> implements DiscoverView, OnRefreshLoadMoreListener {
    @BindView(R.id.img_back)
    ImageView imgBack;
    @BindView(R.id.smart_refresh_layout)
    CustomSmartRefreshLayout smartRefreshLayout;
    @BindView(R.id.rv_consular_services)
    RecyclerView rvConsularServices;
    @BindView(R.id.tv_title)
    TextView tvTitle;
    private String columnId;
    private String title;
    private List<BaseSearchBean> mList = new ArrayList<>();
    private DiscoverAdapter discoverAdapter;
    private BaseSwitch baseSwitch;
    private int pageNum = 1;
    private boolean isRefresh;
    private String templateType;
    protected String contentType = Constants.TYPE_ARTICLE + "," + Constants.TYPE_ALTAS + "," +
            Constants.TYPE_VIDEO + "," + Constants.TYPE_OUTLINK + "," + Constants.TYPE_FREASH + "," + Constants.TYPE_SMALL_VIDEO;

    @Override
    public void onCreate() {
        setContentView(R.layout.act_consular_services);
        showMusicControl();
        ButterKnife.bind(this);
    }

    private void queryColumnPageAllType(int pageNum) {
        if (!TextUtils.isEmpty(templateType) && templateType.equals("freshNearby")) {
            columnId = "";
        }
        getPresenter().queryAllType(this, pageNum, contentType, columnId, "", "", "releaseTime", "", templateType, baseSwitch);

    }

    @Override
    public void initView() {

    }

    @Override
    public void dealLogicAfterInits() {
        mImmersionBar.fitsSystemWindows(false).transparentStatusBar().init();
        final LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(LinearLayoutManager.VERTICAL);
        rvConsularServices.setLayoutManager(linearLayoutManager);
        discoverAdapter = new DiscoverAdapter(this, null, this);
        discoverAdapter.showTopAndBottom(true, false);
        rvConsularServices.setAdapter(discoverAdapter);
        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            if (!TextUtils.isEmpty(bundle.getString("columnId"))) {
                columnId = bundle.getString("columnId");
            }
            if (!TextUtils.isEmpty(bundle.getString("title"))) {
                title = bundle.getString("title");
                tvTitle.setText(title);
            }
            if (!TextUtils.isEmpty(bundle.getString("contentType"))) {
                contentType = bundle.getString("contentType");
            }
            if (!TextUtils.isEmpty(bundle.getString("templateType"))) {
                templateType = bundle.getString("templateType");
            }
        }
        baseSwitch = new BaseSwitch();
        baseSwitch.commentSwitch = true;
        baseSwitch.upSwitch = true;
        baseSwitch.collectSwitch = true;
        baseSwitch.isFollowSwitch = true;
        baseSwitch.isBlackSwitch = true;
        baseSwitch.countSwitch = true;
        baseSwitch.replySwitch = true;
        queryColumnPageAllType(pageNum);
        smartRefreshLayout.setOnRefreshLoadMoreListener(this);
    }

    @Override
    public DiscoverModel createModel() {
        return new DiscoverImpl();
    }

    @OnClick({R.id.img_back})
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.img_back:
                finish();
                break;
        }
    }

    @Override
    public DiscoverDetailsPresenter createPresenter() {
        return new DiscoverDetailsPresenter();
    }


    @Override
    public void setDetailsData(BaseSearchResponse baseSearchResponse) {
        stopRefresh();
        if (pageNum == 1 && isRefresh) {
            isRefresh = false;
            mList.clear();
        }
        List<BaseSearchBean> dataList = baseSearchResponse.getData();
        if (dataList == null || dataList.size() == 0) {
            return;
        } else if (dataList.size() < 10) {
            smartRefreshLayout.setNoMoreData(true);
        } else {
            smartRefreshLayout.setNoMoreData(false);
        }
        if (!mList.contains(dataList)) {
            mList.addAll(dataList);
        }
        discoverAdapter.setData(mList);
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
    protected void onDestroy() {
        super.onDestroy();
        dismissProgressDialog();
        try {
            Jzvd.releaseAllVideos();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onLoadMore(RefreshLayout refreshLayout) {
        ++pageNum;
        queryColumnPageAllType(pageNum);
    }

    @Override
    public void onRefresh(RefreshLayout refreshLayout) {
        pageNum = 1;
        isRefresh = true;
        queryColumnPageAllType(pageNum);
    }
}
