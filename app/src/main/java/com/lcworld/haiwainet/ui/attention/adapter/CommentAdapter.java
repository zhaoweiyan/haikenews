package com.lcworld.haiwainet.ui.attention.adapter;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.bean.LikeRequestBean;
import com.lcworld.haiwainet.framework.bean.PublishCommentBean;
import com.lcworld.haiwainet.framework.bean.ReportRequestBean;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.DateUtil;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.framework.widget.CircleImageView;
import com.lcworld.haiwainet.receiver.CommentMessageObject;
import com.lcworld.haiwainet.ui.haike.view.EditTextDialog;
import com.lcworld.haiwainet.ui.home.bean.CommentListBean;
import com.lcworld.haiwainet.ui.htmltext.HtmlTextView;
import com.lcworld.haiwainet.ui.huodong.widget.CommonDialog;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.nearby.listener.CommentListener;
import com.lcworld.haiwainet.ui.nearby.listener.LikeListener;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.framework.widget.smartrefreash.CustomSmartRefreshLayout;

import org.greenrobot.eventbus.EventBus;

import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import mvp.cn.common.MvpView;

/**
 * 评论信息
 */

public class CommentAdapter extends BaseAdapter {
    private ContentServiceBusiness business;
    private Context context;
    private List<CommentListBean.DataBean> lists;
    private EditTextDialog mEditTextDialog;
    private View view;
    private TextView tvCommentNum;
    private CommentListBean.DataBean dataBean;
    private CommentListBean.DataBean dataParentBean;
    private LinearLayout llCommentTitle;
    private LinearLayout llNoComment;
    private CustomSmartRefreshLayout smartRefreshLayout;
    private String contentType;
    private int groupPosition;
    private boolean isHideEditTextDialog;

    public CommentAdapter(Context context, String contentType, int groupPosition, CustomSmartRefreshLayout smartRefreshLayout, TextView tvCommentNum, LinearLayout llCommentTitle, LinearLayout llNoComment, EditTextDialog editTextDialog, View view, List<CommentListBean.DataBean> lists, MvpView mvpView) {
        CommentMessageObject.getInstance().addCommentAdapter(this);
        this.context = context;
        this.contentType = contentType;
        this.groupPosition = groupPosition;
        this.smartRefreshLayout = smartRefreshLayout;
        this.tvCommentNum = tvCommentNum;
        this.llCommentTitle = llCommentTitle;
        this.llNoComment = llNoComment;
        this.mEditTextDialog = editTextDialog;
        this.view = view;
        this.lists = lists;
        this.business = new ContentServiceBusiness(context, mvpView);
    }

    public void setDataList(List<CommentListBean.DataBean> lists) {
        this.lists = lists;
        notifyDataSetChanged();
    }

    public void setDataBean(CommentListBean.DataBean dataBean) {
        this.dataParentBean = dataBean;
    }

    public void unregisterEventBus() {
        CommentMessageObject.getInstance().removeCommentAdapter(this);
        EventBus.getDefault().unregister(this);
    }

