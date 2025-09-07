package com.lcworld.haiwainet.ui.mine.view;

import com.lcworld.haiwainet.ui.nearby.bean.TopicsBean;

import java.util.List;

import mvp.cn.common.MvpView;

/**
 * Created by Administrator on 2017/11/14 0014.
 */

public interface DynamicView extends MvpView {
    /**
     * //我的关注
     *
     * @param list
     */
    public void setData(List<TopicsBean> list);

    /**
     * 新鲜事跟帖
     */
    public void commentSucc();

    /**
     * 新鲜事点赞
     */
    public void liketSucc(int position);

    /**
     * 取消新鲜事点赞
     */
    public void cancelLiketSucc(int position);

    public void stopRefresh();

    /**
     * 取消关注成功
     */
    public void cancelAttSucc();

    /**
     * 关注
     */
    public void attAttSucc(String concernType);

}
