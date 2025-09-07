package com.lcworld.haiwainet.framework.widget.dialog;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.location.Location;
import android.os.Build;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.bean.CommentRequestBean;
import com.lcworld.haiwainet.framework.bean.PublishCommentBean;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.UNBDLocationUtil;
import com.lcworld.haiwainet.ui.attention.adapter.VisionCommentExpandAdp;
import com.lcworld.haiwainet.ui.comment.CExpandableListView;
import com.lcworld.haiwainet.ui.haike.view.EditTextDialog;
import com.lcworld.haiwainet.ui.home.bean.CommentListBean;
import com.lcworld.haiwainet.ui.home.bean.ReplyCommentBean;
import com.lcworld.haiwainet.ui.home.view.ObservableScrollView;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.nearby.listener.CommentListener;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;

import java.util.ArrayList;
import java.util.List;

import cn.qqtheme.framework.util.ScreenUtils;

public class SmallVideoCommentPop extends PopupWindow implements View.OnClickListener {
    private ArrayList<CommentListBean.DataBean> dataMoreList;
    private View mView;
    private ContentServiceBusiness business;
    private Activity mContext;
    private int pageNum = 1;
    private TextView tvCommentNum;
    private ImageView closeView;
    public EditTextDialog mEditTextDialog;
    private CExpandableListView celComment;
    private VisionCommentExpandAdp visionCommentExpandAdp;
    private BaseSearchBean baseSearchBean;
    private List<CommentListBean.DataBean> dataList;
    private LinearLayout linsRoot;
    private LinearLayout linsBottom;
    private TextView tvPublishComment;
    private LinearLayout llNoComment;
    private LinearLayout lllNoComment;
    private ObservableScrollView obScroll;

    public SmallVideoCommentPop(Activity context, ContentServiceBusiness business, BaseSearchBean baseSearchBean) {
        this.mContext = context;
        this.business = business;
        this.baseSearchBean = baseSearchBean;
        dataMoreList = new ArrayList<>();
        Window win = mContext.getWindow();
        WindowManager.LayoutParams params = win.getAttributes();
        this.setFocusable(true);
        setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
        setInputMethodMode(PopupWindow.INPUT_METHOD_NEEDED);
        mView = LayoutInflater.from(context).inflate(R.layout.popup_small_video_comment, null);
        this.setContentView(mView);
        this.setWidth(LayoutParams.MATCH_PARENT);
        this.setHeight((ScreenUtils.heightPixels(mContext)) - AppUtils.getStatusBarHeight(mContext) - AppUtils.getScreenWidth(mContext) * 9 / 16);
        this.setAnimationStyle(R.style.AnimBottom);
        ColorDrawable dw = new ColorDrawable(mContext.getResources().getColor(R.color.transparent));
        this.setBackgroundDrawable(dw);
        initView(mView);
        setListner();
        initPup();//mEditTextDialog  下面这个方法initExpandableListView用到了这个，所以在上面
        initExpandableListView();
    }

    private void initView(View mView) {
        StringUtil.setViewGray(mView);
        obScroll = mView.findViewById(R.id.ob_scroll);
        linsRoot = mView.findViewById(R.id.lins_root);
        linsBottom = mView.findViewById(R.id.lins_bottom);
        llNoComment = mView.findViewById(R.id.ll_no_comment);
        lllNoComment = mView.findViewById(R.id.lll_no_comment);
        tvPublishComment = mView.findViewById(R.id.tv_publish_comment);
        StringUtil.setTypeFaceBold(tvPublishComment, mContext);
        closeView = mView.findViewById(R.id.iv_small_video_details_close);
        tvCommentNum = mView.findViewById(R.id.tv_comment_num);
        celComment = mView.findViewById(R.id.cel_comment);
        celComment.setLoadingMoreEnabled(true);
        StringUtil.setTypeFaceBold(tvCommentNum, mContext);
    }

    private void setListner() {
        closeView.setOnClickListener(this);
        tvPublishComment.setOnClickListener(this);
        linsBottom.setOnClickListener(this);
    }

