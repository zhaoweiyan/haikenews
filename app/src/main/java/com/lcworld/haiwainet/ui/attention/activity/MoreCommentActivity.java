package com.lcworld.haiwainet.ui.attention.activity;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.location.Location;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.bean.CommentRequestBean;
import com.lcworld.haiwainet.framework.bean.LikeRequestBean;
import com.lcworld.haiwainet.framework.bean.PublishCommentBean;
import com.lcworld.haiwainet.framework.bean.ReportRequestBean;
import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.DateUtil;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.UNBDLocationUtil;
import com.lcworld.haiwainet.framework.widget.CircleImageView;
import com.lcworld.haiwainet.framework.widget.smartrefreash.CustomSmartRefreshLayout;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.attention.adapter.CommentAdapter;
import com.lcworld.haiwainet.ui.attention.bean.CommentBean;
import com.lcworld.haiwainet.ui.attention.model.MoreCommentModel;
import com.lcworld.haiwainet.ui.attention.modelimpl.MoreCommentImpl;
import com.lcworld.haiwainet.ui.attention.presenter.MoreCommentPresenter;
import com.lcworld.haiwainet.ui.attention.view.MoreCommentView;
import com.lcworld.haiwainet.ui.haike.view.EditTextDialog;
import com.lcworld.haiwainet.ui.home.bean.CommentListBean;
import com.lcworld.haiwainet.ui.home.bean.ReplyCommentBean;
import com.lcworld.haiwainet.ui.home.view.IconCountView;
import com.lcworld.haiwainet.ui.htmltext.HtmlTextView;
import com.lcworld.haiwainet.ui.huodong.widget.CommonDialog;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.nearby.listener.CommentListener;
import com.lcworld.haiwainet.ui.nearby.listener.LikeListener;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;
import com.scwang.smartrefresh.layout.api.OnRefreshLoadmoreListener;
import com.scwang.smartrefresh.layout.api.RefreshLayout;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

/**
 * 更多的评论
 */
@Route(path = ConstantUtils.ACTIVITY_ATTENTION_MORECOMMENTACTIVITY)
public class MoreCommentActivity extends BaseActivity<MoreCommentModel, MoreCommentView, MoreCommentPresenter> implements MoreCommentView, View.OnClickListener, OnRefreshLoadmoreListener {

    @BindView(R.id.smartrefresh_layout)
    CustomSmartRefreshLayout smartrefreshLayout;
    @BindView(R.id.sl_listview)
    ListView slListview;
    @BindView(R.id.ll_back)
    LinearLayout llBack;
    @BindView(R.id.ll_input)
    LinearLayout llInput;
    @BindView(R.id.iv_favorite)
    LottieAnimationView ivFavorite;
    @BindView(R.id.favorite_like)
    ImageView favoriteLike;
    @BindView(R.id.ll_favorite)
    LinearLayout llFavorite;
    @BindView(R.id.ll_bottom_comment)
    LinearLayout llBottomComment;
    @BindView(R.id.act_attention_dynamic_comment)
    LinearLayout actAttentionDynamicComment;
    private View viewHeard;
    private View viewNoComment;
    private CommentAdapter adapter;
    private List<CommentListBean.DataBean> mList = new ArrayList<>();
    private List<CommentListBean.DataBean> mMoreList = new ArrayList<>();
    private CircleImageView ivAvatar;
    private HtmlTextView tvName;
    private TextView tvContent;
    private LinearLayout llPraise;
    private LinearLayout llNoComment;
    private LinearLayout llCommentTitle;
    private TextView tvPublishComment;
    private LottieAnimationView imgPraise;
    private ImageView imgSelect;
    private ImageView ivVip;
    private TextView tvPraiseNum;
    private TextView tvReply;
    private TextView tvDelete;
    private TextView tvCountryTime;
    private TextView tvComment;
    private TextView tvCommentNum;
    public int currentPage = 1;
    private ContentServiceBusiness business;
    private String commentId;//parentId
    public View headNewsCommentTitileTipView;
    private String contentType;
    private String commentContentType;
    private String parentId;
    private String relatedId;
    private CommentListBean.DataBean dataBean;
    public EditTextDialog mEditTextDialog;
    private String address;
    private String isAuthor;
    private String relatedMediaId;
    private String relatedMediaType;
    private String relatedPgcId;
    private String relatedCover;
    private String relatedTitle;
    private String relatedType;
    private BaseSwitch baseSwitch;
    private int groupPosition;
    private boolean isRefresh;

