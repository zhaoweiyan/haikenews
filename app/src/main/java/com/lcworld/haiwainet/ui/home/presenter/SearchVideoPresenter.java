package com.lcworld.haiwainet.ui.home.presenter;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.ui.home.model.SearchVideoModel;
import com.lcworld.haiwainet.ui.home.view.SearchVideoView;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 视频搜索
 */

public class SearchVideoPresenter extends SearchBasePresenter<SearchVideoModel, SearchVideoView> {


    /**
     * 新闻不感兴趣
     */
    public void newUninterested(String memberId, String contentId,String type,String keywords) {
        if(getView() == null) {
            return;
        }
        if (!getView().nbtstat()){
            return;
        }
        getView().showProgressDialog();
        getModel().newUninterested(memberId,contentId,type,keywords).subscribe(new RxSubscriberCallBack<BaseResponse>(getView()) {

            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(BaseResponse baseResponse) {
                if(getView()==null){
                    return;
                }
                getView().setNewUninterested();
            }

        });
    }
}
