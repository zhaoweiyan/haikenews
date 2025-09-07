package com.lcworld.haiwainet.ui.mine.activity;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.ui.huodong.widget.CommonDialog;
import com.lcworld.haiwainet.ui.mine.adapter.ReceivedPraiseAdp;
import com.lcworld.haiwainet.ui.mine.bean.MessageCountBean;
import com.lcworld.haiwainet.ui.mine.bean.MyMsgResponse;
import com.lcworld.haiwainet.ui.mine.model.MessageModel;
import com.lcworld.haiwainet.ui.mine.modelimpl.MessageImpl;
import com.lcworld.haiwainet.ui.mine.presenter.MessagePresenter;
import com.lcworld.haiwainet.ui.mine.view.MessageView;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;
import com.lcworld.haiwainet.framework.widget.smartrefreash.CustomSmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.OnRefreshLoadmoreListener;
import com.scwang.smartrefresh.layout.api.RefreshLayout;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

@Route(path = ConstantUtils.ACTIVITY_MINE_RECEIVEDPRAISEATY)
public class ReceivedPraiseAty extends BaseActivity<MessageModel, MessageView, MessagePresenter> implements MessageView, OnRefreshLoadmoreListener {

    @BindView(R.id.img_back)
    ImageView imgBack;
    @BindView(R.id.tv_title)
    TextView tvTitle;
    @BindView(R.id.tv_editor)
    TextView tvEditor;
    @BindView(R.id.rel_title)
    RelativeLayout relTitle;
    @BindView(R.id.smartrefresh_layout)
    CustomSmartRefreshLayout smartrefreshLayout;
    @BindView(R.id.lv_received_praise)
    ListView lvReceivedPraise;
    @BindView(R.id.tv_all_select)
    TextView tvAllSelect;
    @BindView(R.id.tv_delete)
    TextView tvDelete;
    @BindView(R.id.ll_bottom)
    LinearLayout llBottom;
    @BindView(R.id.no_message)
    LinearLayout noMessage;
    private ReceivedPraiseAdp receivedPraiseAdp;
    private boolean isShowSelect;
    private String messageType;
    private List<String> idList;
    List<MessageCountBean> dataMoreList;
    private int pageNum = 1;
    private boolean isRefresh;

    @Override
    public MessagePresenter createPresenter() {
        return new MessagePresenter();
    }

    @Override
    public MessageModel createModel() {
        return new MessageImpl();
    }

