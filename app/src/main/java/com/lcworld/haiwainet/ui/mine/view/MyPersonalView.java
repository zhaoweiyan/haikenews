package com.lcworld.haiwainet.ui.mine.view;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.ui.login.bean.LoginBean;
import com.lcworld.haiwainet.ui.login.bean.UserBean;
import com.lcworld.haiwainet.ui.mine.bean.MessageAllCountBean;
import com.lcworld.haiwainet.ui.mine.bean.ThirdBindingBean;
import com.lcworld.haiwainet.ui.mine.bean.ThirdBindingListBean;

import java.util.List;

import mvp.cn.common.MvpView;

/**
 * 我的  数据请求成功回掉
 * Created by Lenovo on 2017/11/23.
 */

public interface MyPersonalView extends MvpView {

    /**
     * 绑定成功
     */
    void getthirdpartSucc(String weChatUuid, String weiBoUuid, String qqUuid);

    /**
     * 解绑成功
     */
    void unbindThirdPartSuccess(String platname);

    void message(MessageAllCountBean messageAllCountBean);

    void loginError(String msg);

    void thirdpartloginSucc(LoginBean bean);

    void thirdBindingSucc(ThirdBindingBean bean);

    void thirdUnbindingSucc(BaseResponse bean,String loginType);

    void thirdBindingListSucc(ThirdBindingListBean bindingListBean);

    void getUserInfoSucc(List<UserBean> mList);

    void thirdpartloginFail();
}
