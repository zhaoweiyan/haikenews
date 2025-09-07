package com.lcworld.haiwainet.ui.home.busines;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.event.LikeCircleEvent;
import com.lcworld.haiwainet.framework.bean.LikeRequestBean;
import com.lcworld.haiwainet.framework.bean.SensorsShareBean;
import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.DateUtil;
import com.lcworld.haiwainet.framework.util.GlideUtil;
//import com.lcworld.haiwainet.framework.util.SensorsUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.framework.widget.RoundAngleImageView;
import com.lcworld.haiwainet.framework.widget.share.MoreShareDialog;
import com.lcworld.haiwainet.ui.circle.adapter.LikeCircleAdapter;
import com.lcworld.haiwainet.ui.haike.view.EditTextDialog;
import com.lcworld.haiwainet.ui.home.adapter.BaseViewAdapter;
import com.lcworld.haiwainet.ui.home.adapter.RecommendAdapter;
import com.lcworld.haiwainet.ui.huodong.widget.CommonDialog;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.nearby.listener.ActionListener;
import com.lcworld.haiwainet.ui.nearby.listener.CollectListener;
import com.lcworld.haiwainet.ui.nearby.listener.DeleteListener;
import com.lcworld.haiwainet.ui.nearby.listener.LikeListener;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.adapter.RecommendVideoAdapter;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.inteface.AttentionListener;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.List;

public class TopAndBottomFunctionBusiness implements View.OnClickListener, LikeListener, DeleteListener, AttentionListener {
    private View bottomView;
    private BaseSearchBean newsInfo;
    private int position;
    private ImageView ivMedia, ivVip, ivAttention, ivGengduo, ivLikeIcon, ivLikeCircle, ivShareCircle, ivCommentCircle, ivAvatar;
    private RoundAngleImageView circleCover;
    private TextView tvAdd, tvLike, tvComment, tvMediaName, tvTime, tvCircleName, tvAuthor;
    private LinearLayout llLike, linCircle, linContent, llShare, llDelete, llComment, llAttention, linCircleTop, linAuthor;
    private RelativeLayout rlCircleBottom;
    private LottieAnimationView ivLike;
    private Context context;
    private BaseViewAdapter adapter;
    private ContentServiceBusiness business;
    private ActionListener actionListener;
    private MoreShareDialog moreShareDialog;

