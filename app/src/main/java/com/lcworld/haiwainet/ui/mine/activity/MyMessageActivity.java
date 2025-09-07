package com.lcworld.haiwainet.ui.mine.activity;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.manager.UIManager;
import com.lcworld.haiwainet.framework.util.DateUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.TextViewTouchListener;
import com.lcworld.haiwainet.ui.home.bean.Tag;
import com.lcworld.haiwainet.ui.mine.bean.MessageCountBean;
import com.lcworld.haiwainet.ui.mine.bean.MyMsgResponse;
import com.lcworld.haiwainet.ui.mine.model.MessageModel;
import com.lcworld.haiwainet.ui.mine.modelimpl.MessageImpl;
import com.lcworld.haiwainet.ui.mine.presenter.MessagePresenter;
import com.lcworld.haiwainet.ui.mine.view.MessageView;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.utils.XmlParseUtil;

import org.xml.sax.XMLReader;

import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

public class MyMessageActivity extends BaseActivity<MessageModel, MessageView, MessagePresenter> implements MessageView, View.OnClickListener {

    @BindView(R.id.tv_attention)
    TextView tvAttention;
    @BindView(R.id.tv_attention_text)
    TextView tvAttentionText;
    @BindView(R.id.tv_attention_time)
    TextView tvAttentionTime;
    @BindView(R.id.tv_attention_num)
    TextView tvAttentionNum;
    @BindView(R.id.iv_attention_more)
    ImageView ivAttentionMore;
    @BindView(R.id.tv_praise)
    TextView tvPraise;
    @BindView(R.id.tv_praise_text)
    TextView tvPraiseText;
    @BindView(R.id.tv_praise_time)
    TextView tvPraiseTime;
    @BindView(R.id.tv_praise_num)
    TextView tvPraiseNum;
    @BindView(R.id.tv_comment_reply)
    TextView tvCommentReply;
    @BindView(R.id.tv_comment_text)
    TextView tvCommentText;
    @BindView(R.id.tv_comment_time)
    TextView tvCommentTime;
    @BindView(R.id.tv_comment_num)
    TextView tvCommentNum;
    @BindView(R.id.iv_comment_more)
    ImageView ivCommentMore;
    @BindView(R.id.tv_activity)
    TextView tvActivity;
    @BindView(R.id.tv_activity_text)
    TextView tvActivityText;
    @BindView(R.id.tv_activity_time)
    TextView tvActivityTime;
    @BindView(R.id.tv_activity_num)
    TextView tvActivityNum;
    @BindView(R.id.iv_praise_more)
    ImageView ivPraiseMore;
    @BindView(R.id.iv_activity_more)
    ImageView ivActivityMore;
    private String messageAttentionType;
    private String messagePraiseType;
    private String messageCommentType;
    private String messageActivityType;
    private final int MINE_FOLLOW = 98;
    private final int MINE_LIKEUP = 99;
    private final int MINE_COMMENT = 100;
    private final int MINE_SYSTEM = 101;
    /**
     * 0
     */
    private Bundle bundle = new Bundle();

    @Override
    public MessageModel createModel() {
        return new MessageImpl();
    }

    @Override
    public MessagePresenter createPresenter() {
        return new MessagePresenter();
    }

    @Override
    public void onCreate() {
        setContentView(R.layout.act_mine_message);
        showMusicControl();
        ButterKnife.bind(this);
        initView();
    }

    @Override
    public void initView() {
        StringUtil.setTypeFaceBold(tvAttention, this);
        StringUtil.setTypeFaceBold(tvPraise, this);
        StringUtil.setTypeFaceBold(tvCommentReply, this);
        StringUtil.setTypeFaceBold(tvActivity, this);
    }

    @Override
    public void dealLogicAfterInits() {
        getPresenter().userMessages("");
    }

