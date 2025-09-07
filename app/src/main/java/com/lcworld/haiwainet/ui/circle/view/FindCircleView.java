package com.lcworld.haiwainet.ui.circle.view;

import com.lcworld.haiwainet.ui.circle.bean.CircleBean;

import java.util.List;


/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface FindCircleView extends MyCircleView {


    public void getCircleSucc(List<CircleBean> circleBean, String parentId);

    public void getCommendCircleSucc(List<CircleBean> circleBean);

    public void likeCircleSucc(String contentCode, int isLikeCircle);

}
