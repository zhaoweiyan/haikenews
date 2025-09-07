package com.lcworld.haiwainet.ui.mine.view;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.ui.login.bean.LoginBean;
import com.lcworld.haiwainet.ui.mine.bean.QuestionClassBean;

import java.util.List;

import mvp.cn.common.MvpView;

/**
 * Created by Administrator on 2017/11/14 0014.
 * 用户信息
 */

public interface UserDetailsView extends MvpView {
    /**
     * 基本信息
     */
    public void getSucc(LoginBean bean);

    /**
     * 修改信息成功
     *
     * @param bean
     */
    public void modifySucc(LoginBean bean);


    /**
     * 意见反馈(新)
     */
    public void getSucce(BaseResponse coupleBackResponse);

    public void getImgSucc(List<String> list);

    public void getQuestion(List<QuestionClassBean> baseResponse);

}
