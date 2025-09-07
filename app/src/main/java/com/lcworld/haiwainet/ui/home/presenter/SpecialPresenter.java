package com.lcworld.haiwainet.ui.home.presenter;

import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.ui.home.model.SpecialModel;
import com.lcworld.haiwainet.ui.home.response.SearchNewsResponse;
import com.lcworld.haiwainet.ui.home.response.SpecialDetailResponse;
import com.lcworld.haiwainet.ui.home.view.SpecialView;

import mvp.cn.rx.MvpRxPresenter;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 专题
 */

public class SpecialPresenter extends MvpRxPresenter<SpecialModel, SpecialView> {

    /**
     * 专题首页
     */
    public void categoryDetail(String specialId) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }
        getView().showProgressDialog();
        getModel().categoryDetail(specialId).subscribe(new RxSubscriberCallBack<SpecialDetailResponse>(getView()) {

            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(SpecialDetailResponse mResponse) {
                if(getView()==null){
                    return;
                }
                getView().setData(mResponse);
            }

        });
    }

    /**
     * 专题查看更多
     */

    public void moreNews(String specialCode, int pageNo, int size, final int index) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }
        getView().showProgressDialog();
        getModel().moreNews(specialCode, pageNo, size).subscribe(new RxSubscriberCallBack<SearchNewsResponse>(getView()) {

            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(SearchNewsResponse mResponse) {
                if(getView()==null){
                    return;
                }
                getView().setMoreData(mResponse.getData(), index);
            }

        });
    }
//
//    /**
//     * 新闻不感兴趣
//     */
//    public void newUninterested(String memberId, String contentId,String ids,String keywords) {
//        if(getView() == null) return;
//        if (!getView().nbtstat()){
//            return;
//        }
//        getView().showProgressDialog();
//        getModel().newUninterested(memberId,contentId,ids,keywords).subscribe(new Subscriber<BaseResponse>() {
//            @Override
//            public void onCompleted() {
//                if(getView() == null) return;
//                getView().dismissProgressDialog();
//            }
//
//            @Override
//            public void onError(Throwable e) {
//                if(getView() == null) return;
//                getView().dismissProgressDialog();
//            }
//
//            @Override
//            public void onNext(BaseResponse mResponse) {
//                if(getView() == null) return;
//                if (mResponse == null)
//                    return;
//                if (mResponse.getStatus() !=200) {
//                    getView().showToast(mResponse.getMessage());
//                    return;
//                }
//                getView().setNewUninterested();
//            }
//        });
//    }

}