    @Override
    public int getCount() {
        if (lists == null) {
            return 0;
        }
        return lists.size();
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
    public View getView(final int position, View convertView, ViewGroup parent) {
        final ViewHolder holder;
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_details_comment, null);
            holder = new ViewHolder(convertView);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        dataBean = lists.get(position);
        GlideUtil.showHkImage(dataBean.getMediaIcon(), holder.civHeader);
        holder.tvReply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (UserData.getNowToken() == null) {
                    TransitIntent.intentLoginActivity(context, contentType);
                } else if (lists.get(position).isNoClick()) {
                    ToastUtil.showShort("评论成功，等待审核中");
                } else {
                    mEditTextDialog.initView(context, view, null, null);
                    mEditTextDialog.setHint(lists.get(position).getMediaName());
                    EditTextDialog.setReplyObject(lists.get(position));
                    mEditTextDialog.showDialog();
                }
            }
        });
        holder.civHeader.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                    TransitIntent.intentPersonalActivity(false, lists.get(position).getPgcId(), lists.get(position).getMediaId(), lists.get(position).getMediaType());

            }
        });
        holder.tvNickname.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                TransitIntent.intentPersonalActivity(false, lists.get(position).getPgcId(), lists.get(position).getMediaId(), lists.get(position).getMediaType());

            }
        });
        StringUtil.setTypeFaceBold(holder.tvNickname, context);
        holder.llPraise.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (lists.get(position).isNoClick()) {
                    ToastUtil.showShort("评论成功，等待审核中");
                } else {
                    if (AppUtils.isFastClickNoToast()) {
                        getLike(position, holder.imgPraise,holder.tvPraiseNum);
                    }
                }
            }
        });
        holder.imgPraise.addAnimatorListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationStart(Animator animation) {
            }

            @Override
            public void onAnimationEnd(Animator animation) {
                updateLikeView(position, holder.imgPraise, holder.tvPraiseNum);
            }
        });

        boolean author = StringUtil.isAuthor(dataBean.getMediaType(), dataBean.getMediaId(), dataBean.getPgcId());
        if (author) {
            holder.tvDelete.setText("删除");
        } else {
            holder.tvDelete.setText("举报");
        }
        if (dataBean.getUpCount() == 0) {
            holder.tvPraiseNum.setText("点赞");
        } else {
            holder.tvPraiseNum.setText(String.valueOf(dataBean.getUpCount()));
        }
        setPraiseType(dataBean.isUp, holder.imgPraise,  holder.tvPraiseNum);
        String isAuthor = dataBean.getIsAuthor();
        String mediaType = dataBean.getMediaType();
        String tag = StringUtil.getAuthorTag(isAuthor);
        String mediaName = dataBean.getMediaName();
        String flashTag = StringUtil.getFlashTag(dataBean.getCommentOptions());
        if (!TextUtils.isEmpty(mediaName)) {
            mediaName = mediaName + tag + flashTag;
            holder.tvNickname.setHtml(mediaName, "");
        }
        int mediaIsIdentification = dataBean.getMediaIsIdentification();
        if (!TextUtils.isEmpty(mediaType) && mediaType.equals("pgc") && mediaIsIdentification == 1) {
            holder.ivVip.setVisibility(View.VISIBLE);
        } else {
            holder.ivVip.setVisibility(View.INVISIBLE);
        }
        StringUtil.setTypeFaceBold(holder.tvNickname, context);
        String toMediaType = dataBean.getToMediaType();
        String toMediaIsAuthor = dataBean.getToMediaIsAuthor();
        String toTag = StringUtil.getTag(toMediaIsAuthor, toMediaType, mediaIsIdentification);

        holder.tvDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (UserData.getNowToken() == null) {
                    TransitIntent.intentLoginActivity(context, contentType);
                } else if (author) {
                    new CommonDialog.Builder(context)
                            .setTitle("删除评论后将无法恢复，是否继续？")
                            .setLeftBtnText("确认")
                            .setRightBtnText("取消")
                            .setNegativeClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    deleteComment(lists.get(position).getId(), position);
                                }
                            })
                            .builder().show();
                } else {
                    reportComment(Constants.TYPE_COMMENT, lists.get(position).getId(), lists.get(position).getMediaId(), lists.get(position).getPgcId(), lists.get(position).getMediaType());
                }
            }
        });
        holder.civHeader.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (lists.get(position).isNoClick()) {
                    ToastUtil.showShort("评论成功，等待审核中");
                } else {
                        TransitIntent.intentPersonalActivity(false, lists.get(position).getPgcId(),  lists.get(position).getMediaId(),  lists.get(position).getMediaType());
                }
            }
        });
        holder.tvNickname.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                    TransitIntent.intentPersonalActivity(false, lists.get(position).getPgcId(), lists.get(position).getMediaId(), lists.get(position).getMediaType());
            }
        });
        holder.tvCountryTime.setText(String.valueOf(dataBean.getUpCount()));
        String user = dataBean.getToMediaName();
        String content;
        if (!TextUtils.isEmpty(dataBean.getReplyId())) {
            content = "回复&thinsp;<font color='#4A7EB0'>" + user + "</font>" + toTag + "&thinsp;:&thinsp;" + dataBean.getContent();
        } else {
            content = dataBean.getContent();
        }
        holder.tvContent.setHtml(content, user);
        holder.tvContent.setOnIntentClickListener(new HtmlTextView.OnIntentClickListener() {
            @Override
            public void intent() {
                if (isHideEditTextDialog) {
                    isHideEditTextDialog = false;
                    return;
                }
                if (UserData.getNowToken() == null) {
                    TransitIntent.intentLoginActivity(context, contentType);
                } else if (lists.get(position).isNoClick()) {
                    ToastUtil.showShort("评论成功，等待审核中");
                } else {
                    mEditTextDialog.initView(context, view, null, null);
                    mEditTextDialog.setHint(lists.get(position).getMediaName());
                    EditTextDialog.setReplyObject(lists.get(position));
                    mEditTextDialog.showDialog();
                }
            }

            @Override
            public void intentPersonalDetails() {
                isHideEditTextDialog = true;
                String toMediaType = lists.get(position).getToMediaType();
                int toMediaIsIdentification = lists.get(position).getToMediaIsIdentification();
                if ((toMediaType.equals("pgc") && toMediaIsIdentification == 1) || toMediaType.equals("ugc")) {
                    String toMediaId = lists.get(position).getToMediaId();
                    String toPgcId = lists.get(position).getToPgcId();
                    //付轩说评论回复的pgc不需要判断认证，肯定是认证过的 有赵利冲 刘永祥
                    TransitIntent.intentPersonalActivity(false, toPgcId, toMediaId, toMediaType);
                }
            }
        });
        holder.tvContent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });
        String countryName = dataBean.getCountryName();
        String country = dataBean.getCountry();
        String time = DateUtil.getDateFormat(dataBean.getCreateTimeStamp());
        if (TextUtils.isEmpty(countryName)) {
            if (TextUtils.isEmpty(country)) {
                country = "";
            } else {
                country = country + "·";
            }
        } else {
            country = countryName + "·";
        }
        if (TextUtils.isEmpty(time)) {
            time = "";
        } else {
            time = time + "·";
        }
        holder.tvCountryTime.setText(AppUtils.strFormat(context, R.string.country_time, country, time));
        return convertView;
    }

    public void getLike(int position, LottieAnimationView ivFavorite, TextView textView) {
        CommentListBean.DataBean dataBean = lists.get(position);
        if (dataBean == null) {
            return;
        }
        /**
         * 20231206 支持连续点赞
         */
        int up = 1;

        if (up == 1) {
            ivFavorite.setVisibility(View.VISIBLE);
            ivFavorite.setComposition(LottieComposition.Factory.fromFileSync(context, "middle_like.json"));
            ivFavorite.playAnimation();
        }

        LikeRequestBean likeOrCommentBean = LikeRequestBean.getInstance();
        likeOrCommentBean.setChannel_id(null);//新鲜事没有频道id
        likeOrCommentBean.setChannel_name(null);

        likeOrCommentBean.setContent(dataBean.getContent());
        likeOrCommentBean.setCategory(null); //新鲜事没有关键词
        likeOrCommentBean.setContentType(Constants.TYPE_REPLY);
        likeOrCommentBean.setRelationId(dataBean.getId());
        likeOrCommentBean.setPosition(-1);
        likeOrCommentBean.setType(up);
        likeOrCommentBean.setRelatedMediaId(dataBean.getRelatedMediaId());
        likeOrCommentBean.setRelatedMediaType(dataBean.getRelatedMediaType());
        likeOrCommentBean.setRelatedPgcId(dataBean.getRelatedPgcId());
        likeOrCommentBean.setLikeType("icon");
        likeOrCommentBean.setContentTitle(dataBean.getRelatedTitle());
        likeOrCommentBean.setPublishTime(dataBean.getCreateTimeStamp());
        likeOrCommentBean.setMediaId(dataBean.getMediaId());
        likeOrCommentBean.setMediaType(dataBean.getMediaType());
        likeOrCommentBean.setPgcId(dataBean.getPgcId());
        likeOrCommentBean.setMediaNam(dataBean.getMediaName());
        business.like(likeOrCommentBean,
                new LikeListener() {
                    @Override
                    public void like(int type, int pos) {
                        dataBean.isUp = type != 0;
                        if (type == 1) {
                            lists.get(position).setUpCount(lists.get(position).getUpCount() + 1);
                        } else {
                            lists.get(position).setUpCount(lists.get(position).getUpCount() - 1);
                        }
                        if (listener != null) {
                            listener.praiseListener(groupPosition, lists.get(position).getId(), type);
                        }
                        if (!ivFavorite.isAnimating()) {
                            updateLikeView(position, ivFavorite,  textView);
                        }
                    }
                });
    }

    private void setPraiseType(boolean isPraised, ImageView ivFavorite, TextView textView) {
        if (isPraised) {
            ivFavorite.setImageResource(R.mipmap.icon_praised);
            textView.setTextColor(ContextCompat.getColor(context, R.color.color_FF3E35));
        } else {
            ivFavorite.setImageResource(R.mipmap.icon_praise_normal);
            textView.setTextColor(ContextCompat.getColor(context, R.color.color_A1A3AF));
        }
    }


    /**
     * 设置点赞样式
     */
    public void updateLikeView(int position, LottieAnimationView ivFavorite, TextView tvPraiseNum) {
        CommentListBean.DataBean dataBean = lists.get(position);
        if (dataBean == null) {
            return;
        }
        if (dataBean.getUpCount() < 1) {
            dataBean.setUpCount(0);
        }

        if (dataBean.getUpCount() == 0) {
            tvPraiseNum.setText("点赞");
        } else {
            tvPraiseNum.setText(dataBean.getUpCount() + "");
        }
        if (dataBean.isUp) {
            ivFavorite.setImageResource(R.mipmap.icon_praised);
            tvPraiseNum.setTextColor(ContextCompat.getColor(context, R.color.color_FF3E35));
        } else {
            ivFavorite.setImageResource(R.mipmap.icon_praise_normal);
            tvPraiseNum.setTextColor(ContextCompat.getColor(context, R.color.color_A1A3AF));
        }
    }

    public void deleteComment(String id, int position) {
        business.deleteComment(id, position, new CommentListener() {
            @Override
            public void comment(PublishCommentBean dataBean, int position) {

            }

            @Override
            public void deleteComment(int position) {
//
                if (listener != null) {
                    listener.deleteListener(groupPosition, lists.get(position).getId());
                }
                int commentCount = dataParentBean.getCommentCount();
                --commentCount;
                dataParentBean.setCommentCount(commentCount);
                if (commentCount == 0) {
                    llCommentTitle.setVisibility(View.GONE);
                    llNoComment.setVisibility(View.VISIBLE);
                    smartRefreshLayout.finishLoadMore(10);
                    smartRefreshLayout.finishRefresh();
                }
                dataParentBean.setCommentCount(commentCount);
                tvCommentNum.setText(String.valueOf(dataParentBean.getCommentCount()));
                lists.remove(position);
                notifyDataSetChanged();
            }
        });
    }

    public void reportComment(String contentType, String contentId, String reportedMediaId, String reportedPgcId, String reportedMediaType) {
        ReportRequestBean reportRequestBean = ReportRequestBean.getInstance();
        reportRequestBean.setContentType(contentType);
        reportRequestBean.setContentId(contentId);
        reportRequestBean.setReportedMediaId(reportedMediaId);
        reportRequestBean.setReportedPgcId(reportedPgcId);
        reportRequestBean.setReportedMediaType(reportedMediaType);
        business.report(reportRequestBean);
    }

    private OnChildCommentListener listener;

    public void setOnChildCommentListener(OnChildCommentListener deleteChildCommentListener) {
        this.listener = deleteChildCommentListener;
    }

    public interface OnChildCommentListener {
        void deleteListener(int groupPosition, String id);

        void praiseListener(int groupPosition, String id, int type);
    }

    static class ViewHolder {
        @BindView(R.id.civ_header)
        CircleImageView civHeader;
        @BindView(R.id.iv_vip)
        ImageView ivVip;
        @BindView(R.id.tv_nickname)
        HtmlTextView tvNickname;
        @BindView(R.id.img_praise)
        LottieAnimationView imgPraise;
        @BindView(R.id.tv_praise_num)
        TextView tvPraiseNum;
        @BindView(R.id.ll_praise)
        LinearLayout llPraise;
        @BindView(R.id.ll_header)
        RelativeLayout llHeader;
        @BindView(R.id.img_select)
        ImageView imgSelect;
        @BindView(R.id.tv_content)
        HtmlTextView tvContent;
        @BindView(R.id.tv_country_time)
        TextView tvCountryTime;
        @BindView(R.id.tv_reply)
        TextView tvReply;
        @BindView(R.id.tv_delete)
        TextView tvDelete;
        @BindView(R.id.rel_comment)
        RelativeLayout relComment;


        ViewHolder(View view) {
            ButterKnife.bind(this, view);
        }
    }
}
