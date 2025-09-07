package com.lcworld.haiwainet.ui.mine.modelimpl;

import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.mine.model.MessageModel;

import java.util.List;

import rx.Observable;

/**
 * 我的消息
 */
public class MessageImpl implements MessageModel {

    /**
     * 我的消息
     */
    @Override
    public Observable userMessages(String templateCode) {
        Observable observer = RetrofitUtils.getBaseAppInstance().userMessages(templateCode);
        return observer;
    }

    @Override
    public Observable messageContentsPage(String messageType,String isRead,int pageNum) {
        Observable observer = RetrofitUtils.getBaseAppInstance().messageContentsPage(messageType,isRead,pageNum);
        return observer;
    }

    @Override
    public Observable messageContents(List<String> idList) {
        Observable observer = RetrofitUtils.getBaseAppInstance().messageContents(idList);
        return observer;
    }
    @Override
    public Observable deleteMessageContents(List<String> idList) {
        Observable observer = RetrofitUtils.getBaseAppInstance().deleteMessageContents(idList);
        return observer;
    }
    @Override
    public Observable deleteAllMessageContents(String messageType) {
        Observable observer = RetrofitUtils.getBaseAppInstance().deleteAllMessageContents(messageType);
        return observer;
    }

}
