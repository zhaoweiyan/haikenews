package com.lcworld.haiwainet.ui.video.adapter;


import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import java.util.List;

/**
 * Author      : <Dr_dong>
 * Date        : 2018/9/25
 * Description : 主界面ViewPager适配器
 */
public class ViewFragmentAdapter extends FragmentPagerAdapter {

    List<Fragment> fragmentData;

    public ViewFragmentAdapter(FragmentManager fm, List<Fragment> list) {
        super(fm);
        this.fragmentData = list;
    }

    @Override
    public Fragment getItem(int position) {
        return fragmentData.get(position);
    }

    @Override
    public int getCount() {
        return fragmentData.size();
    }

}

