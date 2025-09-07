package com.lcworld.haiwainet.ui.home.fragment.newspapers;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ExpandableListView;
import android.widget.ExpandableListView.OnChildClickListener;
import android.widget.ListView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.base.BaseFragment;
import com.lcworld.haiwainet.ui.home.adapter.NewspapersContentAdapter;
import com.lcworld.haiwainet.ui.home.adapter.NewspapersTitleAdapter;
import com.lcworld.haiwainet.ui.home.bean.newspapers.layout.LayoutBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.layout.LayoutItemBean;
import com.lcworld.haiwainet.ui.home.model.NewspapersModel;
import com.lcworld.haiwainet.ui.home.modelimpl.NewspapersImpl;
import com.lcworld.haiwainet.ui.home.presenter.NewspapersPresenter;
import com.lcworld.haiwainet.ui.home.view.NewspapersView;
import com.lcworld.haiwainet.ui.utils.TransitIntent;

import java.util.ArrayList;
import java.util.List;

/**
 * 读报-目录界面
 */
public class NewspapersListViewFragment extends BaseFragment<NewspapersModel, NewspapersView, NewspapersPresenter> implements NewspapersView, OnChildClickListener {
    private View mView;
    private ListView lvContent;// 人民日报
    private ListView lvHaiwai;// 海外版

    private List<LayoutBean> mLayoutList;// 人民日报目录数据集合
    private NewspapersTitleAdapter mAdaper;// 人民日报数据适配器


    private boolean isHw = true;  // 报系切换状态值，false：人民日报，true:海外版
    private int currentItem = 0;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container) {
        mView = inflater.inflate(R.layout.newspaper_directory, container, false);
        return mView;
    }

    @Override
    public void initView(View mView) {
        lvContent = (ListView) mView.findViewById(R.id.lv_content);
        lvHaiwai = (ListView) mView.findViewById(R.id.lv_haiwai);
    }

    @Override
    public void dealLogicAfterInits() {
        mLayoutList = new ArrayList<LayoutBean>();
        mAdaper = new NewspapersTitleAdapter(mActivity);
        lvContent.setOnScrollListener(new AbsListView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(AbsListView view, int scrollState) {

            }

            @Override
            public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
                currentItem = firstVisibleItem;
            }
        });

        lvHaiwai.setOnScrollListener(new AbsListView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(AbsListView view, int scrollState) {

            }

            @Override
            public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
                currentItem = firstVisibleItem;
            }
        });
        mAdaper.setOnItemClickListener(new NewspapersContentAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(LayoutItemBean bean) {
                Bundle bundle = new Bundle();
                bundle.putString("id", bean.getContentCode());
                TransitIntent.intentNewsDetailsActivity(bundle);
            }
        });
    }

    @Override
    public NewspapersPresenter createPresenter() {
        return new NewspapersPresenter();
    }

    @Override
    public NewspapersModel createModel() {
        return new NewspapersImpl();
    }


    /**
     * 获取当前目录日期，并刷新版面数据
     */
    public void setData(ArrayList<LayoutBean> mLayoutList, boolean isHw) {

        this.isHw = isHw;
        currentItem = 0;
        this.mLayoutList = mLayoutList;
        if (!isHw) {
            lvHaiwai.setVisibility(View.GONE);
            lvContent.setVisibility(View.VISIBLE);
        } else {
            lvHaiwai.setVisibility(View.VISIBLE);
            lvContent.setVisibility(View.GONE);
        }


        mAdaper.setItemList(mLayoutList);
        lvContent.setAdapter(mAdaper);
        lvHaiwai.setAdapter(mAdaper);

        if (mLayoutList != null && mLayoutList.size() > 0) {
            mAdaper.notifyDataSetChanged();
        }
    }

    public void setData(int currentItem) {
        if (mLayoutList != null && mLayoutList.size() > 0) {
            lvContent.setSelection(currentItem);
            lvHaiwai.setSelection(currentItem);
            this.currentItem = currentItem;
        }
    }

    @Override
    public boolean onChildClick(ExpandableListView parent, View v,
                                int groupPosition, int childPosition, long id) {
        // TODO Auto-generated method stub
        return false;
    }


    @Override
    public void setLayoutData(List<LayoutBean> list) {
    }


    public int getCurrentItem() {
        return currentItem;
    }

    public String getPostUrl() {
        if (mLayoutList != null &&mLayoutList.size()>currentItem&&mLayoutList.get(currentItem) != null) {
            return mLayoutList.get(currentItem).getPosterUrl();
        }
        return null;
    }
}
