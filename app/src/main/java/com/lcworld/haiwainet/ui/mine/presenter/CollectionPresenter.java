package com.lcworld.haiwainet.ui.mine.presenter;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.ui.mine.model.CollectionModel;
import com.lcworld.haiwainet.ui.mine.view.CollectionView;
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse;

import mvp.cn.rx.MvpRxPresenter;
import rx.Subscriber;

/**
 * Created by Administrator on 2017/11/14 0014.
 */

public class CollectionPresenter extends MvpRxPresenter<CollectionModel, CollectionView> {

    /**
     * 我的收藏
     */
    public void getData(int pageNo) {
        if (!getView().nbtstat()) {
            getView().stopRefresh();
            return;
        }
        getModel().collection(pageNo).subscribe(new RxSubscriberCallBack<BaseSearchResponse>(getView()) {

            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(BaseSearchResponse myResponse) {
                if(getView()==null){
                    return;
                }
                if (myResponse != null) {
                    getView().collectSucc(myResponse.getData());
                }
            }
        });
    }

    /**
     * 批量删除收藏
     */
    public void deleteCollections(String ids) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            getView().stopRefresh();
            return;
        }
        getView().showProgressDialog();
        getModel().deleteCollections(ids).subscribe(new RxSubscriberCallBack<BaseResponse>(getView()) {

            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(BaseResponse baseResponse) {
                if(getView()==null){
                    return;
                }
                getView().deleteSuccess();
            }

        });
    }

}
