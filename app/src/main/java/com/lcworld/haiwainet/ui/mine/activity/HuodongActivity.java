package com.lcworld.haiwainet.ui.mine.activity;

import android.os.Bundle;
import android.view.View;

import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.ui.huodong.widget.CommonDialog;
import com.lcworld.haiwainet.ui.mine.adapter.HuodongAdapter;
import com.lcworld.haiwainet.ui.mine.baseEdit.BaseEditActivity;
import com.lcworld.haiwainet.ui.mine.bean.MessageCountBean;
import com.lcworld.haiwainet.ui.mine.bean.MyMsgResponse;
import com.lcworld.haiwainet.ui.mine.model.MessageModel;
import com.lcworld.haiwainet.ui.mine.modelimpl.MessageImpl;
import com.lcworld.haiwainet.ui.mine.presenter.MessagePresenter;
import com.lcworld.haiwainet.ui.mine.view.MessageView;

import java.util.List;

/**
 * Created by
 * 微信：lzq1294668228
 * 作用：
 */
public class HuodongActivity extends BaseEditActivity<MessageModel, MessageView, MessagePresenter> implements MessageView {

    private int pageNum = 1;
    private String messageType;

    @Override
    public MessageModel createModel() {
        return new MessageImpl();
    }

    @Override
    protected void getData() {
        pageNum = 1;
        Bundle bundle = getIntent().getExtras();
        messageType = bundle.getString("messageType");
        getPresenter().messageContentsPage(messageType, "", pageNum);
    }

    @Override
    protected void getMoreData() {
        ++pageNum;
        getPresenter().messageContentsPage(messageType, "", pageNum);
    }

    @Override
    public void createAdapter() {
        adapter = new HuodongAdapter(this, mList);

    }

    @Override
    public String getTitleName() {
        return "系统通知";
    }

    @Override
    protected void delete(List<MessageCountBean> deleteCollections) {
        if (deleteCollections.size() > 0) {
            idList.clear();
            for (int i = 0; i < deleteCollections.size(); i++) {
                idList.add(deleteCollections.get(i).getMessageId());
            }
            new CommonDialog.Builder(this)
                    .setTitle("确认删除" + idList.size() + "条系统通知吗?")
                    .setLeftBtnText("确认")
                    .setRightBtnText("取消")
                    .setNegativeClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            getPresenter().deleteMessageContents(idList);
                        }
                    })
                    .builder().show();

        }
    }

    @Override
    protected void deleteAll(List<MessageCountBean> deleteCollections) {
        for (int i = 0; i < deleteCollections.size(); i++) {
            idList.add(deleteCollections.get(i).getMessageId());
        }
        new CommonDialog.Builder(this)
                .setTitle("确认一键清空系统通知吗?")
                .setLeftBtnText("确认")
                .setRightBtnText("取消")
                .setNegativeClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        getPresenter().deleteAllMessageContents(messageType);
                    }
                })
                .builder().show();
    }

    @Override
    public MessagePresenter createPresenter() {
        return new MessagePresenter();
    }

    @Override
    public void getMsgSucc(MyMsgResponse message) {

        List<MessageCountBean> dataList = message.getData();
        if (pageNum == 1) {
            mList.clear();
        }
        if (dataList != null && dataList.size() > 0) {
            mList.addAll(dataList);
        }
        if (mList != null && mList.size() > 0) {
            refreshLayout.setVisibility(View.VISIBLE);
            llNoMessage.setVisibility(View.GONE);
        } else {
            refreshLayout.setVisibility(View.GONE);
            llNoMessage.setVisibility(View.VISIBLE);
        }
        adapter.notifyDataSetChanged();
        stopRefresh();
    }

    @Override
    public void readMsgSucc(MyMsgResponse myMsgResponse) {

    }

    @Override
    public void deleteMsgSucc(MyMsgResponse myMsgResponse) {
        ToastUtil.showShort("删除成功");
        reset();
        int size = idList.size();
        int allSize = mList.size();
        for (int i = 0; i < size; i++) {
            for (int j = 0; i < allSize; j++) {
                if (mList.get(j).getMessageId().equals(idList.get(i))) {
                    mList.remove(j);
                    break;
                }
            }
        }
        if (mList.size() == 0) {
            llNoMessage.setVisibility(View.VISIBLE);
        }
        idList.clear();
        adapter.setDataList(mList);

    }

    @Override
    public void deleteAllMsgSucc(MyMsgResponse myMsgResponse) {
        ToastUtil.showShort("删除成功");
        reset();
        llNoMessage.setVisibility(View.VISIBLE);
        idList.clear();
        mList.clear();
        adapter.setDataList(mList);
    }

    @Override
    public void newsCommentSucc() {

    }

    @Override
    public void commentSucc() {

    }

    @Override
    public void newsCommentLikeSucc() {

    }

    @Override
    public void postSucc(int position) {

    }

    @Override
    public void cancelLikeSucc(int position) {

    }
//    @Override
//    public void deleteSucc() {
//        reset();
//        getData();
//    }

    @Override
    public void stopRefresh() {
        if (refreshLayout.isRefreshing()) {
            refreshLayout.finishRefresh();
        }
        if (refreshLayout.isLoading()) {
            refreshLayout.finishLoadMore();
        }
    }
}
