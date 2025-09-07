package com.lcworld.haiwainet.ui.home.view;

import com.lcworld.haiwainet.ui.home.bean.NewChannelBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdContentBean;
import com.lcworld.haiwainet.ui.main.bean.ImageAuthInfo;
import com.lcworld.haiwainet.ui.main.bean.VideoUploadBean;

import java.util.List;

import mvp.cn.common.MvpView;


/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface HomeView extends MvpView {

    public void setData(List<NewChannelBean> list, List<NewChannelBean> hiddenList);

    void getImageAuthInfoFail();
    /**
     * 获取视频地址和凭证成功
     */
    void getVideoAuthInfoSucc(ImageAuthInfo imageAuthInfo, Boolean isRefreash);

    void publishVideoFail();
    void publishVideoSucc(VideoUploadBean videoUploadBean);

}
