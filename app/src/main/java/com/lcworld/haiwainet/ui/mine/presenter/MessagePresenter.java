package com.lcworld.haiwainet.ui.mine.presenter;

import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.ui.mine.bean.MyMsgResponse;
import com.lcworld.haiwainet.ui.mine.model.MessageModel;
import com.lcworld.haiwainet.ui.mine.view.MessageView;

import java.util.List;

import mvp.cn.rx.MvpRxPresenter;

/**
 * 我的消息
 */

public class MessagePresenter extends MvpRxPresenter<MessageModel, MessageView> {

    /**
     * 我的消息
     */
    public void userMessages(String templateCode) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            getView().stopRefresh();
            return;
        }
        getModel().userMessages(templateCode).subscribe(new RxSubscriberCallBack<MyMsgResponse>(getView()) {

            @Override
            public void onFailed(String message) {
                if (getView() != null)
                    getView().showToast(StringUtil.setStrText(message));
            }

            @Override
            public void onSuccess(MyMsgResponse myMsgResponse) {
                if (getView() != null)
                    getView().getMsgSucc(myMsgResponse);
            }

        });
    }

    /**
     * 我的消息
     */
    public void messageContentsPage(String messageType, String isRead, int pageNum) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            getView().stopRefresh();
            return;
        }
        getModel().messageContentsPage(messageType, isRead, pageNum).subscribe(new RxSubscriberCallBack<MyMsgResponse>(getView()) {

            @Override
            public void onFailed(String message) {
                if (getView() != null)
                    getView().showToast(message);
            }

            @Override
            public void onSuccess(MyMsgResponse myMsgResponse) {
                if (getView() != null)
                    getView().getMsgSucc(myMsgResponse);
            }

        });
    }

    /**
     * 已读内容消息
     */
    public void messageContentsPage(List<String> idList) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            getView().stopRefresh();
            return;
        }
        getModel().messageContents(idList).subscribe(new RxSubscriberCallBack<MyMsgResponse>(getView()) {

            @Override
            public void onFailed(String message) {
                if (getView() != null)
                    getView().showToast(message);
            }

            @Override
            public void onSuccess(MyMsgResponse myMsgResponse) {
                if (getView() != null)
                    getView().readMsgSucc(myMsgResponse);
            }

        });
    }

    /**
     * 删除内容消息
     */
    public void deleteMessageContents(List<String> idList) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            getView().stopRefresh();
            return;
        }
        getModel().deleteMessageContents(idList).subscribe(new RxSubscriberCallBack<MyMsgResponse>(getView()) {

            @Override
            public void onFailed(String message) {
                if (getView() != null)
                    getView().showToast(message);
            }

            @Override
            public void onSuccess(MyMsgResponse myMsgResponse) {
                if (getView() != null)
                    getView().deleteMsgSucc(myMsgResponse);
            }

        });
    }

    /**
     * 删除内容消息
     */
    public void deleteAllMessageContents(String messageType) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            getView().stopRefresh();
            return;
        }
        getModel().deleteAllMessageContents(messageType).subscribe(new RxSubscriberCallBack<MyMsgResponse>(getView()) {

            @Override
            public void onFailed(String message) {
                if (getView() != null)
                    getView().showToast(message);
            }

            @Override
            public void onSuccess(MyMsgResponse myMsgResponse) {
                if (getView() != null)
                    getView().deleteAllMsgSucc(myMsgResponse);
            }

        });
    }
}
