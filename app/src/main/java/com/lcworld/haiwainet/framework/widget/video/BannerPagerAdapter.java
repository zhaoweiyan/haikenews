package com.lcworld.haiwainet.framework.widget.video;

import android.view.View;
import android.view.ViewGroup;

import androidx.viewpager.widget.PagerAdapter;

import java.util.List;

/**
 * Author      : <Dr_dong>
 * Date        : 2018/9/28
 * Description :
 */
public abstract class BannerPagerAdapter<T> extends PagerAdapter {

    /**
     * size为当前banner实际的页数
     */
    public int size = -1;

    private onItemClickListener l;


    public void setData(List<T> data) {
        size = data.size();
    }


    @Override
    public int getCount() {
        return size;
    }

    @Override
    public boolean isViewFromObject(View view, Object object) {
        return view == object;
    }

    @Override
    public Object instantiateItem(ViewGroup container, int position) {
        /*
         * 和正常设置pagerAdapter一样的步骤
         */
        final int p = position;
        View view = setView(p);
        container.addView(view);
        view.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (l != null) {
                    l.onClick(p);
                }
            }
        });
        return view;
    }

    @Override
    public void destroyItem(ViewGroup container, int position, Object object) {
        container.removeView((View) object);
    }

    public void setOnItemClickListener(onItemClickListener l) {
        this.l = l;
    }

    public abstract View setView(int position);

    public interface onItemClickListener {
        void onClick(int position);
    }

}
