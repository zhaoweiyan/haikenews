package com.lcworld.haiwainet.ui.main.modelimpl;


import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.main.bean.PublishRequestBean;
import com.lcworld.haiwainet.ui.main.model.PublishModel;

import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */

public class PublishImpl implements PublishModel {

    /**
     * 发布新鲜事
     */
    @Override
    public Observable publish(PublishRequestBean publishRequestBean) {
        Observable observer = RetrofitUtils.publish(publishRequestBean);
        return observer ;
    }

    @Override
    public Observable putImage(String[] files,Boolean isCompress) {
        Observable observer = RetrofitUtils.putImage(files, isCompress);
        return observer ;
    }

    @Override
    public Observable getMyCircle(int current) {
        Observable observer = RetrofitUtils.getBaseAppInstance().getMyCircle(current,20);
        return observer ;
    }
    /**
     *
     * @return
     */
    @Override
    public Observable getAllCircle(String searchName,int current) {
        Observable observer = RetrofitUtils.getBaseAppInstance().getAllCircle(searchName,current,5);
        return observer ;
    }


}
