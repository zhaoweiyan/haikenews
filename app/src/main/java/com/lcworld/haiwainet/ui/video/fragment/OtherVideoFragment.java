package com.lcworld.haiwainet.ui.video.fragment;

import android.view.View;

import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.ui.home.fragment.OtherFragment;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;

public class OtherVideoFragment extends OtherFragment {


    @Override
    public void initView(View view) {
        super.initView(view);
    }

    @Override
    protected void request() {
        BaseSwitch baseSwitch = new BaseSwitch();
        baseSwitch.countSwitch = true;
        baseSwitch.isFollowSwitch = true;
        baseSwitch.isBlackSwitch = true;//返回媒体号是否拉黑开关
        baseSwitch.countSwitch = true;//返回内容各种统计数量开关
        baseSwitch.upSwitch = true;//返回内容是否点赞开关
        baseSwitch.collectSwitch = true;//返回内容是否收藏开关
        /**
         *
         */
//        getPresenter().queryOtherNews(currentPage, Constants.TYPE_VIDEO, "", baseSwitch);
        //这里的channelId应该是子栏目的栏目id  columId，channelId是为了复用--威岩
        getPresenter().queryOtherNews(currentPage, Constants.TYPE_VIDEO, channelId, baseSwitch);
    }

    @Override
    protected void setVideoBottom() {
        adapter.showTopAndBottom(false, false);
        adapter.showVideoBottom(true);
    }


}
