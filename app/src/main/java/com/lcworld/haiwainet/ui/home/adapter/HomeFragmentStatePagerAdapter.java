package com.lcworld.haiwainet.ui.home.adapter;

import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;

import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.ui.home.bean.TopChannelBean;

import java.util.List;

public class HomeFragmentStatePagerAdapter extends FragmentStatePagerAdapter {

    private FragmentManager fm;
    private List<TopChannelBean> mList;//fragment集合

    public HomeFragmentStatePagerAdapter(FragmentManager fm, List<TopChannelBean> mList) {
        super(fm);
        this.fm = fm;
        this.mList = mList;
    }


    @Override
    public Fragment getItem(int i) {
        return mList.get(i).getFragment();
    }

    public int getItemPosition(@NonNull Object object) {
        return POSITION_NONE;    // 返回发生改变，让系统重新加载
        // 系统默认返回的是 	POSITION_UNCHANGED，未改变
        // return super.getItemPosition(object);
    }

    @Override
    public int getCount() {
        return mList.size();
    }

    @Override
    public void destroyItem(ViewGroup container, int position, Object object) {
//        if (position != 0) {
        super.destroyItem(container, position, object);
//        }
    }

    @Override
    public CharSequence getPageTitle(int position) {
        TopChannelBean topChannelBean = mList.get(position);
        if (topChannelBean != null && topChannelBean.getBean() != null && topChannelBean.getBean().getTemplateTypeBean() != null
                &&topChannelBean.getBean().getTemplateTypeBean().getTemplateType()!=null&& Constants.JUMP_NEWSPAPER.equals(topChannelBean.getBean().getTemplateTypeBean().getTemplateType())) {
            return topChannelBean.getName() + "-&-" + topChannelBean.getBean().getTemplateTypeBean().getTemplateType();
        }else{
            return mList.get(position).getName();
        }
    }


}
