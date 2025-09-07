package com.lcworld.haiwainet.ui.main.view;

import com.lcworld.haiwainet.ui.circle.bean.CircleBean;
import com.lcworld.haiwainet.ui.main.bean.PublishResponseBean;

import java.util.List;

import mvp.cn.common.MvpView;


/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface PublishView extends MvpView {

    public void publishSucc(PublishResponseBean data);

    public void publishFail();

    public void getImgSucc(List<String> list);

    public void getMyCircleSucc(List<CircleBean> circleBean);

    public void getCommendCircleSucc(List<CircleBean> circleBean);

}
