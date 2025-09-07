package com.lcworld.haiwainet.ui.mine.model;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * Created by Administrator on 2017/11/14 0014.
 * 我的
 */

public interface AppealModel extends MvpModel {
    /**
     * 提交申诉
     *
     * @param appealContent
     * @return
     */
    Observable submitAppeal(String appealContent,String mediaType,String phone,String mediaName,String pgcEmail,String contactsPhone, String contactsName );
}
