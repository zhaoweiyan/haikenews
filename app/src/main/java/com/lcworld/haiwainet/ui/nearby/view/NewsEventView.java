package com.lcworld.haiwainet.ui.nearby.view;


import com.lcworld.haiwainet.ui.nearby.bean.EventContent;
import com.lcworld.haiwainet.ui.nearby.bean.TrajectoryContent;

import mvp.cn.common.MvpView;


/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface NewsEventView extends MvpView {
    void setEventContent(EventContent eventContent);

    void setTrajectoryContent(TrajectoryContent trajectoryContent);

    void updateFollowImg(boolean isFollow, int position);
}
