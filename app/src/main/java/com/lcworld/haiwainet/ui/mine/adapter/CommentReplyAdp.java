package com.lcworld.haiwainet.ui.mine.adapter;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.adapter.MyBaseAdapter;
import com.lcworld.haiwainet.framework.bean.LikeRequestBean;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.DateUtil;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.CircleImageView;
import com.lcworld.haiwainet.framework.widget.RoundAngleImageView;
import com.lcworld.haiwainet.ui.haike.view.EditTextDialog;
import com.lcworld.haiwainet.ui.htmltext.HtmlTextView;
import com.lcworld.haiwainet.ui.main.view.EllipsizeText;
import com.lcworld.haiwainet.ui.mine.bean.MessageCountBean;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.nearby.listener.LikeListener;
import com.lcworld.haiwainet.ui.utils.CharUtils;
import com.lcworld.haiwainet.ui.utils.TransitIntent;

import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

/**
 * 评论回复
 */
public class CommentReplyAdp extends MyBaseAdapter<MessageCountBean> {

    private Context mContext;
    private boolean isShowSelect;
    private ContentServiceBusiness business;
    private List<String> idList;
    private TextView tvDelete;
    private boolean isPersonalDetails;

    public CommentReplyAdp(Context context, TextView tvDelete, ContentServiceBusiness business, List<String> idList, EditTextDialog mEditTextDialog) {
        super(context);
        this.mContext = context;
        this.tvDelete = tvDelete;
        this.business = business;
        this.idList = idList;
    }

    public void setData(boolean isShowSelect) {
        this.isShowSelect = isShowSelect;
        notifyDataSetChanged();
    }

    public void setIdList(List<String> idList) {
        this.idList = idList;
        notifyDataSetChanged();
    }

    @Override
    public View getView(final int position, View convertView, ViewGroup parent) {
        final ViewHolder holder;
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_comment_reply, null);
            holder = new ViewHolder(convertView);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        if (idList != null && idList.size() > 0) {
            int size = idList.size();
            for (int i = 0; i < size; i++) {
                if (idList.get(i).equals(getItemList().get(position).getMessageId())) {
                    holder.chbSelect.setChecked(true);
                    getItemList().get(position).setSelect(true);
                }
            }
        } else {
            tvDelete.setText("删除");
        }
        MessageCountBean messageCountBean = getItemList().get(position);
        String messageTitle = messageCountBean.getMessageTitle();
        holder.tvNickname.setMaxLines(1);
        holder.tvNickname.setEllipsize(TextUtils.TruncateAt.valueOf("END"));
        StringUtil.setTypeFaceBold(holder.tvNickname, mContext);
        if (!TextUtils.isEmpty(messageTitle)) {

            holder.tvContent.setText(messageTitle);
        } else {
            holder.tvContent.setText(messageCountBean.getSourceContent());
        }
        String country = messageCountBean.getLocation();
        String time = DateUtil.getStringTime(String.valueOf(messageCountBean.getSendTime()), true);
        if (TextUtils.isEmpty(country)) {
            country = "";
        } else {
            country = country + "·";
        }
        if (TextUtils.isEmpty(time)) {
            time = "";
        } else {
            time = time + "·";
        }
        holder.tvCountryTime.setText(AppUtils.strFormat(mContext, R.string.country_time, country, time));

