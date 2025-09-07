package com.lcworld.haiwainet.framework.adapter;


import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import java.util.List;

public class PagerSlidingAdapter extends FragmentPagerAdapter {

    private String[] tabArr;
    private List<Fragment> fragmentList;

    public PagerSlidingAdapter(FragmentManager fm, List<Fragment> fragmentList, String[] tabArr) {
        super(fm);
        this.tabArr = tabArr;
        this.fragmentList = fragmentList;
    }

    public void setTabArr(String[] tabArr) {
        this.tabArr = tabArr;
    }

    @Override
    public Fragment getItem(int position) {
        return fragmentList.get(position);
    }


    @Override
    public int getCount() {
        return tabArr.length;
    }

    @Override
    public CharSequence getPageTitle(int position) {
        return tabArr[position];
    }

    @Override
    public int getItemPosition(Object object) {
        return POSITION_NONE;
    }

}