    private void setData(List<MessageCountBean> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            String messageType = list.get(i).getMessageType();
            switch (messageType) {
                case "follow":
                    messageAttentionType = messageType;
                    if (list.get(i).getSendTime() > 0 && list.get(i).getUnread() != 0) {
                        tvAttentionNum.setText(list.get(i).getUnread() + "");
                        tvAttentionTime.setText(DateUtil.formatDate2(list.get(i).getSendTime()));
                        tvAttentionText.setText(list.get(i).getContent());
                        ivAttentionMore.setVisibility(View.GONE);
                        tvAttentionNum.setVisibility(View.VISIBLE);
                        tvAttentionTime.setVisibility(View.VISIBLE);
                        if (list.get(i).getUnread() > 0) {
                            tvAttentionNum.setBackground(this.getResources().getDrawable(R.drawable.bg_red_point_range));
                        } else {
                            tvAttentionNum.setBackground(this.getResources().getDrawable(R.drawable.shape_circle_f8151e));
                        }
                    } else {
                        tvAttentionNum.setVisibility(View.GONE);
                        tvAttentionTime.setVisibility(View.GONE);
                        ivAttentionMore.setVisibility(View.VISIBLE);
                    }
                    break;
                case "likeup":
                    messagePraiseType = messageType;
                    if (list.get(i).getSendTime() > 0 && list.get(i).getUnread() != 0) {
                        tvPraiseNum.setText(list.get(i).getUnread() + "");
                        tvPraiseTime.setText(DateUtil.formatDate2(list.get(i).getSendTime()));
                        ivPraiseMore.setVisibility(View.GONE);
                        tvPraiseText.setText(list.get(i).getContent());
                        tvPraiseNum.setVisibility(View.VISIBLE);
                        tvPraiseTime.setVisibility(View.VISIBLE);
                        if (list.get(i).getUnread() > 0) {
                            tvPraiseNum.setBackground(this.getResources().getDrawable(R.drawable.bg_red_point_range));
                        } else {
                            tvPraiseNum.setBackground(this.getResources().getDrawable(R.drawable.shape_circle_f8151e));
                        }
                    } else {
                        tvPraiseNum.setVisibility(View.GONE);
                        tvPraiseTime.setVisibility(View.GONE);
                        ivPraiseMore.setVisibility(View.VISIBLE);
                    }

                    break;
                case "comment":
                    messageCommentType = messageType;
                    if (list.get(i).getSendTime() > 0 && list.get(i).getUnread() != 0) {
                        tvCommentNum.setText(list.get(i).getUnread() + "");
                        tvCommentTime.setText(DateUtil.formatDate2(list.get(i).getSendTime()));
                        ivCommentMore.setVisibility(View.GONE);
                        tvCommentText.setText(list.get(i).getContent());
                        tvCommentNum.setVisibility(View.VISIBLE);
                        tvCommentTime.setVisibility(View.VISIBLE);
                        if (list.get(i).getUnread() > 0) {
                            tvCommentNum.setBackground(this.getResources().getDrawable(R.drawable.bg_red_point_range));
                        } else {
                            tvCommentNum.setBackground(this.getResources().getDrawable(R.drawable.shape_circle_f8151e));
                        }
                    } else {
                        tvCommentNum.setVisibility(View.GONE);
                        tvCommentTime.setVisibility(View.GONE);
                        ivCommentMore.setVisibility(View.VISIBLE);
                    }

                    break;
                case "system":
                    messageActivityType = messageType;
                    if (list.get(i).getSendTime() > 0 && list.get(i).getUnread() != 0) {
                        tvActivityNum.setText(list.get(i).getUnread() + "");
                        tvActivityTime.setText(DateUtil.formatDate2(list.get(i).getSendTime()));
                        String templateContent = StringUtil.setStrText(list.get(i).getContent());
                        final int[] start = new int[1];
                        final Tag[] myTag = new Tag[1];
                        SpannableStringBuilder spanned = (SpannableStringBuilder) Html.fromHtml("<html>" + templateContent + "</html>", null, new Html.TagHandler() {
                            @Override
                            public void handleTag(boolean opening, String tag, Editable output, XMLReader xmlReader) {
                                if (tag.toLowerCase().startsWith("tag")) {
                                    if (opening) {
                                        myTag[0] = XmlParseUtil.parseStart(xmlReader);
                                        start[0] = output.length();
                                    } else {
                                        final Tag t = myTag[0];
                                        output.setSpan(new ClickableSpan() {
                                            @Override
                                            public void onClick(@NonNull View widget) {
//                                    if ("media".equals(t.getData_type())) {
//                                        TransitIntent.getInstance().intentPersonalActivity(t.getData_mediaId(), t.getData_mediaId(), t.getData_mediaType());
//                                    } else if ("topic".equals(t.getData_type())) {
//                                        Bundle bundle = new Bundle();
//                                        bundle.putString("topicId", t.getData_id());
//                                        TransitIntent.getInstance().intentHuatiDetailActivity(bundle);
//                                    }
                                            }

                                            @Override
                                            public void updateDrawState(@NonNull TextPaint ds) {
                                                super.updateDrawState(ds);
                                                ds.setUnderlineText(false);
                                                ds.setColor(Color.parseColor("#4A7EB0"));
                                            }
                                        }, start[0], output.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                                    }
                                }
                            }
                        });
                        tvActivityText.setText(spanned);
                        tvActivityText.setOnTouchListener(new TextViewTouchListener(spanned));
                        ivActivityMore.setVisibility(View.GONE);
                        tvActivityNum.setVisibility(View.VISIBLE);
                        tvActivityTime.setVisibility(View.VISIBLE);
                        if (list.get(i).getUnread() > 0) {
                            tvActivityNum.setBackground(this.getResources().getDrawable(R.drawable.bg_red_point_range));
                        } else {
                            tvActivityNum.setBackground(this.getResources().getDrawable(R.drawable.shape_circle_f8151e));
                        }
                    } else {
                        tvActivityNum.setVisibility(View.GONE);
                        tvActivityTime.setVisibility(View.GONE);
                        ivActivityMore.setVisibility(View.VISIBLE);
                    }
                    break;
            }
        }

    }

