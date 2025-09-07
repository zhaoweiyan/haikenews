package com.lcworld.haiwainet.ui.home.modelimpl;


import android.content.Context;

import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.home.bean.NewChannelBean;
import com.lcworld.haiwainet.ui.home.model.ChannelModel;

import java.util.List;

import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 读报
 */

public class ChannelImpl implements ChannelModel {

    /**
     * 栏目列表
     */
    @Override
    public Observable column(Context context,String productCode) {
        Observable observer = RetrofitUtils.getBaseAppInstance().column(context,productCode);
        return observer ;
    }
    /**
     * 栏目保存
     * */
    @Override
    public Observable saveColumn(List<NewChannelBean> cloumIds) {
        Observable observable = RetrofitUtils.getBaseAppInstance().saveColumn(cloumIds);
        return observable;
    }
    //    @Override
//    public Observable updateUserColumns(String userId, String cloumIds) {
//        Observable observer = RetrofitUtils.getBaseAppInstance().updateUserColumns(userId,cloumIds);
//        return observer ;
//    }
//
//    @Override
//    public Observable deleteUserColumn(String userId, String columnId) {
//        Observable observer = RetrofitUtils.getBaseAppInstance().deleteUserColumn(userId,columnId);
//        return observer ;
//    }
//
//
//    @Override
//    public Observable saveUserColumn(String userId, String columnId) {
//        Observable observer = RetrofitUtils.getBaseAppInstance().saveUserColumn(userId,columnId);
//        return observer ;
//    }


}