    public TopAndBottomFunctionBusiness(Context context, View topView, View bottomView, BaseViewAdapter adapter, ContentServiceBusiness business) {
        this.context = context;
        this.adapter = adapter;
        if (business == null && adapter != null) {
            this.business = adapter.getBusiness();
        } else {
            this.business = business;
        }
        this.bottomView = bottomView;
        if (topView != null) {

            /**
             * 圈子的相关控件
             */
            this.linCircle = topView.findViewById(R.id.lin_circle);
            this.circleCover = topView.findViewById(R.id.circle_cover);
            this.tvCircleName = topView.findViewById(R.id.tv_circle_name);
            this.ivLikeIcon = topView.findViewById(R.id.iv_like_icon);
            /**
             * 作者的相关控件
             */
            this.linContent = topView.findViewById(R.id.lin_content);
            this.ivMedia = topView.findViewById(R.id.iv_media);
            this.ivVip = topView.findViewById(R.id.iv_vip);
            this.tvAdd = topView.findViewById(R.id.tv_add);
            this.tvMediaName = topView.findViewById(R.id.tv_media_name);
            this.tvTime = topView.findViewById(R.id.tv_media_position);
            this.llAttention = topView.findViewById(R.id.lins_attention);
            this.ivAttention = topView.findViewById(R.id.iv_attention);
            this.ivGengduo = topView.findViewById(R.id.iv_gengduo);

            ivMedia.setOnClickListener(this);
            llAttention.setOnClickListener(this);
            tvMediaName.setOnClickListener(this);
            tvTime.setOnClickListener(this);
            ivGengduo.setOnClickListener(this);

            linCircle.setOnClickListener(this);
            ivLikeIcon.setOnClickListener(this);

            StringUtil.setTypeFaceBold(tvMediaName, context);

            if (adapter != null && !adapter.isShowAttentionButton()) {
                llAttention.setVisibility(View.GONE);
            } else {
                llAttention.setVisibility(View.VISIBLE);
            }

            if (adapter instanceof RecommendVideoAdapter) {
                tvTime.setVisibility(View.GONE);
            } else {
                tvTime.setVisibility(View.VISIBLE);
            }
        }
        if (bottomView != null) {
            this.llLike = bottomView.findViewById(R.id.ll_like);
            this.llComment = bottomView.findViewById(R.id.ll_comment);
            this.llShare = bottomView.findViewById(R.id.ll_share);
            this.llDelete = bottomView.findViewById(R.id.ll_delete);
            this.tvLike = bottomView.findViewById(R.id.tv_like);
            this.ivLike = bottomView.findViewById(R.id.iv_like);
            this.tvComment = bottomView.findViewById(R.id.tv_comment);
            this.linCircleTop = bottomView.findViewById(R.id.lin_circle_top);

            /**
             * 我喜欢的部分的卡片底部
             */
            this.rlCircleBottom = bottomView.findViewById(R.id.rl_circle_bottom);
            this.ivShareCircle = bottomView.findViewById(R.id.iv_share_circle);
            this.ivLikeCircle = bottomView.findViewById(R.id.iv_like_circle);
            this.ivCommentCircle = bottomView.findViewById(R.id.iv_comment_circle);
            this.linAuthor = bottomView.findViewById(R.id.lin_author);
            this.ivAvatar = bottomView.findViewById(R.id.iv_avatar);
            this.tvAuthor = bottomView.findViewById(R.id.tv_author);

            if (adapter instanceof LikeCircleAdapter) {
                linCircleTop.setVisibility(View.GONE);
                rlCircleBottom.setVisibility(View.VISIBLE);
            } else {
                linCircleTop.setVisibility(View.VISIBLE);
                rlCircleBottom.setVisibility(View.GONE);
            }

            llLike.setOnClickListener(this);
            ivLikeCircle.setOnClickListener(this);
            llComment.setOnClickListener(this);
            ivCommentCircle.setOnClickListener(this);
            llShare.setOnClickListener(this);
            ivShareCircle.setOnClickListener(this);
            linAuthor.setOnClickListener(this);
            llDelete.setOnClickListener(this);


            ivLike.addAnimatorListener(new AnimatorListenerAdapter() {
                @Override
                public void onAnimationStart(Animator animation) {
                    if (likeAnimationListener != null) {
                        likeAnimationListener.clickLike();
                    }
                }

                @Override
                public void onAnimationEnd(Animator animation) {
                    updateLikeView();
                }
            });
        }
    }

    public TopAndBottomFunctionBusiness(Context context, View topView, View bottomView, BaseViewAdapter adapter) {
        this(context, topView, bottomView, adapter, null);
    }

    public void setActionListener(ActionListener actionListener) {
        this.actionListener = actionListener;
    }


    public Boolean isCircle() {
        if (newsInfo != null && newsInfo.getLikeCircle() != null && newsInfo.getLikeCircle().getId() != null) {
            return true;
        } else {
            return false;
        }
    }

