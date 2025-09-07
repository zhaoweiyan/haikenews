package com.lcworld.haiwainet.ui.home.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.base.BaseFragment;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.home.adapter.NewsInfoAdapter;
import com.lcworld.haiwainet.ui.main.MainActivity;
import com.lcworld.haiwainet.ui.main.model.TestModel;
import com.lcworld.haiwainet.ui.main.modelimpl.TestImpl;
import com.lcworld.haiwainet.ui.main.presenter.TestPresenter;
import com.lcworld.haiwainet.ui.main.view.TestView;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse;
import com.lcworld.haiwainet.framework.widget.smartrefreash.CustomSmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;

import mvp.cn.common.DoClickRefreshMvpView;
import mvp.cn.common.MvpView;

public class HomeAttentionFragment extends BaseFragment<TestModel, TestView, TestPresenter> implements MvpView, View.OnClickListener, OnRefreshLoadMoreListener, DoClickRefreshMvpView {
    private LinearLayout llNoAttention;
    private Button btn_frindhaike;
    private RelativeLayout rlHaveData;
    protected CustomSmartRefreshLayout smartRefreshLayout;
    protected RecyclerView recyclerView;
    private NewsInfoAdapter adapter;
    private int pageNo = 1;
    private BaseSearchBean baseSearchBean;
    private String channelId;
    private String channelName;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container) {
        EventBus.getDefault().register(this);
        return inflater.inflate(R.layout.fra_media_fresh, null);
    }

    @Override
    public void initView(View view) {
        Bundle bundle = getArguments();
        if (bundle != null) {
            baseSearchBean = (BaseSearchBean) bundle.getSerializable("baseSearchBean");
            channelId = bundle.getString(Constants.KEY_COLUMNID);
            channelName = bundle.getString(Constants.KEY_COLUMNNAME);
        }
        smartRefreshLayout = view.findViewById(R.id.smart_refresh_layout);
        smartRefreshLayout.setOnRefreshLoadMoreListener(this);
        recyclerView = view.findViewById(R.id.recycler);
        llNoAttention = view.findViewById(R.id.ll_noattention);
        btn_frindhaike = view.findViewById(R.id.btn_frindhaike);
        btn_frindhaike.setOnClickListener(this);
        StringUtil.setTypeFaceBold(btn_frindhaike,mActivity);
        rlHaveData = view.findViewById(R.id.rl_have_data);
        if (UserData.getNowToken() != null) {
            rlHaveData.setVisibility(View.VISIBLE);
            llNoAttention.setVisibility(View.GONE);
        } else {
            rlHaveData.setVisibility(View.GONE);
            llNoAttention.setVisibility(View.VISIBLE);
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(mActivity));
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
                super.onScrollStateChanged(recyclerView, newState);
                if (newState == 0) {
                    LinearLayoutManager l = (LinearLayoutManager) recyclerView.getLayoutManager();
                    int position = l.findFirstVisibleItemPosition();
                    if (list != null) {
//                        SensorContentExposureEvent.getInstance().refreshEvent(listS.get(position), position);
                    }
                }
            }
        });
        adapter = new NewsInfoAdapter(mActivity, list, this);
        adapter.showTopAndBottom(true,false);
        adapter.showOnlyBoldOrThinDivide(true);
        recyclerView.setAdapter(adapter);
    }

    @Override
    public void dealLogicAfterInits() {
        if (UserData.getNowToken() != null) {
            smartRefreshLayout.autoRefresh();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessage(MessageEvent event) {
        if (event != null) {
            if (event.getCode() == MessageEvent.LOGIN_SUCC_) {
                smartRefreshLayout.autoRefresh();
                rlHaveData.setVisibility(View.VISIBLE);
                llNoAttention.setVisibility(View.GONE);
            } else if (event.getCode() == MessageEvent.LOGIN_LOGOUT) {
                rlHaveData.setVisibility(View.GONE);
                llNoAttention.setVisibility(View.VISIBLE);
            }else if (event.getCode() == MessageEvent.GUANZHU_SUCC) {
                StringUtil.setMessageEventGuanzhu(event, list, adapter);
            }
        }
    }

    @Override
    public void onClick(View v) {
        if (v == btn_frindhaike) {
//            UIManager.turnToAct(mActivity, AllHaikeActivity.class);
            TransitIntent.intentMainActivity(Constants.JUMP_ROOT_FIND, null, null);
        }
    }

    @Override
    public TestPresenter createPresenter() {
        return new TestPresenter();
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Override
    public TestModel createModel() {
        return new TestImpl();
    }

    @Override
    public void onLoadMore(RefreshLayout refreshLayout) {
        pageNo++;
        request();
    }

    @Override
    public void onRefresh(RefreshLayout refreshLayout) {
        pageNo = 1;
        request();
        if (mActivity instanceof MainActivity) {
            ((MainActivity) mActivity).startRefreshAnimation();
        }
    }

    private void stop() {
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

    private void request() {
        BaseSwitch baseSwitch = new BaseSwitch();
        //去掉了channelId，使用filterFollowSwitch过滤出来关注的人的动态,filterBlackSwitch false不让已拉黑的出现
        baseSwitch.filterBlackSwitch = false;
        baseSwitch.filterFollowSwitch = true;
        baseSwitch.isFollowSwitch = true;
        baseSwitch.replySwitch = true;
        baseSwitch.commentSwitch = true;
        baseSwitch.collectSwitch = true;
        baseSwitch.upSwitch = true;
        baseSwitch.breakingSwitch = true;
        baseSwitch.isFollowSwitch = true;
        baseSwitch.countSwitch = true;
        RetrofitUtils.getBaseAppInstance().queryAllType(pageNo, Constants.TYPE_ARTICLE + "," + Constants.TYPE_ALTAS
                + "," + Constants.TYPE_VIDEO + "," + Constants.TYPE_FREASH + "," + Constants.TYPE_SMALL_VIDEO +"," + Constants.TYPE_OUTLINK, "", "", "", "", "createTime", null, baseSwitch).subscribe(new RxSubscriberCallBack<BaseSearchResponse>(this) {

            @Override
            public void onFailed(String message) {
                stop();
                rlHaveData.setVisibility(View.GONE);
                llNoAttention.setVisibility(View.VISIBLE);
            }

            @Override
            public void onSuccess(BaseSearchResponse mResponse) {
                stop();
                List<BaseSearchBean> data = mResponse.getData();
                setData(data);
            }
        });
    }

    @Override
    public void doClickRefresh() {
        if (smartRefreshLayout != null) {
            recyclerView.scrollToPosition(0);
            smartRefreshLayout.autoRefresh();
        }
    }

    private List<BaseSearchBean> list = new ArrayList<>();

    protected void setData(List<BaseSearchBean> data) {

        if (pageNo == 1) {
            list.clear();

            if (baseSearchBean != null) {
                list.add(0, baseSearchBean);
            }
        }

        if (data != null && data.size() > 0) {
            list.addAll(data);
        }

        setListVisible();

    }

    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (!isVisibleToUser) {
            baseSearchBean = null;
        }
    }

    public void setBaseSearchBean(BaseSearchBean baseSearchBean) {
        this.baseSearchBean = baseSearchBean;
        list.add(0, baseSearchBean);
        setListVisible();
    }

    private void setListVisible() {
        adapter.notifyDataSetChanged();
        if (list != null && list.size() > 0) {
            rlHaveData.setVisibility(View.VISIBLE);
            llNoAttention.setVisibility(View.GONE);
        } else {
            rlHaveData.setVisibility(View.GONE);
            llNoAttention.setVisibility(View.VISIBLE);
        }

    }
}
