package com.lcworld.haiwainet.ui.mine.baseEdit;

import android.graphics.Color;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.widget.TitleBarView;
import com.lcworld.haiwainet.ui.mine.bean.MessageCountBean;
import com.lcworld.haiwainet.framework.widget.smartrefreash.CustomSmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.listener.OnRefreshListener;

import java.util.ArrayList;
import java.util.List;

import mvp.cn.common.MvpView;
import mvp.cn.rx.MvpModel;
import mvp.cn.rx.MvpRxPresenter;

/**
 * Created by
 */
public abstract class BaseEditActivity<M extends MvpModel, V extends MvpView, P extends MvpRxPresenter<M, V>> extends BaseActivity<M, V, P> implements View.OnClickListener {

    public TitleBarView mTitleBar;
    public CustomSmartRefreshLayout refreshLayout;
    public String title;
    public List<String> idList;
    /**
     * 全选
     */
    public TextView mTvAllSelect;
    /**
     * 删除
     */
    public TextView mTvDelete;
    public LinearLayout mLlBottom;
    public boolean allSelect;
    public BaseEditAdapter adapter;
    public ListView mLvContent;
    public int deleteCount;
    public List<MessageCountBean> deleteCollections = new ArrayList<>();
    public List<MessageCountBean> mList = new ArrayList();

    public LinearLayout llNoMessage;

    @Override
    public void onCreate() {
        setContentView(R.layout.act_collec);
    }


    @Override
    public void initView() {
        idList = new ArrayList<>();
        mTitleBar = (TitleBarView) findViewById(R.id.title_bar);
        mLvContent = (ListView) findViewById(R.id.lv_content);
        mTitleBar.setRightTextColor(Color.parseColor("#434448"));
        refreshLayout = (CustomSmartRefreshLayout) findViewById(R.id.srl_content);
        refreshLayout.setEnableLoadMore(true);
        refreshLayout.setOnRefreshListener(new OnRefreshListener() {
            @Override
            public void onRefresh(RefreshLayout refreshLayout) {
                getData();
            }

        });
        refreshLayout.setOnLoadMoreListener(new OnLoadMoreListener() {
            @Override
            public void onLoadMore(RefreshLayout refreshLayout) {
                getMoreData();
            }
        });
        mTvAllSelect = (TextView) findViewById(R.id.tv_all_select);
        mTvAllSelect.setOnClickListener(this);
        mTvDelete = (TextView) findViewById(R.id.tv_delete);
        mTvDelete.setOnClickListener(this);
        mLlBottom = (LinearLayout) findViewById(R.id.ll_bottom);
        llNoMessage = findViewById(R.id.no_message);
        initTitlebar();
        initAdapter();
        getData();
    }

    protected abstract void getData();

    protected abstract void getMoreData();


    private void initAdapter() {
        createAdapter();
        mLvContent.setAdapter(adapter);
        adapter.setEditSelectCallBack(new BaseEditAdapter.EditSelectCallBack() {
            @Override
            public void setSelected(MessageCountBean bean, boolean isSelected, int position) {
                if (isSelected) {
                    deleteCount++;
                    deleteCollections.add(bean);
                } else {
                    deleteCount--;
                    deleteCollections.remove(bean);
                }
                mTvDelete.setText("删除（" + deleteCount + "）");


                if (deleteCollections.size() == mList.size()) {
                    setSelect(true);
                } else {
                    setSelect(false);
                }
            }
        });
    }

    public abstract void createAdapter();

    public void setSelect(boolean allSelect) {
        if (allSelect == true) {
            mTvAllSelect.setText("一键清空");
        } else {
            mTvAllSelect.setText("一键清空");
        }
        this.allSelect = allSelect;
    }

    private void initTitlebar() {
        mTitleBar.setRightListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if ("编辑".equals(mTitleBar.getRightText())) {
                    refreshLayout.setEnableLoadMore(false);
                    refreshLayout.setEnableRefresh(false);

                    mTitleBar.setRightText("取消");
                    mLlBottom.setVisibility(View.VISIBLE);
                    for (int i = 0; i < mLvContent.getChildCount(); i++) {
                        LinearLayout childAt = (LinearLayout) mLvContent.getChildAt(i);
                        View childAt1 = childAt.getChildAt(0);
                        if (childAt1 instanceof CheckBox) {
                            childAt1.setVisibility(View.VISIBLE);
                        }
                    }
                    adapter.isShowEditView(true);
                    adapter.notifyDataSetChanged();
                } else {
                    //取消删除/完成删除 重置ui
                    reset();
                }

            }


        });

        mTitleBar.setTitleName(getTitleName());
    }

    public void reset() {

        refreshLayout.setEnableRefresh(true);
        refreshLayout.setEnableLoadMore(true);
        mTitleBar.setRightText("编辑");
        mLlBottom.setVisibility(View.GONE);
        mTvDelete.setText("删除");
        mTvAllSelect.setText("一键清空");
        allSelect = false;

        for (int i = 0; i < mLvContent.getChildCount(); i++) {
            LinearLayout childAt = (LinearLayout) mLvContent.getChildAt(i);
            View childAt1 = childAt.getChildAt(0);
            if (childAt1 instanceof CheckBox) {
                childAt1.setVisibility(View.GONE);
                ((CheckBox) childAt1).setChecked(false);
            }
        }
        adapter.setCancelCheck();
        adapter.isShowEditView(false);

        deleteCount = 0;
        initDeleteCollections();
    }

    public abstract String getTitleName();


    @Override
    public void dealLogicAfterInits() {

    }


    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.tv_delete:
                delete(deleteCollections);
                break;
            case R.id.tv_all_select:
                adapter.setAllCheck();
                adapter.notifyDataSetChanged();
                deleteCollections.clear();
                for (int i = 0; i < mList.size(); i++) {
                    deleteCollections.add(mList.get(i));
                }
                deleteCount = deleteCollections.size();
                mTvAllSelect.setText("一键清空");
                allSelect = true;
                deleteAll(deleteCollections);
                break;
        }
    }


    public void initDeleteCollections() {
        deleteCollections.clear();
//        if (mList != null && mList.size() > 0) {
//            for (int i = 0; i < mList.size(); i++) {
//                deleteCollections.put(i, "");
//            }
//        }
    }

    protected abstract void delete(List<MessageCountBean> deleteCollections);
    protected abstract void deleteAll(List<MessageCountBean> deleteCollections);
}
