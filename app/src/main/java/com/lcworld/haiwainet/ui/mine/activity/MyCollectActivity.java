package com.lcworld.haiwainet.ui.mine.activity;

import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.ui.home.adapter.NewsInfoAdapter;
import com.lcworld.haiwainet.ui.mine.model.CollectionModel;
import com.lcworld.haiwainet.ui.mine.modelimpl.CollectionImpl;
import com.lcworld.haiwainet.ui.mine.presenter.CollectionPresenter;
import com.lcworld.haiwainet.ui.mine.view.CollectionView;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.framework.widget.smartrefreash.CustomSmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

@Route(path = ConstantUtils.ACTIVITY_MY_COLLECT)
public class MyCollectActivity extends BaseActivity<CollectionModel, CollectionView, CollectionPresenter> implements CollectionView, OnRefreshLoadMoreListener {

    @BindView(R.id.title_name)
    TextView titleName;
    @BindView(R.id.iv_back)
    ImageView ivBack;
    @BindView(R.id.tv_edit)
    TextView tvEdit;
    @BindView(R.id.recycler_view)
    RecyclerView recyclerView;
    @BindView(R.id.smart_refresh_layout)
    CustomSmartRefreshLayout smartRefreshLayout;
    @BindView(R.id.tv_delete)
    TextView tvDelete;
    @BindView(R.id.ll_bottom)
    LinearLayout llBottom;
    @BindView(R.id.tv_no)
    TextView tv_no;

    private int pageNo = 1;
    private NewsInfoAdapter adapter;
    private List<BaseSearchBean> list = new ArrayList<>();
    private boolean isEdit;
    private List<BaseSearchBean> deleteList = new ArrayList<>();
    private List<BaseSearchBean> deleteLocalList = new ArrayList<>();

    @Override
    public CollectionPresenter createPresenter() {
        return new CollectionPresenter();
    }

    @Override
    public CollectionModel createModel() {
        return new CollectionImpl();
    }

    @Override
    public void onCreate() {
        setContentView(R.layout.activity_my_history);
        ButterKnife.bind(this);
        showMusicControl();
    }

    @Override
    public void initView() {
        StringUtil.setTypeFaceBold(titleName,this);
        titleName.setText("我的收藏");
        smartRefreshLayout.setOnRefreshLoadMoreListener(this);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new NewsInfoAdapter(this, list, this);
        adapter.setOnCheckedListener((isCheck, position) -> {
            BaseSearchBean baseSearchBean = list.get(position);
            if (isCheck) {
                deleteList.add(baseSearchBean);
            } else {
                deleteList.remove(baseSearchBean);
            }
            if (deleteList.size() > 0) {
                tvDelete.setTextColor(Color.parseColor("#44A8FE"));
                tvDelete.setText("删除（" + deleteList.size() + "）");
            } else {
                tvDelete.setTextColor(Color.parseColor("#A0A3AF"));
                tvDelete.setText("删除");
            }
        });
        recyclerView.setAdapter(adapter);
        adapter.showTopAndBottom(true, false);
    }

    @Override
    public void dealLogicAfterInits() {
        smartRefreshLayout.autoRefresh();
    }

    @OnClick({R.id.iv_back, R.id.tv_edit, R.id.tv_clean, R.id.tv_delete})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.iv_back:
                finish();
                break;
            case R.id.tv_edit:
                if (isEdit) {
                    adapter.setShowCheckBox(false);
                    tvEdit.setText("编辑");
                    llBottom.setVisibility(View.GONE);
                } else {
                    adapter.setShowCheckBox(true);
                    tvEdit.setText("取消");
                    llBottom.setVisibility(View.VISIBLE);
                }
                isEdit = !isEdit;
                adapter.notifyDataSetChanged();
                break;
            case R.id.tv_clean:
                deleteLocalList.clear();
                deleteLocalList.addAll(list);
                setDelete();
                break;
            case R.id.tv_delete:
                deleteLocalList.clear();
                deleteLocalList.addAll(deleteList);
                setDelete();
                break;
        }
    }

    private void setDelete() {
        if (deleteLocalList.size() > 0) {
            StringBuffer stringBuffer = new StringBuffer();
            for (int i = 0; i < deleteLocalList.size(); i++) {
                stringBuffer.append(StringUtil.setStrText(deleteLocalList.get(i).getId()));
                if (i != deleteLocalList.size() - 1) {
                    stringBuffer.append(",");
                }
            }
            getPresenter().deleteCollections(stringBuffer.toString());
        }
    }

    private void stop() {
        if (smartRefreshLayout.isLoading()) {
            smartRefreshLayout.finishLoadMore(10);
        }
        if (smartRefreshLayout.isRefreshing()) {
            smartRefreshLayout.finishRefresh();
        }
    }

    private void request() {
        getPresenter().getData(pageNo);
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
    }

    @Override
    public void collectSucc(List<BaseSearchBean> data) {
        stop();
        if (pageNo == 1) {
            list.clear();
        }
        List<BaseSearchBean> clearNullList=new ArrayList<>();

        if (data != null && data.size() > 0) {
            for (BaseSearchBean baseSearchBean:data){
                if(baseSearchBean!=null&&baseSearchBean.getId()!=null){
                    clearNullList.add(baseSearchBean);
                }
            }

            if (data.size() < 10) {
                smartRefreshLayout.setEnableLoadMore(false);
            } else {
                smartRefreshLayout.setEnableLoadMore(true);
            }
        }
        list.addAll(clearNullList);
        adapter.notifyDataSetChanged();
        setNoVisible();

    }

    private void setNoVisible() {
        if (list != null && list.size() > 0) {
            recyclerView.setVisibility(View.VISIBLE);
            tv_no.setVisibility(View.GONE);
        } else {
            recyclerView.setVisibility(View.GONE);
            tv_no.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public void setNewUninterested() {

    }

    @Override
    public void deleteSuccess() {
        List<String> deleteId = new ArrayList<>();
        for (int i = 0; i < deleteLocalList.size(); i++) {
            deleteId.add(StringUtil.setIntText(deleteLocalList.get(i).getId()));
        }
        Iterator<BaseSearchBean> iterator = list.iterator();
        while (iterator.hasNext()) {
            if (deleteId.contains(StringUtil.setIntText(iterator.next().getId()))) {
                iterator.remove();
            }
        }
        tvDelete.setTextColor(Color.parseColor("#A0A3AF"));
        tvDelete.setText("删除");
        adapter.notifyDataSetChanged();
        deleteList.clear();
        deleteLocalList.clear();
        setNoVisible();
    }

    @Override
    public void stopRefresh() {

    }
}
