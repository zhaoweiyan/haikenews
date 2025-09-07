package com.lcworld.haiwainet.ui.home.view;


import com.lcworld.haiwainet.ui.home.bean.NewChannelBean;

import java.util.List;

import mvp.cn.common.MvpView;


/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface ChannelView extends MvpView {

    /**
     * @param type  0获取频道列表  1增加栏目  2删除栏目 3返回
     */
    public void setData(List<NewChannelBean> list, List<NewChannelBean> channelList, String columnId, String columnName, int type);

}
