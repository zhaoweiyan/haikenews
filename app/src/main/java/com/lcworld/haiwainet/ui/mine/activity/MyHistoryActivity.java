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
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.ui.home.adapter.NewsInfoAdapter;
import com.lcworld.haiwainet.ui.mine.model.MyHistoryModel;
import com.lcworld.haiwainet.ui.mine.modelimpl.MyHistoryimpl;
import com.lcworld.haiwainet.ui.mine.presenter.MyHistoryPresenter;
import com.lcworld.haiwainet.ui.mine.view.MyHistoryView;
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

@Route(path = ConstantUtils.ACTIVITY_MY_HISTORY)
public class MyHistoryActivity extends BaseActivity<MyHistoryModel, MyHistoryView, MyHistoryPresenter> implements MyHistoryView, OnRefreshLoadMoreListener {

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
    @BindView(R.id.tv_no)
    TextView tv_no;
    @BindView(R.id.title_name)
    TextView titleName;
    @BindView(R.id.ll_bottom)
    LinearLayout llBottom;

    private int pageNo = 1;
    private NewsInfoAdapter adapter;
    private List<BaseSearchBean> list = new ArrayList<>();//所有的历史
    private boolean isEdit;
    private List<BaseSearchBean> deleteList = new ArrayList<>();   //需要删除的list
    private List<BaseSearchBean> deleteLocalList = new ArrayList<>();//存储需要删除的list，可能是全部，可能是选中的部分

    @Override
    public MyHistoryPresenter createPresenter() {
        return new MyHistoryPresenter();
    }

    @Override
    public MyHistoryModel createModel() {
        return new MyHistoryimpl();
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
                setDelete(true);
                break;
            case R.id.tv_delete:
                deleteLocalList.clear();
                deleteLocalList.addAll(deleteList);
                setDelete(false);
                break;
        }
    }

    private void setDelete(boolean deleteAll) {
        if (deleteAll) {
            getPresenter().deleteMyHistoryData(null);
        } else {
            if (deleteLocalList.size() > 0) {
                StringBuffer stringBuffer = new StringBuffer();
                for (int i = 0; i < deleteLocalList.size(); i++) {
                    stringBuffer.append(StringUtil.setStrText(deleteLocalList.get(i).getHistoryId()));
                    if (i != deleteLocalList.size() - 1) {
                        stringBuffer.append(",");
                    }
                }
                deleteSuccess(stringBuffer);
            }
        }
    }


    private void request() {
        String relatedType = Constants.TYPE_ARTICLE + "," + Constants.TYPE_ALTAS + "," + Constants.TYPE_FREASH
                + "," + Constants.TYPE_VIDEO + "," + Constants.TYPE_SMALL_VIDEO + "," + Constants.TYPE_SPECIAL;
        getPresenter().getMyHistoryData(pageNo, 10, relatedType);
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

    private void setData(List<BaseSearchBean> data) {
        stop();
        if (pageNo == 1) {
            list.clear();
        }
        if (data != null && data.size() > 0) {
            if (data.size() < 10) {
                smartRefreshLayout.setEnableLoadMore(false);
            } else {
                smartRefreshLayout.setEnableLoadMore(true);
            }
        }
        list.addAll(data);
        adapter.notifyDataSetChanged();
        setNoVisible();
    }

    private void stop() {
        if (smartRefreshLayout.isLoading()) {
            smartRefreshLayout.finishLoadMore(10);
        }
        if (smartRefreshLayout.isRefreshing()) {
            smartRefreshLayout.finishRefresh();
        }
    }

    @Override
    public void getMyHistoryDataSucc(List<BaseSearchBean> baseSearchBeanList) {
        setData(baseSearchBeanList);
    }

    @Override
    public void deleteMyHistoryDataSucc() {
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

    public void deleteSuccess(StringBuffer stringBuffer) {
        getPresenter().deleteMyHistoryData(stringBuffer.toString());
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
}
