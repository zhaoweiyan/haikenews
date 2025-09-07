package com.lcworld.haiwainet.ui.circle.presenter;

import androidx.lifecycle.Observer;

import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.ui.circle.bean.AttentionCircleBean;
import com.lcworld.haiwainet.ui.circle.bean.CircleBean;
import com.lcworld.haiwainet.ui.circle.model.FindCircleModel;
import com.lcworld.haiwainet.ui.circle.view.FindCircleView;
import com.lcworld.haiwainet.ui.nearby.listener.CollectListener;
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse;

import java.util.List;
import java.util.Observable;

import mvp.cn.rx.MvpRxPresenter;
import rx.Subscriber;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */

public class FindCirclePresenter extends MvpRxPresenter<FindCircleModel, FindCircleView> {

    /**
     * 我的圈子
     */
    public void getMyCircle() {
        getModel().getMyCircle(1,20).subscribe(new RxSubscriberCallBack<BaseDataResponse<List<CircleBean>>>(getView()) {

            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(BaseDataResponse<List<CircleBean>> mResponse) {
                if (getView() != null){
                    getView().getMyCircleSucc(mResponse.getData());
                }
            }

        });
    }

    public void getAllCircle(String searchName,int current){
        getModel().getAllCircle(searchName,current).subscribe(new RxSubscriberCallBack<BaseDataResponse<List<CircleBean>>>(getView()) {

            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(BaseDataResponse<List<CircleBean>> mResponse) {
                if (getView() != null){
                    getView().getCommendCircleSucc(mResponse.getData());
                }
            }

        });
    }

    /**
     * 获取除了推荐和我的之外的圈子
     *
     * @param pageNo
     * @param pageSize
     * @param parentId
     */
    public void getCircle(int pageNo, int pageSize, String parentId) {
        getModel().getCircle(pageNo, pageSize, parentId).subscribe(new RxSubscriberCallBack<BaseDataResponse<List<CircleBean>>>(getView()) {

            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(BaseDataResponse<List<CircleBean>> mResponse) {
                if (getView() != null){
                    getView().getCircleSucc(mResponse.getData(), parentId);
                }
            }

        });
    }

    /**
     * @param behaviorValue   1--添加收藏；0--取消收藏
     */
    public void newsCollection(String contentCode, String contentType, int behaviorValue,  String relatedMediaId, String relatedMediaType, String relatedPgcId) {
        getModel().newsCollection(contentCode, contentType, behaviorValue, relatedMediaId, relatedMediaType, relatedPgcId).subscribe(new RxSubscriberCallBack<BaseResponse>(getView()) {

            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(BaseResponse mResponse) {
                if (getView() != null){
                    Boolean isCollect = (behaviorValue == 0 ? false : true);
                    if (isCollect) {
                        ToastUtil.showShort("操作成功");
                    } else {
                        ToastUtil.showShort("取消成功");
                    }
                    getView().likeCircleSucc(contentCode,behaviorValue == 0 ? 0 : 1);
                }
            }

        });
    }
}
