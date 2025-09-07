package com.lcworld.haiwainet.ui.main.view;

import com.lcworld.haiwainet.ui.home.bean.PushData;
import com.lcworld.haiwainet.ui.main.bean.ProtocolBeanAbstract;

import java.util.List;

import mvp.cn.common.MvpView;

/**
 * Created by JokerWan on 2018/6/5.
 * WeChat: wjc398556712
 * Function:
 */

public interface MainView extends MvpView {
    void setProductProtocol(ProtocolBeanAbstract protocolBeanAbstract);

    void getJPushMessageSucc(List<PushData> pushDataList);
}

