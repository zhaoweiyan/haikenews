package com.lcworld.haiwainet.ui.login.view;

import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.ui.login.bean.ProtocolBean;
import com.lcworld.haiwainet.ui.mine.bean.AddressResponse;
import com.lcworld.haiwainet.ui.mine.bean.CountryCodeBean;

import mvp.cn.common.MvpView;


/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface ProtocolView extends MvpView {

    void getProtocolSucc(ProtocolBean protocolBean);
}
