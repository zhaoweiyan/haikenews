package com.lcworld.haiwainet.ui.mine.adapter;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.Html;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.UnderlineSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.manager.UIManager;
import com.lcworld.haiwainet.framework.util.DateUtil;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.CircleImageView;
import com.lcworld.haiwainet.framework.widget.RoundAngleImageView;
import com.lcworld.haiwainet.framework.widget.TextViewTouchListener;
import com.lcworld.haiwainet.ui.home.bean.Tag;
import com.lcworld.haiwainet.ui.mine.activity.HuodongDetailsActivity;
import com.lcworld.haiwainet.ui.mine.baseEdit.BaseEditAdapter;
import com.lcworld.haiwainet.ui.mine.bean.MessageCountBean;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.utils.XmlParseUtil;

import org.xml.sax.XMLReader;

import java.util.List;

/**
 * Created by
 */
public class HuodongAdapter extends BaseEditAdapter {
    private final int TYPE1 = 1;//活动提醒不可点击
    private final int TYPE2 = 2;//活动提醒可以点击(通过和不通过)
    private final int TYPE3 = 3;//活动通知
    private final int TYPE4 = 4;//回答
    private final int TYPE5 = 5;//回答
    private final int TYPE6 = 6;//回答
    private final int TYPE7 = 7;//回答
    private final int TYPE8 = 8;//直播

    private List<MessageCountBean> list;

    // 4_1_1 活动报名提醒
    // 4_1_2 活动审核提醒——通过
    // 4_1_3  活动审核提醒——未通过
    // 4_2 活动通知（活动发起者向报名用户发送的通知）
    //  4_3  活动问答 4_2_1对人点赞 4_2_2对事点赞
    public HuodongAdapter(Context context, List list) {
        super(context, list);
        this.list = list;
    }

    public void setDataList(List list) {
        this.list = list;
        notifyDataSetChanged();
    }

    @Override
    public int getItemViewType(int position) {
        MessageCountBean messageCountBean = (MessageCountBean) getItem(position);
        if (messageCountBean.getTemplateCode().equals("T_binding_001")) {
            return TYPE2;
        } else if (messageCountBean.getTemplateCode().equals("T_content_auth_fail") || messageCountBean.getTemplateCode().equals("T_content_auth_pass")) {
            return TYPE5;
        } else if (messageCountBean.getTemplateCode().equals("T_pgc_auth_fail") || messageCountBean.getTemplateCode().equals("T_pgc_auth_pass") || messageCountBean.getTemplateCode().equals("T_ugc_auth_pass") || messageCountBean.getTemplateCode().equals("T_ugc_auth_fail")) {
            return TYPE1;
        } else if (messageCountBean.getTemplateCode().equals("R_sub_CT017")) {
            return TYPE8;
        } else {
            return TYPE7;
        }

    }

    @Override
    public BaseViewHolder initHolder(int position) {
        if (getItemViewType(position) == TYPE1) {
            return new Type1Holder();
        } else if (getItemViewType(position) == TYPE2) {
            return new Type2Holder();
        } else if (getItemViewType(position) == TYPE3) {
            return new Type3Holder();
        } else if (getItemViewType(position) == TYPE7) {
            return new Type7Holder();
        } else if (getItemViewType(position) == TYPE5) {
            MessageCountBean messageCountBean = (MessageCountBean) getItem(position);
            if (messageCountBean.getSourceContentType() == null || messageCountBean.getSourceContentType().equals(Constants.TYPE_FREASH)) {
                return new Type6Holder();
            } else {
                return new Type5Holder();
            }
        } else if (getItemViewType(position) == TYPE8) {
            return new Type8Holder(list.get(position));
        } else {
            return new TypeManagerHolder(list.get(position));
        }
    }


    private class Type1Holder extends BaseViewHolder {
        TextView mTvName;
        TextView mTvTime;
        TextView mTvContent;
        View mSpacing;

        @Override
        public View initView() {
            View view = LayoutInflater.from(context).inflate(R.layout.item_message_huodong_1, null);
            mTvName = (TextView) view.findViewById(R.id.tv_name);
            mTvTime = (TextView) view.findViewById(R.id.tv_time);
            mTvContent = (TextView) view.findViewById(R.id.tv_content);
            mSpacing = (View) view.findViewById(R.id.spacing);
            return view;
        }

        @Override
        public void setData(int position) {
            MessageCountBean messageCountBean = list.get(position);
            mTvName.setText(messageCountBean.getMessageTitle());
            StringUtil.setTypeFaceBold(mTvName, context);
            mTvTime.setText(DateUtil.getStringTime(String.valueOf(messageCountBean.getSendTime()), true));
            if (!TextUtils.isEmpty(messageCountBean.getContent())) {
                StringUtil.setTypeFaceBiao(mTvContent, context);
                mTvContent.setText(messageCountBean.getContent());
            }
        }

    }

