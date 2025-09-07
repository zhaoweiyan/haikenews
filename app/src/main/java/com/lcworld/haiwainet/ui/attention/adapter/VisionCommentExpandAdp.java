package com.lcworld.haiwainet.ui.attention.adapter;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.aliyun.svideo.base.widget.beauty.seekbar.IndicatorUtils;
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
import com.lcworld.haiwainet.framework.util.ScreenUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.framework.widget.CircleImageView;
import com.lcworld.haiwainet.ui.comment.CExpandableListView;
import com.lcworld.haiwainet.ui.haike.view.EditTextDialog;
import com.lcworld.haiwainet.ui.home.bean.CommentListBean;
import com.lcworld.haiwainet.ui.htmltext.HtmlTextView;
import com.lcworld.haiwainet.ui.huodong.widget.CommonDialog;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.nearby.listener.CommentListener;
import com.lcworld.haiwainet.ui.nearby.listener.LikeListener;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import butterknife.BindView;
import butterknife.ButterKnife;


/**
 * Desc: 评论与回复列表的适配器
 */

public class VisionCommentExpandAdp extends BaseExpandableListAdapter {

    private Boolean isPopuWindow;
    private View mView;
    private List<CommentListBean.DataBean> answerList;
    private Activity activity;
    private EditTextDialog mEditTextDialog;
    private int tvGroupWidth;
    private int tvChildWidth;
    private Map<String, Integer> mPositionsAndStates;
    private String contentType;
    private ContentServiceBusiness business;
    private BaseSearchBean baseSearchBean;
    private TextView tvComment;
    private TextView tvCommentNum;
    private LinearLayout llCommentTitle;
    private LinearLayout llNoComment;
    private CExpandableListView celComment;
    private boolean isHideEditTextDialog;
    private int distance;
    private boolean isTextNumeVisible = false;

    public VisionCommentExpandAdp(Activity activity, ContentServiceBusiness business, View mView, EditTextDialog editTextDialog, String typeArticle) {
        this.activity = activity;
        this.business = business;
        this.mView = mView;
        this.mEditTextDialog = editTextDialog;
    }

    public VisionCommentExpandAdp(Activity activity, CExpandableListView celComment, LinearLayout llCommentTitle, LinearLayout llNoComment, TextView tvComment, TextView tvCommentNum, ContentServiceBusiness business, View mView, EditTextDialog editTextDialog, String contentType) {
        mPositionsAndStates = new HashMap<>();
        this.activity = activity;
        this.celComment = celComment;
        this.llCommentTitle = llCommentTitle;
        this.llNoComment = llNoComment;
        this.tvComment = tvComment;
        this.mView = mView;
        this.tvCommentNum = tvCommentNum;
        this.business = business;
        this.mEditTextDialog = editTextDialog;
        this.isPopuWindow = false;
        this.contentType = contentType;
        distance = IndicatorUtils.dp2px(activity, 3);
    }

    public VisionCommentExpandAdp(Activity activity, CExpandableListView celComment, LinearLayout llCommentTitle, LinearLayout llNoComment, TextView tvComment,
                                  TextView tvCommentNum, ContentServiceBusiness business, View mView, EditTextDialog editTextDialog, String contentType, Boolean isPopuWindow) {
        mPositionsAndStates = new HashMap<>();
        this.activity = activity;
        this.celComment = celComment;
        this.llCommentTitle = llCommentTitle;
        this.llNoComment = llNoComment;
        this.tvComment = tvComment;
        this.mView = mView;
        this.tvCommentNum = tvCommentNum;
        this.business = business;
        this.mEditTextDialog = editTextDialog;
        this.isPopuWindow = isPopuWindow;
        this.contentType = contentType;
        distance = IndicatorUtils.dp2px(activity, 3);
    }

    public void setBaseSearchBean(BaseSearchBean baseSearchBean) {
        this.baseSearchBean = baseSearchBean;
    }

    @Override
    public int getGroupCount() {
        return answerList != null ? answerList.size() : 0;
    }

    public void setDataList(List<CommentListBean.DataBean> answerList) {
        this.answerList = answerList;
        notifyDataSetChanged();
    }

    public void delete(int position) {
        answerList.remove(position);
        notifyDataSetChanged();
    }

    public void update(int position, CExpandableListView celComment, int comments, int likes, boolean commented, boolean liked) {
        celComment.expandGroup(position);
        notifyDataSetChanged();
    }

    @Override
    public int getChildrenCount(int i) {
        if (answerList == null || answerList.get(i) == null || answerList.get(i).getReplyList() == null) {
            return 0;
        } else {
            return answerList.get(i).getReplyList().size() > 3 ? 3 : answerList.get(i).getReplyList().size();
        }
    }

    @Override
    public Object getGroup(int i) {
        return answerList.get(i);
    }

    @Override
    public Object getChild(int i, int i1) {
        return answerList.get(i).getReplyList().get(i1);
    }