    /**
     * 初始化评论和回复列表
     */
    private void initExpandableListView() {
        celComment.setGroupIndicator(null);
        //默认展开所有回复
        visionCommentExpandAdp = new VisionCommentExpandAdp(mContext, celComment, null, lllNoComment, null, tvCommentNum, business, linsRoot, mEditTextDialog, baseSearchBean.getContentType(), true);
        visionCommentExpandAdp.setTextNumVisible(true);
        celComment.setAdapter(visionCommentExpandAdp);
        celComment.setmLoadingListener(new CExpandableListView.LoadingListener() {
            @Override
            public void onLoadMore() {
                if (dataList.size() == 10) {
                    pageNum++;
                    requstCommentPageSearch(pageNum);
                }
            }

            @Override
            public void onRefresh() {

            }
        });
    }

    public void initPup() {
        mEditTextDialog = EditTextDialog.getEditTextDialogInstance()
                .initView(mContext, mView.findViewById(R.id.lins_root), null, null, true)
                .setMyOnClickListener(new EditTextDialog.MyOnClickListener() {
                    @Override
                    public void onClick(String text, boolean isHasChild, Object replyObject, Object replyCommentObject, int position) {
                        if (replyObject != null && (replyObject instanceof CommentListBean.DataBean.ReplyListBean)) {
                            CommentListBean.DataBean.ReplyListBean replyListBean = (CommentListBean.DataBean.ReplyListBean) replyObject;
                            replyReplyComment(replyListBean, text, position);
                        } else if (isHasChild && replyObject == null) {
                            replyComment(text, replyCommentObject, position);
                        } else {
                            addComment(text);
                        }
                    }
                });
    }

    private void replyComment(String text, Object replyCommentObject, int position) {
        String commentId = dataMoreList.get(position).getId();
        CommentRequestBean requestBean = CommentRequestBean.getInstance();
        requestBean.setContent(text);
        if (baseSearchBean == null) {
            return;
        }
        requestBean.setContentType(baseSearchBean.getContentType());
        requestBean.setCommentId(commentId);
        requestBean.setAddress(baseSearchBean.getAddress());
        int isAuthor = StringUtil.isUser(baseSearchBean) ? 1 : 0;
        requestBean.setIsAuthor(isAuthor);
        requestBean.setParentId("");
        requestBean.setRelatedId(baseSearchBean.getId());
        requestBean.setRelatedTitle(baseSearchBean.getTitle());
        if (baseSearchBean.getCover() != null && baseSearchBean.getCover().size() > 0) {
            requestBean.setRelatedCover(baseSearchBean.getCover().get(0));
        }
        Location locations = UNBDLocationUtil.getInstance().getLocations(mContext);
        if (locations != null) {
            requestBean.setLongitude(locations.getLongitude());
            requestBean.setLatitude(locations.getLatitude());
            requestBean.setAddress(UNBDLocationUtil.getInstance().convertAddress(mContext, locations.getLatitude(), locations.getLongitude()));

        }
        requestBean.setRelatedMediaId(baseSearchBean.getMediaId());
        requestBean.setRelatedMediaType(baseSearchBean.getMediaType());
        requestBean.setRelatedPgcId(baseSearchBean.getPgcId());

        if (replyCommentObject != null && (replyCommentObject instanceof CommentListBean.DataBean)) {
            CommentListBean.DataBean dataBean = (CommentListBean.DataBean) replyCommentObject;
            requestBean.setToMediaName(dataBean.getMediaName());
            requestBean.setToMediaId(dataBean.getMediaId());
            requestBean.setToPgcId(dataBean.getPgcId());
            requestBean.setToMediaType(dataBean.getMediaType());
            requestBean.setToContent(dataBean.getContent());
        }

        requestBean.setToMediaIsAuthor(null);
        RetrofitUtils.getBaseAppInstance().commentReplies(requestBean).subscribe(new RxSubscriberCallBack<ReplyCommentBean>(null) {
            @Override
            public void onFailed(String message) {
            }

            @Override
            public void onSuccess(ReplyCommentBean replyCommentBean) {
                ReplyCommentBean.DataBean data = replyCommentBean.getData();
                int commentCount = Integer.valueOf(StringUtil.setIntText(baseSearchBean.getCommentCount()));
                ++commentCount;
                baseSearchBean.setCommentCount(String.valueOf(commentCount));
                setCommentNum(commentCount + "");
                long createTime = data.getCreateTime();
                String isAuthor = StringUtil.isUser(baseSearchBean) ? "1" : "0";
                if (UserData.getUserInfo() != null) {
                    String name = UserData.getUserInfo().getName();
                    String mediaType = UserData.getUserInfo().getMediaType();
                    String mediaId = UserData.getUserInfo().getMediaId();
                    String mediaIcon = UserData.getUserInfo().getIcon();
                    String isIdentification = UserData.getUserInfo().getIsIdentification();
                    int fromIsIdentification = 0;
                    if (!TextUtils.isEmpty(isIdentification)) {
                        fromIsIdentification = Integer.valueOf(StringUtil.setIntText(isIdentification));
                    }
                    if (replyCommentBean != null) {
                        CommentListBean.DataBean.ReplyListBean replyListBean = new CommentListBean.DataBean.ReplyListBean(StringUtil.setStrText(data.getAddress()), createTime, data.getContent(), isAuthor, name, mediaIcon, mediaId, mediaType, data.getToMediaName(), data.getToMediaIcon(), data.getToMediaId(), data.getToMediaIsAuthor(), data.getToMediaType(), data.getId(), fromIsIdentification, false, data.getParentId());
                        visionCommentExpandAdp.addTheReplyData(replyListBean, position);
                    }
                }
            }
        });
    }

