package com.lcworld.haiwainet.ui.home.view;

import com.lcworld.haiwainet.ui.home.bean.newspapers.directory.DirectoryBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.directory.HWDirectoryBean;

import java.util.List;

import mvp.cn.common.MvpView;


/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface NewspapersDirectoryView extends MvpView {

    public void setDirectoryData(List<DirectoryBean> list);

    public void setDirectoryHWData(List<HWDirectoryBean> list);

}
