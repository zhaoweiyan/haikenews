package com.lcworld.haiwainet.ui.home.view.nested;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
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

public class MyListAdapter extends BaseExpandableListAdapter {

    private TextView tvCommentNum;
    private TextView tvComment;
    private LinearLayout llNoComment;
    private TextView tvCommentNumTop;
    private boolean isPopuWindow;
    private View mView;
    private EditTextDialog mEditTextDialog;
    private ContentServiceBusiness business;
    private NestListView nestListView;
    private Activity activity;
    private LayoutInflater mLayoutInflater;
    private List<CommentListBean.DataBean> answerList;
    private int tvGroupWidth;
    private Map<String, Integer> mPositionsAndStates;
    private String contentType;
    private BaseSearchBean baseSearchBean;
    private int tvChildWidth;
    private boolean isHideEditTextDialog;

    public MyListAdapter(Activity activity, NestListView nestListView, TextView tvCommentNumTop, LinearLayout llNoComment, TextView tvComment, TextView tvCommentNum, ContentServiceBusiness business, View mView, EditTextDialog editTextDialog, String contentType) {
        mPositionsAndStates = new HashMap<>();
        this.activity = activity;
        this.nestListView = nestListView;
        this.tvCommentNumTop = tvCommentNumTop;
        this.llNoComment = llNoComment;
        this.tvComment = tvComment;
        this.mView = mView;
        this.tvCommentNum = tvCommentNum;
        this.business = business;
        this.mEditTextDialog = editTextDialog;
        this.isPopuWindow = false;
        this.contentType = contentType;
//        distance = IndicatorUtils.dp2px(activity, 3);
    }

    @Override
    public int getGroupCount() {
        return answerList != null ? answerList.size() : 0;
    }

