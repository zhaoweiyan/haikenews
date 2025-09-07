package com.lcworld.haiwainet.ui.mine.view;

import com.lcworld.haiwainet.ui.home.bean.SearchHaikeHaoBean;
import com.lcworld.haiwainet.ui.video.response.AttentionBean;

import java.util.List;

import mvp.cn.common.MvpView;

/**
 * Created by Administrator on 2017/11/14 0014.
 */

public interface AttentionView extends MvpView {
    /**
     * //我的关注
     */
    public void getAtt(List<AttentionBean> list);
    public void setMedia(List<SearchHaikeHaoBean> list);

    public void stopRefresh();

}
