package com.lcworld.haiwainet.ui.mine.view;

import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.List;

import mvp.cn.common.MvpView;

/**
 * Created by Administrator on 2017/11/14 0014.
 */

public interface CollectionView extends MvpView {

    /**
     * 我的收藏
     * @param data
     */
    public void collectSucc(List<BaseSearchBean> data);

    /**
     * 不感兴趣设置成功
     */
    public void setNewUninterested();

    void deleteSuccess();

    public void stopRefresh();
}
