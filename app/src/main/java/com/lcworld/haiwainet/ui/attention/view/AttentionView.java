package com.lcworld.haiwainet.ui.attention.view;

import mvp.cn.common.MvpView;

/**
 * 作者 Wang
 * 日期 2017/11/15.
 * 描述 关注的的view层
 */

public interface AttentionView extends MvpView {

    /**
     * 关注列表数据获取成功
     */
//    public void setData(List<TopicsBean> list, List<AttentionUserBean> peoples, String concernCount, String concern);

    /**
     * 关注列表数据获取失败，刷新是需要停止刷新用到
     */
    public void onError();

    /**
     * 评论成功回调
     */
    public void commentSucc();

    /**
     * 取消点赞
     */
    public void canLikeSucc();

    /**
     * 点赞成回调
     */
    public void liketSucc();

    public void stopRefresh();


    /**
     * 附近的人数据获取成功
     */
//    public void setData(List<AttentionUserBean> data);

    public void attAttSucc(String data);

    public void cancelAttSucc();
}