        String commentContent = messageCountBean.getCommentContent();
        String content = messageCountBean.getContent();
        if (TextUtils.isEmpty(content)) {
            holder.htvReplyComment.setVisibility(View.GONE);
        } else {
            holder.htvReplyComment.setVisibility(View.VISIBLE);
            holder.htvReplyComment.setHtml(content, "");
        }
        if (TextUtils.isEmpty(commentContent)) {
            holder.htvComment.setVisibility(View.GONE);
        } else {
            String name = UserData.getUserInfo().getName();
            name = CharUtils.getName(name);
            name = "@" + name;
            commentContent = "<font color='#1A71C5'>" + name + "</font>" + commentContent;
            holder.htvComment.setVisibility(View.VISIBLE);
            holder.htvComment.setHtml(commentContent, name);
        }
        holder.htvComment.setOnIntentClickListener(new HtmlTextView.OnIntentClickListener() {
            @Override
            public void intentPersonalDetails() {
                String toMediaId = UserData.getUserInfo().getMediaId();
                String toMediaType = UserData.getUserInfo().getMediaType();
                String toPgcId = UserData.getUserInfo().getMediaId();
                //付轩说评论回复的pgc不需要判断认证，肯定是认证过的 有赵利冲 刘永祥
                TransitIntent.intentPersonalActivity(false,toPgcId, toMediaId, toMediaType);

            }

            @Override
            public void intent() {

            }


        });

