package com.lcworld.haiwainet.ui.main.presenter;

import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.ui.circle.bean.CircleBean;
import com.lcworld.haiwainet.ui.main.bean.PublishRequestBean;
import com.lcworld.haiwainet.ui.main.bean.PublishResponseBean;
import com.lcworld.haiwainet.ui.main.bean.PutImagesResponse;
import com.lcworld.haiwainet.ui.main.model.PublishModel;
import com.lcworld.haiwainet.ui.main.view.PublishView;

import java.util.List;

import mvp.cn.rx.MvpRxPresenter;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */

public class PublishPresenter extends MvpRxPresenter<PublishModel, PublishView> {

    /**
     * 发布新鲜事
     */
    public void publish(PublishRequestBean publishRequestBean) {
        if (!getView().nbtstat()) {
            return;
        }
        getView().showProgressDialog();
        getModel().publish(publishRequestBean).subscribe(new RxSubscriberCallBack<BaseDataResponse<PublishResponseBean>>(getView()) {

            @Override
            public void onFailed(String message) {
                if(getView()==null){
                    return;
                }
                getView().publishFail();
            }

            @Override
            public void onSuccess(BaseDataResponse<PublishResponseBean> mResponse) {
                if(getView()==null){
                    return;
                }
                getView().publishSucc(mResponse.getData());
            }

        });
    }

    public void putImage(String[] files,Boolean isCompress) {

        if (!getView().nbtstat()) {
            return;
        }
        getView().showProgressDialog();
        getModel().putImage(files,isCompress).subscribe(new RxSubscriberCallBack<PutImagesResponse>(getView()) {

            @Override
            public void onFailed(String message) {
                if(getView()==null){
                    return;
                }
                getView().publishFail();
            }

            @Override
            public void onSuccess(PutImagesResponse mResponse) {
                if(getView()==null){
                    return;
                }
                getView().getImgSucc(mResponse.getData());
            }

        });
    }

    public void getMyCircle() {
        getView().showProgressDialog();
        getModel().getMyCircle(1).subscribe(new RxSubscriberCallBack<BaseDataResponse<List<CircleBean>>>(getView()) {

            @Override
            public void onFailed(String message) {
            }

            @Override
            public void onSuccess(BaseDataResponse<List<CircleBean>> mResponse) {
                if(getView()==null){
                    return;
                }
                getView().getMyCircleSucc(mResponse.getData());
            }

        });
    }


    /**
     * 全部圈子
     */
    public void getAllCircle(String searchName,int current) {
        getView().showProgressDialog();
        getModel().getAllCircle( searchName, current).subscribe(new RxSubscriberCallBack<BaseDataResponse<List<CircleBean>>>(getView()) {

            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(BaseDataResponse<List<CircleBean>> mResponse) {
                if(getView()==null){
                    return;
                }
                getView().getCommendCircleSucc(mResponse.getData());
            }

        });
    }

}