    @Override
    public long getGroupId(int groupPosition) {
        return groupPosition;
    }

    @Override
    public long getChildId(int groupPosition, int childPosition) {
        return getCombinedChildId(groupPosition, childPosition);
    }

    @Override
    public boolean hasStableIds() {
        return true;
    }


    @Override
    public View getGroupView(final int groupPosition, boolean isExpand, View convertView, ViewGroup viewGroup) {
        final GroupHolder groupHolder;

        if (convertView == null) {
            convertView = LayoutInflater.from(activity).inflate(R.layout.item_details_comment, viewGroup, false);
            groupHolder = new GroupHolder(convertView);
            convertView.setTag(groupHolder);
        } else {
            groupHolder = (GroupHolder) convertView.getTag();
        }

        if (answerList == null || answerList.size() <= 0 || answerList.get(0) == null)
            return convertView;
        /**
         * 因为点赞动画的图标占40dp的位置，导致头像的32dp，上面多4dp，下面多4dp，所以，上间距得减去4dp
         *   子回复 头像20dp，点赞图标36dp，所以上下多出8dp
         */
        RelativeLayout.LayoutParams headerLp = (RelativeLayout.LayoutParams) groupHolder.llHeader.getLayoutParams();
        RelativeLayout.LayoutParams bottomLp = (RelativeLayout.LayoutParams) groupHolder.linBottom.getLayoutParams();
        if (groupPosition == 0) {
            headerLp.topMargin = ScreenUtil.dip2px(activity, 8);
        } else {
            headerLp.topMargin = ScreenUtil.dip2px(activity, 16);
        }

        if (getChildrenCount(groupPosition) <= 0) {
            bottomLp.bottomMargin = 0;
        } else {
            bottomLp.bottomMargin = ScreenUtil.dip2px(activity, 8);
        }
        groupHolder.llHeader.setLayoutParams(headerLp);
        groupHolder.linBottom.setLayoutParams(bottomLp);
        String content = answerList.get(groupPosition).getContent();
        String country = answerList.get(groupPosition).getCountry();
        String time = DateUtil.getDateFormat(answerList.get(groupPosition).getCreateTimeStamp());
        String countryName = answerList.get(groupPosition).getCountryName();
        if (TextUtils.isEmpty(countryName)) {
            if (TextUtils.isEmpty(country)) {
                country = "";
            } else {
                country = country + "  ·  ";
            }
        } else {
            country = countryName + "  ·  ";
        }
        if (TextUtils.isEmpty(time)) {
            time = "";
        } else {
            time = time + "   ";
        }
        groupHolder.tvCountryTime.setText(AppUtils.strFormat(activity, R.string.country_time, country, time));
        String isSelected = answerList.get(groupPosition).getIsSelected();
        String isAuthor = answerList.get(groupPosition).getIsAuthor();
        String mediaType = answerList.get(groupPosition).getMediaType();
        int mediaIsIdentification = answerList.get(groupPosition).getMediaIsIdentification();
        if (!TextUtils.isEmpty(mediaType) && mediaType.equals("pgc") && mediaIsIdentification == 1) {
            groupHolder.ivVip.setVisibility(View.VISIBLE);
        } else {
            groupHolder.ivVip.setVisibility(View.INVISIBLE);
        }
        String mediaName = answerList.get(groupPosition).getMediaName();
        if (!TextUtils.isEmpty(mediaName)) {
            //名称太长显示不出来标签
            if (mediaName.length() > 14) {
                mediaName = mediaName.substring(0, 14) + "...";
            }
            String authortag = StringUtil.getAuthorTag(isAuthor);
            String selectTag = StringUtil.getSelectedTag(isSelected);
            String flashTag = StringUtil.getFlashTag(answerList.get(groupPosition).getCommentOptions());

            mediaName = mediaName + "   " + authortag + selectTag + flashTag;
            groupHolder.tvNickname.setHtml(mediaName, "");
        }
        StringUtil.setTypeFaceBold(groupHolder.tvNickname, activity);
        if (answerList.get(groupPosition).getUpCount() == 0) {
            groupHolder.tvPraiseNum.setText("点赞");
        } else {
            groupHolder.tvPraiseNum.setText(String.valueOf(answerList.get(groupPosition).getUpCount()));
        }
        setPraiseType(answerList.get(groupPosition), groupHolder.imgPraise, groupHolder.tvPraiseNum);

        GlideUtil.showHkImage(answerList.get(groupPosition).getMediaIcon(), groupHolder.civHeader);

        if (tvGroupWidth == 0) {
            groupHolder.tvContent.post(new Runnable() {
                @Override
                public void run() {
                    tvGroupWidth = groupHolder.tvContent.getWidth();
                }
            });
        }
        groupHolder.tvContent.setTag(answerList.get(groupPosition).getId());
        groupHolder.tvContent.setExpandListener(new HtmlTextView.OnExpandListener() {
            @Override
            public void onExpand(HtmlTextView view) {
                Object obj = view.getTag();
                if (obj != null && obj instanceof String) {
                    mPositionsAndStates.put((String) obj, view.getExpandState());
                }
            }

            @Override
            public void onShrink(HtmlTextView view) {
                Object obj = view.getTag();
                if (obj != null && obj instanceof String) {
                    mPositionsAndStates.put((String) obj, view.getExpandState());
                }
            }
        });
        groupHolder.imgPraise.addAnimatorListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationStart(Animator animation) {
            }

            @Override
            public void onAnimationEnd(Animator animation) {
                int position = groupPosition;
                if (position >= answerList.size()) {
                    position = answerList.size() - 1;
                }
                setPraiseType(answerList.get(position), groupHolder.imgPraise, groupHolder.tvPraiseNum);
            }
        });
        groupHolder.llPraise.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (answerList.get(groupPosition).isNoClick()) {
                    ToastUtil.showShort("评论成功，等待审核中");
                } else {
                    if (AppUtils.isFastClickNoToast()) {
                        getLike(answerList.get(groupPosition), null, groupHolder.imgPraise, groupHolder.tvPraiseNum, groupPosition, -1);
                    }
                }
            }
        });
        boolean author = StringUtil.isAuthor(answerList.get(groupPosition).getMediaType(), answerList.get(groupPosition).getMediaId(), answerList.get(groupPosition).getPgcId());
        if (author) {
            groupHolder.tvDelete.setText("删除");
        } else {
            groupHolder.tvDelete.setText("举报");
        }
        groupHolder.civHeader.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                TransitIntent.intentPersonalActivity(false, answerList.get(groupPosition).getPgcId(), answerList.get(groupPosition).getMediaId(), answerList.get(groupPosition).getMediaType());
            }
        });
        groupHolder.tvNickname.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                TransitIntent.intentPersonalActivity(false, answerList.get(groupPosition).getPgcId(), answerList.get(groupPosition).getMediaId(), answerList.get(groupPosition).getMediaType());
            }
        });
        groupHolder.tvDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (UserData.getNowToken() == null) {
                    TransitIntent.intentLoginActivity(activity, contentType);
                } else if (author) {
                    new CommonDialog.Builder(activity)
                            .setTitle("删除评论后将无法恢复，是否继续？")
                            .setLeftBtnText("确认")
                            .setRightBtnText("取消")
                            .setNegativeClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    deleteComment(answerList.get(groupPosition).getId(), groupPosition, 0, false);
                                }
                            })
                            .builder().show();

                } else {
                    reportComment(Constants.TYPE_COMMENT, answerList.get(groupPosition).getId(), answerList.get(groupPosition).getMediaId(), answerList.get(groupPosition).getPgcId(), answerList.get(groupPosition).getMediaType());
                }
            }
        });
        groupHolder.relComment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!answerList.get(groupPosition).isNoClick()) {
                    TransitIntent.intentMoreCommentActivity(intentBundle(answerList.get(groupPosition).getId(), answerList.get(groupPosition).getRelatedId(), groupPosition, Constants.TYPE_COMMENT));
                } else if (UserData.getNowToken() == null) {
                    TransitIntent.intentLoginActivity(activity, contentType);
                } else {
                    ToastUtil.showShort("评论成功，等待审核中");
                }
            }
        });
        groupHolder.tvContent.setOnIntentClickListener(new HtmlTextView.OnIntentClickListener() {
            @Override
            public void intent() {
                if (answerList.get(groupPosition).isNoClick()) {
                    ToastUtil.showShort("评论成功，等待审核中");
                } else if (UserData.getNowToken() == null) {
                    TransitIntent.intentLoginActivity(activity, contentType);
                } else {
                    if (mEditTextDialog != null) {
                        mEditTextDialog.initView(activity, mView, null, null, isPopuWindow);
                        EditTextDialog.setPosition(groupPosition);
                        EditTextDialog.setIsHasChild(true);
                        mEditTextDialog.setHint(answerList.get(groupPosition).getMediaName());
                        EditTextDialog.setReplyObject(null);
                        mEditTextDialog.isShowFlash(false);
                        mEditTextDialog.showDialog();
                    }

                }

            }

            @Override
            public void intentPersonalDetails() {

            }
        });
        if (!TextUtils.isEmpty(content)) {
            Integer state = mPositionsAndStates.get(answerList.get(groupPosition).getId());
            groupHolder.tvContent.updateForRecyclerView(content, "", tvGroupWidth, state == null ? 0 : state);
        }
        StringUtil.setTypeFaceBold(groupHolder.tvReply, activity);
        groupHolder.tvReply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (answerList.get(groupPosition).isNoClick()) {
                    ToastUtil.showShort("审核中");
                } else if (UserData.getNowToken() == null) {
                    TransitIntent.intentLoginActivity(activity, contentType);
                } else {
                    if (mEditTextDialog != null) {
                        mEditTextDialog.initView(activity, mView, null, null, isPopuWindow);
                        EditTextDialog.setPosition(groupPosition);
                        EditTextDialog.setIsHasChild(true);
                        mEditTextDialog.setHint(answerList.get(groupPosition).getMediaName());
                        EditTextDialog.setReplyObject(null);
                        EditTextDialog.setReplyComment(answerList.get(groupPosition));
                        mEditTextDialog.isShowFlash(false);
                        mEditTextDialog.showDialog();
                    }
                }
            }
        });
        return convertView;
    }

    @Override
    public View getChildView(final int groupPosition, int childPosition, boolean b, View convertView, ViewGroup viewGroup) {
        final ChildHolder childHolder;
        if (convertView == null) {
            convertView = LayoutInflater.from(activity).inflate(R.layout.item_details_reply_comment, viewGroup, false);
            childHolder = new ChildHolder(convertView);
            convertView.setTag(childHolder);
        } else {
            childHolder = (ChildHolder) convertView.getTag();
        }
        /**
         *   因为点赞动画的图标占40dp的位置，导致头像的32dp，上面多4dp，下面多4dp，所以，上间距得减去4dp
         *    子回复 头像20dp，点赞图标36dp，所以上下多出8dp
         */
        if (answerList == null || answerList.size() <= 0 || answerList.get(0) == null)
            return convertView;

        RelativeLayout.LayoutParams topLp = (RelativeLayout.LayoutParams) childHolder.llTop.getLayoutParams();
        RelativeLayout.LayoutParams bottomLp = (RelativeLayout.LayoutParams) childHolder.llBottom.getLayoutParams();
        if (childPosition == 0) {
            topLp.topMargin = 0;
        } else {
            topLp.topMargin = ScreenUtil.dip2px(activity, 8);
        }
        childHolder.llTop.setLayoutParams(topLp);
        List<CommentListBean.DataBean.ReplyListBean> replyList = answerList.get(groupPosition).getReplyList();
        CommentListBean.DataBean.ReplyListBean replyListBean = replyList.get(childPosition);
        String user = replyListBean.getToMediaName();
        String content = null;
        String country = replyListBean.getCountry();
        String time = DateUtil.getDateFormat(replyListBean.getCreateTimeStamp());
        GlideUtil.showHkImage(replyListBean.getMediaIcon(), childHolder.civHeader);
        String countryName = replyList.get(childPosition).getCountryName();
        if (TextUtils.isEmpty(countryName)) {
            if (TextUtils.isEmpty(country)) {
                country = "";
            } else {
                country = country + "  ·  ";
            }
        } else {
            country = countryName + "  ·  ";
        }
        if (TextUtils.isEmpty(time)) {
            time = "";
        } else {
            time = time + "  ·  ";
        }
        childHolder.tvCountryTime.setText(AppUtils.strFormat(activity, R.string.country_time, country, time));
        int topComments = answerList.get(groupPosition).getCommentCount();
        if (topComments > 3) {
            if (childPosition == 2) {
                childHolder.tvCheckOutRemainingNum.setVisibility(View.VISIBLE);
                childHolder.tvCheckOutRemainingNum.setText("查看全部" + answerList.get(groupPosition).getCommentCount() + "条回复 >");
            } else {
                childHolder.tvCheckOutRemainingNum.setVisibility(View.GONE);
            }
        } else {
            childHolder.tvCheckOutRemainingNum.setVisibility(View.GONE);
        }
        if (replyListBean.getUpCount() == 0) {
            childHolder.tvPraiseNum.setText("点赞");
        } else {
            childHolder.tvPraiseNum.setText(String.valueOf(replyListBean.getUpCount()));
        }
        childHolder.civHeader.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (replyList.get(childPosition).isNoClick()) {
                    ToastUtil.showShort("评论成功，等待审核中");
                }
//                else if (UserData.getNowToken() == null) {
//                    TransitIntent.intentLoginActivity(activity,contentType);
//                }
                else {
                    TransitIntent.intentPersonalActivity(false, replyList.get(childPosition).getPgcId(), replyList.get(childPosition).getMediaId(), replyList.get(childPosition).getMediaType());
                }
            }
        });
        String isAuthor = replyListBean.getIsAuthor();
        String mediaType = replyListBean.getMediaType();
        String tag = StringUtil.getAuthorTag(isAuthor);
        int mediaIsIdentification = replyList.get(childPosition).getMediaIsIdentification();
        if (!TextUtils.isEmpty(mediaType) && mediaType.equals("pgc") && mediaIsIdentification == 1) {
            childHolder.ivVip.setVisibility(View.VISIBLE);
        } else {
            childHolder.ivVip.setVisibility(View.INVISIBLE);
        }
        String toMediaType = replyListBean.getToMediaType();
        String toMediaIsAuthor = replyListBean.getToMediaIsAuthor();
        int toMediaIsIdentification = replyList.get(childPosition).getToMediaIsIdentification();
        String toTag = StringUtil.getTag(toMediaIsAuthor, toMediaType, toMediaIsIdentification);
        if (!TextUtils.isEmpty(replyListBean.getReplyId())) {
            content = "回复&thinsp;<font color='#4A7EB0' size='24'>" + user + "</font>" + toTag + "&thinsp;:&thinsp;" + replyListBean.getContent();
        } else {
            content = replyListBean.getContent();
        }
        if (!TextUtils.isEmpty(content)) {
            Integer state = mPositionsAndStates.get(replyList.get(childPosition).getId());
            childHolder.tvContent.updateForRecyclerView(content, user, tvChildWidth, state == null ? 0 : state);
        }
        String mediaName = replyListBean.getMediaName();
        //名称太长会显示不出来标签
        if (mediaName.length() > 14) {
            mediaName = mediaName.substring(0, 14) + "...";
        }
        StringUtil.setTypeFaceBold(childHolder.tvNickname, activity);
        if (!TextUtils.isEmpty(mediaName)) {
            mediaName = mediaName + tag;
            childHolder.tvNickname.setHtml(mediaName, "");
        }
        childHolder.imgPraise.addAnimatorListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationStart(Animator animation) {
            }

            @Override
            public void onAnimationEnd(Animator animation) {
                setPraiseType(replyList.get(childPosition), childHolder.imgPraise, childHolder.tvPraiseNum);
            }
        });

        childHolder.llPraise.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (replyList.get(childPosition).isNoClick()) {
                    ToastUtil.showShort("评论成功，等待审核中");
                } else {
                    getLike(null, replyList.get(childPosition), childHolder.imgPraise, childHolder.tvPraiseNum, groupPosition, childPosition);
                }
            }
        });
        childHolder.tvCheckOutRemainingNum.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                TransitIntent.intentMoreCommentActivity(intentBundle(answerList.get(groupPosition).getId(), answerList.get(groupPosition).getRelatedId(), groupPosition, Constants.TYPE_COMMENT));
            }
        });
        StringUtil.setTypeFaceBold(childHolder.tvReply, activity);
        childHolder.tvReply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (replyList.get(childPosition).isNoClick()) {
                    ToastUtil.showShort("评论成功，等待审核中");
                } else if (UserData.getNowToken() == null) {
                    TransitIntent.intentLoginActivity(activity, contentType);
                } else {
                    if (mEditTextDialog != null) {
                        mEditTextDialog.initView(activity, mView, null, null, isPopuWindow);
                        EditTextDialog.setPosition(groupPosition);
                        EditTextDialog.setIsHasChild(true);
                        EditTextDialog.setReplyObject(replyList.get(childPosition));
                        mEditTextDialog.setHint(replyList.get(childPosition).getMediaName());
                        mEditTextDialog.isShowFlash(false);
                        mEditTextDialog.showDialog();
                    }

                }
            }
        });
        boolean author = StringUtil.isAuthor(replyListBean.getMediaType(), replyListBean.getMediaId(), replyListBean.getPgcId());
        if (author) {
            childHolder.tvDelete.setText("删除");

        } else {
            childHolder.tvDelete.setText("举报");
        }
        setPraiseType(replyList.get(childPosition), childHolder.imgPraise, childHolder.tvPraiseNum);
        childHolder.tvDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (UserData.getNowToken() == null) {
                    TransitIntent.intentLoginActivity(activity, contentType);
                } else if (author) {
                    new CommonDialog.Builder(activity)
                            .setTitle("删除评论后将无法恢复，是否继续？")
                            .setLeftBtnText("确认")
                            .setRightBtnText("取消")
                            .setNegativeClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    deleteComment(replyListBean.getId(), groupPosition, childPosition, true);
                                }
                            })
                            .builder().show();
                } else {
                    reportComment(Constants.TYPE_REPLY, replyListBean.getId(), replyListBean.getMediaId(), replyListBean.getPgcId(), replyListBean.getMediaType());
                }
            }
        });
        if (tvChildWidth == 0) {
            childHolder.tvContent.post(new Runnable() {
                @Override
                public void run() {
                    tvChildWidth = childHolder.tvContent.getWidth();
                }
            });
        }
        childHolder.tvContent.setTag(replyList.get(childPosition).getId());

        childHolder.tvContent.setExpandListener(new HtmlTextView.OnExpandListener() {
            @Override
            public void onExpand(HtmlTextView view) {
                Object obj = view.getTag();
                if (obj != null && obj instanceof String) {
                    mPositionsAndStates.put((String) obj, view.getExpandState());
                }
            }

            @Override
            public void onShrink(HtmlTextView view) {
                Object obj = view.getTag();
                if (obj != null && obj instanceof String) {
                    mPositionsAndStates.put((String) obj, view.getExpandState());
                }
            }
        });
        childHolder.tvContent.setOnIntentClickListener(new HtmlTextView.OnIntentClickListener() {
            @Override
            public void intentPersonalDetails() {
                isHideEditTextDialog = true;
//                InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService(Context.INPUT_METHOD_SERVICE);
//                inputMethodManager.hideSoftInputFromWindow(childHolder.tvContent.getWindowToken(), 0);

                String toMediaType = replyList.get(childPosition).getToMediaType();
                int toMediaIsIdentification = replyList.get(childPosition).getToMediaIsIdentification();
                if ((toMediaType.equals("pgc") && toMediaIsIdentification == 1) || toMediaType.equals("ugc")) {
                    String toMediaId = replyList.get(childPosition).getToMediaId();
                    String toPgcId = replyList.get(childPosition).getToPgcId();
                    //付轩说评论回复的pgc不需要判断认证，肯定是认证过的 有赵利冲 刘永祥
                    TransitIntent.intentPersonalActivity(false, toPgcId, toMediaId, toMediaType);
                }

            }

            @Override
            public void intent() {
                if (isHideEditTextDialog) {
                    isHideEditTextDialog = false;
                    return;
                }
                if (replyList.get(childPosition).isNoClick()) {
                    ToastUtil.showShort("评论成功，等待审核中");
                } else if (UserData.getNowToken() == null) {
                    TransitIntent.intentLoginActivity(activity, contentType);
                } else {
                    if (mEditTextDialog != null) {
                        mEditTextDialog.initView(activity, mView, null, null, isPopuWindow);
                        EditTextDialog.setPosition(groupPosition);
                        EditTextDialog.setIsHasChild(false);
                        EditTextDialog.setReplyObject(replyList.get(childPosition));
                        mEditTextDialog.setHint(replyList.get(childPosition).getMediaName());
                        mEditTextDialog.isShowFlash(false);
                        mEditTextDialog.showDialog();
                    }
                }
            }


        });
        return convertView;
    }

    @Override
    public boolean isChildSelectable(int i, int i1) {
        return true;
    }

    public void setTextNumVisible(boolean isTextNumeVisible) {
        this.isTextNumeVisible = isTextNumeVisible;
    }

    class GroupHolder {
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
        @BindView(R.id.lin_bottom)
        LinearLayout linBottom;
        @BindView(R.id.ll_praise)
        LinearLayout llPraise;
        @BindView(R.id.ll_header)
        RelativeLayout llHeader;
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

        GroupHolder(View view) {
            ButterKnife.bind(this, view);
        }
    }


    class ChildHolder {
        @BindView(R.id.civ_header)
        CircleImageView civHeader;
        @BindView(R.id.iv_vip)
        ImageView ivVip;
        @BindView(R.id.rel_header)
        RelativeLayout relHeader;
        @BindView(R.id.tv_nickname)
        HtmlTextView tvNickname;
        @BindView(R.id.img_praise)
        LottieAnimationView imgPraise;
        @BindView(R.id.tv_praise_num)
        TextView tvPraiseNum;
        @BindView(R.id.ll_praise)
        LinearLayout llPraise;
        @BindView(R.id.ll_top)
        RelativeLayout llTop;
        @BindView(R.id.tv_content)
        HtmlTextView tvContent;
        @BindView(R.id.tv_country_time)
        TextView tvCountryTime;
        @BindView(R.id.tv_reply)
        TextView tvReply;
        @BindView(R.id.tv_delete)
        TextView tvDelete;
        @BindView(R.id.ll_bottom)
        LinearLayout llBottom;
        @BindView(R.id.tv_check_out_remaining_num)
        TextView tvCheckOutRemainingNum;
        @BindView(R.id.rel_child_comment)
        RelativeLayout relChildComment;

        ChildHolder(View view) {
            ButterKnife.bind(this, view);
        }
    }

    /**
     * func:评论成功后插入一条数据
     *
     * @param answerListBean 新的评论数据
     * @param celComment
     */
    public void addTheCommentData(CommentListBean.DataBean answerListBean, CExpandableListView celComment) {
        if (answerListBean != null) {
            answerList.add(0, answerListBean);
            for (int i = 0; i < answerList.size(); i++) {
                celComment.expandGroup(i);
            }
            notifyDataSetChanged();
        } else {
            throw new IllegalArgumentException("评论数据为空!");
        }

    }

    /**
     * func:回复成功后插入一条数据
     *
     * @param replyListBean 新的回复数据
     */
    public void addTheReplyData(CommentListBean.DataBean.ReplyListBean replyListBean, int groupPosition) {
        if (replyListBean != null) {
            if (answerList.get(groupPosition).getReplyList() != null) {
                answerList.get(groupPosition).getReplyList().add(0, replyListBean);
            } else {
                List<CommentListBean.DataBean.ReplyListBean> replyList = new ArrayList<>();
                replyList.add(0, replyListBean);
                answerList.get(groupPosition).setReplyList(replyList);
            }
            notifyDataSetChanged();
        } else {
            throw new IllegalArgumentException("回复数据为空!");
        }

    }


    public Bundle intentBundle(String parentId, String relatedId, int position, String commentContentType) {
        Bundle bundle = new Bundle();
        bundle.putString("contentType", contentType);
        bundle.putInt("position", position);
        bundle.putString("commentContentType", commentContentType);
        bundle.putString("parentId", parentId);
        bundle.putString("relatedId", relatedId);
        if (baseSearchBean != null) {
            String isAuthor = StringUtil.isUser(baseSearchBean) ? "1" : "0";
            bundle.putString("isAuthor", isAuthor);
            bundle.putString("address", baseSearchBean.getAddress());
            bundle.putString("relatedMediaId", baseSearchBean.getMediaId());
            bundle.putString("relatedMediaType", baseSearchBean.getMediaType());
            bundle.putString("relatedPgcId", baseSearchBean.getPgcId());
            if (baseSearchBean.getCover() != null && baseSearchBean.getCover().size() > 0) {
                bundle.putString("relatedCover", baseSearchBean.getCover().get(0));
            }
            bundle.putString("relatedTitle", baseSearchBean.getTitle());

            bundle.putString("relatedType", baseSearchBean.getContentType());
        }
        return bundle;
    }

    public void getLike(CommentListBean.DataBean dataBean, CommentListBean.DataBean.ReplyListBean replyListBean, LottieAnimationView ivFavorite, TextView textView, int groupPosition, int childPosition) {
        int up = 0;
        LikeRequestBean likeOrCommentBean = LikeRequestBean.getInstance();
        likeOrCommentBean.setChannel_id(baseSearchBean.getChannel());//新鲜事没有频道id
        likeOrCommentBean.setChannel_name(baseSearchBean.getChannelTitle());
        likeOrCommentBean.setCategory(baseSearchBean.getCategory()); //新鲜事没有关键词
        if (dataBean != null) {
            likeOrCommentBean.setContentType(Constants.TYPE_COMMENT);
            likeOrCommentBean.setContent(dataBean.getContent());
            likeOrCommentBean.setRelationId(dataBean.getId());
            likeOrCommentBean.setRelatedMediaId(dataBean.getMediaId());
            likeOrCommentBean.setRelatedMediaType(dataBean.getMediaType());
            likeOrCommentBean.setRelatedPgcId(dataBean.getPgcId());
            up = 1;
        } else if (replyListBean != null) {
            likeOrCommentBean.setContentType(Constants.TYPE_REPLY);
            likeOrCommentBean.setContent(replyListBean.getContent());
            likeOrCommentBean.setRelationId(replyListBean.getId());
            likeOrCommentBean.setRelatedMediaId(replyListBean.getMediaId());
            likeOrCommentBean.setRelatedMediaType(replyListBean.getMediaType());
            likeOrCommentBean.setRelatedPgcId(replyListBean.getPgcId());
            up = 1;
        }

        if (up == 1) {
            ivFavorite.setComposition(LottieComposition.Factory.fromFileSync(activity, "middle_like.json"));
            ivFavorite.playAnimation();
        }
        likeOrCommentBean.setLikeType("icon");
        likeOrCommentBean.setPosition(-1);
        likeOrCommentBean.setType(up);
        likeOrCommentBean.setContentTitle(baseSearchBean.getTitle());
        likeOrCommentBean.setPublishTime(Long.parseLong(baseSearchBean.getCreateTimeStamp()));
        likeOrCommentBean.setMediaId(baseSearchBean.getMediaId());
        likeOrCommentBean.setMediaType(baseSearchBean.getMediaType());
        likeOrCommentBean.setPgcId(baseSearchBean.getPgcId());
        likeOrCommentBean.setMediaNam(baseSearchBean.getMediaName());
        business.like(likeOrCommentBean,
                new LikeListener() {
                    @Override
                    public void like(int type, int position) {
                        if (type == 1) {
                            if (dataBean != null) {
                                dataBean.setUpCount(dataBean.getUpCount() + 1);
                                dataBean.setUp(type != 0);
                            } else if (replyListBean != null) {
                                replyListBean.setUpCount(replyListBean.getUpCount() + 1);
                                replyListBean.setUp(type != 0);
                            }
                        } else {
                            if (dataBean != null) {
                                dataBean.setUpCount(dataBean.getUpCount() - 1);
                                dataBean.setUp(type != 0);
                            } else if (replyListBean != null) {
                                replyListBean.setUpCount(replyListBean.getUpCount() - 1);
                                replyListBean.setUp(type != 0);
                            }
                        }
                        if (childPosition != -1) {
                            answerList.get(groupPosition).getReplyList().set(childPosition, replyListBean);
                        } else {
                            answerList.set(groupPosition, dataBean);
                        }
                        if (!ivFavorite.isAnimating()) {
                            if (dataBean != null) {
                                setPraiseType(dataBean, ivFavorite, textView);
                            } else {
                                setPraiseType(replyListBean, ivFavorite, textView);
                            }
                        }
                    }
                });
    }

    private void setPraiseType(boolean isPraised, ImageView ivFavorite, ImageView ivLike, TextView textView) {
        ivFavorite.setVisibility(View.GONE);
        ivLike.setVisibility(View.VISIBLE);
        if (isPraised) {
            ivLike.setImageResource(R.mipmap.icon_like);
            textView.setTextColor(ContextCompat.getColor(activity, R.color.color_FF3E35));
        } else {
            ivLike.setImageResource(R.mipmap.icon_unlike);
            textView.setTextColor(ContextCompat.getColor(activity, R.color.color_A1A3AF));
        }
    }

    //    private void setPraiseType(Object obj, LottieAnimationView ivFavorite, ImageView ivLike, TextView textView) {
    private void setPraiseType(Object obj, LottieAnimationView ivFavorite, TextView textView) {
        int upCount = 0;
        Boolean isUp = false;
        if (obj instanceof CommentListBean.DataBean) {
            CommentListBean.DataBean dataBean = (CommentListBean.DataBean) obj;

            if (dataBean.getUpCount() < 1) {
                dataBean.setUpCount(0);
            }
            upCount = dataBean.getUpCount();
            isUp = dataBean.isUp;
        } else if (obj instanceof CommentListBean.DataBean.ReplyListBean) {
            CommentListBean.DataBean.ReplyListBean dataBean = (CommentListBean.DataBean.ReplyListBean) obj;
            if (dataBean.getUpCount() < 1) {
                dataBean.setUpCount(0);
            }
            upCount = dataBean.getUpCount();
            isUp = dataBean.isUp;
        }

        if (upCount == 0) {
            textView.setText("点赞");
        } else {
            textView.setText(upCount + "");
        }
//        ivLike.setVisibility(View.VISIBLE);
//        ivFavorite.setVisibility(View.GONE);
        if (isUp) {
            ivFavorite.setImageResource(R.mipmap.icon_praised);
            textView.setTextColor(ContextCompat.getColor(activity, R.color.color_FF3E35));
        } else {
            ivFavorite.setImageResource(R.mipmap.icon_praise_normal);
            textView.setTextColor(ContextCompat.getColor(activity, R.color.color_A1A3AF));
        }

    }


    public void deleteComment(String id, int position, int childPosition, boolean isChild) {
        business.deleteComment(id, position, new CommentListener() {
            @Override
            public void comment(PublishCommentBean dataBean, int position) {

            }

            @Override
            public void deleteComment(int position) {
                int commentAllCount = Integer.valueOf(StringUtil.setIntText(baseSearchBean.getCommentCount()));
                if (!isChild) {
                    int commentCount = answerList.get(position).getCommentCount();
                    answerList.remove(position);
                    commentAllCount -= (commentCount + 1);
                    if (commentAllCount <= 0) {
                        if (tvCommentNum != null) {
                            if (isTextNumeVisible) {
                                tvCommentNum.setVisibility(View.VISIBLE);
                                tvCommentNum.setText("0条评论");
                            } else {
                                tvCommentNum.setVisibility(View.GONE);
                            }
                        }
                        baseSearchBean.setCommentCount("0");
                    } else {
                        if (tvCommentNum != null) {
                            tvCommentNum.setVisibility(View.VISIBLE);
                            tvCommentNum.setText(commentAllCount + "条评论");
                        }
                        baseSearchBean.setCommentCount(String.valueOf(commentAllCount));
                    }
                } else {
                    answerList.get(position).getReplyList().remove(childPosition);
                    int commentCount = answerList.get(position).getCommentCount();
                    --commentCount;
                    answerList.get(position).setCommentCount(commentCount);
                    --commentAllCount;
                    if (commentAllCount <= 0) {
                        commentAllCount = 0;
                    }
                    baseSearchBean.setCommentCount(String.valueOf(commentAllCount));
                }
                if (tvCommentNum != null) {
                    if (isTextNumeVisible) {
                        tvCommentNum.setText(StringUtil.setIntText(baseSearchBean.getCommentCount()) + "条评论");
                    } else {
                        tvCommentNum.setText(StringUtil.setIntText(baseSearchBean.getCommentCount()));
                    }
                }
                if (answerList.size() == 0) {
                    celComment.setGone();
                    if (llCommentTitle != null)
                        llCommentTitle.setVisibility(View.GONE);
                    if (llNoComment != null)
                        llNoComment.setVisibility(View.VISIBLE);
                    if (!isTextNumeVisible) {
                        if (tvCommentNum != null)
                            tvCommentNum.setVisibility(View.GONE);
                    }

                }
                if (tvComment != null) {
                    tvComment.setText("(" + StringUtil.setIntText(baseSearchBean.getCommentCount()) + ")");
                }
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
}
