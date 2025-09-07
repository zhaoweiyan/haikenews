package com.lcworld.haiwainet.ui.mine.model;

import java.util.List;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * Created by Administrator on 2017/11/14 0014.
 */

public interface MessageModel extends MvpModel {

    /**
     * 我的消息
     */
    Observable userMessages(String templateCode);

    /**
     * 我的消息
     */
    Observable messageContentsPage(String messageType, String isRead,int pageNum);

    /**
     * 已读内容消息
     */
    Observable messageContents(List<String> idList);
    /**
     * 删除内容消息
     */
    Observable deleteMessageContents(List<String> idList);
    /**
     * 删除内容消息
     */
    Observable deleteAllMessageContents(String messageType);

}
