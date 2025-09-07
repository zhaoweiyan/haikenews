package com.lcworld.haiwainet.ui.home.presenter;

import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.ui.home.bean.LiveMessageBean;
import com.lcworld.haiwainet.ui.home.model.LiveCommentModel;
import com.lcworld.haiwainet.ui.home.model.LiveModel;
import com.lcworld.haiwainet.ui.home.view.LiveCommentView;
import com.lcworld.haiwainet.ui.home.view.LiveView;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse;

import java.util.List;

import mvp.cn.rx.MvpRxPresenter;

/**
 * 作者 zhao
 * 日期 2000/10/18.
 * 描述
 */

public class LiveCommentPresenter extends MvpRxPresenter<LiveCommentModel, LiveCommentView> {

    //    弹幕类型（1 普通评论，2 闪屏评论，3 回复评论，4 点赞，5 关注，6 分享，7 商品，8 人数，9 播放结束，10 进入了直播间 12 直播开始
    public void sendMessage(String barrageType, String json) {

        getModel().sendLiveMessage(json).subscribe(new RxSubscriberCallBack<BaseDataResponse<LiveMessageBean>>(getView()) {

            @Override
            public void onFailed(String message) {
                if (getView() == null) {
                    return;
                }
            }

            @Override
            public void onSuccess(BaseDataResponse<LiveMessageBean> mResponse) {
                if (getView() == null) {
                    return;
                }
                if (StringUtil.setStrText(barrageType).equals("1") || StringUtil.setStrText(barrageType).equals("3")) {
                    ToastUtil.showShort("评论成功");
                }
                getView().sendMessageSuccess(mResponse.getData());
            }
        });
    }

    /**
     * 获取历史消息
     */
    public void getHistoryMessage(int current, String liveId, int size, String barrageTypes) {

        getModel().getLiveHistoryMessage(current, liveId, size, barrageTypes).subscribe(new RxSubscriberCallBack<BaseDataResponse<List<LiveMessageBean>>>(getView()) {

            @Override
            public void onFailed(String message) {
                if (getView() != null)
                    getView().setHistoryFail();
            }

            @Override
            public void onSuccess(BaseDataResponse<List<LiveMessageBean>> mResponse) {
                if (getView() == null) {
                    return;
                }
                if (getView() != null) {
                    List<LiveMessageBean> data = mResponse.getData();
                    getView().setHistoryData(data);
                }
            }
        });
    }

}