    public void setData(BaseSearchBean newsInfo, int position) {
        this.newsInfo = newsInfo;
        this.position = position;
        updateLikeView();
        updateCommentView();
        showAttentionStatus();
        setCircleData(newsInfo);
        setMediaAndVIP(newsInfo, ivMedia, tvMediaName, null, ivVip, llAttention);
        setMediaAndVIP(newsInfo, ivAvatar, tvAuthor);

        if (StringUtil.isUser(newsInfo)) {
            String auditStatus = StringUtil.setStrText(newsInfo.getAuditStatus());
            String isMod = newsInfo.getIsMod() == null ? "0" : newsInfo.getIsMod();
            if (auditStatus.equals(Constants.AuditStatus_WAIT) && "0".equals(isMod)) {
                tvTime.setText("待审核");
            } else if (auditStatus.equals(Constants.AuditStatus_WAIT) && "1".equals(isMod)) {
                tvTime.setText("修改·待审核");
            } else if (auditStatus.equals(Constants.AuditStatus_NOPASS) && "0".equals(isMod)) {
                tvTime.setText("审核不通过");
            } else if (auditStatus.equals(Constants.AuditStatus_NOPASS) && "1".equals(isMod)) {
                tvTime.setText("修改·审核不通过");
            } else if (auditStatus.equals(Constants.AuditStatus_EDIT)) {
                tvTime.setText("草稿");
            } else {
                setTimeAndAddress(newsInfo);
            }
        } else {
            setTimeAndAddress(newsInfo);
        }

//        if (StringUtil.isUser(newsInfo)) {
//            llDelete.setVisibility(View.VISIBLE);
//        } else {
        if (bottomView == null) {
            return;
        }
        llDelete.setVisibility(View.GONE);
//        }

    }

    private void setCircleData(BaseSearchBean newsInfo) {
        if (isCircle()) {
            GlideUtil.showHkCircleImage(newsInfo.getLikeCircle().getCover(), circleCover);
            tvCircleName.setText(StringUtil.setStrText(newsInfo.getLikeCircle().getTitle()));
            if (newsInfo.isLike == 0) {
                ivLikeIcon.setImageResource(R.mipmap.icon_circle_unlike);
            } else {
                ivLikeIcon.setImageResource(R.mipmap.icon_circle_like);
            }
            linCircle.setVisibility(View.VISIBLE);
            linContent.setVisibility(View.GONE);
        } else {
            linCircle.setVisibility(View.GONE);
            linContent.setVisibility(View.VISIBLE);
        }
    }

    private void setTimeAndAddress(BaseSearchBean newsInfo) {
        if (newsInfo == null) {
            return;
        }
        /**
         * 实行国外是国家---国内是城市的原则
         */
        if (Constants.TYPE_LIVE.equals(StringUtil.setStrText(newsInfo.getContentType()))) {
            tvTime.setText(String.format("直播时间 %s", DateUtil.getBegin(newsInfo.getBeginTimeStamp())));
            return;
        }
        String createTime = newsInfo.getReleaseTime();
        String address = "";
        String countryCode = StringUtil.setStrText(newsInfo.getCountryCode());
        if (countryCode.equals("") || countryCode.equals("CN") || countryCode.equals("CHN")) {
            address = StringUtil.setStrText(newsInfo.getCity());
        } else {
            address = StringUtil.setStrText(newsInfo.getCountry());
        }
        if (!TextUtils.isEmpty(createTime) && !TextUtils.isEmpty(address)) {
            tvTime.setText(DateUtil.getStandardDate(createTime) + "·" + address);
        } else if (!TextUtils.isEmpty(createTime)) {
            tvTime.setText(DateUtil.getStandardDate(createTime));
        } else if (!TextUtils.isEmpty(address)) {
            tvTime.setText(address);
        } else {
            tvTime.setText("");
        }
    }