    @Override
    public int getChildrenCount(int i) {
        if (answerList.get(i).getReplyList() == null) {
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
    public long getGroupId(int i) {
        return i;
    }

    @Override
    public long getChildId(int i, int i1) {
        return getCombinedChildId(i, i1);
    }

    @Override
    public boolean hasStableIds() {
        return true;
    }

    public void setBaseSearchBean(BaseSearchBean baseSearchBean) {
        this.baseSearchBean = baseSearchBean;
    }

    @Override
    public View getGroupView(int groupPosition, boolean b, View convertView, ViewGroup viewGroup) {
        final GroupHolder groupHolder;
        if (convertView == null) {
            convertView = LayoutInflater.from(activity).inflate(R.layout.item_details_comment, viewGroup, false);
            groupHolder = new GroupHolder(convertView);
            convertView.setTag(groupHolder);
        } else {
            groupHolder = (GroupHolder) convertView.getTag();
        }
        /**
         * 跟图文用了一个UI，但是需要更改一些色值
         */
        groupHolder.relComment.setBackground(activity.getResources().getDrawable(R.color.a19191B));
        groupHolder.tvNickname.setTextColor(activity.getResources().getColor(R.color.color_A1A3AF));
        groupHolder.tvContent.setTextColor(activity.getResources().getColor(R.color.white));
        groupHolder.tvReply.setTextColor(activity.getResources().getColor(R.color.white));
        groupHolder.tvDelete.setTextColor(activity.getResources().getColor(R.color.color_CCA1A3AF));

        StringUtil.setTypeFaceBiao(groupHolder.tvContent, activity);
        StringUtil.setTypeFaceBiao(groupHolder.tvCountryTime, activity);
        StringUtil.setTypeFaceBiao(groupHolder.tvDelete, activity);
        StringUtil.setTypeFaceBold(groupHolder.tvNickname, activity);
        StringUtil.setTypeFaceBiao(groupHolder.tvPraiseNum, activity);
        StringUtil.setTypeFaceBold(groupHolder.tvReply, activity);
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

        CommentListBean.DataBean answerBean = answerList.get(groupPosition);
        String content = answerBean.getContent();
        String country = answerBean.getCountry();
        String time = DateUtil.getDateFormat(answerBean.getCreateTimeStamp());
        String countryName = answerBean.getCountryName();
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

        groupHolder.tvCountryTime.setText(AppUtils.strFormat(activity, R.string.country_time, country, time));
        String isSelected = answerBean.getIsSelected();
        if (TextUtils.isEmpty(isSelected)) {
            groupHolder.imgSelect.setVisibility(View.INVISIBLE);
        } else {
            if (isSelected.equals("1")) {
                groupHolder.imgSelect.setVisibility(View.VISIBLE);
            } else {
                groupHolder.imgSelect.setVisibility(View.INVISIBLE);
            }
        }
        String isAuthor = answerBean.getIsAuthor();
        String mediaType = answerBean.getMediaType();
        int mediaIsIdentification = answerBean.getMediaIsIdentification();
        if (!TextUtils.isEmpty(mediaType) && mediaType.equals("pgc") && mediaIsIdentification == 1) {
            groupHolder.ivVip.setVisibility(View.VISIBLE);
        } else {
            groupHolder.ivVip.setVisibility(View.INVISIBLE);
        }
        String mediaName = answerBean.getMediaName();
        String tag = StringUtil.getAuthorTag(isAuthor);
        if (!TextUtils.isEmpty(mediaName)) {
            mediaName = mediaName + tag;
            groupHolder.tvNickname.setHtml(mediaName, "");
        }
        StringUtil.setTypeFaceBold(groupHolder.tvNickname, activity);
        if (answerBean.getUpCount() == 0) {
            groupHolder.tvPraiseNum.setText("点赞");
        } else {
            groupHolder.tvPraiseNum.setText(String.valueOf(answerBean.getUpCount()));
        }
        setPraiseType(answerBean.isUp(), groupHolder.imgPraise, groupHolder.tvPraiseNum);

        GlideUtil.showHkImage(answerBean.getMediaIcon(), groupHolder.civHeader);

        if (tvGroupWidth == 0) {
            groupHolder.tvContent.post(new Runnable() {
                @Override
                public void run() {
                    tvGroupWidth = groupHolder.tvContent.getWidth();
                }
            });
        }
        groupHolder.tvContent.setTag(answerBean.getId());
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
                if (answerBean.isNoClick()) {
                    ToastUtil.showShort("评论成功，等待审核中");
                }  else {
                    if (AppUtils.isFastClick()) {
                        getLike(answerList.get(groupPosition), null, groupHolder.imgPraise, groupHolder.tvPraiseNum, groupPosition, -1);
                    }
                }
            }
        });
        boolean author = StringUtil.isAuthor(answerList.get(groupPosition).getMediaType(), answerList.get(groupPosition).getMediaId(), answerList.get(groupPosition).getPgcId());
        if (author ) {
            groupHolder.tvDelete.setText("删除");
        } else {
            groupHolder.tvDelete.setText("举报");
        }
        groupHolder.civHeader.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (answerList.get(groupPosition).isNoClick()) {
                    ToastUtil.showShort("评论成功，等待审核中");
                }
//                else if (UserData.getNowToken() == null) {  20220623  和银铃确认，ios是未登录时候也跳转个人页
//                    TransitIntent.intentLoginActivity(activity,contentType);
//                }
                else {
                    TransitIntent.intentPersonalActivity(false,answerList.get(groupPosition).getPgcId(), answerList.get(groupPosition).getMediaId(), answerList.get(groupPosition).getMediaType());
                }
            }
        });
        groupHolder.tvDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (UserData.getNowToken() == null) {
                    TransitIntent.intentLoginActivity(activity,contentType);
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
                    TransitIntent.intentLoginActivity(activity,contentType);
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
                    TransitIntent.intentLoginActivity(activity,contentType);
                } else {
                    if (mEditTextDialog != null) {
                        mEditTextDialog.initView(activity, mView, null, null, isPopuWindow);
                        EditTextDialog.setPosition(groupPosition);
                        EditTextDialog.setIsHasChild(true);
                        mEditTextDialog.setHint(answerList.get(groupPosition).getMediaName());
                        EditTextDialog.setReplyObject(null);
                        mEditTextDialog.showDialog();
                    }

                }

            }

            @Override
            public void intentPersonalDetails() {

            }
        });

        if (!TextUtils.isEmpty(content)) {
            Integer state = mPositionsAndStates.get(answerBean.getId());
            groupHolder.tvContent.updateForRecyclerView(content, "", tvGroupWidth, state == null ? 0 : state);
        }
        StringUtil.setTypeFaceBold(groupHolder.tvReply, activity);
        groupHolder.tvReply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                LogUtils.d("tvReply==" + mEditTextDialog);
                if (answerBean.isNoClick()) {
                    ToastUtil.showShort("评论成功，等待审核中");
                } else if (UserData.getNowToken() == null) {
                    TransitIntent.intentLoginActivity(activity,contentType);
                } else {
                    if (mEditTextDialog != null) {
                        mEditTextDialog.initView(activity, mView, null, null, isPopuWindow);
                        EditTextDialog.setPosition(groupPosition);
                        EditTextDialog.setIsHasChild(true);
                        mEditTextDialog.setHint(answerBean.getMediaName());
                        EditTextDialog.setReplyObject(null);
                        EditTextDialog.setReplyComment(answerBean);
                        mEditTextDialog.showDialog();
                    }
                }
            }
        });
        return convertView;
    }

    @Override
    public View getChildView(int groupPosition, int childPosition, boolean b, View convertView, ViewGroup viewGroup) {
        final ChildHolder childHolder;
        if (convertView == null) {
            convertView = LayoutInflater.from(activity).inflate(R.layout.item_details_reply_comment, viewGroup, false);
            childHolder = new ChildHolder(convertView);
            convertView.setTag(childHolder);
        } else {
            childHolder = (ChildHolder) convertView.getTag();
        }
        StringUtil.setTypeFaceBiao(childHolder.tvCheckOutRemainingNum, activity);
        StringUtil.setTypeFaceBiao(childHolder.tvContent, activity);
        StringUtil.setTypeFaceBiao(childHolder.tvCountryTime, activity);
        StringUtil.setTypeFaceBiao(childHolder.tvDelete, activity);
        StringUtil.setTypeFaceBold(childHolder.tvNickname, activity);
        StringUtil.setTypeFaceBiao(childHolder.tvPraiseNum, activity);
        StringUtil.setTypeFaceBold(childHolder.tvReply, activity);
        /**
         * 跟图文用了一个UI，但是需要更改一些色值
         */
        childHolder.relChildComment.setBackground(activity.getResources().getDrawable(R.color.a19191B));
        childHolder.tvNickname.setTextColor(activity.getResources().getColor(R.color.color_A1A3AF));
        childHolder.tvContent.setTextColor(activity.getResources().getColor(R.color.white));
        childHolder.tvReply.setTextColor(activity.getResources().getColor(R.color.white));
        childHolder.tvDelete.setTextColor(activity.getResources().getColor(R.color.color_CCA1A3AF));
        childHolder.tvCheckOutRemainingNum.setTextColor(activity.getResources().getColor(R.color.a44A8FE));
        /**
         *   因为点赞动画的图标占40dp的位置，导致头像的32dp，上面多4dp，下面多4dp，所以，上间距得减去4dp
         *    子回复 头像20dp，点赞图标36dp，所以上下多出8dp
         */

        int topComments = answerList.get(groupPosition).getCommentCount();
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
        childHolder.tvCountryTime.setText(AppUtils.strFormat(activity, R.string.country_time, country, time));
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
                } else if (UserData.getNowToken() == null) {
                    TransitIntent.intentLoginActivity(activity,contentType);
                } else {
                    TransitIntent.intentPersonalActivity(false,  replyList.get(childPosition).getPgcId(), replyList.get(childPosition).getMediaId(),  replyList.get(childPosition).getMediaType());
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
                int position = childPosition;
                if (position >= replyList.size()) {
                    position = replyList.size() - 1;
                }
                setPraiseType(replyList.get(position), childHolder.imgPraise, childHolder.tvPraiseNum);
            }
        });

        childHolder.llPraise.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (replyList.get(childPosition).isNoClick()) {
                    ToastUtil.showShort("评论成功，等待审核中");
                } else {
                    if (AppUtils.isFastClick()) {
                        getLike(null, replyList.get(childPosition), childHolder.imgPraise, childHolder.tvPraiseNum, groupPosition, childPosition);
                    }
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
        setPraiseType(replyList.get(childPosition).isUp(), childHolder.imgPraise, childHolder.tvPraiseNum);
        childHolder.tvDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (UserData.getNowToken() == null) {
                    TransitIntent.intentLoginActivity(activity,contentType);
                } else if (author ) {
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
                    TransitIntent.intentPersonalActivity(false,toPgcId, toMediaId, toMediaType);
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
                    TransitIntent.intentLoginActivity(activity,contentType);
                } else {
                    if (mEditTextDialog != null) {
                        mEditTextDialog.initView(activity, mView, null, null, isPopuWindow);
                        EditTextDialog.setPosition(groupPosition);
                        EditTextDialog.setIsHasChild(false);
                        EditTextDialog.setReplyObject(replyList.get(childPosition));
                        mEditTextDialog.setHint(replyList.get(childPosition).getMediaName());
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

    public void setDataList(List<CommentListBean.DataBean> answerList) {
        this.answerList = answerList;
        notifyDataSetChanged();
    }


    private void setPraiseType(boolean isPraised, ImageView ivFavorite, TextView textView) {
        if (isPraised) {
            ivFavorite.setImageResource(R.mipmap.icon_praised);
            textView.setTextColor(ContextCompat.getColor(activity, R.color.color_FF3E35));
        } else {
            ivFavorite.setImageResource(R.mipmap.icon_praise_normal);
            textView.setTextColor(ContextCompat.getColor(activity, R.color.color_CCA1A3AF));
        }
    }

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

        if (isUp) {
            ivFavorite.setImageResource(R.mipmap.icon_praised);
            textView.setTextColor(ContextCompat.getColor(activity, R.color.color_FF3E35));
        } else {
            ivFavorite.setImageResource(R.mipmap.icon_praise_normal);
            textView.setTextColor(ContextCompat.getColor(activity, R.color.color_CCA1A3AF));
        }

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
            up =1;
        } else if (replyListBean != null) {
            likeOrCommentBean.setContentType(Constants.TYPE_REPLY);
            likeOrCommentBean.setContent(replyListBean.getContent());
            likeOrCommentBean.setRelationId(replyListBean.getId());
            likeOrCommentBean.setRelatedMediaId(replyListBean.getMediaId());
            likeOrCommentBean.setRelatedMediaType(replyListBean.getMediaType());
            likeOrCommentBean.setRelatedPgcId(replyListBean.getPgcId());
            up =  1;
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
                } else {
                    answerList.get(position).getReplyList().remove(childPosition);
                    int commentCount = answerList.get(position).getCommentCount();
                    --commentCount;
                    answerList.get(position).setCommentCount(commentCount);
                    --commentAllCount;
                    if (commentAllCount <= 0) {
                        commentAllCount = 0;
                    }
                }
                setCommentNum(commentAllCount);
                if (answerList.size() == 0) {
                    nestListView.setGone();
                    if (llNoComment != null) {
                        llNoComment.setVisibility(View.VISIBLE);
                    }
                    if (nestListView != null)
                        nestListView.setVisibility(View.GONE);
                }
                notifyDataSetChanged();
            }
        });
    }

    private void setCommentNum(int commentAllCount) {
        if (commentAllCount <= 0) {
            if (tvCommentNum != null) {
                tvCommentNum.setText("0");
            }
            if (tvComment != null) {
                tvComment.setText("0条评论");
            }
            if (tvCommentNumTop != null) {
                tvCommentNumTop.setText("0条评论");
            }
            baseSearchBean.setCommentCount("0");
            tvCommentNum.setVisibility(View.GONE);
        } else {
            if (tvCommentNum != null) {
                tvCommentNum.setText(commentAllCount + "");
            }
            if (tvComment != null) {
                tvComment.setText(commentAllCount + "条评论");
            }
            if (tvCommentNumTop != null) {
                tvCommentNumTop.setText(commentAllCount + "条评论");
            }
            baseSearchBean.setCommentCount(String.valueOf(commentAllCount));
            tvCommentNum.setVisibility(View.VISIBLE);
        }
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
        @BindView(R.id.ll_praise)
        LinearLayout llPraise;
        @BindView(R.id.ll_header)
        RelativeLayout llHeader;
        @BindView(R.id.lin_bottom)
        LinearLayout linBottom;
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

}