    @Override
    public void onCreate() {
        setContentView(R.layout.activity_received_praise);
        ButterKnife.bind(this);
        showMusicControl();
        idList = new ArrayList<>();
        dataMoreList = new ArrayList<>();
        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            if (!TextUtils.isEmpty(bundle.getString("messageType"))) {
                messageType = bundle.getString("messageType");
            }
        }
        tvEditor.setText("编辑");
        tvTitle.setText("收到的赞");
        receivedPraiseAdp = new ReceivedPraiseAdp(this, tvDelete, idList);
        smartrefreshLayout.setEnableRefresh(true);
        smartrefreshLayout.setEnableLoadMore(true);
        lvReceivedPraise.setAdapter(receivedPraiseAdp);
        smartrefreshLayout.setOnRefreshLoadmoreListener(this);
    }

    @Override
    public void initView() {

    }

    @Override
    public void dealLogicAfterInits() {
        getPresenter().messageContentsPage(messageType, "", pageNum);
    }

    @OnClick({R.id.img_back, R.id.tv_editor, R.id.tv_all_select, R.id.tv_delete})
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.img_back:
                finish();
                break;
            case R.id.tv_editor:
                isShowSelect = !isShowSelect;
                if (isShowSelect) {
                    tvEditor.setText("取消");
                    llBottom.setVisibility(View.VISIBLE);
                } else {
                    tvEditor.setText("编辑");
                    llBottom.setVisibility(View.GONE);
                }
                receivedPraiseAdp.setData(isShowSelect);
                break;
            case R.id.tv_all_select:
                int size = dataMoreList.size();
                for (int i = 0; i < size; i++) {
                    idList.add(dataMoreList.get(i).getMessageId());
                    dataMoreList.get(i).setSelect(true);
                    receivedPraiseAdp.setItemList(dataMoreList);
                }
                new CommonDialog.Builder(this)
                        .setTitle("确认一键清空点赞吗?")
                        .setLeftBtnText("确认")
                        .setRightBtnText("取消")
                        .setNegativeClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                getPresenter().deleteAllMessageContents(messageType);
                            }
                        })
                        .builder().show();
                break;
            case R.id.tv_delete:
                if (idList.size() > 0) {
                    new CommonDialog.Builder(this)
                            .setTitle("确认删除" + idList.size() + "条点赞吗?")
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
                break;
        }
    }

    @Override
    public void getMsgSucc(MyMsgResponse myMsgResponse) {
        smartrefreshLayout.finishLoadMore(10);
        smartrefreshLayout.finishRefresh();
        List<MessageCountBean> dataList = myMsgResponse.getData();
        if (isRefresh) {
            isRefresh = false;
            dataMoreList.clear();
        }
        if (dataList == null || dataList.size() == 0) {
            if (pageNum == 1) {
                lvReceivedPraise.setVisibility(View.GONE);
                noMessage.setVisibility(View.VISIBLE);
            } else {
                smartrefreshLayout.setNoMoreData(true);
            }
        } else {
            lvReceivedPraise.setVisibility(View.VISIBLE);
            noMessage.setVisibility(View.GONE);
        }
        if (dataList != null && dataList.get(0) != null) {
            dataMoreList.addAll(dataList);
            if (dataList.size() < 10) {
                smartrefreshLayout.setNoMoreData(true);
            } else {
                smartrefreshLayout.setNoMoreData(false);
            }
        } else {
            smartrefreshLayout.setNoMoreData(true);
        }
        receivedPraiseAdp.setItemList(dataMoreList);
    }

    @Override
    public void readMsgSucc(MyMsgResponse myMsgResponse) {

    }

    @Override
    public void deleteMsgSucc(MyMsgResponse myMsgResponse) {
        ToastUtil.showShort("删除成功");
        int size = idList.size();
        int allSize = dataMoreList.size();
        for (int i = 0; i < size; i++) {
            for (int j = 0; i < allSize; j++) {
                if (dataMoreList.get(j).getMessageId().equals(idList.get(i))) {
                    dataMoreList.remove(j);
                    break;
                }
            }
        }
        if (dataMoreList.size() == 0) {
            noMessage.setVisibility(View.VISIBLE);
        }
        idList.clear();
        tvEditor.setText("编辑");
        receivedPraiseAdp.setData(false);
        llBottom.setVisibility(View.GONE);
        receivedPraiseAdp.setItemList(dataMoreList);
        receivedPraiseAdp.setIdList(idList);
    }

    @Override
    public void deleteAllMsgSucc(MyMsgResponse myMsgResponse) {
        ToastUtil.showShort("删除成功");
        idList.clear();
        dataMoreList.clear();
        tvEditor.setText("编辑");
        receivedPraiseAdp.setData(false);
        llBottom.setVisibility(View.GONE);
        noMessage.setVisibility(View.VISIBLE);
        receivedPraiseAdp.setItemList(dataMoreList);
        receivedPraiseAdp.setIdList(idList);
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

    @Override
    public void stopRefresh() {
        smartrefreshLayout.finishRefresh();
        smartrefreshLayout.finishLoadMore(10);
    }

    @Override
    public boolean nbtstat() {
        boolean bln = AppUtils.hasNetwork(this);
        if (!bln) {
            showToast("请检查网络");
            smartrefreshLayout.finishRefresh();
            smartrefreshLayout.finishLoadMore(10);
        }
        return bln;
    }

    @Override
    public void onLoadmore(RefreshLayout refreshLayout) {
        pageNum++;
        getPresenter().messageContentsPage(messageType, "", pageNum);
    }

    @Override
    public void onRefresh(RefreshLayout refreshLayout) {
        pageNum = 1;
        isRefresh = true;
        smartrefreshLayout.setEnableLoadMore(true);
        getPresenter().messageContentsPage(messageType, "", pageNum);
    }
}
