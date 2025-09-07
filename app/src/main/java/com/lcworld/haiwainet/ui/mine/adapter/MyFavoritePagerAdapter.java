package com.lcworld.haiwainet.ui.mine.adapter;

/**
 * Created by 李振强 on 2018/10/26.
 * QQ:1294668228
 * 微信：lzq1294668228
 * 作用：
 */

import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;

import java.util.List;

public class MyFavoritePagerAdapter extends FragmentStatePagerAdapter {

    private List<Fragment> mList;//fragment集合
    private String [] titles = {"资讯","事件"};

    public MyFavoritePagerAdapter(FragmentManager fm, List mList) {
        super(fm);
        this.mList = mList;
    }


    @Override
    public Fragment getItem(int i) {
        if (mList != null && mList.size() > 0) {
            return mList.get(i);
        }
        return null;
    }

    public int getItemPosition(Object object) {
        return POSITION_NONE;    // 返回发生改变，让系统重新加载
        // 系统默认返回的是 	POSITION_UNCHANGED，未改变
        // return super.getItemPosition(object);
    }

    @Override
    public int getCount() {
        if (mList != null && mList.size() > 0) {
            return mList.size();
        }
        return 0;
    }

    @Override
    public void destroyItem(ViewGroup container, int position, Object object) {
        if(position != 0) {
            super.destroyItem(container,position,object);
        }
    }

    @Override
    public CharSequence getPageTitle(int position) {
        return titles[position];
    }
}