    public void setMediaAndVIP(BaseSearchBean baseSearchBean, ImageView avatar, TextView
            tvMediaName, TextView tvDecrible, ImageView ivVip, View viewAttention) {
        /**
         * pgc没认证的时候隐藏关注按钮和VIP
         */
        if (StringUtil.isOriginUnInderfy(baseSearchBean)) {
            BaseSearchBean.Origin origin = baseSearchBean.getOrigin();
            ivVip.setVisibility(View.GONE);
            viewAttention.setVisibility(View.GONE);
            if (StringUtil.isNotNull(origin.getMediaIcon())) {
                GlideUtil.showHkCircleImage(origin.getMediaIcon(), avatar);
            } else {
                GlideUtil.showHkCircleImage("", avatar);
            }
            tvMediaName.setText(StringUtil.setStrText(origin.getMediaName()));
            if (tvDecrible != null) {
                tvDecrible.setText(StringUtil.setStrText("暂无简介"));
            }
        } else {

            if ("pgc".equals(StringUtil.setStrText(baseSearchBean.getMediaType())) && "1".equals(StringUtil.setStrText(baseSearchBean.getMediaIsIdentification()))) {
                ivVip.setVisibility(View.VISIBLE);
                if (adapter != null && !adapter.isShowAttentionButton()) {
                    viewAttention.setVisibility(View.GONE);
                } else {
                    viewAttention.setVisibility(View.VISIBLE);
                }
            } else {  //勇哥银铃20201028  不再做pgc未认证判断
//                if ("pgc".equals(StringUtil.setStrText(baseSearchBean.getMediaType())) && !"1".equals(StringUtil.setStrText(baseSearchBean.getMediaIsIdentification()))) {
//                    viewAttention.setVisibility(View.GONE);
//                } else {
                if (adapter != null && !adapter.isShowAttentionButton()) {
                    viewAttention.setVisibility(View.GONE);
                } else {
                    viewAttention.setVisibility(View.VISIBLE);
                }
//                }
                ivVip.setVisibility(View.GONE);
            }

            if (StringUtil.isUser(baseSearchBean)) {
                viewAttention.setVisibility(View.GONE);
            }

            if (StringUtil.isNotNull(baseSearchBean.getMediaIcon())) {
                GlideUtil.showHkCircleImage(baseSearchBean.getMediaIcon(), avatar);
            } else {
                GlideUtil.showHkCircleImage("", avatar);
            }
            tvMediaName.setText(StringUtil.setStrText(baseSearchBean.getMediaName()));
            if (tvDecrible != null) {
                tvDecrible.setText(StringUtil.setStrText(baseSearchBean.getMediaSignature()));
            }
        }

        if (adapter.getIsPersonal()) {
            ivGengduo.setVisibility(View.VISIBLE);
            viewAttention.setVisibility(View.GONE);
        } else {
            ivGengduo.setVisibility(View.GONE);
            if (viewAttention.getVisibility() == View.VISIBLE) {
                viewAttention.setVisibility(View.VISIBLE);
            }
        }
    }

    public void setMediaAndVIP(BaseSearchBean baseSearchBean, ImageView avatar, TextView
            tvMediaName) {
        if (bottomView == null) {
            return;
        }
        /**
         * pgc没认证的时候隐藏关注按钮和VIP
         */
        if (StringUtil.isOriginUnInderfy(baseSearchBean)) {
            BaseSearchBean.Origin origin = baseSearchBean.getOrigin();
            if (StringUtil.isNotNull(origin.getMediaIcon())) {
                GlideUtil.showHkCircleImage(origin.getMediaIcon(), avatar);
            } else {
                GlideUtil.showHkCircleImage("", avatar);
            }
            tvMediaName.setText(StringUtil.setStrText(origin.getMediaName()));
        } else {
            if (StringUtil.isNotNull(baseSearchBean.getMediaIcon())) {
                GlideUtil.showHkCircleImage(baseSearchBean.getMediaIcon(), avatar);
            } else {
                GlideUtil.showHkCircleImage("", avatar);
            }
            tvMediaName.setText(StringUtil.setStrText(baseSearchBean.getMediaName()));
        }
    }

