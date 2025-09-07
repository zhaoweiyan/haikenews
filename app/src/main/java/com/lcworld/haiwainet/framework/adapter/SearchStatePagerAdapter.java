package com.lcworld.haiwainet.framework.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;

import com.lcworld.haiwainet.R;

import java.util.List;

public class SearchStatePagerAdapter extends FragmentStatePagerAdapter {

	private Context mContext;//传入上下文
	private List<Fragment> mList;//fragment集合

	public SearchStatePagerAdapter(Context context, List<Fragment> list, FragmentManager fm) {
		super(fm);
		this.mContext=context;
		this.mList=list;
	}

	public void refreshData(List<Fragment> list){
		this.mList=list;
		notifyDataSetChanged();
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

	@Override
	public CharSequence getPageTitle(int position) {
		switch (position){
			case 0:
				return mContext.getResources().getString(R.string.composite);
			case 1:
				return mContext.getResources().getString(R.string.something_article);
			case 2:
				return mContext.getResources().getString(R.string.video);
			case 3:
				return mContext.getResources().getString(R.string.something_new);
			case 4:
				return "用户";
			case 5:
				return "话题";
			default:
				return "";
		}
	}
	
	public void removeAllView(){
		if(mList!=null&&mList.size()!=0){
			mList.clear();
		}
		notifyDataSetChanged();
	}

	public int getItemPosition(Object object) {
		return POSITION_NONE;    // 返回发生改变，让系统重新加载
	}

}