    private void replyReplyComment(CommentListBean.DataBean.ReplyListBean replyListBean, String text, int position) {
        String commentId = dataMoreList.get(position).getId();
        CommentRequestBean requestBean = CommentRequestBean.getInstance();
        requestBean.setContent(text);
        if (baseSearchBean == null) {
            return;
        }
        requestBean.setContentType(baseSearchBean.getContentType());
        requestBean.setCommentId(commentId);
        requestBean.setAddress(baseSearchBean.getAddress());
        int isAuthor = StringUtil.isUser(baseSearchBean) ? 1 : 0;
        requestBean.setIsAuthor(isAuthor);
        requestBean.setParentId(replyListBean.getId());
        requestBean.setRelatedId(baseSearchBean.getId());
        requestBean.setRelatedTitle(baseSearchBean.getTitle());
        if (baseSearchBean.getCover() != null && baseSearchBean.getCover().size() > 0) {
            requestBean.setRelatedCover(baseSearchBean.getCover().get(0));
        }
        requestBean.setRelatedMediaId(baseSearchBean.getMediaId());
        requestBean.setRelatedMediaType(baseSearchBean.getMediaType());
        requestBean.setRelatedPgcId(baseSearchBean.getPgcId());
        requestBean.setToMediaId(replyListBean.getMediaId());
        requestBean.setToMediaIcon(replyListBean.getMediaIcon());
        requestBean.setToMediaName(replyListBean.getMediaName());
        requestBean.setToPgcId(replyListBean.getPgcId());
        requestBean.setToMediaType(replyListBean.getMediaType());
        requestBean.setToMediaIsAuthor(replyListBean.getIsAuthor());
        Location locations = UNBDLocationUtil.getInstance().getLocations(mContext);
        if (locations != null) {
            requestBean.setLongitude(locations.getLongitude());
            requestBean.setLatitude(locations.getLatitude());
            requestBean.setAddress(UNBDLocationUtil.getInstance().convertAddress(mContext, locations.getLatitude(), locations.getLongitude()));
        }
        RetrofitUtils.getBaseAppInstance().commentReplies(requestBean).subscribe(new RxSubscriberCallBack<ReplyCommentBean>(null) {
            @Override
            public void onFailed(String message) {
            }

            @Override
            public void onSuccess(ReplyCommentBean replyCommentBean) {
                ReplyCommentBean.DataBean data = replyCommentBean.getData();
                int commentCount = Integer.valueOf(StringUtil.setIntText(baseSearchBean.getCommentCount()));
                ++commentCount;
                baseSearchBean.setCommentCount(String.valueOf(commentCount));
                setCommentNum(commentCount + "");
                long createTime = data.getCreateTime();
                String isAuthor = StringUtil.isUser(baseSearchBean) ? "1" : "0";
                if (UserData.getUserInfo() != null) {
                    String name = UserData.getUserInfo().getName();
                    String mediaType = UserData.getUserInfo().getMediaType();
                    String mediaId = UserData.getUserInfo().getMediaId();
                    String mediaIcon = UserData.getUserInfo().getIcon();
                    String isIdentification = UserData.getUserInfo().getIsIdentification();
                    int fromIsIdentification = 0;
                    if (!TextUtils.isEmpty(isIdentification)) {
                        fromIsIdentification = Integer.valueOf(StringUtil.setIntText(isIdentification));
                    }
                    if (replyCommentBean != null) {
                        CommentListBean.DataBean.ReplyListBean replyListBean = new CommentListBean.DataBean.ReplyListBean(StringUtil.setStrText(data.getAddress()), createTime, data.getContent(), isAuthor, name, mediaIcon, mediaId, mediaType, data.getToMediaName(), data.getToMediaIcon(), data.getToMediaId(), data.getToMediaIsAuthor(), data.getToMediaType(), data.getId(), fromIsIdentification, false, data.getParentId());
                        visionCommentExpandAdp.addTheReplyData(replyListBean, position);
                    }
                }
            }
        });
    }