    public void updateLikeView() {
        if (bottomView == null) {
            return;
        }
        if (newsInfo.getUpSwitch() != null && newsInfo.getUpSwitch().equals("0")) {
            llLike.setVisibility(View.INVISIBLE);
        } else {
            llLike.setVisibility(View.VISIBLE);
        }
        if (!TextUtils.isEmpty(newsInfo.getUpCount())) {
            if ("0".equals(newsInfo.getUpCount())) {
                tvLike.setText("点赞");
            } else {
                tvLike.setText(newsInfo.getUpCount());
            }
        } else {
            tvLike.setText("点赞");
        }
        if (newsInfo.isUp != null && newsInfo.isUp) {
            ivLike.setImageResource(R.mipmap.zan_like_red);
            ivLikeCircle.setImageResource(R.mipmap.zan_like_red);
            tvLike.setTextColor(Color.parseColor("#FF3E35"));
        } else {
            ivLike.setImageResource(R.mipmap.zan_like_gray);
            ivLikeCircle.setImageResource(R.mipmap.zan_like_gray);
            tvLike.setTextColor(Color.parseColor("#797E8B"));
        }

    }

    private void showAttentionStatus() {
        StringUtil.setAttentionStatus(context, llAttention, ivAttention, tvAdd, newsInfo.followType);
    }

    public Boolean getllAttentionVisible() {
        if (llAttention != null) {
            return llAttention.getVisibility() == View.VISIBLE;
        } else {
            return false;
        }
    }

    public Boolean getllMoreVisible() {
        if (ivGengduo != null) {
            return ivGengduo.getVisibility() == View.VISIBLE;
        } else {
            return false;
        }
    }

    @Override
    public void onClick(View v) {
        if (newsInfo == null) {
            return;
        }
        switch (v.getId()) {
            case R.id.tv_media_name:
            case R.id.tv_media_position:
            case R.id.iv_media:
            case R.id.lin_author:
                if (StringUtil.canJumpPersonal(newsInfo)) {
                    TransitIntent.intentPersonalActivity(newsInfo.isBlack,newsInfo.getPgcId(), newsInfo.getMediaId(), newsInfo.getMediaType());
                }
                break;
            case R.id.lins_attention:
                if (UserData.getNowToken() != null) {
                    business.attention(newsInfo.getMediaId(), newsInfo.getPgcId(), newsInfo.followType, newsInfo.getMediaType(), position,
                            this);
                } else {
                    TransitIntent.intentLoginActivity(context, null);
                }
                break;
            case R.id.ll_like:
                if (AppUtils.isFastClickNoToast()) {
                    sendLike();
                }
                break;
            case R.id.iv_like_circle:
                if (AppUtils.isFastClickNoToast()) {
                    if (likeAnimationListener != null) {
                        likeAnimationListener.clickLike();
                    }
                    sendLike();
                }
                break;
            case R.id.ll_comment:
            case R.id.iv_comment_circle:
                sendCommend();
                break;
            case R.id.ll_share:
            case R.id.iv_share_circle:
                if (judgeAuditStatus("share")) {
                    if (moreShareDialog == null) {
                        moreShareDialog = new MoreShareDialog(context, R.style.dialog_style);
                    }
                    moreShareDialog.setOnlyTop(true);
                    moreShareDialog.setShareContent(newsInfo, business);
                    moreShareDialog.show();
                }
                break;
            case R.id.iv_gengduo:
                shareDialog();
                break;
            case R.id.ll_delete:
                if (UserData.getNowToken() != null) {
                    sendDelete();
                } else {
                    TransitIntent.intentLoginActivity(context, null);
                }
                break;
            case R.id.lin_circle:
                if (isCircle()) {
                    TransitIntent.intentCircleDetailActivtiy(newsInfo.getLikeCircle().getId());
                }
                break;
            case R.id.iv_like_icon:
                if (isCircle()) {
                    BaseSearchBean.RelatedCircleBean likeCircle = newsInfo.getLikeCircle();
                    business.collect(likeCircle.getId(), Constants.TYPE_CIRCLE, newsInfo.isLike == 0 ? 1 : 0, new CollectListener() {
                        @Override
                        public void collectSuccess(int type) {
                            EventBus.getDefault().post(new LikeCircleEvent(likeCircle.getId(), type));
                        }
                    }, newsInfo.getMediaId(), newsInfo.getMediaType(), newsInfo.getPgcId());
                }
                break;
            default:
                break;
        }
    }

