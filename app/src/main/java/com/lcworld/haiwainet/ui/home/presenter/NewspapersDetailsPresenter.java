package com.lcworld.haiwainet.ui.home.presenter;

import com.lcworld.haiwainet.cache.LitePalUtils;
import com.lcworld.haiwainet.ui.home.bean.newspapers.HWPaperDetailBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.HWPaperDetailResponse;
import com.lcworld.haiwainet.ui.home.bean.newspapers.PaperDetailBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.PaperDetailResponse;
import com.lcworld.haiwainet.ui.home.model.NewspapersDetailsModel;
import com.lcworld.haiwainet.ui.home.view.NewspapersDetailsView;

import mvp.cn.rx.MvpRxPresenter;
import rx.Subscriber;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */

public class NewspapersDetailsPresenter extends MvpRxPresenter<NewspapersDetailsModel, NewspapersDetailsView> {

    /**
     * 获取国内版详情
     */
    public void getdetail(String timestamp,String articleid) {
        PaperDetailBean bean = LitePalUtils.getInstance().getPeopleDetail(articleid);
        if(bean != null) {
            if(getView() == null) {
                return;
            }
            getView().setDetailsData(bean);
        } else {
            if(getView() == null) {
                return;
            }
            if (!getView().nbtstat()){
                return;
            }
            getModel().getdetail(timestamp,articleid).subscribe(new Subscriber<PaperDetailResponse>() {
                @Override
                public void onCompleted() {
                    if(getView() == null) {
                        return;
                    }
                    getView().dismissProgressDialog();
                }

                @Override
                public void onError(Throwable e) {
                    if(getView() == null) {
                        return;
                    }
                    getView().dismissProgressDialog();
                }

                @Override
                public void onNext(PaperDetailResponse mResponse) {
                    if(getView() == null) {
                        return;
                    }
                    if (mResponse==null || mResponse.getResult()==null) {
                        return;
                    }
                    if (mResponse.getResult().getErrorCode()!=0){
                        getView().showToast(mResponse.getResult().getErrorMsg());
                        return;
                    }
                    getView().setDetailsData(mResponse.getData());
                    LitePalUtils.getInstance().savePeopleDetail(mResponse.getData());
                }
            });
        }

    }

    /**
     * 获取海外版详情
     */
    public void getHwdetail(String timestamp,String articleid) {
        HWPaperDetailBean detailResponse = LitePalUtils.getInstance().getHWDetail(articleid);
        if(detailResponse != null) {
            if(getView() == null) {
                return;
            }
            getView().setHWDetailsData(detailResponse);
        } else {
            if(getView() == null) {
                return;
            }
            if (!getView().nbtstat()){
                return;
            }
            getModel().getHwdetail(timestamp,articleid).subscribe(new Subscriber<HWPaperDetailResponse>() {
                @Override
                public void onCompleted() {
                    if(getView() == null) {
                        return;
                    }
                    getView().dismissProgressDialog();
                }

                @Override
                public void onError(Throwable e) {
                    if(getView() == null) {
                        return;
                    }
                    getView().dismissProgressDialog();
                }

                @Override
                public void onNext(HWPaperDetailResponse mResponse) {
                    if(getView() == null) {
                        return;
                    }
                    if (mResponse==null || mResponse.getResult()==null) {
                        return;
                    }
                    if (mResponse.getResult().getErrorCode()!=0){
                        getView().showToast(mResponse.getResult().getErrorMsg());
                        return;
                    }
                    getView().setHWDetailsData(mResponse.getData());
                    LitePalUtils.getInstance().saveHWDetail(mResponse.getData());
                }
            });
        }

    }

}
