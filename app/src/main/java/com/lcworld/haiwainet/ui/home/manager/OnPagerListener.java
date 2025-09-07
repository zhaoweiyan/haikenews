package com.lcworld.haiwainet.ui.home.manager;

import android.view.View;

public interface OnPagerListener {
    /**
     * 初始化完成
     */
    void onInitComplete(View view);

    /**
     * 释放的监听
     *
     * @param isNext   是否下一个，true表示下一个，false表示上一个
     * @param position 索引
     */
    void onPageRelease(boolean isNext, int position, View view);

    /***
     * 选中的监听以及判断是否滑动到底部
     * @param position                  索引
     * @param isBottom                  是否到了底部
     */
    void onPageSelected(int position, boolean isBottom, View view);
}