    private Boolean judgeAuditStatus(String actionType) {
        if (newsInfo == null) {
            return false;
        }
//        除了小视频，其他类型，草稿过滤掉，不展示--勇哥
        if (StringUtil.isUser(newsInfo)) {
            String auditStatus = StringUtil.setStrText(newsInfo.getAuditStatus());
            String isMod = newsInfo.getIsMod() == null ? "0" : newsInfo.getIsMod();
            if (auditStatus.equals(Constants.AuditStatus_WAIT) && "0".equals(isMod)) {
                switch (actionType) {
                    case "share":
                        ToastUtil.showShort("信息待审核，无法分享");
                        break;
                    case "like":
                        ToastUtil.showShort("信息待审核，无法点赞");
                        break;
                    case "comment":
                        ToastUtil.showShort("信息待审核，无法评论");
                        break;
                }
                return false;
            } else if (auditStatus.equals(Constants.AuditStatus_NOPASS) && "0".equals(isMod)) {
                switch (actionType) {
                    case "share":
                        ToastUtil.showShort("信息未通过审核，无法分享");
                        break;
                    case "like":
                        ToastUtil.showShort("信息未通过审核，无法点赞");
                        break;
                    case "comment":
                        ToastUtil.showShort("信息未通过审核，无法评论");
                        break;
                }
                return false;
            } else if (auditStatus.equals(Constants.AuditStatus_EDIT)) {
                return false;
            } else {
                return true;
            }
        } else {
            return true;
        }
    }

    /**
     * 因为是连续点赞，所以不需要判断点赞状态展示动画
     */
    private void sendLike() {
        if (judgeAuditStatus("like")) {
            ivLike.setComposition(LottieComposition.Factory.fromFileSync(context, "middle_like.json"));
            ivLike.playAnimation();
            LikeRequestBean likeOrCommentBean = LikeRequestBean.getInstance();
            likeOrCommentBean.setType(1);
            likeOrCommentBean.setContentType(newsInfo.getContentType());
            likeOrCommentBean.setRelationId(newsInfo.getId());
            likeOrCommentBean.setPosition(position);
            likeOrCommentBean.setChannel_id(newsInfo.getChannel());
            likeOrCommentBean.setChannel_name(newsInfo.getChannelTitle());
            likeOrCommentBean.setCategory(newsInfo.getCategory());
            likeOrCommentBean.setLikeType("icon");
            likeOrCommentBean.setSensorType(newsInfo.getSensorType());
            likeOrCommentBean.setRelatedMediaId(newsInfo.getMediaId());
            likeOrCommentBean.setRelatedMediaType(newsInfo.getMediaType());
            likeOrCommentBean.setRelatedPgcId(newsInfo.getPgcId());
            likeOrCommentBean.setContentTitle(newsInfo.getTitle());
            likeOrCommentBean.setPublishTime(Long.parseLong(newsInfo.getCreateTimeStamp()));
            likeOrCommentBean.setMediaId(newsInfo.getMediaId());
            likeOrCommentBean.setMediaType(newsInfo.getMediaType());
            likeOrCommentBean.setPgcId(newsInfo.getPgcId());
            likeOrCommentBean.setMediaNam(newsInfo.getMediaName());
            business.like(likeOrCommentBean, this);
        }
    }