    @Override
    public void getMsgSucc(MyMsgResponse myMsgResponse) {
        setData(myMsgResponse.getData());
    }

    @Override
    public void readMsgSucc(MyMsgResponse myMsgResponse) {

    }

    @Override
    public void deleteMsgSucc(MyMsgResponse myMsgResponse) {

    }

    @Override
    public void deleteAllMsgSucc(MyMsgResponse myMsgResponse) {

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

    }


    @OnClick({R.id.rl_attention, R.id.rl_praise, R.id.rl_comment, R.id.rl_activity})
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.rl_attention:
                bundle = new Bundle();
                bundle.putString("messageType", "follow");
                TransitIntent.intentNewFocusedAty(this, bundle, MINE_FOLLOW);
                break;
            case R.id.rl_praise:
                bundle = new Bundle();
                bundle.putString("messageType", "likeup");
                TransitIntent.intentReceivedPraiseAty(this, bundle, MINE_LIKEUP);
                break;
            case R.id.rl_comment:
                bundle = new Bundle();
                bundle.putString("messageType", "comment");
                TransitIntent.intentCommentReplyAty(this, bundle, MINE_COMMENT);
                break;
            case R.id.rl_activity:
                bundle = new Bundle();
                bundle.putString("messageType", "system");
                UIManager.turnToActForresult(this, HuodongActivity.class, MINE_SYSTEM, bundle);
                break;

        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        //此处可以根据两个Code进行判断，本页面和结果页面跳过来的值
        if (requestCode == MINE_FOLLOW) {
            tvAttentionNum.setVisibility(View.GONE);
            tvAttentionTime.setVisibility(View.GONE);
            ivAttentionMore.setVisibility(View.VISIBLE);
            tvAttentionText.setText("暂无新关注");
        } else if (requestCode == MINE_LIKEUP) {
            tvPraiseNum.setVisibility(View.GONE);
            tvPraiseTime.setVisibility(View.GONE);
            ivPraiseMore.setVisibility(View.VISIBLE);
            tvPraiseText.setText("暂无收到的赞");
        } else if (requestCode == MINE_COMMENT) {
            tvCommentNum.setVisibility(View.GONE);
            tvCommentTime.setVisibility(View.GONE);
            ivCommentMore.setVisibility(View.VISIBLE);
            tvCommentText.setText("暂无评论/回复消息");
        } else if (requestCode == MINE_SYSTEM) {
            tvActivityNum.setVisibility(View.GONE);
            tvActivityTime.setVisibility(View.GONE);
            ivActivityMore.setVisibility(View.VISIBLE);
            tvActivityText.setText("暂无系统通知");
        }
    }
}
