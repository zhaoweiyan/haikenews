package com.lcworld.haiwainet.ui.home.fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.base.BaseFragment;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.home.adapter.SessionAdapter;
import com.lcworld.haiwainet.ui.home.bean.ContentListBean;
import com.lcworld.haiwainet.ui.home.bean.ContentListResponse;
import com.lcworld.haiwainet.ui.home.bean.NewsConstructBean;
import com.lcworld.haiwainet.ui.home.bean.NewsInfoBean;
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

public class SessionFragment extends BaseFragment<TestModel, TestView, TestPresenter> implements OnRefreshLoadMoreListener, DoClickRefreshMvpView {
    private RecyclerView lvNews;
    private CustomSmartRefreshLayout smartRefreshLayout;
    private SessionAdapter adapter;
    private List<NewsConstructBean> mList = new ArrayList<>();
    private int current = 1;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container) {
        return inflater.inflate(R.layout.fra_home_other, container, false);
    }

    @Override
    public void initView(View view) {
        lvNews = view.findViewById(R.id.recycler);
        lvNews.setLayoutManager(new LinearLayoutManager(mActivity));
        adapter = new SessionAdapter(mActivity, mList, lvNews, this);
        lvNews.setAdapter(adapter);
        smartRefreshLayout = view.findViewById(R.id.smart_refresh_layout);
        smartRefreshLayout.setOnRefreshLoadMoreListener(this);
        lvNews.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
                super.onScrollStateChanged(recyclerView, newState);
                if (newState == 0) {
                    LinearLayoutManager l = (LinearLayoutManager) recyclerView.getLayoutManager();
                    int position = l.findFirstVisibleItemPosition();
                    NewsConstructBean newsConstructBean = mList.get(position);
//                    SensorContentExposureEvent.getInstance().recommendEvent(mList.get(position), position);
                }
            }
        });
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
    }

    private void setData(List<ContentListBean> mResponse) {
        List<NewsConstructBean> newsConstructBeans = constructNewsList(mResponse);
        if (current == 1) {
            mList.clear();
        }
        mList.addAll(newsConstructBeans);
        adapter.notifyDataSetChanged();
    }

    /**
     * 构建新闻列表
     */
    private List<NewsConstructBean> constructNewsList(List<ContentListBean> mResponse) {
        List<NewsConstructBean> list = new ArrayList<>();
        for (int i = 0; i < mResponse.size(); i++) {
            ContentListBean contentListBean = mResponse.get(i);
            NewsConstructBean newsConstructBean = new NewsConstructBean(1, contentListBean);
            list.add(newsConstructBean);
            String contentType = contentListBean.getContentType();
            if ("6".equals(contentType)) {
                NewsInfoBean specialInfoBean = contentListBean.getNewsInfo();
                specialInfoBean.setSpecial(true);
            }
        }
        return list;
    }

    private void request() {
        RetrofitUtils.getBaseAppInstance().listTwoMeetings(current).subscribe(new Subscriber<ContentListResponse>() {
            @Override
            public void onCompleted() {
                stopRefresh();
            }

            @Override
            public void onError(Throwable e) {
                stopRefresh();
            }

            @Override
            public void onNext(ContentListResponse contentListResponse) {
                stopRefresh();
                if (contentListResponse == null) {
                    return;
                }
                List<ContentListBean> data = contentListResponse.getData();
                if (data != null && data.size() > 0) {
                    setData(data);
                }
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