    @Override
    public void onCreate() {
        setContentView(R.layout.act_attention_dynamic_comment);
        showMusicControl();

        ButterKnife.bind(this);
    }

    @Override
    public MoreCommentPresenter createPresenter() {
        return new MoreCommentPresenter();
    }

    @Override
    public MoreCommentModel createModel() {
        return new MoreCommentImpl();
    }

    @Override
    public void initView() {
        business = new ContentServiceBusiness(this, this);
        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            contentType = bundle.getString("contentType");
            commentContentType = bundle.getString("commentContentType");
            parentId = bundle.getString("parentId");
            groupPosition = bundle.getInt("position");
            commentId = parentId;
            relatedId = bundle.getString("relatedId");
            address = bundle.getString("address");
            isAuthor = bundle.getString("isAuthor");
            relatedMediaId = bundle.getString("relatedMediaId");
            relatedMediaType = bundle.getString("relatedMediaType");
            relatedPgcId = bundle.getString("relatedPgcId");
            relatedCover = bundle.getString("relatedCover");
            relatedTitle = bundle.getString("relatedTitle");
            relatedType = bundle.getString("relatedType");
        }
        slListview = findViewById(R.id.sl_listview);
        initPup();
        setHeadView();
        llBottomComment = findViewById(R.id.ll_bottom_comment);
        smartrefreshLayout.setEnableRefresh(true);
        smartrefreshLayout.setEnableLoadMore(true);
        smartrefreshLayout.setOnRefreshLoadmoreListener(this);
        baseSwitch = new BaseSwitch();

//        getPresenter().requstCommentSearch(baseSwitch, Constants.TYPE_COMMENT, "id", parentId, "1", "10", relatedId, "", contentType);

//        requstCommentPageSearch(currentPage);
    }

    private void requstCommentPageSearch(int pageNum) {
        baseSwitch.replySwitch = false;
        baseSwitch.commentSwitch = false;
        baseSwitch.countSwitch = true;
        getPresenter().requstCommentSearch(baseSwitch, Constants.TYPE_REPLY, "", "", String.valueOf(pageNum), "10", " ", parentId, contentType);
    }

    private void setHeadView() {
        viewHeard = View.inflate(this, R.layout.item_details_comment, null);
        viewNoComment = View.inflate(this, R.layout.layout_no_comment, null);
        headNewsCommentTitileTipView = View.inflate(this, R.layout.layout_news_comment_tip_title, null);
        ivAvatar = viewHeard.findViewById(R.id.civ_header);
        tvName = viewHeard.findViewById(R.id.tv_nickname);
        StringUtil.setTypeFaceBold(tvName, this);
        tvContent = viewHeard.findViewById(R.id.tv_content);
        llPraise = viewHeard.findViewById(R.id.ll_praise);
        imgPraise = viewHeard.findViewById(R.id.img_praise);
        imgSelect = viewHeard.findViewById(R.id.img_select);
        ivVip = viewHeard.findViewById(R.id.iv_vip);
        tvPraiseNum = viewHeard.findViewById(R.id.tv_praise_num);
        tvReply = viewHeard.findViewById(R.id.tv_reply);
        tvDelete = viewHeard.findViewById(R.id.tv_delete);
        tvCountryTime = viewHeard.findViewById(R.id.tv_country_time);
        tvComment = headNewsCommentTitileTipView.findViewById(R.id.tv_comment);
        llCommentTitle = headNewsCommentTitileTipView.findViewById(R.id.ll_comment_title);
        tvCommentNum = headNewsCommentTitileTipView.findViewById(R.id.tv_comment_num);
        llNoComment = viewNoComment.findViewById(R.id.ll_no_comment);
        tvPublishComment = viewNoComment.findViewById(R.id.tv_publish_comment);
        StringUtil.setTypeFaceBold(tvPublishComment, this);
        StringUtil.setTypeFaceBold(tvComment, this);
        tvComment.setText("全部回复");
        slListview.addHeaderView(viewHeard);
        slListview.addHeaderView(headNewsCommentTitileTipView);
        slListview.addHeaderView(viewNoComment);
        tvPublishComment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (UserData.getNowToken() != null) {
                    showDialog();
                } else {
                    TransitIntent.intentLoginActivity(MoreCommentActivity.this, null);
                }
            }
        });
        tvReply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (UserData.getNowToken() == null) {
                    TransitIntent.intentLoginActivity(MoreCommentActivity.this, contentType);
                } else {
                    showDialog();
                }
            }
        });
        llPraise.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (AppUtils.isFastClickNoToast()) {
                    getLike();
                }
            }
        });

        imgPraise.addAnimatorListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationStart(Animator animation) {
            }

            @Override
            public void onAnimationEnd(Animator animation) {
                updateLikeView();
            }
        });

        ivAvatar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {  //勇哥银铃20201028  不再做pgc未认证判断
                if (!dataBean.getMediaType().equals("sgc")) {
                    TransitIntent.intentPersonalActivity(false,dataBean.getPgcId(), dataBean.getMediaId(), dataBean.getMediaType());
                }

            }
        });
        tvName.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {  //勇哥银铃20201028  不再做pgc未认证判断
                    TransitIntent.intentPersonalActivity(false,dataBean.getPgcId(), dataBean.getMediaId(), dataBean.getMediaType());
            }
        });
        initData();
    }

    @Override
    public void dealLogicAfterInits() {
        smartrefreshLayout.autoRefresh();
    }

    public void initData() {
        adapter = new CommentAdapter(this, contentType, groupPosition, smartrefreshLayout, tvCommentNum, llCommentTitle, llNoComment, mEditTextDialog, actAttentionDynamicComment, mList, this);
        slListview.setAdapter(adapter);
        adapter.setOnChildCommentListener(new CommentAdapter.OnChildCommentListener() {
            @Override
            public void deleteListener(int groupPosition, String id) {
                if (contentType != null) {
                    if (contentType.equals(Constants.TYPE_ARTICLE) || contentType.equals(Constants.TYPE_ALTAS)) {
                        EventBus.getDefault().post(new MessageEvent(MessageEvent.ARTICLE_DELETE_REPLY, groupPosition, id));
                    } else if (contentType.equals(Constants.TYPE_FREASH)) {
                        EventBus.getDefault().post(new MessageEvent(MessageEvent.FRESH_DELETE_REPLY, groupPosition, id));
                    } else if (contentType.equals(Constants.TYPE_VIDEO)) {
                        EventBus.getDefault().post(new MessageEvent(MessageEvent.VIDEO_DELETE_REPLY, groupPosition, id));
                    }
                }

            }

            @Override
            public void praiseListener(int groupPosition, String id, int type) {
                if (contentType != null) {
                    if (contentType.equals(Constants.TYPE_ARTICLE) || contentType.equals(Constants.TYPE_ALTAS)) {
                        EventBus.getDefault().post(new MessageEvent(MessageEvent.ARTICLE_PRAISED_REPLY, groupPosition, id, type));
                    } else if (contentType.equals(Constants.TYPE_FREASH)) {
                        EventBus.getDefault().post(new MessageEvent(MessageEvent.FRESH_PRAISED_REPLY, groupPosition, id, type));
                    } else if (contentType.equals(Constants.TYPE_VIDEO)) {
                        EventBus.getDefault().post(new MessageEvent(MessageEvent.VIDEO_PRAISED_REPLY, groupPosition, id, type));
                    }
                }
            }
        });
    }

    @OnClick({R.id.ll_favorite, R.id.ll_input, R.id.img_back})
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.ll_favorite:
                if (AppUtils.isFastClickNoToast()) {
                    getLike();
                }
                break;
            case R.id.ll_input:
                if (UserData.getNowToken() != null) {
                    if (mEditTextDialog == null) {
                        mEditTextDialog = EditTextDialog.getEditTextDialogInstance();
                    }
                    EditTextDialog.setIsHasChild(true);
                    EditTextDialog.setReplyObject(null);
                    mEditTextDialog.initView(this, actAttentionDynamicComment, null, null);
                    if (dataBean != null) {
                        mEditTextDialog.setHint(dataBean.getMediaName());
                    }
                    mEditTextDialog.showDialog();
                } else {
                    TransitIntent.intentLoginActivity(MoreCommentActivity.this, null);

                }
                break;
            case R.id.img_back:
                finish();
                break;
        }
    }


    @Override
    protected void onDestroy() {
        super.onDestroy();
    }

    public void stopRefresh() {
        smartrefreshLayout.finishRefresh();
        smartrefreshLayout.finishLoadMore(10);
    }


    @Override
    public void setCommentListData(CommentListBean commentListBean, String commentId) {
        List<CommentListBean.DataBean> data = commentListBean.getData();
        if (isRefresh) {
            isRefresh = false;
            mMoreList.clear();
        }
        smartrefreshLayout.finishRefresh();
        smartrefreshLayout.finishLoadMore(10);
        if (currentPage > 1) {
            if (data != null && data.get(0) != null) {
                mMoreList.addAll(data);
                if (data.size() < 10) {
                    smartrefreshLayout.setNoMoreData(true);
                } else {
                    smartrefreshLayout.setNoMoreData(false);
                }
                adapter.setDataList(mMoreList);
            } else {
                smartrefreshLayout.setNoMoreData(true);
            }
        } else {
            if (TextUtils.isEmpty(commentId)) {
                dataBean = commentListBean.getData().get(0);
                adapter.setDataBean(dataBean);
                if (dataBean.getUpCount() == 0) {
                    tvPraiseNum.setText("点赞");
                } else {
                    tvPraiseNum.setText(String.valueOf(dataBean.getUpCount()));
                }
                setPraiseType(dataBean.isUp, imgPraise,tvPraiseNum);
                tvCommentNum.setText("(" + dataBean.getCommentCount() + ")");
                tvContent.setText(dataBean.getContent());

                String isSelected = dataBean.getIsSelected();
                String isAuthor = dataBean.getIsAuthor();
                String mediaType = dataBean.getMediaType();
                String tag = StringUtil.getAuthorTag(isAuthor);
                String selectedTag = StringUtil.getSelectedTag(isSelected);
                String mediaName = dataBean.getMediaName();
                String flashTag = StringUtil.getFlashTag(dataBean.getCommentOptions());
                if (!TextUtils.isEmpty(mediaName)) {
                    mediaName = mediaName + "  "+tag + selectedTag+flashTag;
                    tvName.setHtml(mediaName, "");
                }
                int mediaIsIdentification = dataBean.getMediaIsIdentification();
                if (!TextUtils.isEmpty(mediaType) && mediaType.equals("pgc") && mediaIsIdentification == 1) {
                    ivVip.setVisibility(View.VISIBLE);
                } else {
                    ivVip.setVisibility(View.INVISIBLE);
                }
                StringUtil.setTypeFaceBold(tvName, this);
                String country = dataBean.getCountry();

                String time = DateUtil.getDateFormat(dataBean.getCreateTimeStamp());
                boolean author = StringUtil.isAuthor(dataBean.getMediaType(), dataBean.getMediaId(), dataBean.getPgcId());
                if (author) {
                    tvDelete.setText("删除");
                } else {
                    tvDelete.setText("举报");
                }
                tvDelete.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (UserData.getNowToken() == null) {
                            TransitIntent.intentLoginActivity(MoreCommentActivity.this, contentType);
                        } else if (author) {
                            new CommonDialog.Builder(MoreCommentActivity.this)
                                    .setTitle("删除评论后将无法恢复，是否继续？")
                                    .setLeftBtnText("确认")
                                    .setRightBtnText("取消")
                                    .setNegativeClickListener(new View.OnClickListener() {
                                        @Override
                                        public void onClick(View v) {
                                            deleteComment(dataBean.getId());
                                        }
                                    })
                                    .builder().show();
                        } else {
                            reportComment(Constants.TYPE_COMMENT, dataBean.getId(), dataBean.getMediaId(), dataBean.getPgcId(), dataBean.getMediaType());
                        }
                    }
                });
                int type = dataBean.isUp ? 1 : 0;
                setLikeView(type);

                if (TextUtils.isEmpty(country)) {
                    country = "";
                } else {
                    country = country + "  ·  ";
                }
                if (TextUtils.isEmpty(time)) {
                    time = "";
                } else {
                    time = time + "  ·  ";
                }
                tvCountryTime.setText(AppUtils.strFormat(this, R.string.country_time, country, time));
                GlideUtil.showImage(dataBean.getMediaIcon(), ivAvatar);
            } else {
                if (commentListBean.getCode() != null) {
                    dismissProgressDialog();
                    if (commentListBean == null) {
                        return;
                    }
                    if (data != null && data.size() > 0) {
                        mMoreList.addAll(data);
                        if (data.size() < 10) {
                            smartrefreshLayout.setNoMoreData(true);
                        } else {
                            smartrefreshLayout.setNoMoreData(false);
                        }

                        llNoComment.setVisibility(View.GONE);
                        llCommentTitle.setVisibility(View.VISIBLE);
                    } else {
                        llNoComment.setVisibility(View.VISIBLE);
                        llCommentTitle.setVisibility(View.GONE);
                    }
                    adapter.setDataList(mMoreList);
                }
            }
        }
    }

    @Override
    public void setCommentRepliesData(ReplyCommentBean replyCommentBean, boolean isHasChild, int position) {
        ReplyCommentBean.DataBean data = replyCommentBean.getData();
        long createTime = data.getCreateTime();
        if (replyCommentBean.getCode() != null) {
            replyCommentBean.getData().setPosition(groupPosition);
            String name = UserData.getUserInfo().getName();
            String mediaType = UserData.getUserInfo().getMediaType();
            String mediaId = UserData.getUserInfo().getMediaId();
            String mediaIcon = UserData.getUserInfo().getIcon();
            String isIdentification = UserData.getUserInfo().getIsIdentification();
            int fromIsIdentification = 0;
            if (!TextUtils.isEmpty(isIdentification)) {
                fromIsIdentification = Integer.valueOf(isIdentification);
            }
            CommentListBean.DataBean replyListBean = new CommentListBean.DataBean(StringUtil.setStrText(data.getAddress()), 0, mediaId, data.getContent(), isAuthor, name, mediaType, mediaIcon, data.getToMediaName(), data.getToMediaType(), String.valueOf(data.getToMediaIsAuthor()),
                    data.getToMediaIcon(), fromIsIdentification, createTime, data.getId(), data.getParentId(), Constants.COMMENT_TYPE_NORMAL);
            mMoreList.add(0, replyListBean);
            adapter.setDataList(mMoreList);
            int commentCount = dataBean.getCommentCount();
            dataBean.setCommentCount(++commentCount);
            tvCommentNum.setText("(" + dataBean.getCommentCount() + ")");
            if (llNoComment.getVisibility() == View.VISIBLE) {
                llNoComment.setVisibility(View.GONE);
                llCommentTitle.setVisibility(View.VISIBLE);
                smartrefreshLayout.setNoMoreData(true);
            }
        }
        if (contentType != null) {
            if (contentType.equals(Constants.TYPE_ARTICLE) || contentType.equals(Constants.TYPE_ALTAS)) {
                EventBus.getDefault().post(new MessageEvent(MessageEvent.ARTICLE_REPLY_COMMENT, replyCommentBean));
            } else if (contentType.equals(Constants.TYPE_FREASH)) {
                EventBus.getDefault().post(new MessageEvent(MessageEvent.FRESH_REPLY_COMMENT, replyCommentBean));
            } else if (contentType.equals(Constants.TYPE_VIDEO)) {
                EventBus.getDefault().post(new MessageEvent(MessageEvent.VIDEO_REPLY_COMMENT, replyCommentBean));
            }
        }
    }

    @Override
    public void setLikeData(IconCountView icvPraise, LikeRequestBean likeOrCommentBean, BaseResponse baseResponse) {

    }

    public void initPup() {
        mEditTextDialog = EditTextDialog.getEditTextDialogInstance()
                .initView(MoreCommentActivity.this, actAttentionDynamicComment, null, null)
                .setMyOnClickListener(new EditTextDialog.MyOnClickListener() {
                    @Override
                    public void onClick(String text, boolean isHasChild, Object replyObject, Object replyCommentObject, int position) {
                        if (replyObject != null && (replyObject instanceof CommentListBean.DataBean)) {
                            CommentListBean.DataBean replyListBean = (CommentListBean.DataBean) replyObject;
                            CommentRequestBean requestBean = CommentRequestBean.getInstance();
                            requestBean.setCommentId(commentId);
                            requestBean.setContent(text);
                            requestBean.setContentType(contentType);
                            Location locations = UNBDLocationUtil.getInstance().getLocations(MoreCommentActivity.this);
                            if (locations != null) {
                                requestBean.setLongitude(locations.getLongitude());
                                requestBean.setLatitude(locations.getLatitude());
                                requestBean.setAddress(UNBDLocationUtil.getInstance().convertAddress(MoreCommentActivity.this, locations.getLatitude(), locations.getLongitude()));

                            }
                            int author;
                            if (TextUtils.isEmpty(isAuthor)) {
                                author = 0;
                            } else {
                                author = Integer.valueOf(isAuthor);
                            }
                            requestBean.setIsAuthor(author);
                            requestBean.setParentId(replyListBean.getId());//评论回复的回复才需要
                            requestBean.setRelatedId(relatedId);
                            requestBean.setRelatedTitle(relatedTitle);
                            requestBean.setRelatedCover(relatedCover);
                            requestBean.setRelatedMediaId(relatedMediaId);
                            requestBean.setRelatedMediaType(relatedMediaType);
                            requestBean.setRelatedPgcId(relatedPgcId);
                            requestBean.setToMediaId(replyListBean.getMediaId());
                            requestBean.setToMediaName(replyListBean.getMediaName());
                            requestBean.setToPgcId(replyListBean.getPgcId());
                            requestBean.setToMediaType(replyListBean.getMediaType());
                            requestBean.setToMediaIcon(replyListBean.getMediaIcon());
                            requestBean.setToMediaIsAuthor(replyListBean.getIsAuthor());
                            getPresenter().requstCommentReplies(requestBean, isHasChild, position);
                        } else if (isHasChild && replyObject == null) {
                            CommentRequestBean requestBean = CommentRequestBean.getInstance();
                            requestBean.setCommentId(commentId);
                            requestBean.setContent(text);
                            requestBean.setContentType(contentType);
                            Location locations = UNBDLocationUtil.getInstance().getLocations(MoreCommentActivity.this);
                            if (locations != null) {
                                requestBean.setLongitude(locations.getLongitude());
                                requestBean.setLatitude(locations.getLatitude());
                                requestBean.setAddress(UNBDLocationUtil.getInstance().convertAddress(MoreCommentActivity.this, locations.getLatitude(), locations.getLongitude()));

                            }
                            int author;
                            if (TextUtils.isEmpty(isAuthor)) {
                                author = 0;
                            } else {
                                author = Integer.valueOf(isAuthor);
                            }
                            requestBean.setIsAuthor(author);
                            requestBean.setParentId("");//评论回复的回复才需要
                            requestBean.setRelatedId(relatedId);
                            requestBean.setRelatedTitle(relatedTitle);
                            requestBean.setRelatedCover(relatedCover);
                            requestBean.setRelatedMediaId(relatedMediaId);
                            requestBean.setRelatedMediaType(relatedMediaType);
                            requestBean.setRelatedPgcId(relatedPgcId);
                            if (replyCommentObject != null && (replyCommentObject instanceof CommentListBean.DataBean)) {
                                CommentListBean.DataBean dataBean = (CommentListBean.DataBean) replyCommentObject;
                                requestBean.setToMediaName(dataBean.getMediaName());
                                requestBean.setToMediaId(dataBean.getMediaId());
                                requestBean.setToPgcId(dataBean.getPgcId());
                                requestBean.setToMediaType(dataBean.getMediaType());
                                requestBean.setToContent(dataBean.getContent());
                            }

                            requestBean.setToMediaIsAuthor(null);
                            getPresenter().requstCommentReplies(requestBean, isHasChild, position);
                        }
                    }
                });
    }

    @Override
    public void commentAddOrDelete(CommentBean cBean, int position, boolean addOrDelete) {

    }

    /**
     * 因为是连续点赞，所以不需要判断点赞状态展示动画
     */
    public void getLike() {
        if (dataBean == null) {
            return;
        }
        int up = 1;
            /**
            * 慧姐说底部的点赞不用动画
            */
        if (up == 1) {
            imgPraise.setVisibility(View.VISIBLE);
            favoriteLike.setImageResource(R.mipmap.icon_like);
            imgPraise.setComposition(LottieComposition.Factory.fromFileSync(this, "middle_like.json"));
            imgPraise.playAnimation();
        }

        LikeRequestBean likeOrCommentBean = LikeRequestBean.getInstance();
        likeOrCommentBean.setChannel_id(null);//新鲜事没有频道id
        likeOrCommentBean.setChannel_name(null);
        likeOrCommentBean.setContent(dataBean.getContent());
        likeOrCommentBean.setCategory(null); //新鲜事没有关键词
        likeOrCommentBean.setContentType(commentContentType);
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
                    public void like(int type, int position) {
                        dataBean.isUp = type != 0;
                        if (type == 1) {
                            dataBean.setUpCount(dataBean.getUpCount() + 1);
                            dataBean.setUp(true);
                        } else {
                            dataBean.setUpCount(dataBean.getUpCount() - 1);
                            dataBean.setUp(false);
                        }
                        if (contentType != null) {
                            if (contentType.equals(Constants.TYPE_ARTICLE) || contentType.equals(Constants.TYPE_ALTAS)) {
                                EventBus.getDefault().post(new MessageEvent(MessageEvent.ARTICLE_PRAISED_COMMENT, groupPosition, type));
                            } else if (contentType.equals(Constants.TYPE_FREASH)) {
                                EventBus.getDefault().post(new MessageEvent(MessageEvent.FRESH_PRAISED_COMMENT, groupPosition, type));
                            } else if (contentType.equals(Constants.TYPE_VIDEO)) {
                                EventBus.getDefault().post(new MessageEvent(MessageEvent.VIDEO_PRAISED_COMMENT, groupPosition, type));
                            }
                        }
                        if (!imgPraise.isAnimating()) {
                            updateLikeView();
                        }
                    }
                });
    }

    private void setLikeView(int type) {
        favoriteLike.setVisibility(View.VISIBLE);
        ivFavorite.setVisibility(View.INVISIBLE);
        if (type == 0) {
            imgPraise.setImageResource(R.mipmap.icon_praise_normal);
            favoriteLike.setImageResource(R.mipmap.icon_unlike);
            tvPraiseNum.setTextColor(ContextCompat.getColor(this, R.color.color_A1A3AF));
        } else {
            imgPraise.setImageResource(R.mipmap.icon_praised);
            favoriteLike.setImageResource(R.mipmap.icon_like);
            tvPraiseNum.setTextColor(ContextCompat.getColor(this, R.color.color_FF3E35));
        }
    }

    /**
     * 设置点赞样式
     */
    public void updateLikeView() {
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
        favoriteLike.setVisibility(View.VISIBLE);
        ivFavorite.setVisibility(View.INVISIBLE);
        if (dataBean.isUp) {
            favoriteLike.setImageResource(R.mipmap.icon_like);
            imgPraise.setImageResource(R.mipmap.icon_praised);
            tvPraiseNum.setTextColor(ContextCompat.getColor(this, R.color.color_FF3E35));
        } else {
            imgPraise.setImageResource(R.mipmap.icon_praise_normal);
            favoriteLike.setImageResource(R.mipmap.icon_unlike);
            tvPraiseNum.setTextColor(ContextCompat.getColor(this, R.color.color_A1A3AF));
        }
    }

    public void showDialog() {
        if (mEditTextDialog == null) {
            mEditTextDialog = EditTextDialog.getEditTextDialogInstance();
        }
        EditTextDialog.setIsHasChild(true);
        EditTextDialog.setReplyObject(null);
        mEditTextDialog.initView(MoreCommentActivity.this, actAttentionDynamicComment, null, null);
        if (dataBean != null) {
            mEditTextDialog.setHint(dataBean.getMediaName());
        }
        mEditTextDialog.showDialog();
    }

    public void deleteComment(String id) {
        business.deleteComment(id, 0, new CommentListener() {
            @Override
            public void comment(PublishCommentBean dataBean, int position) {

            }

            @Override
            public void deleteComment(int position) {
                if (contentType != null) {
                    if (contentType.equals(Constants.TYPE_ARTICLE) || contentType.equals(Constants.TYPE_ALTAS)) {
                        EventBus.getDefault().post(new MessageEvent(MessageEvent.ARTICLE_DELETE_COMMENT, groupPosition));
                    } else if (contentType.equals(Constants.TYPE_FREASH)) {
                        EventBus.getDefault().post(new MessageEvent(MessageEvent.FRESH_DELETE_COMMENT, groupPosition));
                    } else if (contentType.equals(Constants.TYPE_VIDEO)) {
                        EventBus.getDefault().post(new MessageEvent(MessageEvent.VIDEO_DELETE_COMMENT, groupPosition));
                    }
                }
                finish();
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

    private void setPraiseType(boolean isPraised, ImageView imgPraise, TextView textView) {
        if (isPraised) {
            imgPraise.setImageResource(R.mipmap.icon_praised);
            textView.setTextColor(ContextCompat.getColor(this, R.color.color_FF3E35));
        } else {
            imgPraise.setImageResource(R.mipmap.icon_praise_normal);
            textView.setTextColor(ContextCompat.getColor(this, R.color.color_A1A3AF));
        }
    }

    @Override
    public void onLoadmore(RefreshLayout refreshLayout) {
        currentPage++;
        requstCommentPageSearch(currentPage);
    }

    @Override
    public void onRefresh(RefreshLayout refreshLayout) {
        currentPage = 1;
        isRefresh = true;

        smartrefreshLayout.setEnableLoadMore(true);
        baseSwitch.commentSwitch = true;
        baseSwitch.upSwitch = true;
        baseSwitch.countSwitch = true;
        getPresenter().requstCommentSearch(baseSwitch, Constants.TYPE_COMMENT, "id", parentId, "1", "10", relatedId, "", contentType);
        requstCommentPageSearch(currentPage);
    }
}
