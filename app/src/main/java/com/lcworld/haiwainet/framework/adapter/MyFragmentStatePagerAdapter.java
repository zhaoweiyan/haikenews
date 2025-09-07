package com.lcworld.haiwainet.framework.adapter;

import android.content.Context;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;

import java.util.List;

public class MyFragmentStatePagerAdapter extends FragmentStatePagerAdapter {

	private Context mContext;//传入上下文
	private List<Fragment> mList;//fragment集合

	private String[] titles;
	public MyFragmentStatePagerAdapter(Context context, List<Fragment> list, FragmentManager fm) {
		super(fm);
		this.mContext=context;
		this.mList=list;
	}

	@Override
	public Fragment getItem(int i) {
		if(mList!=null&&mList.size()!=0){
			return mList.get(i);
		}
		return null;
	}

	@Override
	public int getCount() {
		if(mList!=null&&mList.size()!=0){
			return mList.size();
		}
		return 0;
	}

	public void setTitles(String[] titles) {
		this.titles = titles;
		notifyDataSetChanged();
	}
	@Override
	public CharSequence getPageTitle(int position) {
			if(titles!=null&&titles.length>0){
				return titles[position];
			}else{
				return super.getPageTitle(position);
			}

	}
	

	@Override
	public void destroyItem(ViewGroup container, int position, Object object) {
//        Fragment fragment = (Fragment) object;
//        if (fragment instanceof RecommendFragment) {
		//如果是推荐页面，则始终不销毁
//            LogUtils.d("推荐页面,则不销毁");
//        } else {
//            super.destroyItem(container, position, object);
//        }
	}

}
