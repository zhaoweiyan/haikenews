package com.lcworld.haiwainet.ui.mine.modelimpl;

import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.login.bean.LoginBean;
import com.lcworld.haiwainet.ui.mine.model.UserDetailsModel;

import java.util.List;

import rx.Observable;

/**
 * Created by Administrator on 2017/11/14 0014.
 * 用户信息
 */

public class UserDetailsImpl implements UserDetailsModel {
    @Override
    public Observable getUserDetails(String memberId) {//用户详情
        Observable observer = RetrofitUtils.getBaseAppInstance().getUserInfo(memberId);
        return observer;
    }

    @Override
    public Observable updateUserInfo(LoginBean loginBean) {//修改用户信息
        Observable observable = RetrofitUtils.getBaseAppInstance().getUserAmend(loginBean);
        return observable;
    }

    @Override
    public Observable getCoupleBack(String content, String phone, List<String> imageList, String dicKey, String dicValue) {//意见反馈
        Observable observable = RetrofitUtils.getBaseAppInstance().getCoupleBack(content, phone,  imageList,  dicKey,  dicValue);
        return observable;
    }

    @Override
    public Observable putImage(  String[] files,Boolean isCompress) {
        Observable observer = RetrofitUtils.getBaseAppInstance().putImage(files, isCompress);
        return observer;
    }
    @Override
    public Observable getQuestion(String indexCode, int status) {
        Observable observer = RetrofitUtils.getBaseAppInstance().getQuestion(indexCode, status);
        return observer;
    }

}