    private class Type2Holder extends BaseViewHolder {
        TextView mTvName;
        TextView mTvTime;
        TextView mTvContent;
        TextView mTvMore;
        View mSpacing;

        @Override
        public View initView() {
            View view = LayoutInflater.from(context).inflate(R.layout.item_message_huodong_2, null);
            mTvName = (TextView) view.findViewById(R.id.tv_name);
            mTvTime = (TextView) view.findViewById(R.id.tv_time);
            mTvContent = (TextView) view.findViewById(R.id.tv_content);
            StringUtil.setTypeFaceBiao(mTvContent, context);
            mTvMore = (TextView) view.findViewById(R.id.tv_more);
            StringUtil.setTypeFaceBiao(mTvMore, context);
            mSpacing = (View) view.findViewById(R.id.spacing);

            return view;
        }

        @Override
        public void setData(final int position) {
            MessageCountBean messageCountBean = list.get(position);
            mTvName.setText(messageCountBean.getMessageTitle());
            StringUtil.setTypeFaceBold(mTvName, context);

            mTvTime.setText(DateUtil.getStringTime(String.valueOf(messageCountBean.getSendTime()), true));

            String templateContent = StringUtil.setStrText(messageCountBean.getContent());
            final int[] start = new int[1];
            final Tag[] myTag = new Tag[1];
            if (!TextUtils.isEmpty(messageCountBean.getContent())) {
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
                                        ds.setColor(Color.parseColor("#44A8FE"));
                                    }
                                }, start[0], output.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                            }
                        }
                    }
                });
                mTvContent.setText(spanned);
                mTvContent.setOnTouchListener(new TextViewTouchListener(spanned));
                StringUtil.setTypeFaceBiao(mTvContent, context);
            }
            mTvContent.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Bundle bundle = new Bundle();
                    bundle.putString("fromUserName", messageCountBean.getFromUserName());
                    bundle.putString("fromPgcName", messageCountBean.getFromPgcName());
                    bundle.putLong("sendTime", messageCountBean.getSendTime());
                    bundle.putString("fromPgcId", messageCountBean.getFromPgcId());
                    TransitIntent.getInstance().intentAuthorizedInviteActivity(bundle);
                }
            });
            mTvMore.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Bundle bundle = new Bundle();
                    bundle.putString("fromUserName", messageCountBean.getFromUserName());
                    bundle.putString("fromPgcName", messageCountBean.getFromPgcName());
                    bundle.putLong("sendTime", messageCountBean.getSendTime());
                    bundle.putString("fromPgcId", messageCountBean.getFromPgcId());
                    TransitIntent.getInstance().intentAuthorizedInviteActivity(bundle);
                }
            });
        }


    }

    private class TypeManagerHolder extends BaseViewHolder {
        private MessageCountBean messageCountBean;
        TextView mTvName;
        TextView mTvTime;
        TextView mTvContent;
        TextView mTvMore;

        public TypeManagerHolder(MessageCountBean messageCountBean) {
            this.messageCountBean = messageCountBean;
        }

        @Override
        public View initView() {
            View view = LayoutInflater.from(context).inflate(R.layout.item_message_manager, null);
            mTvName = (TextView) view.findViewById(R.id.tv_title);
            mTvTime = (TextView) view.findViewById(R.id.tv_time);
            mTvContent = (TextView) view.findViewById(R.id.tv_content);
            mTvMore = (TextView) view.findViewById(R.id.tv_jump);
            return view;
        }

        @Override
        public void setData(final int position) {
            mTvName.setText(StringUtil.setStrText(messageCountBean.getMessageTitle()));
            StringUtil.setTypeFaceBold(mTvName, context);
            mTvTime.setText(DateUtil.getStringTime(String.valueOf(messageCountBean.getSendTime()), true));
            String templateContent = StringUtil.setStrText(messageCountBean.getContent());
            if (!TextUtils.isEmpty(messageCountBean.getContent())) {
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
                mTvContent.setText(spanned);
                mTvContent.setOnTouchListener(new TextViewTouchListener(spanned));
                StringUtil.setTypeFaceBiao(mTvContent, context);
            }
            mTvMore.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Bundle bundle = new Bundle();
                    bundle.putString("fromUserName", messageCountBean.getFromUserName());
                    bundle.putString("fromPgcName", messageCountBean.getFromPgcName());
                    bundle.putLong("sendTime", messageCountBean.getSendTime());
                    bundle.putString("fromPgcId", messageCountBean.getFromPgcId());
                    TransitIntent.getInstance().intentAuthorizedInviteActivity(bundle);
                }
            });
            mTvContent.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Bundle bundle = new Bundle();
                    bundle.putString("fromUserName", messageCountBean.getFromUserName());
                    bundle.putString("fromPgcName", messageCountBean.getFromPgcName());
                    bundle.putLong("sendTime", messageCountBean.getSendTime());
                    bundle.putString("fromPgcId", messageCountBean.getFromPgcId());
                    TransitIntent.getInstance().intentAuthorizedInviteActivity(bundle);
                }
            });
        }


    }

    private class Type8Holder extends BaseViewHolder {
        private MessageCountBean messageCountBean;
        TextView mTvName;
        TextView mTvTime;
        TextView mTvContent;
        TextView mTvMore;

        public Type8Holder(MessageCountBean messageCountBean) {
            this.messageCountBean = messageCountBean;
        }

        @Override
        public View initView() {
            View view = LayoutInflater.from(context).inflate(R.layout.item_message_manager, null);
            mTvName = (TextView) view.findViewById(R.id.tv_title);
            mTvTime = (TextView) view.findViewById(R.id.tv_time);
            mTvContent = (TextView) view.findViewById(R.id.tv_content);
            mTvMore = (TextView) view.findViewById(R.id.tv_jump);
            return view;
        }

        @Override
        public void setData(final int position) {
            mTvName.setText(StringUtil.setStrText(messageCountBean.getMessageTitle()));
            mTvTime.setText(DateUtil.getStringTime(String.valueOf(messageCountBean.getSendTime()), true));
            StringUtil.setTypeFaceBiao(mTvContent, context);
            mTvContent.setText(StringUtil.setStrText(messageCountBean.getContent()));
            mTvMore.setText("点击前往观看>");
            mTvMore.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Bundle bundle = new Bundle();
                    bundle.putString("contentCode", messageCountBean.getSourceContentCode());
                    bundle.putString("contentType", messageCountBean.getSourceContentType());
                    TransitIntent.intentLiveDetailsActivity(bundle);
                }
            });
        }


    }

    private class Type3Holder extends BaseViewHolder {
        TextView mTvName;
        TextView mTvTime;
        TextView mTvContent;
        TextView mTvMore;
        View mSpacing;

        @Override
        public View initView() {
            View view = LayoutInflater.from(context).inflate(R.layout.item_message_huodong_3, null);
            mTvName = (TextView) view.findViewById(R.id.tv_name);
            mTvTime = (TextView) view.findViewById(R.id.tv_time);
            mTvContent = (TextView) view.findViewById(R.id.tv_content);
            mTvMore = (TextView) view.findViewById(R.id.tv_more);
            mSpacing = (View) view.findViewById(R.id.spacing);

            return view;
        }

        @Override
        public void setData(final int position) {
            mTvName.setText("活动通知");
//            mTvTime.setText(list.get(position).getSendTime());
            mTvContent.setText(list.get(position).getContent());
            mTvMore.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Bundle bundle = new Bundle();
                    bundle.putString("title", list.get(position).getTitle());
                    bundle.putString("content", list.get(position).getContent());
//                    bundle.putString("image", list.get(position).getMaterial_Url());
//                    bundle.putString("time", list.get(position).getSendTime());
                    UIManager.turnToAct(context, HuodongDetailsActivity.class, bundle);
                }
            });

        }

    }

    private class Type4Holder extends BaseViewHolder {
        CircleImageView mIvAvatar;
        TextView mTvName;
        TextView mTvMessage;
        TextView mTvTime;
        TextView mTvPinglun;
        RoundAngleImageView mIvNewsImag;
        TextView mTvNewsTitle;
        View mSpacing;

        @Override
        public View initView() {
            View view = LayoutInflater.from(context).inflate(R.layout.item_message_huodong_4, null);
            this.mIvAvatar = view.findViewById(R.id.iv_avatar);
            this.mTvName = view.findViewById(R.id.tv_name);
            this.mTvMessage = view.findViewById(R.id.tv_message);
            this.mTvTime = view.findViewById(R.id.tv_time);
            this.mTvPinglun = view.findViewById(R.id.tv_pinglun);
            this.mIvNewsImag = view.findViewById(R.id.iv_news_imag);
            this.mTvNewsTitle = view.findViewById(R.id.tv_news_title);
            this.mSpacing = view.findViewById(R.id.spacing);
            return view;

        }

        @Override
        public void setData(int position) {
            mTvName.setText(list.get(position).getFromUserName());
//            mTvTime.setText(list.get(position).getSendTime());
            mTvPinglun.setText(list.get(position).getContent());
            mTvNewsTitle.setText(list.get(position).getTitle());
            mTvMessage.setText("咨询了你");
//            GlideUtil.showHkImage(list.get(position).getMaterial_Url(), mIvNewsImag);
            GlideUtil.showHkImage(list.get(position).getFromUserAvatar(), mIvAvatar);
        }

    }

    private class Type5Holder extends BaseViewHolder {
        TextView mTvName;
        TextView mTvTime;
        TextView mTvContent;
        View mSpacing;

        @Override
        public View initView() {
            View view = LayoutInflater.from(context).inflate(R.layout.item_message_huodong_5, null);
            mTvName = (TextView) view.findViewById(R.id.tv_name);
            mTvTime = (TextView) view.findViewById(R.id.tv_time);
            mTvContent = (TextView) view.findViewById(R.id.tv_content);
            mSpacing = (View) view.findViewById(R.id.spacing);
            return view;
        }

        @Override
        public void setData(final int position) {
            MessageCountBean messageCountBean = list.get(position);
            mTvName.setText(messageCountBean.getMessageTitle());
            StringUtil.setTypeFaceBold(mTvName, context);
            mTvTime.setText(DateUtil.getStringTime(String.valueOf(messageCountBean.getSendTime()), true));
            String sourceTitle = messageCountBean.getSourceTitle();
            String content = messageCountBean.getContent();
            if (!TextUtils.isEmpty(content)) {
                SpannableString spannableString = new SpannableString(content);
                int start = content.indexOf(sourceTitle);
                int end = content.indexOf(sourceTitle) + sourceTitle.length();
                UnderlineSpan underlineSpan = new UnderlineSpan();
                spannableString.setSpan(underlineSpan, start, end, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                mTvContent.setText(spannableString);
                StringUtil.setTypeFaceBiao(mTvContent, context);
                mTvContent.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                    }
                });
            }
        }


    }

    private class Type6Holder extends BaseViewHolder {
        TextView mTvName;
        TextView mTvTime;
        TextView mTvContent;
        RoundAngleImageView mIvNewsImag;
        TextView mTvNewsTitle;
        View mSpacing;

        @Override
        public View initView() {
            View view = LayoutInflater.from(context).inflate(R.layout.item_message_huodong_6, null);
            mTvName = (TextView) view.findViewById(R.id.tv_name);
            mTvTime = (TextView) view.findViewById(R.id.tv_time);
            mTvContent = (TextView) view.findViewById(R.id.tv_content);
            mIvNewsImag = view.findViewById(R.id.iv_news_imag);
            mTvNewsTitle = view.findViewById(R.id.tv_news_title);
            mSpacing = (View) view.findViewById(R.id.spacing);
            return view;
        }

        @Override
        public void setData(final int position) {
            MessageCountBean messageCountBean = list.get(position);
            mTvName.setText(messageCountBean.getMessageTitle());
            mTvTime.setText(DateUtil.getStringTime(String.valueOf(messageCountBean.getSendTime()), true));
            StringUtil.setTypeFaceBold(mTvName, context);
            String content = messageCountBean.getContent();
            if (!TextUtils.isEmpty(content)) {
                mTvContent.setText(content);
                StringUtil.setTypeFaceBiao(mTvContent, context);
            }
            String templateContent = StringUtil.setStrText(messageCountBean.getSourceTitle());
            if (!TextUtils.isEmpty(messageCountBean.getSourceTitle())) {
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
                mTvNewsTitle.setText(spanned);
                mTvNewsTitle.setOnTouchListener(new TextViewTouchListener(spanned));
            } else {
                mTvNewsTitle.setText("");
            }
            if (TextUtils.isEmpty(messageCountBean.getSourceCover())) {
                mIvNewsImag.setVisibility(View.GONE);
            } else {
                mIvNewsImag.setVisibility(View.VISIBLE);
                GlideUtil.showHkImage(messageCountBean.getSourceCover(), mIvNewsImag);
            }

        }
    }

    private class Type7Holder extends BaseViewHolder {
        TextView mTvName;
        TextView mTvTime;
        TextView mTvContent;
        View mSpacing;

        @Override
        public View initView() {
            View view = LayoutInflater.from(context).inflate(R.layout.item_message_huodong_5, null);
            mTvName = (TextView) view.findViewById(R.id.tv_name);
            mTvTime = (TextView) view.findViewById(R.id.tv_time);
            mTvContent = (TextView) view.findViewById(R.id.tv_content);
            mSpacing = (View) view.findViewById(R.id.spacing);
            return view;
        }

        @Override
        public void setData(final int position) {
            MessageCountBean messageCountBean = list.get(position);
            mTvName.setText(messageCountBean.getMessageTitle());
            StringUtil.setTypeFaceBold(mTvName, context);
            mTvTime.setText(DateUtil.getStringTime(String.valueOf(messageCountBean.getSendTime()), true));
            String content = messageCountBean.getContent();
            if (!TextUtils.isEmpty(content)) {
                mTvContent.setText(content);
                StringUtil.setTypeFaceBiao(mTvContent, context);
            }
        }


    }
}
