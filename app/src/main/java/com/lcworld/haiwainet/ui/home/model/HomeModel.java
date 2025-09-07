package com.lcworld.haiwainet.ui.home.model;

import android.content.Context;

import java.util.Map;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface HomeModel extends MvpModel {

    /**
     * 查询首页栏目
     */
    Observable column(Context context, String userId);

    /**
     * 栏目标签
     */
    Observable tag(String tagId);

    /**
     * 阿里云视频上传凭证
     */
    Observable getVideoAuthInfo(String title,String objectVideoName, String objectVideoPath, String objectImagePath);
    /**
     * 刷新阿里云视频上传凭证
     */
    Observable refreshVideoAuthInfo(String videoId);


    Observable publishVideo(Map map);


}