    @Override
    public void dismiss() {
        super.dismiss();
    }

    public void setBackgroundAlpha(float backgroundAlpha) {
        WindowManager.LayoutParams lp = mContext.getWindow().getAttributes();
        lp.alpha = backgroundAlpha;
        mContext.getWindow().setAttributes(lp);
    }

    public void show(View view) {
//        setBackgroundAlpha(0.6f);
        showAtLocation(view, Gravity.BOTTOM, 0, 0);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            celComment.setNestedScrollingEnabled(true);
            obScroll.setNestedScrollingEnabled(false);
        }
        celComment.setLoadingMoreEnabled(true);

        if (dataMoreList != null) {
            dataMoreList.clear();
            if (visionCommentExpandAdp != null)
                visionCommentExpandAdp.setDataList(dataMoreList);
        }
        pageNum = 1;
        requstCommentPageSearch(pageNum);
    }

    public void addComment(String text) {
        CommentRequestBean requestBean = CommentRequestBean.getInstance();
        requestBean.setContent(text);
        if (baseSearchBean == null) {
            return;
        }
        requestBean.setContentType(baseSearchBean.getContentType());
        requestBean.setRelatedId(baseSearchBean.getId());
        requestBean.setRelatedType(baseSearchBean.getContentType());
        requestBean.setRelatedTitle(baseSearchBean.getTitle());
        if (baseSearchBean.getCover() != null && baseSearchBean.getCover().size() > 0) {
            requestBean.setRelatedCover(baseSearchBean.getCover().get(0));
        }
        requestBean.setRelatedMediaId(baseSearchBean.getMediaId());
        requestBean.setRelatedMediaType(baseSearchBean.getMediaType());
        requestBean.setRelatedPgcId(baseSearchBean.getPgcId());
        int isAuthor = StringUtil.isUser(baseSearchBean) ? 1 : 0;
        requestBean.setIsAuthor(isAuthor);
        Location locations = UNBDLocationUtil.getInstance().getLocations(mContext);
        if (locations != null) {
            requestBean.setLongitude(locations.getLongitude());
            requestBean.setLatitude(locations.getLatitude());
            requestBean.setAddress(UNBDLocationUtil.getInstance().convertAddress(mContext, locations.getLatitude(), locations.getLongitude()));
        }
        business.sendComment(requestBean, -1, new CommentListener() {
            @Override
            public void comment(PublishCommentBean commentBean, int position) {
                if (UserData.getUserInfo() == null) {
                    return;
                }
                String country = commentBean.getAddress();
                int upCount = Integer.valueOf(StringUtil.setIntText(commentBean.getUpNum()));
                String mediaId = commentBean.getMediaId();
                String isAuthor = StringUtil.isUser(baseSearchBean) ? "1" : "0";
                String mediaName = UserData.getUserInfo().getName();
                String mediaType = commentBean.getMediaType();
                String content = commentBean.getContent();
                String mediaIcon = UserData.getUserInfo().getIcon();
                long createTime = commentBean.getCreateTime();
                String id = commentBean.getId();
                String isIdentification = UserData.getUserInfo().getIsIdentification();
                int fromIsIdentification = 0;
                if (!TextUtils.isEmpty(isIdentification)) {
                    fromIsIdentification = Integer.valueOf(StringUtil.setIntText(isIdentification));
                }
                CommentListBean.DataBean dataBean = new CommentListBean.DataBean(StringUtil.setStrText(country), upCount, createTime,
                        content, isAuthor, mediaName, mediaType, mediaId, mediaIcon, fromIsIdentification, id, Constants.COMMENT_TYPE_NORMAL);
                dataMoreList.add(0, dataBean);
                visionCommentExpandAdp.setDataList(dataMoreList);
                int size = dataMoreList.size();
                for (int i = 0; i < size; i++) {
                    celComment.expandGroup(i);
                }
                lllNoComment.setVisibility(View.GONE);
                int commentCount = Integer.valueOf(StringUtil.setIntText(baseSearchBean.getCommentCount()));
                ++commentCount;
                setCommentNum(commentCount + "");
                baseSearchBean.setCommentCount(String.valueOf(commentCount));
                celComment.loadNoMore();
            }

            @Override
            public void deleteComment(int position) {
            }
        });
    }


    /**
     * 获取评论列表
     */
    private void requstCommentPageSearch(int pageNum) {
        BaseSwitch baseSwitch = new BaseSwitch();
        baseSwitch.replySwitch = true;
        baseSwitch.commentSwitch = true;
        baseSwitch.upSwitch = true;
        baseSwitch.countSwitch = true;
        RetrofitUtils.getBaseAppInstance().commentSearch(baseSwitch, Constants.TYPE_COMMENT, "", "", String.valueOf(pageNum), "10", baseSearchBean.getId(), "", baseSearchBean.getContentType()).subscribe(new RxSubscriberCallBack<CommentListBean>(null) {
            @Override
            public void onFailed(String message) {
            }

            @Override
            public void onSuccess(CommentListBean commentListBean) {
                setCommentListData(commentListBean);
            }

        });
    }

    private void setCommentListData(CommentListBean commentListBean) {
        if (commentListBean.getCode() != null) {
            dataList = commentListBean.getData();
            if (pageNum == 1) {
                dataMoreList.clear();
            }
            if (dataList == null || dataList.size() == 0) {
                if (pageNum == 1) {
                    celComment.setNoreGone();
                } else {
                    celComment.loadNoMore();
                }
            } else if (dataList.size() < 10) {
                celComment.loadNoMore();
            } else {
                celComment.setLoading();
                if (Build.VERSION.SDK_INT < Build.VERSION_CODES.LOLLIPOP) {
                    celComment.loadMoreAction();
                }
            }

            if (dataList != null && dataList.size() > 0) {
                dataMoreList.addAll(dataList);
            }

            if (dataMoreList != null && dataMoreList.size() > 0) {
                lllNoComment.setVisibility(View.GONE);
            } else {
                lllNoComment.setVisibility(View.VISIBLE);
            }

            visionCommentExpandAdp.setBaseSearchBean(baseSearchBean);
            visionCommentExpandAdp.setDataList(dataMoreList);
            int size = dataMoreList.size();
            setCommentNum(StringUtil.setDiscussionNum(baseSearchBean.getCommentCount()));
            for (int i = 0; i < size; i++) {
                celComment.expandGroup(i);
            }
        }
    }

    public void setCommentNum(String commentCount) {
        baseSearchBean.setCommentCount(commentCount + "");
        tvCommentNum.setText("评论（" + commentCount + "）");
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.iv_small_video_details_close:
                dismiss();
                break;
            case R.id.lins_bottom:
            case R.id.tv_publish_comment:
                if (mEditTextDialog == null) {
                    return;
                }
                if (UserData.getNowToken() == null) {
                    if (baseSearchBean != null) {
                        TransitIntent.intentLoginActivity(mContext, baseSearchBean.getContentType());
                    } else {
                        TransitIntent.intentLoginActivity(mContext, null);
                    }
                    return;
                }
                EditTextDialog.setIsHasChild(false);
                mEditTextDialog.initView(mContext, mView, null, null, true);
                mEditTextDialog.showDialog();
                break;
        }
    }

    public void setVideoData(BaseSearchBean baseSearchBean) {
        this.baseSearchBean = baseSearchBean;
    }
}
