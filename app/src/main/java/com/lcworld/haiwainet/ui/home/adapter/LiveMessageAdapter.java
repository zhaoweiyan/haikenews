package com.lcworld.haiwainet.ui.home.adapter;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.aliyun.svideo.common.utils.DensityUtils;
import com.bumptech.glide.Glide;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.widget.MarginImageSpan;
import com.lcworld.haiwainet.framework.widget.MyLinkedMovementMethod;
import com.lcworld.haiwainet.ui.home.bean.LiveMessageBean;
import com.lcworld.haiwainet.ui.home.fragment.LiveRoomCommentFragment;
import com.lcworld.haiwainet.ui.utils.TransitIntent;

import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

public class LiveMessageAdapter extends BaseAdapter {
    private List<LiveMessageBean> list;
    private Context context;
    private LiveRoomCommentFragment fragment;
    private ForegroundColorSpan replyColorSpan = new ForegroundColorSpan(Color.parseColor("#989592"));
    private MarginImageSpan imageSpan;
    private MarginImageSpan toImageSpan;
    private ClickableSpan clickableSpan = new ClickableSpan() {
        @Override
        public void onClick(@NonNull View widget) {
            Object tag = widget.getTag();
            if (tag instanceof LiveMessageBean) {
                LiveMessageBean liveMessageBean = (LiveMessageBean) tag;
                intoPerson(liveMessageBean.getMediaId(), liveMessageBean.getPgcId(), liveMessageBean.getMediaType());
            }
        }

        @Override
        public void updateDrawState(TextPaint ds) {
            setTextPaint(ds);
        }
    };
    private ClickableSpan toClickableSpan = new ClickableSpan() {
        @Override
        public void onClick(@NonNull View widget) {
            Object tag = widget.getTag();
            if (tag instanceof LiveMessageBean) {
                LiveMessageBean liveMessageBean = (LiveMessageBean) tag;
                intoPerson(liveMessageBean.getToMediaId(), liveMessageBean.getToPgcId(), liveMessageBean.getToMediaType());
            }
        }

        @Override
        public void updateDrawState(TextPaint ds) {
            setTextPaint(ds);
        }
    };

    private void setTextPaint(TextPaint ds) {
        ds.setColor(Color.parseColor("#F5C63D"));   //设置字体颜色
        ds.setUnderlineText(false);
        ds.setAntiAlias(true);
    }

    public LiveMessageAdapter(LiveRoomCommentFragment fragment, List<LiveMessageBean> list) {
        this.fragment = fragment;
        this.context = fragment.getContext();
        this.list = list;
        Drawable drawable = context.getResources().getDrawable(R.mipmap.host);
        drawable.setBounds(0, 0, DensityUtils.dip2px(context, 40), DensityUtils.dip2px(context, 16));
        imageSpan = new MarginImageSpan(DensityUtils.dip2px(context, 5), drawable);
        toImageSpan = new MarginImageSpan(DensityUtils.dip2px(context, 5), drawable);
    }

    @Override
    public int getCount() {
        return list == null ? 0 : list.size();
    }

    @Override
    public Object getItem(int position) {
        return null;
    }

