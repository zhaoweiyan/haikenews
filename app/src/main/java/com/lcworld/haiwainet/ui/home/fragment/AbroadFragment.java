package com.lcworld.haiwainet.ui.home.fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.base.BaseFragment;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.home.adapter.AbroadAdapter;
import com.lcworld.haiwainet.ui.home.bean.AbordListBean;
import com.lcworld.haiwainet.ui.home.bean.AbordListResponse;
import com.lcworld.haiwainet.ui.home.bean.BannerAndTopic;
import com.lcworld.haiwainet.ui.home.bean.ContentListBean;
import com.lcworld.haiwainet.ui.home.bean.NewsConstructBean;
import com.lcworld.haiwainet.ui.home.bean.NewsInfoBean;
import com.lcworld.haiwainet.ui.main.MainActivity;
import com.lcworld.haiwainet.ui.main.model.TestModel;
import com.lcworld.haiwainet.ui.main.modelimpl.TestImpl;
import com.lcworld.haiwainet.ui.main.presenter.TestPresenter;
import com.lcworld.haiwainet.ui.main.view.TestView;
import com.lcworld.haiwainet.framework.widget.smartrefreash.CustomSmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.List;

import mvp.cn.common.DoClickRefreshMvpView;
import rx.Subscriber;

public class AbroadFragment extends BaseFragment<TestModel, TestView, TestPresenter> implements OnRefreshLoadMoreListener, DoClickRefreshMvpView {
    private RecyclerView lvNews;
    private CustomSmartRefreshLayout smartRefreshLayout;
    private List<NewsConstructBean> mList = new ArrayList<>();
    private AbroadAdapter adapter;
    private int current = 1;
    private String channelId;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container) {
        channelId = getArguments().getString("channelId");
        return inflater.inflate(R.layout.include_refresh_recyclerview, container, false);
    }

    @Override
    public void initView(View view) {
        lvNews = view.findViewById(R.id.recycler);
        lvNews.setLayoutManager(new LinearLayoutManager(mActivity));
        adapter = new AbroadAdapter(mActivity, mList, lvNews, this);
        lvNews.setAdapter(adapter);
        smartRefreshLayout = view.findViewById(R.id.smart_refresh_layout);
        smartRefreshLayout.setOnRefreshLoadMoreListener(this);
    }

    @Override
    public void dealLogicAfterInits() {
        smartRefreshLayout.autoRefresh();
    }

    @Override
    public void onLoadMore(RefreshLayout refreshLayout) {
        current++;
        request();
    }

    @Override
    public void onRefresh(RefreshLayout refreshLayout) {
        current = 1;
        request();
        if (mActivity instanceof MainActivity) {
            ((MainActivity) mActivity).startRefreshAnimation();
        }
    }

    private void setData(List<NewsConstructBean> mResponse) {
        if (current == 1) {
            mList.clear();
            mList.addAll(mResponse);
            adapter.notifyDataSetChanged();
        } else {
            int size = mList.size();
            mList.addAll(mResponse);
            adapter.notifyItemRangeInserted(size, mResponse.size());
        }

    }

    /**
     * 构建新闻列表
     */
    private List<NewsConstructBean> constructNewsList(BannerAndTopic bannerAndTopic, List<ContentListBean> mResponse) {
        List<NewsConstructBean> list = new ArrayList<>();
        for (int i = 0; i < mResponse.size(); i++) {
            ContentListBean contentListBean = mResponse.get(i);
            String contentType = contentListBean.getContentType();
            if ("6".equals(contentType)) {
                NewsInfoBean specialInfoBean = contentListBean.getNewsInfo();
                specialInfoBean.setSpecial(true);
            }
            NewsConstructBean newsConstructBean = new NewsConstructBean(1, contentListBean);
            list.add(newsConstructBean);
        }
        if (current == 1) {
            ContentListBean contentListBean = new ContentListBean();
            contentListBean.setBannerAndTopic(bannerAndTopic);
            NewsConstructBean newsConstructBean = new NewsConstructBean(5, contentListBean);
            list.add(0, newsConstructBean);
        }
        return list;
    }

    private void request() {
        RetrofitUtils.getBaseAppInstance().listAbord(current, channelId).subscribe(new Subscriber<AbordListResponse>() {
            @Override
            public void onCompleted() {
                stopRefresh();
            }

            @Override
            public void onError(Throwable e) {
                stopRefresh();
            }

            @Override
            public void onNext(AbordListResponse contentListResponse) {
                stopRefresh();
                if (contentListResponse == null) {
                    return;
                }
                AbordListBean data = contentListResponse.getData();
                if (Integer.parseInt(data.getPages()) == current) {
                    smartRefreshLayout.setEnableLoadMore(false);
                } else {
                    smartRefreshLayout.setEnableLoadMore(true);
                }
                BannerAndTopic bannerAndTopic = new BannerAndTopic();
                bannerAndTopic.setBanner(data.getBanner());
                bannerAndTopic.setTopics(data.getTopics());
                setData(constructNewsList(bannerAndTopic, data.getInfos()));
            }
        });
    }

    private void stopRefresh() {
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
    public TestModel createModel() {
        return new TestImpl();
    }

    @Override
    public TestPresenter createPresenter() {
        return new TestPresenter();
    }

    @Override
    public void doClickRefresh() {
        if (smartRefreshLayout != null) {
            lvNews.scrollToPosition(0);
            smartRefreshLayout.autoRefresh();
        }
    }
}
