package com.lcworld.haiwainet.ui.main.model;

import java.util.Map;

import mvp.cn.rx.MvpModel;
import rx.Observable;

public interface PublishVideoModel extends MvpModel {
    /**
     * 阿里云图片上传凭证
     */
    Observable getImageAuthInfo(String title, String imageExt,String videoId);
    /**
     * 阿里云视频上传凭证
     */
    Observable getVideoAuthInfo(String title,String objectVideoName, String objectVideoPath, String objectImagePath);

    /**
     * 刷新阿里云视频上传凭证
     */
    Observable refreshVideoAuthInfo(String videoId);

    /**
     *
     * 我的圈子
     * @param current
     * @return
     */
    Observable getMyCircle(int current);

    /**
     * 圈子推荐
     * @return
     */
    Observable getAllCircle();

    Observable publishVideo(Map map);

    Observable putImage(String[] files,Boolean isCompress);
}
