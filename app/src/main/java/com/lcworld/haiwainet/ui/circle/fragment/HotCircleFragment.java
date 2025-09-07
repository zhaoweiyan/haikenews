package com.lcworld.haiwainet.ui.circle.fragment;

import android.os.Bundle;

import com.lcworld.haiwainet.ui.circle.activitiy.CircleDetailActivity;
import com.lcworld.haiwainet.ui.home.fragment.OtherFragment;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;

public class HotCircleFragment extends OtherFragment {

    @Override
    protected void getPre() {
        Bundle bundle = getArguments();
        if (bundle != null) {
            circleId = bundle.getString(CircleDetailActivity.CIRCLE_ID);
        }
    }

    @Override
    protected void request() {
        BaseSwitch baseSwitch = new BaseSwitch();
        baseSwitch.countSwitch = true;
        baseSwitch.isFollowSwitch = true;
        baseSwitch.isBlackSwitch = true;//返回媒体号是否拉黑开关
        baseSwitch.countSwitch = true;//返回内容各种统计数量开关advertCode
        baseSwitch.upSwitch = true;//返回内容是否点赞开关
        baseSwitch.collectSwitch = true;//返回内容是否收藏开关
        baseSwitch.commentSwitch=true;
        getPresenter().queryHotCircle(currentPage, circleId, "releaseTime", baseSwitch);
    }

    @Override
    protected void setVideoBottom() {
        adapter.showTopAndBottom(true,false);
        adapter.showVideoBottom(false);
    }
}
