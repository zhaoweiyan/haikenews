package com.lcworld.haiwainet.ui.home.presenter;

import com.lcworld.haiwainet.ui.home.bean.newspapers.layout.LayoutResponse;
import com.lcworld.haiwainet.ui.home.model.NewspapersCoverModel;
import com.lcworld.haiwainet.ui.home.view.NewspapersCoverView;

import mvp.cn.rx.MvpRxPresenter;
import rx.Subscriber;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */

public class NewspapersCoverPresenter extends MvpRxPresenter<NewspapersCoverModel, NewspapersCoverView> {

    /**
     * 读报封面接口
     */
    public void getNewsPaperCover(String date) {
        {
            if (getView() == null) {
                return;
            }
            if (!getView().nbtstat()) {
                return;
            }
            getView().showProgressDialog();

            getModel().getNewsPaperCover( date).subscribe(new Subscriber<LayoutResponse>() {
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
                    getView().dismissProgressDialog();
                }

                @Override
                public void onNext(LayoutResponse mResponse) {
                    if (getView() == null) {
                        return;
                    }
                    if (mResponse == null) {
                        return;
                    }
                    if (mResponse.getData() != null) {
                        getView().setPaperData(mResponse.getData());
                    }
                }
            });
        }
    }

}
