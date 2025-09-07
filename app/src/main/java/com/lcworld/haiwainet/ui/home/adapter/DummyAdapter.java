package com.lcworld.haiwainet.ui.home.adapter;


import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;

import com.lcworld.haiwainet.ui.home.bean.newspapers.layout.HWLayoutBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.layout.LayoutBean;
import com.lcworld.haiwainet.ui.home.fragment.newspapers.PlaceholderFragment;

import java.util.List;

/**
 * 作者 Wang
 * 日期 2017/11/11.
 * 描述 封面显示
 */

public class DummyAdapter extends FragmentStatePagerAdapter {

    private boolean mSysFlag;
    private List<LayoutBean> mCatalogList;

    public DummyAdapter(FragmentManager fm, boolean mSysFlag) {
        super(fm);
        this.mSysFlag = mSysFlag;
    }

    public void setLayoutList(List<LayoutBean> mCatalogList) {
        this.mCatalogList = mCatalogList;
    }


    @Override
    public Fragment getItem(int position) {
        if (!mSysFlag) {
            return PlaceholderFragment.newInstance(position + 1, false, mCatalogList.get(position), null);
        } else {
            //List<HWLayoutBean> mCatalogList_HW     只有这样改，PlaceholderFragment这个类的改动才是最小，所以先这样
            return PlaceholderFragment.newInstance(position + 1, true, null, mCatalogList.get(position));
        }
    }

    @Override
    public int getCount() {
        if (mCatalogList != null && mCatalogList.size() != 0) {
            return mCatalogList.size();
        }
        return 0;
    }

}