    @Override
    public long getItemId(int position) {
        return 0;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        Holder holder;
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.list_item_live_comment, parent, false);
            holder = new Holder(convertView);
            convertView.setTag(holder);
        } else {
            holder = (Holder) convertView.getTag();
        }
        holder.setContent(list.get(position), position);
        return convertView;
    }

    private void intoPerson(String mediaId, String pgcId, String mediaType) {
        TransitIntent.intentPersonalActivity(false,pgcId, mediaId, mediaType);
    }

    class Holder {
        @BindView(R.id.iv_photo)
        ImageView ivPhoto;
        @BindView(R.id.tv_text)
        TextView tvText;
        @BindView(R.id.iv_v)
        ImageView ivV;
        @BindView(R.id.ll_live_comment)
        LinearLayout llLiveComment;
        private LiveMessageBean liveMessageBean;
        private int position;

        Holder(View view) {
            ButterKnife.bind(this, view);
            ivPhoto.setOnClickListener(v -> intoPerson(liveMessageBean.getMediaId(), liveMessageBean.getPgcId(), liveMessageBean.getMediaType()));
            llLiveComment.setOnClickListener(v -> fragment.setItemClick(liveMessageBean, position));  //没有融云，暂时禁止
        }

        private void setContent(LiveMessageBean liveMessageBean, int position) {
            this.liveMessageBean = liveMessageBean;
            this.position = position;
            String mediaName = liveMessageBean.getMediaName();
            String toMediaName = liveMessageBean.getToMediaName();
            if (mediaName == null) {
                mediaName = "";
            }
            if (toMediaName == null) {
                toMediaName = "";
            }
            if (!TextUtils.isEmpty(liveMessageBean.getMediaIcon())) {
                Glide.with(context).load(liveMessageBean.getMediaIcon()).into(ivPhoto);
            } else {
                Glide.with(context).load(R.mipmap.defalut_avatar).into(ivPhoto);
            }
            if ("1".equals(liveMessageBean.getMediaIsIdentification())) {
                if (ivV.getVisibility() != View.VISIBLE) {
                    ivV.setVisibility(View.VISIBLE);
                }
            } else {
                if (ivV.getVisibility() != View.GONE) {
                    ivV.setVisibility(View.GONE);
                }
            }
            tvText.setBackgroundResource(R.drawable.bg_live_comment);
            tvText.setTag(liveMessageBean);
            SpannableStringBuilder builder = new SpannableStringBuilder();
            String barrageType = liveMessageBean.getBarrageType();
            switch (barrageType) {//1 普通评论，2 闪屏评论，3 回复评论，4 点赞，5 关注，6 分享，7 商品，8 人数，9 播放结束，10 进入了直播间
                case "1":
                    builder.append(mediaName).append("：").append(liveMessageBean.getBarrageContent());
                    break;
                case "2":
                    builder.append(mediaName).append("：").append(liveMessageBean.getBarrageContent());
                    if ("f".equals(liveMessageBean.getMediaGender())) {
                        tvText.setBackgroundResource(R.drawable.bg_live_comment_flash_woman);
                    } else {
                        tvText.setBackgroundResource(R.drawable.bg_live_comment_flash_man);
                    }
                    break;
                case "3":
                    builder.clear();
                    if ("1".equals(liveMessageBean.getIsAuthor()) && "1".equals(liveMessageBean.getToMediaIsAuthor())) {
                        builder.append("0").append(mediaName).append("回复").append("0").append(toMediaName).append("：").append(liveMessageBean.getBarrageContent());
                        builder.setSpan(imageSpan, 0, 1, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                        builder.setSpan(clickableSpan, 1, mediaName.length() + 1, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                        builder.setSpan(replyColorSpan, mediaName.length() + 1, mediaName.length() + 3, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                        builder.setSpan(toImageSpan, mediaName.length() + 3, mediaName.length() + 4, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                        builder.setSpan(toClickableSpan, mediaName.length() + 4, mediaName.length() + toMediaName.length() + 5, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                    } else if ("1".equals(liveMessageBean.getIsAuthor())) {
                        builder.append("0").append(mediaName).append("回复").append(toMediaName).append("：").append(liveMessageBean.getBarrageContent());
                        builder.setSpan(imageSpan, 0, 1, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                        builder.setSpan(clickableSpan, 1, mediaName.length() + 1, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                        builder.setSpan(replyColorSpan, mediaName.length() + 1, mediaName.length() + 3, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                        builder.setSpan(toClickableSpan, mediaName.length() + 3, mediaName.length() + toMediaName.length() + 4, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                    } else if ("1".equals(liveMessageBean.getToMediaIsAuthor())) {
                        builder.append(mediaName).append("回复").append("0").append(toMediaName).append("：").append(liveMessageBean.getBarrageContent());
                        builder.setSpan(clickableSpan, 0, mediaName.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                        builder.setSpan(replyColorSpan, mediaName.length(), mediaName.length() + 2, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                        builder.setSpan(imageSpan, mediaName.length() + 2, mediaName.length() + 3, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                        builder.setSpan(toClickableSpan, mediaName.length() + 3, mediaName.length() + toMediaName.length() + 4, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                    } else {
                        builder.append(mediaName).append("回复").append(toMediaName).append("：").append(liveMessageBean.getBarrageContent());
                        builder.setSpan(clickableSpan, 0, mediaName.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                        builder.setSpan(replyColorSpan, mediaName.length(), mediaName.length() + 2, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                        builder.setSpan(toClickableSpan, mediaName.length() + 2, mediaName.length() + toMediaName.length() + 3, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                    }
                    tvText.setText(builder);
                    return;
                case "4":
                    builder.append(mediaName).append("：").append("点赞");
                    break;
                case "5":
                    builder.append(mediaName).append("：").append("关注了作者");
                    break;
                case "6":
                    builder.append(mediaName).append("：").append("分享了直播间");
                    break;
                case "10":
                    builder.append(mediaName).append("：").append("进入了直播间");
                    break;
                default:
                    break;

            }
            if ("1".equals(liveMessageBean.getIsAuthor())) {
                builder.insert(0, "0");
                builder.setSpan(imageSpan, 0, 1, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                builder.setSpan(clickableSpan, 1, mediaName.length() + 2, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
            } else {
                builder.setSpan(clickableSpan, 0, mediaName.length() + 1, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
            }
            tvText.setMovementMethod(MyLinkedMovementMethod.getInstance());
            tvText.setText(builder);
        }
    }
}
