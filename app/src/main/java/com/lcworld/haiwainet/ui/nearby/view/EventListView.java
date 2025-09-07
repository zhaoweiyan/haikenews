package com.lcworld.haiwainet.ui.nearby.view;

import com.lcworld.haiwainet.ui.mine.bean.DynamicBean;
import com.lcworld.haiwainet.ui.nearby.bean.TrajectoryContent;

import mvp.cn.common.MvpView;

/**
 * Created by JokerWan on 2018/5/28.
 * WeChat: wjc398556712
 * Function:
 */

public interface EventListView extends MvpView {
    /**
     * 推荐
     */
//    public void setData(List<TopicsBean> list, List<AttentionUserBean> peoples, String concernCount, String concern);
    public void stopRefresh();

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



    /**
     * 附近的人数据获取成功
     */
    public void setData(DynamicBean data);

    void updateFollowImg(boolean isFollow, int position);

    void setTrajectoryContent(TrajectoryContent trajectoryContent);

}