    private void sendCommend() {
        if (judgeAuditStatus("comment")) {
            if (adapter != null && adapter.isCommentWhere()) {
                business.dynamicDetail(newsInfo);
                return;
            }
            if (UserData.getNowToken() != null) {
                EditTextDialog editTextDialog = EditTextDialog.getEditTextDialogInstance().initView(context, llComment, business, newsInfo);
                editTextDialog.setCommentSuccessListener((dataBean, isHasChild, text, position) -> {
                    newsInfo.setCommentCount((Integer.parseInt(newsInfo.getCommentCount()) + 1) + "");
                    updateCommentView();
                });
                editTextDialog.showDialog();
            } else {
                TransitIntent.intentLoginActivity(context, null);
            }
        }
    }

    private void shareDialog() {
        if (newsInfo == null) {
            return;
        }
        if (moreShareDialog == null) {
            moreShareDialog = new MoreShareDialog(context, R.style.dialog_style);
        }
        List<String> mShareList = new ArrayList<>();

        String auditStatus = StringUtil.setStrText(newsInfo.getAuditStatus());
        String isMod = newsInfo.getIsMod() == null ? "0" : newsInfo.getIsMod();
        if (StringUtil.isUser(newsInfo)) {
            if ((auditStatus.equals(Constants.AuditStatus_WAIT) && "0".equals(isMod)) ||
                    (auditStatus.equals(Constants.AuditStatus_NOPASS) && "0".equals(isMod))) {
                moreShareDialog.setOnlyBottom(true);
            } else {
                mShareList.add(MoreShareDialog.COLLECT);
                mShareList.add(MoreShareDialog.COMMENT);
                if (!(newsInfo.getUpSwitch() != null && newsInfo.getUpSwitch().equals("0"))) {
                    mShareList.add(MoreShareDialog.LIKE);
                }

                moreShareDialog.setOnlyTop(false);
            }
            mShareList.add(MoreShareDialog.DELETE);
        } else {
            mShareList.add(MoreShareDialog.COLLECT);
            mShareList.add(MoreShareDialog.COMMENT);
            if (!(newsInfo.getUpSwitch() != null && newsInfo.getUpSwitch().equals("0"))) {
                mShareList.add(MoreShareDialog.LIKE);
            }

            moreShareDialog.setOnlyTop(false);
            mShareList.add(MoreShareDialog.REPORT);
        }

        moreShareDialog.setShareVisible(mShareList);
        moreShareDialog.setShareContent(newsInfo, business);
        moreShareDialog.setShareClickListener(new MoreShareDialog.ShareClickListener() {
            @Override
            public void shareClick(String shareWay) {
                switch (shareWay) {
                    case MoreShareDialog.COLLECT:
                        business.collect(StringUtil.setStrText(newsInfo.getId()), newsInfo.getContentType(), newsInfo.isCollect ? 0 : 1,
                                new CollectListener() {
                                    @Override
                                    public void collectSuccess(int type) {
//                                        SensorsShareBean shareBean = SensorsUtils.getFavoriteBean(String.valueOf(type), Long.parseLong(newsInfo.getCreateTimeStamp()), newsInfo.getId(), newsInfo.getTitle(), newsInfo.getContentType(), newsInfo.getChannel(), newsInfo.getChannelTitle(), newsInfo.getCategory(), newsInfo.getMediaId(), newsInfo.getPgcId(), newsInfo.getMediaType(), newsInfo.getMediaName());
//                                        SensorsUtils.favorite(shareBean);
                                        newsInfo.isCollect = type != 0;
                                        moreShareDialog.setShareContent(newsInfo, business);
                                    }
                                }, newsInfo.getMediaId(), newsInfo.getMediaType(), newsInfo.getPgcId());
                        break;
                    case MoreShareDialog.COMMENT:
                        new Handler().postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                sendCommend();
                            }
                        }, 100);
                        break;
                    case MoreShareDialog.LIKE:
                        sendLike();
                        break;
                    case MoreShareDialog.DELETE:
                        sendDelete();
                        break;
                }
            }
        });
        moreShareDialog.setShareContent(newsInfo, business);
        moreShareDialog.show();

