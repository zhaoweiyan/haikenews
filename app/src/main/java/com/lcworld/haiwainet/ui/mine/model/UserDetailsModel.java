package com.lcworld.haiwainet.ui.mine.model;

import com.lcworld.haiwainet.ui.login.bean.LoginBean;

import java.util.List;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * Created by weiyan on 2021/04/15 0014.
 * 我的
 */

public interface UserDetailsModel extends MvpModel {
    /**
     * 用户详情
     *
     * @param memberId
     * @return
     */
    Observable getUserDetails(String memberId);

    /**
     * 修改用户信息
     */
    Observable updateUserInfo(LoginBean loginBean);

    /**
     * //意见反馈
     *
     * @param content
     * @param phone
     * @return
     */
    Observable getCoupleBack(String content, String phone, List<String> imageList, String dicKey, String dicValue);


    /**
     * 海客网
     * @param files
     * @return
     */
    Observable putImage(  String[] files,Boolean isCompress);

    Observable getQuestion( String indexCode,int status);
}
