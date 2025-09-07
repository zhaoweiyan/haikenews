package com.lcworld.haiwainet.ui.mine.presenter;

import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.ui.mine.bean.MyTracksResponse;
import com.lcworld.haiwainet.ui.mine.model.MyTracksModel;
import com.lcworld.haiwainet.ui.mine.view.MyTracksView;

import mvp.cn.rx.MvpRxPresenter;
import rx.Subscriber;

/**
 * Created by Administrator on 2017/11/14 0014.
 */

public class MyTracksPresenter extends MvpRxPresenter<MyTracksModel, MyTracksView> {

    public void mySign(String memberId,String latitude ,String longitude) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()){
            return;
        }
        getView().showProgressDialog();
        getModel().mySign(memberId,latitude,longitude).subscribe(new Subscriber<MyTracksResponse>() {
            @Override
            public void onCompleted() {
                if (getView() == null) {
                    return;
                }
                getView().dismissProgressDialog();
            }

            @Override
            public void onError(Throwable e) {
                if (getView() == null) {
                    return;
                }
                LogUtils.d("接口异常" + e);
                getView().dismissProgressDialog();
            }

            @Override
            public void onNext(MyTracksResponse myResponse) {
                if (getView() == null) {
                    return;
                }
                if (myResponse == null) {
                    return;
                }
                if (myResponse.getStatus() !=200) {
                    getView().showToast(myResponse.getMessage());
                    return;
                }
                getView().setData(myResponse.getData());
            }
        });
    }


}