//        SensorsShareBean shareBean = SensorsUtils.getShareBean(StringUtil.setStrText(newsInfo.getId()), StringUtil.setStrText(newsInfo.getTitle()), newsInfo.getContentType(), newsInfo.getChannel(), newsInfo.getTags());
//        SensorsUtils.shareClick(shareBean);
    }

    private void sendDelete() {
        new CommonDialog.Builder(context)
                .setTitle("是否删除内容")
                .setLeftBtnText("我再想想")
                .setRightBtnText("确定")
                .setPositiveClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (StringUtil.setStrText(newsInfo.getContentType()).equals(Constants.TYPE_FREASH)) {
                            RetrofitUtils.getBaseAppInstance().deleteUgc(StringUtil.setIntText(newsInfo.getId())).subscribe(new RxSubscriberCallBack<BaseResponse>(null) {

                                @Override
                                public void onFailed(String message) {

                                }

                                @Override
                                public void onSuccess(BaseResponse baseResponse) {
                                    adapter.remove(position);
                                }
                            });
                        } else {
                            RetrofitUtils.getBaseAppInstance().deleteVideo(StringUtil.setStrText(newsInfo.getAuditStatus()), newsInfo.getId(), StringUtil.setStrText(newsInfo.getIsMod())).subscribe(new RxSubscriberCallBack<BaseResponse>(null) {
                                @Override
                                public void onFailed(String message) {

                                }

                                @Override
                                public void onSuccess(BaseResponse mResponse) {
                                    adapter.remove(position);
                                }
                            });
                        }

                    }
                })
                .builder().show();
    }


    @Override
    public void like(int type, int position) {
        if (type == 1) {
            newsInfo.isUp = true;
            newsInfo.setUpCount(Integer.parseInt(newsInfo.getUpCount()) + 1 + "");
        } else {
            newsInfo.isUp = false;
            newsInfo.setUpCount(Integer.parseInt(newsInfo.getUpCount()) - 1 + "");
        }
        if (!ivLike.isAnimating()) {
            updateLikeView();
        }
        if (moreShareDialog != null) {
            moreShareDialog.setShareContent(newsInfo, business);
        }
        if (actionListener instanceof LikeListener) {
            ((LikeListener) actionListener).like(type, position);
        }
    }

    @Override
    public void deleteTopics(int position) {
        if (adapter != null) {
            adapter.remove(position);
        }
    }

    @Override
    public void attention(int position, String type) {
        newsInfo.followType = type;
        adapter.notify(position);
//        showAttentionStatus();
    }

    public void updateCommentView() {
        if (bottomView == null) {
            return;
        }
        if (!TextUtils.isEmpty(newsInfo.getCommentCount())) {
            if ("0".equals(newsInfo.getCommentCount())) {
                tvComment.setText("评论");
            } else {
                tvComment.setText(newsInfo.getCommentCount());
            }
        } else {
            tvComment.setText("评论");
        }
    }

    public void setData(List<Object> payloads) {
        if (newsInfo != null && newsInfo.getLikeCircle() != null) {
            Bundle bundle = (Bundle) payloads.get(0);
            if (bundle != null && bundle.containsKey("like_circle")) {
                int isLike = bundle.getInt("like_circle", 1);
                newsInfo.isLike = isLike;
                if (isLike != 0) {
                    ivLikeIcon.setImageResource(R.mipmap.icon_circle_like);
                } else {
                    ivLikeIcon.setImageResource(R.mipmap.icon_circle_unlike);
                }
            }
        }
    }

    public interface LikeAnimationListener {
        void clickLike();
    }

    private LikeAnimationListener likeAnimationListener;

    public void setLikeAnimationListener(LikeAnimationListener likeAnimationListener) {
        this.likeAnimationListener = likeAnimationListener;
    }
}