        String fromMediaType = messageCountBean.getFromMediaType();
        if (!TextUtils.isEmpty(fromMediaType)) {
            if (fromMediaType.equals("pgc")) {
                String fromPgcName = messageCountBean.getFromPgcName();
                String fromPgcAvatar = messageCountBean.getFromPgcAvatar();
                GlideUtil.showImage(fromPgcAvatar, holder.civHeader);
                fromPgcName = CharUtils.getName(fromPgcName);
                holder.tvNickname.setText(StringUtil.setStrText(fromPgcName));
            } else {
                String fromUserName = messageCountBean.getFromUserName();
                String fromUserAvatar1 = messageCountBean.getFromUserAvatar();
                GlideUtil.showImage(fromUserAvatar1, holder.civHeader);
                fromUserName = CharUtils.getName(fromUserName);
                holder.tvNickname.setText(StringUtil.setStrText(fromUserName));
            }
        }
        String sourceCover = messageCountBean.getSourceCover();
        if (!TextUtils.isEmpty(sourceCover)) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) holder.rivCommentContent.getLayoutParams();
            layoutParams.height = mContext.getResources().getDimensionPixelSize(R.dimen.dp48);
            layoutParams.width = mContext.getResources().getDimensionPixelSize(R.dimen.dp48);
            holder.rivCommentContent.setLayoutParams(layoutParams);
            holder.llSource.setPadding(mContext.getResources().getDimensionPixelSize(R.dimen.dp5)
                    , mContext.getResources().getDimensionPixelSize(R.dimen.dp5)
                    , mContext.getResources().getDimensionPixelSize(R.dimen.dp12)
                    , mContext.getResources().getDimensionPixelSize(R.dimen.dp5));

            GlideUtil.showImage(messageCountBean.getSourceCover(), holder.rivCommentContent);
        } else {
            LinearLayout.LayoutParams tipViewLP = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            holder.rivCommentContent.setLayoutParams(tipViewLP);
            holder.llSource.setGravity(Gravity.CENTER_VERTICAL);
            holder.llSource.setPadding(mContext.getResources().getDimensionPixelSize(R.dimen.dp12)
                    , mContext.getResources().getDimensionPixelSize(R.dimen.dp12)
                    , mContext.getResources().getDimensionPixelSize(R.dimen.dp12)
                    , mContext.getResources().getDimensionPixelSize(R.dimen.dp12));
            Glide.with(mContext).load(sourceCover).apply(GlideUtil.mDefaultArticleOptions).into(holder.rivCommentContent);
        }
        String sourceContent = messageCountBean.getSourceTitle();
        if (!TextUtils.isEmpty(sourceContent)) {
            holder.htvCommentContent.setHtml(sourceContent, "");
        }
        holder.llSource.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Bundle bundle = new Bundle();
                bundle.putString("id", getItemList().get(position).getSourceContentCode());
                bundle.putString("title", getItemList().get(position).getTitle());
                bundle.putString("publish_time", String.valueOf(getItemList().get(position).getSendTime()));
                bundle.putString("mediaId", getItemList().get(position).getToMediaId());
                bundle.putString("pgcId", getItemList().get(position).getToPgcId());
                bundle.putString("mediaType", getItemList().get(position).getToMediaType());
                TransitIntent.intentDetails(getItemList().get(position).getSourceContentType(), bundle);
            }
        });
        holder.htvCommentContent.setOnIntentClickListener(new HtmlTextView.OnIntentClickListener() {
            @Override
            public void intent() {
                if (isPersonalDetails) {
                    isPersonalDetails = false;
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("id", getItemList().get(position).getSourceContentCode());
                bundle.putString("mediaId", getItemList().get(position).getToMediaId());
                bundle.putString("pgcId", getItemList().get(position).getToPgcId());
                bundle.putString("mediaType", getItemList().get(position).getToMediaType());
                bundle.putString("title", getItemList().get(position).getTitle());
                bundle.putString("publish_time", String.valueOf(getItemList().get(position).getSendTime()));

                TransitIntent.intentDetails(getItemList().get(position).getSourceContentType(), bundle);
            }

            @Override
            public void intentPersonalDetails() {
                isPersonalDetails = true;
                String toMediaId = UserData.getUserInfo().getMediaId();
                String toMediaType = UserData.getUserInfo().getMediaType();
                String toPgcId = UserData.getUserInfo().getMediaId();
                //付轩说评论回复的pgc不需要判断认证，肯定是认证过的 有赵利冲 刘永祥
                TransitIntent.intentPersonalActivity(false,toPgcId, toMediaId, toMediaType);

            }
        });
        if (TextUtils.isEmpty(messageCountBean.getSourceContentCode())) {
            holder.llSource.setVisibility(View.GONE);
        } else {
            holder.llSource.setVisibility(View.VISIBLE);
        }
        if (isShowSelect) {
            holder.llSelect.setVisibility(View.VISIBLE);
            holder.space.setVisibility(View.VISIBLE);
        } else {
            holder.llSelect.setVisibility(View.GONE);
            holder.space.setVisibility(View.GONE);
        }
        holder.chbSelect.setChecked(messageCountBean.isSelect());
        holder.chbSelect.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (holder.chbSelect.isChecked()) {
                    messageCountBean.setSelect(true);
                    holder.chbSelect.setChecked(true);
                    idList.add(getItemList().get(position).getMessageId());
                    tvDelete.setText("删除(" + idList.size() + ")");
                } else {
                    messageCountBean.setSelect(false);
                    holder.chbSelect.setChecked(false);
                    idList.remove(getItemList().get(position).getMessageId());
                    if (idList.size() > 0) {
                        tvDelete.setText("删除(" + idList.size() + ")");
                    } else {
                        tvDelete.setText("删除");
                    }
                }
            }
        });
        holder.imgPraise.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getLike(messageCountBean, holder.imgPraise);
            }
        });
        StringUtil.setTypeFaceBold(holder.tvReply, mContext);
        holder.tvReply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Bundle bundle = new Bundle();
                bundle.putString("id", getItemList().get(position).getSourceContentCode());
                bundle.putString("mediaId", getItemList().get(position).getToMediaId());
                bundle.putString("pgcId", getItemList().get(position).getToPgcId());
                bundle.putString("mediaType", getItemList().get(position).getToMediaType());
                bundle.putString("title", getItemList().get(position).getTitle());
                bundle.putString("publish_time", String.valueOf(getItemList().get(position).getSendTime()));
                TransitIntent.intentDetails(getItemList().get(position).getSourceContentType(), bundle);
            }
        });
        holder.civHeader.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (StringUtil.canJumpPersonal(getItemList().get(position))) {
                    String pgcId = getItemList().get(position).getFromPgcId();
                    String mediaId = getItemList().get(position).getFromMediaId();
                    String mediaType = getItemList().get(position).getFromMediaType();
                    TransitIntent.intentPersonalActivity(false,pgcId, mediaId, mediaType);
                }
            }
        });
        if ("pgc".equals(StringUtil.setStrText(getItemList().get(position).getFromMediaType())) && "1".equals(StringUtil.setStrText(getItemList().get(position).getFromIsIdentification()))) {
            holder.ivVip.setVisibility(View.VISIBLE);
        } else {
            holder.ivVip.setVisibility(View.GONE);
        }
        return convertView;
    }


    class ViewHolder {
        @BindView(R.id.chb_select)
        CheckBox chbSelect;
        @BindView(R.id.ll_select)
        LinearLayout llSelect;
        @BindView(R.id.civ_header)
        CircleImageView civHeader;
        @BindView(R.id.iv_vip)
        ImageView ivVip;
        @BindView(R.id.tv_nickname)
        EllipsizeText tvNickname;
        @BindView(R.id.tv_content)
        TextView tvContent;
        @BindView(R.id.img_praise)
        ImageView imgPraise;
        @BindView(R.id.ll_header)
        LinearLayout llHeader;
        @BindView(R.id.htv_reply_comment)
        HtmlTextView htvReplyComment;
        @BindView(R.id.tv_country_time)
        TextView tvCountryTime;
        @BindView(R.id.tv_reply)
        TextView tvReply;
        @BindView(R.id.ll_content)
        LinearLayout llContent;
        @BindView(R.id.space)
        TextView space;
        @BindView(R.id.htv_comment)
        HtmlTextView htvComment;
        @BindView(R.id.riv_comment_content)
        RoundAngleImageView rivCommentContent;
        @BindView(R.id.htv_comment_content)
        HtmlTextView htvCommentContent;
        @BindView(R.id.ll_source)
        LinearLayout llSource;
        @BindView(R.id.ll_reply_comment)
        LinearLayout llReplyComment;

        public ViewHolder(View rootView) {
            ButterKnife.bind(this, rootView);
        }

    }

    public void getLike(MessageCountBean messageCountBean, ImageView imageView) {
        if (messageCountBean == null) {
            return;
        }
        int up = 1;
        LikeRequestBean likeOrCommentBean = LikeRequestBean.getInstance();
        likeOrCommentBean.setChannel_id(null);//新鲜事没有频道id
        likeOrCommentBean.setChannel_name(null);
        likeOrCommentBean.setContent(messageCountBean.getContent());
        likeOrCommentBean.setCategory(null); //新鲜事没有关键词
        String contentType;
        if (messageCountBean.getMessageType().equals("reply")) {
            contentType = Constants.TYPE_REPLY;
        } else {
            contentType = Constants.TYPE_COMMENT;
        }
        likeOrCommentBean.setContentType(contentType);
        likeOrCommentBean.setRelationId(messageCountBean.getContentCode());
        likeOrCommentBean.setPosition(-1);
        likeOrCommentBean.setType(up);
        likeOrCommentBean.setLikeType("icon");
        likeOrCommentBean.setRelatedMediaId(messageCountBean.getFromMediaId());
        likeOrCommentBean.setRelatedMediaType(messageCountBean.getFromMediaType());
        likeOrCommentBean.setRelatedPgcId(messageCountBean.getFromPgcId());
        likeOrCommentBean.setContentTitle(messageCountBean.getTitle());
        likeOrCommentBean.setPublishTime(messageCountBean.getSendTime());
        likeOrCommentBean.setMediaId(messageCountBean.getSourceMediaId());
        likeOrCommentBean.setMediaType(messageCountBean.getSourceMediaType());
        likeOrCommentBean.setPgcId(messageCountBean.getSourcePgcId());
        likeOrCommentBean.setMediaNam(messageCountBean.getSourceMediaName());
        business.like(likeOrCommentBean,
                new LikeListener() {
                    @Override
                    public void like(int type, int position) {
                        messageCountBean.isUp = type == 0 ? 0 : 1;

                        setPraiseType(messageCountBean.isUp, imageView);
                    }
                });
    }

    private void setPraiseType(int isPraised, ImageView ivFavorite) {
        if (isPraised == 1) {
            ivFavorite.setImageResource(R.mipmap.icon_praised);
        } else {
            ivFavorite.setImageResource(R.mipmap.icon_praise_normal);
        }
    }

}
