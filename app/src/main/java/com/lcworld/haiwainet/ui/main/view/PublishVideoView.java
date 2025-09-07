package com.lcworld.haiwainet.ui.main.view;


import com.lcworld.haiwainet.ui.circle.bean.CircleBean;
import com.lcworld.haiwainet.ui.main.bean.ImageAuthInfo;
import com.lcworld.haiwainet.ui.main.bean.VideoUploadBean;

import java.util.List;

import mvp.cn.common.MvpView;

public interface PublishVideoView extends MvpView {

    void publishVideoFail();
    void publishVideoSucc(VideoUploadBean videoUploadBean);

    /**
     * 获取图片地址和凭证成功
     */
    void getImageAuthInfoSucc(ImageAuthInfo imageAuthInfo);
    /**
     * 获取视频地址和凭证成功
     */
    void getVideoAuthInfoSucc(ImageAuthInfo imageAuthInfo, Boolean isRefreash);

    public void getMyCircleSucc(List<CircleBean> circleBean);

    public void getAllCircleSucc(List<CircleBean> circleBean);

    public void getImgSucc(List<String> list);

    void getImageAuthInfoFail();
}
