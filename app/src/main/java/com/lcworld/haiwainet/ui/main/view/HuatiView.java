package com.lcworld.haiwainet.ui.main.view;

import com.lcworld.haiwainet.ui.main.bean.HuatiBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.List;

import mvp.cn.common.MvpView;

/**
 * Created by 李振强 on 2018/12/7.
 * QQ:1294668228
 * 微信：lzq1294668228
 * 作用：
 */
public interface HuatiView extends MvpView {
    //搜话题
    public  void setSearchData(List<HuatiBean> list);
    //根据话题搜新鲜事
    public  void setTopicsData(List<BaseSearchBean> list);

    //设置话题页
    public  void setTopicsDetail(HuatiBean bean);

    public void stopRefresh();

    public void setHuatiSucc(HuatiBean huatiBean);

}
