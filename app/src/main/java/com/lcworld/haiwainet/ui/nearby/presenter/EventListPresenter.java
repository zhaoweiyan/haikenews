package com.lcworld.haiwainet.ui.nearby.presenter;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.ui.attention.bean.AttentionDeatilsResponse;
import com.lcworld.haiwainet.ui.attention.bean.AttentionResponse;
import com.lcworld.haiwainet.ui.nearby.bean.TrajectoryContent;
import com.lcworld.haiwainet.ui.nearby.model.EventListModel;
import com.lcworld.haiwainet.ui.nearby.view.EventListView;

import mvp.cn.rx.MvpRxPresenter;
import rx.Subscriber;

/**
 * Created by JokerWan on 2018/5/28.
 * WeChat: wjc398556712
 * Function:
 */

public class EventListPresenter extends MvpRxPresenter<EventListModel,EventListView> {
    /**
     * 推荐列表
     */

    public void events(String memberId,String longitude,String latitude,int pageNo) {
        if (getView()==null) {
            return;
        }
        if (!getView().nbtstat()){
            getView().stopRefresh();
            getView().dismissProgressDialog();
            return;
        }
        getModel().events(memberId,longitude,latitude,pageNo).subscribe(new Subscriber<AttentionResponse>() {
            @Override
            public void onCompleted() {
                if (getView()==null) {
                    return;
                }
                getView().dismissProgressDialog();
                getView().stopRefresh();
            }

            @Override
            public void onError(Throwable e) {
                LogUtils.d("接口异常" + e);
                if (getView()==null) {
                    return;
                }
                getView().dismissProgressDialog();
                getView().stopRefresh();
            }

            @Override
            public void onNext(AttentionResponse myResponse) {
                if (getView()==null) {
                    return;
                }
                if (myResponse == null) {
                    getView().stopRefresh();
                    return;
                }
                if (myResponse.getStatus() !=200) {
                    getView().showToast(myResponse.getMessage());
                    getView().stopRefresh();
                    return;
                }
//                getView().setData(myResponse.getData(),myResponse.getPeoples(), myResponse.getConcernCount(),myResponse.getConcern());
            }
        });
    }

    /**
     * 关注、取消关注
     */
    public void eventFollow(String memberId, long eventId, final int isCollecting, final int position) {
        if (getView() != null) {
            getModel().eventFollow(memberId, eventId, isCollecting).subscribe(new Subscriber<BaseResponse>() {
                @Override
                public void onCompleted() {

                }

                @Override
                public void onError(Throwable e) {

                }

                @Override
                public void onNext(BaseResponse baseResponse) {
                    if (baseResponse.getStatus() == 200) {
                        if (isCollecting == 1) {
                            getView().updateFollowImg(true, position);
                        } else if (isCollecting == 0) {
                            getView().updateFollowImg(false, position);
                        }
                    }
                }
            });
        }
    }

    public void trajectoryContents(String userid,long eventId, int topicRequired, Integer pageNo, Integer pageSize,double longitude,double latitude) {

            if (getView()==null) {
                return;
            }
            if (!getView().nbtstat()){
                return;
            }
            getView().showProgressDialog();
            getModel().trajectoryContents(userid,eventId, topicRequired, pageNo, pageSize,longitude,latitude).subscribe(new Subscriber<TrajectoryContent>() {
                @Override
                public void onCompleted() {
                    if(getView() == null) {
                        return;
                    }
                    getView().dismissProgressDialog();
                    getView().stopRefresh();
                }

                @Override
                public void onError(Throwable e) {
                    if(getView() == null) {
                        return;
                    }
                    getView().dismissProgressDialog();
                    getView().stopRefresh();
                }

                @Override
                public void onNext(TrajectoryContent trajectoryContent) {
                    if(getView() == null) {
                        return;
                    }
                    if (trajectoryContent==null && getView() != null) {
                        getView().stopRefresh();
                        return;
                    }
                    if (trajectoryContent.getStatus()!=200){
                        getView().stopRefresh();
                        getView().showToast(trajectoryContent.getMessage());
                        return;
                    }
                    getView().setTrajectoryContent(trajectoryContent);
                }
            });
        }


    public void detail(String memberId,String topicId,String longitude,String latitude) {
        if (getView()==null) {
            return;
        }
        if (!getView().nbtstat()){
            getView().stopRefresh();
            return;
        }
        getModel().detail(memberId,topicId,longitude,latitude).subscribe(new Subscriber<AttentionDeatilsResponse>() {
            @Override
            public void onCompleted() {
                if (getView()==null) {
                    return;
                }
                getView().dismissProgressDialog();
                getView().stopRefresh();
            }

            @Override
            public void onError(Throwable e) {
                LogUtils.d("接口异常" + e);
                if (getView()==null) {
                    return;
                }
                getView().dismissProgressDialog();
                getView().stopRefresh();
            }

            @Override
            public void onNext(AttentionDeatilsResponse myResponse) {
                if (getView()==null) {
                    return;
                }
                if (myResponse == null) {
                    getView().stopRefresh();
                    return;
                }
                if (myResponse.getStatus() !=200) {
                    getView().showToast(myResponse.getMessage());
                    getView().stopRefresh();
                    return;
                }
                getView().setData(myResponse.getData());
            }
        });
    }
}
