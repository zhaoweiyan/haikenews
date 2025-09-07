package com.lcworld.haiwainet.ui.home.activity;

import static com.lcworld.haiwainet.framework.application.SoftApplication.getPlayService;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.webkit.ValueCallback;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.aliyun.svideo.base.widget.beauty.seekbar.IndicatorUtils;
import com.aliyun.svideo.common.utils.PermissionUtils;
import com.aliyun.svideo.common.utils.PermissonDialog;
import com.bumptech.glide.Glide;
import com.google.gson.Gson;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.bean.CommentRequestBean;
import com.lcworld.haiwainet.framework.bean.LikeRequestBean;
import com.lcworld.haiwainet.framework.bean.PublishCommentBean;
import com.lcworld.haiwainet.framework.bean.SensorsShareBean;
import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.SDcardUtil;
//import com.lcworld.haiwainet.framework.util.SensorsUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.framework.util.UNBDLocationUtil;
import com.lcworld.haiwainet.framework.util.VideoUtil;
import com.lcworld.haiwainet.framework.widget.CircleImageView;
import com.lcworld.haiwainet.framework.widget.MyRecycleView;
import com.lcworld.haiwainet.framework.widget.dialog.FontSizeDialog;
import com.lcworld.haiwainet.framework.widget.share.MoreShareDialog;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.WebViewH5Utils;
import com.lcworld.haiwainet.ui.attention.adapter.VisionCommentExpandAdp;
import com.lcworld.haiwainet.ui.attention.bean.CommentBean;
import com.lcworld.haiwainet.ui.comment.CExpandableListView;
import com.lcworld.haiwainet.ui.haike.view.EditTextDialog;
import com.lcworld.haiwainet.ui.home.adapter.BrokeNewsAdapter;
import com.lcworld.haiwainet.ui.home.adapter.RelatedNewsAdp;
import com.lcworld.haiwainet.ui.home.bean.AppAudioBean;
import com.lcworld.haiwainet.ui.home.bean.CommentListBean;
import com.lcworld.haiwainet.ui.home.bean.NewsFlashBean;
import com.lcworld.haiwainet.ui.home.bean.ReplyCommentBean;
import com.lcworld.haiwainet.ui.home.fragment.DetailFlashDialogFragment;
import com.lcworld.haiwainet.ui.home.model.NewsDetailsModel;
import com.lcworld.haiwainet.ui.home.modelimpl.NewsDetailsImpl;
import com.lcworld.haiwainet.ui.home.presenter.NewsDetailsPresenter;
import com.lcworld.haiwainet.ui.home.view.MyWebView;
import com.lcworld.haiwainet.ui.home.view.NewsDetailsView;
import com.lcworld.haiwainet.ui.home.view.ObservableScrollView;
import com.lcworld.haiwainet.ui.huodong.widget.CommonDialog;
import com.lcworld.haiwainet.ui.login.bean.LoginBean;
import com.lcworld.haiwainet.ui.login.bean.UserBean;
import com.lcworld.haiwainet.ui.main.audio.OnPlayerStateListener;
import com.lcworld.haiwainet.ui.main.audio.PlayService;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.nearby.listener.CollectListener;
import com.lcworld.haiwainet.ui.nearby.listener.CommentListener;
import com.lcworld.haiwainet.ui.nearby.listener.LikeListener;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;
import com.lcworld.haiwainet.ui.utils.NewsClockInAnimator;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.adapter.IAdapterListener;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;
import com.lcworld.haiwainet.ui.video.inteface.AttentionListener;
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse;
import com.zhy.view.flowlayout.FlowLayout;
import com.zhy.view.flowlayout.TagAdapter;
import com.zhy.view.flowlayout.TagFlowLayout;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import cn.sharesdk.sina.weibo.SinaWeibo;
import cn.sharesdk.wechat.friends.Wechat;
import cn.sharesdk.wechat.moments.WechatMoments;

/**
 * 新闻正文页
 */
@Route(path = ConstantUtils.ACTIVITY_HOME_NEWSDETAILSACTIVITY)
public class NewsDetailsActivity extends BaseActivity<NewsDetailsModel, NewsDetailsView, NewsDetailsPresenter> implements PlayService.OnPlayerPauseListener, OnPlayerStateListener, NewsDetailsView, View.OnClickListener, MyWebView.OnWebListener {
    public static final String TAG = "NewsDetailsActivity";
    @BindView(R.id.civ_header)
    CircleImageView civHeader;
    @BindView(R.id.img_back)
    ImageView imgBack;
    @BindView(R.id.cel_comment)
    CExpandableListView celComment;
    @BindView(R.id.ll_back)
    LinearLayout llBack;
    @BindView(R.id.ll_input)
    RelativeLayout llInput;
    @BindView(R.id.tv_input)
    TextView tvInput;
    @BindView(R.id.iv_flash_comment)
    ImageView ivFlashComment;
    @BindView(R.id.tv_comment_num)
    TextView tvCommentNum;
    @BindView(R.id.ll_comment)
    RelativeLayout llComment;
    @BindView(R.id.iv_favorite)
    LottieAnimationView ivFavorite;
    @BindView(R.id.tv_like_num)
    TextView tvLikeNum;
    @BindView(R.id.rl_favorite)
    RelativeLayout rlFavorite;

    @BindView(R.id.iv_like)
    ImageView ivLike;
    @BindView(R.id.ll_share)
    LinearLayout llShare;
    @BindView(R.id.ll_bottom_comment_newsdetail)
    LinearLayout llBottomCommentNewsdetail;
    @BindView(R.id.img_broke)
    ImageView imgBroke;
    @BindView(R.id.sv_news_details)
    ObservableScrollView svNewsDetails;
    @BindView(R.id.img_more)
    ImageView imgMore;
    @BindView(R.id.img_comment)
    ImageView imgComment;
    @BindView(R.id.ll_no_comment)
    LinearLayout llNoComment;
    @BindView(R.id.tv_author)
    TextView tvAuthor;
    @BindView(R.id.iv_collect)
    ImageView ivCollect;
    @BindView(R.id.img_attention)
    ImageView imgAttention;
    @BindView(R.id.rel_title)
    RelativeLayout relTitle;
    @BindView(R.id.tv_main_body)
    TextView tvMainBody;
    @BindView(R.id.tv_publish_comment)
    TextView tvPublishComment;
    @BindView(R.id.ll_collect)
    LinearLayout llCollect;
    @BindView(R.id.act_home_news_details)
    RelativeLayout actHomeNewsDetails;
    @BindView(R.id.ll_top)
    LinearLayout llTop;
    @BindView(R.id.rel_header)
    RelativeLayout relHeader;
    @BindView(R.id.iv_vip)
    ImageView ivVip;
    @BindView(R.id.img_loading)
    ImageView imgLoading;
    @BindView(R.id.lin_loading)
    LinearLayout linLoading;
    @BindView(R.id.bottom_container)
    FrameLayout bottomContainer;
    private TextView tvComment;
    public EditTextDialog mEditTextDialog;
    public boolean isLoadFinish;
    protected String newsId;
    protected String collectId;
    private VisionCommentExpandAdp visionCommentExpandAdp;
    protected ContentServiceBusiness business;
    protected String contentType = Constants.TYPE_ARTICLE;
    private boolean isChangeComment = true;
    public boolean isShowBaoLiao = true;
    private ObjectAnimator translationX;
    private int measureWidth;
    private int allHeight;
    public int llNewsContentHeight;
    private boolean isSmallerScreenHigh;
    private boolean isCommentSmallerScreenHigh;
    public View headNewsContentView;
    public View headNewsTagShare;
    public View headNewsCommentTitileTipView;
    public View headBrokeNewsView;
    private ConstraintLayout ll_like;
    private MyRecycleView mrvBrokeNews;
    private MyRecycleView mrvRecommend;
    public MyWebView wvNewsContent;
    private BrokeNewsAdapter adapter;
    private RelatedNewsAdp relatedNewsAdp;
    public TagFlowLayout tagFlowLayout;
    private List<CommentListBean.DataBean> dataList;
    private List<CommentListBean.DataBean> dataMoreList;
    private BaseSearchBean baseSearchBean;
    private MoreShareDialog moreShareDialog;
    private View llBreak;
    private View llRecommend;
    private View viewBrokeNewsDivider;
    private View viewRecommendDivider;
    private BaseSwitch baseSwitch;
    private int pageNum = 1;
    private LinearLayout llCommentTitle;
    private ImageView imgPraise;
    private TextView tvPraiseNum;
    private TextView tvStatement;
    private LinearLayout llStatement;
    private LinearLayout llWX;
    private LinearLayout llPYQ;
    private LinearLayout llSina;
    private View viewShareTop;
    private boolean isRefresh;
    private boolean isHideLoading;
    private boolean isLoad;
    private String pauseAudioId;
    private boolean isPlay;
    private String mediaId, pgcId, mediaType;

    private static final int PERMISSION_REQUEST_CODE = 1001;

    private static final int ALL_PERMISSION_REQUEST_CODE = 1002;
    private static final int PERMISSION_REQUEST_CODE_SAVE = 1003;
    private String refreshType;
    private List<NewsFlashBean> flashBeans;
    private String imageUrl = "";
    private Handler mHandle = new Handler() {
        @Override
        public void handleMessage(@NonNull Message msg) {
            TransitIntent.intentLoginActivity(NewsDetailsActivity.this, Constants.TYPE_ARTICLE);
        }
    };
    private NewsClockInAnimator clockInAnimator;
    private Integer commentCount;

    @Override
    public void onCreate() {
        setContentView(R.layout.act_home_news_details);
        ButterKnife.bind(this);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            String processName = getProcessName(this);
            String packageName = this.getPackageName();
            /**
             *
             * java.lang.RuntimeException: Using WebView from more than one process at once with the same data directory is not supported.
             * 安卓10 不同的进程使用webview报的错意思是不能在不同的进程使用
             *
             * 如果您的应用必须在多个进程中使用 WebView 的实例，则必须先利用 WebView.setDataDirectorySuffix() 函数为每个进程指定唯一的数据目录后缀，
             * 然后再在该进程中使用 WebView 的给定实例。 该函数会将每个进程的网络数据放入其在应用数据目录内自己的目录中。
             *
             *
             *
             * 解决Webview 导致的多进程异常，谷歌官方给出的解决方案。建议放在application的attach生命周期，
             * 不然会导致却引入了“webview already inited”WebView已经初始化的新问题
             */
            if (!packageName.equals(processName)) {//判断不等于默认的进程名称
                wvNewsContent.setDataDirectorySuffix(processName);
            }
        }
        Glide.with(this).asGif().load(R.drawable.loading).into(imgLoading);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            celComment.setNestedScrollingEnabled(true);
            svNewsDetails.setNestedScrollingEnabled(false);
        }
        celComment.scrollTo(0, 0);
        celComment.setPullRefreshEnabled(false);
        celComment.setNoMoreText("已加载全部");
        measureWidth = AppUtils.getMeasureWidth(imgBroke);
        translationX = new ObjectAnimator().ofFloat(imgBroke, "translationX", 0, AppUtils.getScreenWidth(this) + measureWidth);
        translationX.start();
        if (!EventBus.getDefault().isRegistered(this)) {//判断是否已经注册了（避免崩溃）
            EventBus.getDefault().register(this); //向EventBus注册该对象，使之成为订阅者
        }
        if (getPlayService() != null) {
            getPlayService().setOnPlayerStateListener(this);
            getPlayService().setOnPlayPauseListener(this);
        }
    }

    private String getProcessName(Context context) {
        if (context == null) return null;
        ActivityManager manager = (ActivityManager) context.getSystemService(Context.ACTIVITY_SERVICE);
        //获取软件安装列表信息,获得当前正在运行的所有应用程序的进程
        for (ActivityManager.RunningAppProcessInfo processInfo : manager.getRunningAppProcesses()) {
            if (processInfo.pid == android.os.Process.myPid()) {
                return processInfo.processName;
            }
        }
        return null;
    }

    public void setChangeComment(boolean isComment) {
        isChangeComment = isComment;
        if (!isComment) {
//            imgComment.setImageResource(R.mipmap.icon_article);
//            tvMainBody.setVisibility(View.VISIBLE);
        } else {
//            tvMainBody.setVisibility(View.GONE);
//            imgComment.setImageResource(R.mipmap.icon_comment);
        }
    }

    @Override
    public NewsDetailsPresenter createPresenter() {
        return new NewsDetailsPresenter();
    }

    @Override
    public NewsDetailsModel createModel() {
        return new NewsDetailsImpl();
    }

    @Override
    public void initView() {
        Bundle bundle = getIntent().getExtras();
//        boolean isWeb = false;
        if (bundle != null) {
            if (!TextUtils.isEmpty(bundle.getString("contentId"))) {
                newsId = bundle.getString("contentId");
            } else {
                newsId = bundle.getString("id");
            }
            collectId = newsId;

            mediaId = bundle.getString("mediaId");
            pgcId = bundle.getString("pgcId");
            mediaType = bundle.getString("mediaType");
        }
        String contentId = VideoUtil.getContentId(this);
        if (newsId != null && !newsId.equals(contentId)) {
            showMusicControl();
        }
        business = new ContentServiceBusiness(this, this);
        llBack = findViewById(R.id.ll_back);
        llBack.setOnClickListener(this);
        imgMore.setOnClickListener(this);
        imgBroke.setOnClickListener(this);
        dataMoreList = new ArrayList<>();
        StringUtil.setTypeFaceBold(tvPublishComment, this);
        initCommonView();
        initPup();
        initExpandableListView();
        baseSwitch = new BaseSwitch();
        baseSwitch.replySwitch = true;
        baseSwitch.commentSwitch = true;
        baseSwitch.collectSwitch = true;
        baseSwitch.upSwitch = true;
        baseSwitch.breakingSwitch = true;
        baseSwitch.isFollowSwitch = true;
        baseSwitch.countSwitch = true;
        getPresenter().getImageTextInfo(1, mediaType, mediaId, pgcId, Constants.TYPE_ARTICLE, "", newsId, baseSwitch);
        requstCommentPageSearch(pageNum);
        //点赞动画
        clockInAnimator = new NewsClockInAnimator(this);
        clockInAnimator.attach2Window();
    }

    private boolean onPageFinishedCalled = false;

    /**
     * 初始化公共视图，相关新闻、爆料、评论、底部view
     */
    protected void initCommonView() {
        llComment = findViewById(R.id.ll_comment);
        llComment.setOnClickListener(this);
        tvCommentNum = findViewById(R.id.tv_comment_num);
        ivFavorite = findViewById(R.id.iv_favorite);
        rlFavorite = findViewById(R.id.rl_favorite);
        rlFavorite.setOnClickListener(this);
        llShare = findViewById(R.id.ll_share);
        llShare.setOnClickListener(this);
        headNewsContentView = LayoutInflater.from(this).inflate(R.layout.layout_header_news_comment, null);
        headNewsTagShare = LayoutInflater.from(this).inflate(R.layout.layout_news_tag_share, null);
        tvStatement = headNewsTagShare.findViewById(R.id.tv_statement);
        llStatement = headNewsTagShare.findViewById(R.id.ll_statement);
        viewShareTop = headNewsTagShare.findViewById(R.id.view_share_top);
        llWX = headNewsTagShare.findViewById(R.id.ll_wx);
        llPYQ = headNewsTagShare.findViewById(R.id.ll_pyq);
        llSina = headNewsTagShare.findViewById(R.id.ll_sina);
        ll_like = headNewsTagShare.findViewById(R.id.ll_like);
        imgPraise = headNewsTagShare.findViewById(R.id.img_praise);
        tvPraiseNum = headNewsTagShare.findViewById(R.id.tv_praise_num);
        tagFlowLayout = headNewsTagShare.findViewById(R.id.id_flowlayout);
        headNewsCommentTitileTipView = LayoutInflater.from(this).inflate(R.layout.layout_news_comment_tip_title, null);
        tvComment = headNewsCommentTitileTipView.findViewById(R.id.tv_comment_num);
        llCommentTitle = headNewsCommentTitileTipView.findViewById(R.id.ll_comment_title);
        TextView tvComment = headNewsCommentTitileTipView.findViewById(R.id.tv_comment);
        StringUtil.setTypeFaceBold(tvComment, this);
        headBrokeNewsView = LayoutInflater.from(this).inflate(R.layout.layout_broke_news, null);
        llBreak = headBrokeNewsView.findViewById(R.id.ll_break);
        viewBrokeNewsDivider = headBrokeNewsView.findViewById(R.id.view_broke_news_divider);
        viewRecommendDivider = headBrokeNewsView.findViewById(R.id.view_recommend_divider);
        llRecommend = headBrokeNewsView.findViewById(R.id.ll_recommend);
        mrvBrokeNews = headBrokeNewsView.findViewById(R.id.mrv_broke_news);
        mrvBrokeNews.setLayoutManager(new LinearLayoutManager(this));
        mrvRecommend = headBrokeNewsView.findViewById(R.id.mrv_recommend);
        mrvRecommend.setLayoutManager(new LinearLayoutManager(this));

        wvNewsContent = headNewsContentView.findViewById(R.id.wv_news_content);
//        wvNewsContent.setEvent("attentionStatus", "isAttention");
        wvNewsContent.setOnWebListener(this);
        //联调时清除缓存，发布注释掉
//        wvNewsContent.clearCache(true);
//        wvNewsContent.getSettings().setCacheMode(WebSettings.LOAD_NO_CACHE);

//        String ua = wvNewsContent.getSettings().getUserAgentString();
//        wvNewsContent.getSettings().setUserAgentString(ua + "; hkAndroid");
        celComment.setHeaderView(wvNewsContent, true);
        celComment.setHeaderView(headNewsTagShare, true);
        celComment.setHeaderView(headBrokeNewsView, true);
        celComment.setHeaderView(headNewsCommentTitileTipView, true);
        int moveVisableDistance = AppUtils.getScreenHeight(NewsDetailsActivity.this) - IndicatorUtils.dp2px(NewsDetailsActivity.this, 94) - AppUtils.getStatusBarHeight(NewsDetailsActivity.this);
        int topScrollHeigh = IndicatorUtils.dp2px(this, 150);

        wvNewsContent.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                /**
                 * 20240426 true改成false，彬总宇鹏让改成url只要带着haiwainet.cn的都可跳转，不禁止跳转页面
                 * 20240711 勇哥宇鹏说不再限制
                 */
                return false;
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                if (!onPageFinishedCalled) {
                    onPageFinishedCalled = true;
                    //加载完成
                    linLoading.setVisibility(View.GONE);
//                    view.loadUrl(WebViewH5Utils.getWebViewFontsUrl());
                    setFontSize();
                }

            }

            @Nullable
            @Override
            public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                if (onPageFinishedCalled) {
                    WebResourceResponse response = super.shouldInterceptRequest(view, url);
                    return WebViewH5Utils.getWebViewFontsResponse(NewsDetailsActivity.this, response, url);
                } else {
                    // 在第一次加载时，不拦截字体请求
                    return super.shouldInterceptRequest(view, url);
                }
            }
        });

        svNewsDetails.setScrollViewListener(new ObservableScrollView.ScrollViewListener() {
            @Override
            public void onScrollChanged(ObservableScrollView scrollView, int scrollX, int scrollY, int oldScrollX, int oldScrollY) {
                if (isLoadFinish) {
                    isLoadFinish = false;
                    if (!isSmallerScreenHigh) {
                        imgBroke.setVisibility(View.VISIBLE);
                        llNewsContentHeight = wvNewsContent.getBottom() - moveVisableDistance;
                    }
//                    if (!isCommentSmallerScreenHigh) {
//                        allHeight = headBrokeNewsView.getBottom() - moveVisableDistance - IndicatorUtils.dp2px(NewsDetailsActivity.this, 4);
//                    }
                }
                if (scrollY >= allHeight - moveVisableDistance) {
                    if (isChangeComment) {
                        setChangeComment(false);
//                        tvCommentNum.setText("正文");
                    }
                } else {
                    if (!isChangeComment) {
                        setChangeComment(true);
                        if (commentCount == 0) {
                            tvCommentNum.setText(getString(R.string.comment));
                        } else {
                            tvCommentNum.setText(StringUtil.getRoundNumber(commentCount + ""));
                        }
                    }
                }
                if (scrollY > topScrollHeigh) {
                    llTop.setVisibility(View.VISIBLE);
                } else {
                    llTop.setVisibility(View.GONE);
                }
                if (!isSmallerScreenHigh) {
                    if (scrollY >= llNewsContentHeight) {
                        if (isShowBaoLiao) {
                            isShowBaoLiao = false;
                            translationX = new ObjectAnimator().ofFloat(imgBroke, "translationX", AppUtils.getScreenWidth(NewsDetailsActivity.this) - measureWidth, 0);
                            translationX.setDuration(2000);
                            translationX.start();
                        }
                    } else {
                        if (!isShowBaoLiao) {
                            isShowBaoLiao = true;
                            translationX = new ObjectAnimator().ofFloat(imgBroke, "translationX", 0, AppUtils.getScreenWidth(NewsDetailsActivity.this) + measureWidth);
                            translationX.setDuration(2000);
                            translationX.start();
                        }
                    }
                }
            }
        });
        doOnclick();
    }

    @Override
    public void intentPersonalActivity(String param) {
        jumpPersonalActivity(param);
    }

    private void jumpPersonalActivity(String param) {
        Uri uri = Uri.parse(param);
        Set<String> names = uri.getQueryParameterNames();
        String id = null;
        String mediaId = null;
        String pgcId = null;
        String mediaType = null;
        for (String name : names) {
            if (name.equals("contentType")) {
                contentType = uri.getQueryParameter(name);
            }
            if (name.equals("id")) {
                id = uri.getQueryParameter(name);
            }
            if (name.equals("mediaId")) {
                mediaId = uri.getQueryParameter(name);
            }
            if (name.equals("pgcId")) {
                pgcId = uri.getQueryParameter(name);
            }
            if (name.equals("mediaType")) {
                mediaType = uri.getQueryParameter(name);
            }
        }
        if (contentType.equals(Constants.TYPE_PERSONALDETAILS)) {
            TransitIntent.intentPersonalActivity(false, pgcId, mediaId, mediaType);
        }
    }

    @Override
    public void onProgressChanged(int progress) {
        if (progress < 100) {
//            if (!isHideLoading) {
//                svNewsDetails.setVisibility(View.GONE);
//            }
        } else if (progress == 100 && !isLoadFinish) {
            wvNewsContent.getSettings().setBlockNetworkImage(false);
            if (!wvNewsContent.getSettings().getLoadsImagesAutomatically()) {
                wvNewsContent.getSettings().setLoadsImagesAutomatically(true);
            }
            svNewsDetails.setVisibility(View.VISIBLE);
            svNewsDetails.scrollTo(0, 0);
            isLoadFinish = true;
            wvNewsContent.postDelayed(new Runnable() {
                @Override
                public void run() {
                    llNewsContentHeight = wvNewsContent.getBottom();
                    if (llNewsContentHeight < AppUtils.getScreenHeight(NewsDetailsActivity.this)) {
                        imgBroke.setVisibility(View.VISIBLE);
                        isShowBaoLiao = false;
                        translationX = new ObjectAnimator().ofFloat(imgBroke, "translationX", AppUtils.getScreenWidth(NewsDetailsActivity.this) - measureWidth, 0);
                        translationX.setDuration(2000);
                        translationX.start();
                        isSmallerScreenHigh = true;
                    } else {
                        imgBroke.setVisibility(View.GONE);
                        isSmallerScreenHigh = false;
                    }

                    headBrokeNewsView.post(new Runnable() {
                        @Override
                        public void run() {
                            allHeight = headBrokeNewsView.getBottom();
                            Log.d("test", "===allheight===" + allHeight + "===wvbottom===" + wvNewsContent.getBottom());
                            if (allHeight < AppUtils.getScreenHeight(NewsDetailsActivity.this)) {
                                setChangeComment(true);
                                isCommentSmallerScreenHigh = true;
                            } else {
                                isCommentSmallerScreenHigh = false;
                            }
                        }
                    });
                }
            }, 1000);

        }
    }


    @Override
    public void noticeApp(String eventType, String status) {
        if (eventType.equals("attentionStatus")) {
            requstAttention(status);
//            if (baseSearchBean != null && !TextUtils.isEmpty(baseSearchBean.getMediaId())) {
//                SensorsUtils.attentionAppClick(baseSearchBean.getMediaId(), baseSearchBean.getMediaType(), status);
//            }
        }
    }

    @Override
    public void scaleImg(ArrayList<String> urls, int current) {
        TransitIntent.intentScaleImageDetailAty(NewsDetailsActivity.this, urls, current, true);
    }

    @Override
    public void saveImageFromUrl(String url) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("提示");
        builder.setMessage("保存图片到本地");
        builder.setPositiveButton("确认", new DialogInterface.OnClickListener() {

            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                NewsDetailsActivity.this.imageUrl = url;
                if (PermissionUtils.checkPermissionImage(NewsDetailsActivity.this, PERMISSION_REQUEST_CODE_SAVE)) {
                    String imageType = ".jpg";
                    if (imageUrl.contains(".gif")) {
                        imageType = ".gif";
                    }
                    SDcardUtil.url2bitmap(NewsDetailsActivity.this, imageUrl, imageType);
                }
            }
        });
        builder.setNegativeButton("取消", new DialogInterface.OnClickListener() {
            // 自动dismiss
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
            }
        });
        AlertDialog dialog = builder.create();
        dialog.show();

    }

    @Override
    public void goLogin() {
        mHandle.sendEmptyMessageDelayed(0, 100);
    }

    @Override
    public void appAudioPlayer(AppAudioBean appAudioBean) {
        delayedDismiss();
        if (appAudioBean == null) {
            return;
        }
        if (getPlayService() == null) {
            return;
        }
        BaseSearchBean baseSearchBeanAudio = new BaseSearchBean();
        baseSearchBeanAudio.setAppAudioBean(appAudioBean);
        //换成本地缓存
        SharedPrefHelper.getInstance(this).setAudio(baseSearchBeanAudio, null);

        getPlayService().updateAppAudioBean(baseSearchBeanAudio);

        SharedPrefHelper.getInstance(this).saveIsShowPlayControl(true);

        if (appAudioBean.getAudioStatus().equals("play")) {
            if (getPlayService() != null && getPlayService().isPlaying()) {
                getPlayService().play(baseSearchBeanAudio);
            } else if (pauseAudioId != null && pauseAudioId.equals(appAudioBean.getAudioId())) {
                getPlayService().resume();
            } else {
                getPlayService().play(baseSearchBeanAudio);
            }
        } else {
            pauseAudioId = appAudioBean.getAudioId();
            getPlayService().pause();
        }
    }

    private void requstAttention(String status) {
        baseSearchBean.setFollowType(status);
        if ("0".equals(status) || "3".equals(status)) {
            imgAttention.setImageResource(R.mipmap.guanzhu_video);
        } else {
            imgAttention.setImageResource(R.mipmap.icon_news_followed);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        wvNewsContent.onPause();

    }

    @Override
    protected void onResume() {
        super.onResume();
        String contentId = VideoUtil.getContentId(this);
        if (newsId != null && newsId.equals(contentId)) {
            dialogDismiss();
        }
        String audioStatus = "pause";
        if (getPlayService() != null) {
            audioStatus = getPlayService().isPlaying() ? "play" : "pause";
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
            wvNewsContent.evaluateJavascript("javascript:hk.method(" + "'noticeWeb'," + noticeWebAudioPlayerStatus(audioStatus) + ")", new ValueCallback<String>() {
                @Override
                public void onReceiveValue(String value) { //此处为 js 返回的结果
                }
            });
        } else {
            wvNewsContent.loadUrl("javascript:hk.method(" + "'noticeWeb'," + noticeWebAudioPlayerStatus(audioStatus) + ")");
        }
        wvNewsContent.onResume();
    }

    @Override
    public void dealLogicAfterInits() {

    }

    private void doOnclick() {
        ivFavorite.addAnimatorListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationStart(Animator animation) {
            }

            @Override
            public void onAnimationEnd(Animator animation) {
                updateLikeView();
            }
        });
        ll_like.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                if (AppUtils.isFastClick()) {
//                    getLike();
//                }
                clockInAnimator.startAnimation(ll_like);
                getLike(true);
            }
        });
        llWX.setOnClickListener(v -> doShare(Wechat.NAME, "微信好友"));
        llPYQ.setOnClickListener(v -> doShare(WechatMoments.NAME, "微信朋友圈"));
        llSina.setOnClickListener(v -> doShare(SinaWeibo.NAME, "新浪微博"));
    }

    private void doShare(String platform, String name) {
        if (moreShareDialog == null) {
            moreShareDialog = new MoreShareDialog(this);
        }
        long publishTime;
        if (TextUtils.isEmpty(baseSearchBean.getCreateTimeStamp())) {
            publishTime = 0;
        } else {
            publishTime = Long.parseLong(baseSearchBean.getCreateTimeStamp());
        }
//        SensorsShareBean sensorsShareBean = SensorsUtils.getShareBean(baseSearchBean.getCreateTime(), publishTime, baseSearchBean.getId(), baseSearchBean.getTitle(), baseSearchBean.getContentType(), baseSearchBean.getChannel(), baseSearchBean.getChannelTitle(), baseSearchBean.getCategory());
//        sensorsShareBean.setAuthor_mediaId(baseSearchBean.getMediaId());
//        sensorsShareBean.setAuthor_type(baseSearchBean.getMediaType());
//        sensorsShareBean.setAuthor_pgcId(baseSearchBean.getPgcId());
//        sensorsShareBean.setAuthor_medianame(baseSearchBean.getMediaName());
//        SensorsUtils.shareMethod(sensorsShareBean, name);
        moreShareDialog.setShareContent(baseSearchBean, business);

        moreShareDialog.doshare(baseSearchBean, platform);
    }

    @OnClick({R.id.civ_header, R.id.img_back, R.id.ll_share, R.id.img_attention, R.id.img_more, R.id.tv_input, R.id.iv_flash_comment, R.id.tv_publish_comment, R.id.ll_comment, R.id.ll_collect, R.id.rl_favorite,
            R.id.img_broke})
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.civ_header:
                boolean isCanJump = StringUtil.canJumpPersonal(baseSearchBean);
                if (isCanJump) {
                    TransitIntent.intentPersonalActivity(baseSearchBean.isBlack, baseSearchBean.getPgcId(), baseSearchBean.getMediaId(), baseSearchBean.getMediaType());
                }
                break;
            case R.id.img_back:
//                if (isFromBrowser && !isLaunchedActivity(this, MainActivity.class)) {
//                    onBack();
//                } else {
//                    finish();
//                }
                finish();
                break;
            case R.id.ll_share:
                if (baseSearchBean != null) {
                    showMoreDialog(true);
                }
                break;
            case R.id.img_attention:
                if (UserData.getNowToken() != null) {
                    attention();
                } else {
                    TransitIntent.intentLoginActivity(this, Constants.TYPE_ARTICLE);
                }

                break;
            case R.id.img_more:
                if (baseSearchBean != null) {
                    showMoreDialog(false);
                }
                break;
            case R.id.tv_input:
            case R.id.tv_publish_comment:
                sendCommend();
                break;
            case R.id.ll_comment:
                if (!isChangeComment) {
                    svNewsDetails.scrollTo(0, 0);
                } else {
                    if (headNewsCommentTitileTipView.getBottom() == 0) {
                        svNewsDetails.scrollTo(0, llNoComment.getTop());
                    } else {
                        svNewsDetails.scrollTo(0, headNewsCommentTitileTipView.getBottom());
                    }

                    sendCommend();
                }


                break;
            case R.id.ll_collect:
                collect();
                break;
            case R.id.rl_favorite:
                if (AppUtils.isFastClickNoToast()) {
                    getLike(false);
                }

                break;
            case R.id.img_broke:
                if (getPlayService() != null) {
                    if (getPlayService().isPlaying()) {
                        getPlayService().pause();
                    }
                }
                sendFresh("1");
                break;
            case R.id.iv_flash_comment:
                //闪评
                sendFlashComment();
                break;
        }
    }

    //0新鲜事 1爆料 2转发
    private void sendFresh(String type) {
        if (baseSearchBean == null) {
            ToastUtil.showShort("无数据");
        }
        if (UserData.getNowToken() != null) {
            this.refreshType = type;
            intentFresh();
        } else {
            TransitIntent.intentLoginActivity(this, Constants.TYPE_ARTICLE);
        }
    }

    private void intentFresh() {
        if (baseSearchBean == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("newsId", StringUtil.setStrText(baseSearchBean.getId()));
        bundle.putString("type", refreshType);
        bundle.putString("newsType", StringUtil.setStrText(baseSearchBean.getContentType()));
        bundle.putString("newsTitle", StringUtil.setStrText(baseSearchBean.getTitle()));
        if (baseSearchBean != null && baseSearchBean.getCover() != null && baseSearchBean.getCover().size() > 0 && baseSearchBean.getCover().get(0) != null) {
            bundle.putString("newsImg", StringUtil.setStrText(baseSearchBean.getCover().get(0)));
        }
        TransitIntent.intentRefreshActivity(NewsDetailsActivity.this, bundle);

    }

    private void sendCommend() {
        if (baseSearchBean == null) {
            return;
        }
        if (baseSearchBean != null && StringUtil.setStrText(baseSearchBean.getCommentSwitch()).equals("0")) {
            ToastUtil.showShort("当前内容不支持评论");
            return;
        }
        if (UserData.getNowToken() != null) {
            if (mEditTextDialog == null) {
                mEditTextDialog = EditTextDialog.getEditTextDialogInstance();
            }
            EditTextDialog.setIsHasChild(false);
            mEditTextDialog.initView(NewsDetailsActivity.this, findViewById(R.id.act_home_news_details), null, null);
            mEditTextDialog.isShowFlash(baseSearchBean.getFlashSwitch() != null && baseSearchBean.getFlashSwitch().equals("1") && flashBeans != null && flashBeans.size() > 0);
            mEditTextDialog.showDialog();
        } else {
            TransitIntent.intentLoginActivity(this, Constants.TYPE_ARTICLE);
        }
    }

    public void getLike(boolean isCenterLike) {
        if (baseSearchBean == null) {
            return;
        }
//            int up = (baseSearchBean.getUp() != null && baseSearchBean.isUp) ? 0 : 1;
        int up = 1;
        if (!isCenterLike) {
            ivFavorite.setVisibility(View.VISIBLE);
            ivLike.setVisibility(View.INVISIBLE);
            ivFavorite.setComposition(LottieComposition.Factory.fromFileSync(this, "middle_like.json"));
            ivFavorite.playAnimation();
        }

        LikeRequestBean likeOrCommentBean = LikeRequestBean.getInstance();
        likeOrCommentBean.setChannel_id(baseSearchBean.getChannel());//新鲜事没有频道id
        likeOrCommentBean.setChannel_name(baseSearchBean.getChannelTitle());
        likeOrCommentBean.setContent(baseSearchBean.getContent());
        likeOrCommentBean.setCategory(baseSearchBean.getCategory()); //新鲜事没有关键词
        likeOrCommentBean.setContentType(Constants.TYPE_ARTICLE);
        likeOrCommentBean.setRelationId(newsId);//文章id
        likeOrCommentBean.setPosition(-1);
        likeOrCommentBean.setType(up);
        likeOrCommentBean.setLikeType("icon");
        likeOrCommentBean.setContentTitle(baseSearchBean.getTitle());
        likeOrCommentBean.setPublishTime(Long.parseLong(baseSearchBean.getCreateTimeStamp()));
        likeOrCommentBean.setRelatedMediaId(baseSearchBean.getMediaId());
        likeOrCommentBean.setRelatedMediaType(baseSearchBean.getMediaType());
        likeOrCommentBean.setRelatedPgcId(baseSearchBean.getPgcId());
        likeOrCommentBean.setMediaId(baseSearchBean.getMediaId());
        likeOrCommentBean.setMediaType(baseSearchBean.getMediaType());
        likeOrCommentBean.setPgcId(baseSearchBean.getPgcId());
        likeOrCommentBean.setMediaNam(baseSearchBean.getMediaName());
        business.like(likeOrCommentBean,
                new LikeListener() {
                    @Override
                    public void like(int type, int position) {
                        baseSearchBean.isUp = type != 0;
                        if (type == 1) {
                            baseSearchBean.setUpCount(Long.parseLong(StringUtil.setIntText(baseSearchBean.getUpCount())) + 1 + "");
                        } else {
                            baseSearchBean.setUpCount(Long.parseLong(StringUtil.setIntText(baseSearchBean.getUpCount())) - 1 + "");
                        }

                        imgPraise.setSelected(true);
                        EventBus.getDefault().post(new MessageEvent(MessageEvent.GUANZHU_SUCC, baseSearchBean));
                        if (isCenterLike) {
                            updateLikeView();
                        } else {
                            if (!ivFavorite.isAnimating()) {
                                updateLikeView();
                            }
                        }


                    }
                });
    }

    public void attention() {
        String followType = baseSearchBean.getFollowType();
        business.attention(baseSearchBean.getMediaId(), baseSearchBean.getPgcId(), followType, baseSearchBean.getMediaType(), 0,
                new AttentionListener() {
                    @Override
                    public void attention(int position, String type) {
                        baseSearchBean.setFollowType(type);
                        EventBus.getDefault().post(new MessageEvent(MessageEvent.GUANZHU_SUCC, Integer.parseInt(StringUtil.setIntText(type)), baseSearchBean));
                        setData(baseSearchBean, type);
                    }
                });

    }

    protected void showMoreDialog(boolean onlyTop) {
        if (baseSearchBean == null) {
            return;
        }

        if (moreShareDialog == null) {
            moreShareDialog = new MoreShareDialog(this);
        }
        List<String> mShareList = new ArrayList<>();
        if (baseSearchBean.getIsPoster() == null || "1".equals(baseSearchBean.getIsPoster())) {
            mShareList.add(MoreShareDialog.HAIBAO);
        }
        /**
         * 20240620 彬总让去掉转发新鲜事
         */
//        mShareList.add(MoreShareDialog.REFREASH);
        mShareList.add(MoreShareDialog.FONT);
        mShareList.add(MoreShareDialog.COLLECT);
        mShareList.add(MoreShareDialog.COMMENT);
        if (!(baseSearchBean.getUpSwitch() != null && baseSearchBean.getUpSwitch().equals("0"))) {
            mShareList.add(MoreShareDialog.LIKE);
        }
        mShareList.add(MoreShareDialog.FONT);

        if (StringUtil.isUser(baseSearchBean)) {
            mShareList.add(MoreShareDialog.DELETE);
        } else {
            mShareList.add(MoreShareDialog.REPORT);
        }

        moreShareDialog.setShareVisible(mShareList);
        moreShareDialog.setOnlyTop(onlyTop);
        moreShareDialog.setShareClickListener(new MoreShareDialog.ShareClickListener() {
            @Override
            public void shareClick(String shareWay) {
                switch (shareWay) {
                    case MoreShareDialog.REFREASH:
                        if (getPlayService() != null) {
                            if (getPlayService().isPlaying()) {
                                getPlayService().pause();
                            }
                        }
                        sendFresh("2");
                        break;
                    case MoreShareDialog.FONT:
                        showSizeChangeDialog();
                        break;
                    case MoreShareDialog.COLLECT:
                        collect();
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
                        if (AppUtils.isFastClickNoToast()) {
                            getLike(false);
                        }
                        break;
                    case MoreShareDialog.DELETE:
                        new CommonDialog.Builder(NewsDetailsActivity.this)
                                .setTitle("是否删除文章")
                                .setLeftBtnText("我再想想")
                                .setRightBtnText("确认")
                                .setPositiveClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View v) {
                                        if (baseSearchBean != null && baseSearchBean.getId() != null)
                                            getPresenter().deleteVideo(StringUtil.setStrText(baseSearchBean.getAuditStatus()), baseSearchBean.getId(), StringUtil.setStrText(baseSearchBean.getIsMod()));
                                    }
                                })
                                .builder().show();

                        break;
                }
            }
        });
        moreShareDialog.setShareContent(baseSearchBean, business);
        moreShareDialog.show();

    }


    /**
     * 收藏
     */
    private void collect() {
        if (baseSearchBean == null) {
            return;
        }
        business.collect(StringUtil.setStrText(baseSearchBean.getId()), Constants.TYPE_ARTICLE, baseSearchBean.isCollect ? 0 : 1,
                new CollectListener() {
                    @Override
                    public void collectSuccess(int type) {
                        baseSearchBean.isCollect = type != 0;
//                        SensorsShareBean shareBean = SensorsUtils.getFavoriteBean(String.valueOf(type), Long.parseLong(baseSearchBean.getCreateTimeStamp()), newsId, baseSearchBean.getTitle(), baseSearchBean.getContentType(), baseSearchBean.getChannel(), baseSearchBean.getChannelTitle(), baseSearchBean.getCategory(), baseSearchBean.getMediaId(), baseSearchBean.getPgcId(), baseSearchBean.getMediaType(), baseSearchBean.getMediaName());
//                        SensorsUtils.favorite(shareBean);
                        setCollectState();
                    }
                }, baseSearchBean.getMediaId(), baseSearchBean.getMediaType(), baseSearchBean.getPgcId());
    }

    private void showSizeChangeDialog() {
        final Dialog dialog = new FontSizeDialog(this, R.style.dialog_style, new FontSizeDialog.MyOnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(int type) {
                if (type == 0) {
                    SharedPrefHelper.getInstance(NewsDetailsActivity.this).saveFontMode(Constants.MODE_FONT_SMALL);
                } else if (type == 1) {
                    SharedPrefHelper.getInstance(NewsDetailsActivity.this).saveFontMode(Constants.MODE_FONT_MIDDLE);
                } else if (type == 2) {
                    SharedPrefHelper.getInstance(NewsDetailsActivity.this).saveFontMode(Constants.MODE_FONT_LARGE);
                } else if (type == 3) {
                    SharedPrefHelper.getInstance(NewsDetailsActivity.this).saveFontMode(Constants.MODE_FONT_LARGEST);
                }
                setFontSize();
            }
        });
        dialog.show();
    }

    /**
     * 初始化关键词
     */
    public void initWord(List<String> wordList) {
        tagFlowLayout.setOnTagClickListener(new TagFlowLayout.OnTagClickListener() {
            @Override
            public boolean onTagClick(View view, int position, FlowLayout parent) {
                Bundle bundle = new Bundle();
                bundle.putString("keyword", wordList.get(position));
                TransitIntent.SearchActivity(bundle);
                return false;
            }
        });
        tagFlowLayout.setAdapter(new TagAdapter<String>(wordList) {
            @Override
            public View getView(FlowLayout parent, int position, String s) {
                TextView tv = (TextView) LayoutInflater.from(NewsDetailsActivity.this).inflate(R.layout.item_news_keyword,
                        tagFlowLayout, false);
                tv.setText(s);
                return tv;
            }
        });
    }

    public void setFontSize() {
        switch (SharedPrefHelper.getInstance(this).getFontMode()) {
            case Constants.MODE_FONT_SMALL:
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
                    wvNewsContent.evaluateJavascript("javascript:hk.method(" + "'noticeWeb'," + noticeWebFont("small") + ")", new ValueCallback<String>() {
                        @Override
                        public void onReceiveValue(String value) { //此处为 js 返回的结果
                        }
                    });
                } else {
                    wvNewsContent.loadUrl("javascript:hk.method(" + "'noticeWeb'," + noticeWebFont("small") + ")");
                }
                break;

            case Constants.MODE_FONT_LARGE:
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
                    wvNewsContent.evaluateJavascript("javascript:hk.method(" + "'noticeWeb'," + noticeWebFont("large") + ")", new ValueCallback<String>() {
                        @Override
                        public void onReceiveValue(String value) { //此处为 js 返回的结果
                        }
                    });
                } else {
                    wvNewsContent.loadUrl("javascript:hk.method(" + "'noticeWeb'," + noticeWebFont("large") + ")");
                }
                break;
            case Constants.MODE_FONT_LARGEST:
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
                    wvNewsContent.evaluateJavascript("javascript:hk.method(" + "'noticeWeb'," + noticeWebFont("larger") + ")", new ValueCallback<String>() {
                        @Override
                        public void onReceiveValue(String value) { //此处为 js 返回的结果
                        }
                    });
                } else {
                    wvNewsContent.loadUrl("javascript:hk.method(" + "'noticeWeb'," + noticeWebFont("larger") + ")");
                }
                break;
            default:
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
                    wvNewsContent.evaluateJavascript("javascript:hk.method(" + "'noticeWeb'," + noticeWebFont("normal") + ")", new ValueCallback<String>() {
                        @Override
                        public void onReceiveValue(String value) { //此处为 js 返回的结果
                        }
                    });
                } else {
                    wvNewsContent.loadUrl("javascript:hk.method(" + "'noticeWeb'," + noticeWebFont("normal") + ")");
                }
                break;
        }
    }


    @Override
    protected void onDestroy() {
        if (wvNewsContent != null) {
            wvNewsContent.setWebChromeClient(null);
            wvNewsContent.setWebViewClient(null);
            wvNewsContent.getSettings().setJavaScriptEnabled(false);
            wvNewsContent.clearCache(true);
            wvNewsContent.removeAllViews();
            wvNewsContent.destroy();
        }
        if (mEditTextDialog != null) {
            mEditTextDialog.dissmissmAlertDialog();
        }
        if (moreShareDialog != null) {
            moreShareDialog.dismiss();
            moreShareDialog = null;
        }
        super.onDestroy();
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessage(MessageEvent event) {
        if (event != null) {
            if (event.getCode() == MessageEvent.ARTICLE_REFRESH) {
                isRefresh = true;
                isHideLoading = true;
                linLoading.setVisibility(View.VISIBLE);
                svNewsDetails.setVisibility(View.VISIBLE);
                getPresenter().getImageTextInfo(1, mediaType, mediaId, pgcId, Constants.TYPE_ARTICLE, "", newsId, baseSwitch);
                requstCommentPageSearch(1);
            } else if (event.getCode() == MessageEvent.ARTICLE_REPLY_COMMENT) {
                if (UserData.getUserInfo() == null) {
                    return;
                }
                ReplyCommentBean replyCommentBean = (ReplyCommentBean) event.getData();
                ReplyCommentBean.DataBean data = replyCommentBean.getData();
                int commentCount = Integer.valueOf(StringUtil.setIntText(baseSearchBean.getCommentCount()));
                ++commentCount;
                baseSearchBean.setCommentCount(String.valueOf(commentCount));
                setCommentNum(commentCount);
                long createTimeStamp = data.getCreateTime();
                int position = data.getPosition();
                int childCommentCount1 = dataMoreList.get(position).getCommentCount();
                ++childCommentCount1;
                dataMoreList.get(position).setCommentCount(childCommentCount1);
                String isAuthor = StringUtil.isUser(baseSearchBean) ? "1" : "0";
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
                    CommentListBean.DataBean.ReplyListBean replyListBean = new CommentListBean.DataBean.ReplyListBean(StringUtil.setStrText(data.getAddress()), createTimeStamp, data.getContent(), isAuthor, name, mediaIcon, mediaId, mediaType, data.getToMediaName(), data.getToMediaIcon(), data.getToMediaId(), data.getToMediaIsAuthor(), data.getToMediaType(), data.getId(), fromIsIdentification, false, data.getParentId());
                    visionCommentExpandAdp.addTheReplyData(replyListBean, position);
                }
                int size = dataMoreList.size();
                for (int i = 0; i < size; i++) {
                    celComment.expandGroup(i);
                }
            } else if (event.getCode() == MessageEvent.ARTICLE_DELETE_COMMENT) {
                int position = (int) event.getData();
                dataMoreList.remove(position);
                visionCommentExpandAdp.setDataList(dataMoreList);
                int size = dataMoreList.size();
                for (int i = 0; i < size; i++) {
                    celComment.expandGroup(i);
                }
            } else if (event.getCode() == MessageEvent.ARTICLE_DELETE_REPLY) {
                int groupPosition = event.getParam3();
                String childId = event.getParam2();

                List<CommentListBean.DataBean.ReplyListBean> replyList = dataMoreList.get(groupPosition).getReplyList();
                int replySize = replyList.size();
                for (int i = 0; i < replySize; i++) {
                    if (replyList.get(i).getId().equals(childId)) {
                        dataMoreList.get(groupPosition).getReplyList().remove(i);
                        break;
                    }
                }
                int childCommentCount1 = dataMoreList.get(groupPosition).getCommentCount();
                --childCommentCount1;
                dataMoreList.get(groupPosition).setCommentCount(childCommentCount1);
                visionCommentExpandAdp.setDataList(dataMoreList);
                int size = dataMoreList.size();
                for (int i = 0; i < size; i++) {
                    celComment.expandGroup(i);
                }
            } else if (event.getCode() == MessageEvent.ARTICLE_PRAISED_COMMENT) {
                int groupPosition = event.getParam3();
                int type = event.getParam4();
                int upCount = dataMoreList.get(groupPosition).getUpCount();
                if (type == 1) {
                    dataMoreList.get(groupPosition).setUpCount(++upCount);
                    dataMoreList.get(groupPosition).setUp(true);
                } else {
                    dataMoreList.get(groupPosition).setUpCount(--upCount);
                    dataMoreList.get(groupPosition).setUp(false);
                }
                visionCommentExpandAdp.setDataList(dataMoreList);
                int size = dataMoreList.size();
                for (int i = 0; i < size; i++) {
                    celComment.expandGroup(i);
                }
            } else if (event.getCode() == MessageEvent.ARTICLE_PRAISED_REPLY) {
                int groupPosition = event.getParam3();
                int type = event.getParam4();
                String childId = event.getParam2();
                List<CommentListBean.DataBean.ReplyListBean> replyList = dataMoreList.get(groupPosition).getReplyList();
                int replySize = replyList.size();
                for (int i = 0; i < replySize; i++) {
                    if (replyList.get(i).getId().equals(childId)) {
                        if (type == 1) {
                            int upCount = dataMoreList.get(groupPosition).getReplyList().get(i).getUpCount();
                            dataMoreList.get(groupPosition).getReplyList().get(i).setUpCount(upCount + 1);
                            dataMoreList.get(groupPosition).getReplyList().get(i).setUp(true);
                        } else {
                            int upCount = dataMoreList.get(groupPosition).getReplyList().get(i).getUpCount();
                            dataMoreList.get(groupPosition).getReplyList().get(i).setUpCount(upCount - 1);
                            dataMoreList.get(groupPosition).getReplyList().get(i).setUp(false);
                        }
                        break;
                    }
                }
                visionCommentExpandAdp.setDataList(dataMoreList);
                int size = dataMoreList.size();
                for (int i = 0; i < size; i++) {
                    celComment.expandGroup(i);
                }
            }
        }
    }

    @Override
    public void commentAddOrDelete(CommentBean cBean, int position, boolean addOrDelete) {
    }


    /**
     * 初始化评论和回复列表
     */
    private void initExpandableListView() {
        celComment.setGroupIndicator(null);
        //默认展开所有回复
        visionCommentExpandAdp = new VisionCommentExpandAdp(this, celComment, llCommentTitle, llNoComment, tvComment, tvCommentNum, business, actHomeNewsDetails, mEditTextDialog, Constants.TYPE_ARTICLE);
        celComment.setAdapter(visionCommentExpandAdp);
        celComment.setmLoadingListener(new CExpandableListView.LoadingListener() {
            @Override
            public void onLoadMore() {
                if (dataList != null && dataList.size() == 10) {
                    pageNum++;
                    requstCommentPageSearch(pageNum);
                }
            }

            @Override
            public void onRefresh() {

            }
        });
    }

    public void requstCommentPageSearch(int pageNum) {
        getPresenter().requstCommentSearch(baseSwitch, Constants.TYPE_COMMENT, "", "", String.valueOf(pageNum), "10", newsId, "", Constants.TYPE_ARTICLE);
    }

    public void initPup() {
        mEditTextDialog = EditTextDialog.getEditTextDialogInstance()
                .initView(NewsDetailsActivity.this, findViewById(R.id.act_home_news_details), null, null)
                .setMyOnClickListener(new EditTextDialog.MyOnClickListener() {
                    @Override
                    public void onClick(String text, boolean isHasChild, Object replyObject, Object replyCommentObject, int position) {
                        if (replyObject != null && (replyObject instanceof CommentListBean.DataBean.ReplyListBean)) {
                            CommentListBean.DataBean.ReplyListBean replyListBean = (CommentListBean.DataBean.ReplyListBean) replyObject;
                            String commentId = dataMoreList.get(position).getId();
                            CommentRequestBean requestBean = CommentRequestBean.getInstance();
                            requestBean.setContent(text);
                            requestBean.setContentType(Constants.TYPE_ARTICLE);
                            if (baseSearchBean == null) {
                                return;
                            }
                            requestBean.setCommentId(commentId);

                            int isAuthor = StringUtil.isUser(baseSearchBean) ? 1 : 0;
                            requestBean.setIsAuthor(isAuthor);
                            requestBean.setRelatedId(baseSearchBean.getId());
                            requestBean.setRelatedTitle(baseSearchBean.getTitle());
                            if (baseSearchBean.getCover() != null && baseSearchBean.getCover().size() > 0) {
                                requestBean.setRelatedCover(baseSearchBean.getCover().get(0));
                            }
                            Location locations = UNBDLocationUtil.getInstance().getLocations(NewsDetailsActivity.this);
                            if (locations != null) {
                                requestBean.setLongitude(locations.getLongitude());
                                requestBean.setLatitude(locations.getLatitude());
                                requestBean.setAddress(UNBDLocationUtil.getInstance().convertAddress(NewsDetailsActivity.this, locations.getLatitude(), locations.getLongitude()));
                            }
                            requestBean.setRelatedMediaId(baseSearchBean.getMediaId());
                            requestBean.setRelatedMediaType(baseSearchBean.getMediaType());
                            requestBean.setRelatedPgcId(baseSearchBean.getPgcId());
                            requestBean.setParentId(replyListBean.getId());
                            requestBean.setIsAuthor(isAuthor);
                            requestBean.setToMediaId(replyListBean.getMediaId());
                            requestBean.setToMediaIcon(replyListBean.getMediaIcon());
                            requestBean.setToMediaName(replyListBean.getMediaName());
                            requestBean.setToPgcId(replyListBean.getPgcId());
                            requestBean.setToMediaType(replyListBean.getMediaType());
                            requestBean.setToMediaIsAuthor(replyListBean.getIsAuthor());
                            getPresenter().requstCommentReplies(requestBean, isHasChild, position);
                        } else if (isHasChild && replyObject == null) {
                            String commentId = dataMoreList.get(position).getId();
                            CommentRequestBean requestBean = CommentRequestBean.getInstance();
                            requestBean.setContent(text);
                            requestBean.setContentType(Constants.TYPE_ARTICLE);
                            if (baseSearchBean == null) {
                                return;
                            }
                            requestBean.setCommentId(commentId);
                            int isAuthor = StringUtil.isUser(baseSearchBean) ? 1 : 0;
                            requestBean.setIsAuthor(isAuthor);
                            requestBean.setParentId("");
                            requestBean.setRelatedId(baseSearchBean.getId());
                            requestBean.setRelatedTitle(baseSearchBean.getTitle());
                            if (baseSearchBean.getCover() != null && baseSearchBean.getCover().size() > 0) {
                                requestBean.setRelatedCover(baseSearchBean.getCover().get(0));
                            }

                            Location locations = UNBDLocationUtil.getInstance().getLocations(NewsDetailsActivity.this);
                            if (locations != null) {
                                requestBean.setLongitude(locations.getLongitude());
                                requestBean.setLatitude(locations.getLatitude());
                                requestBean.setAddress(UNBDLocationUtil.getInstance().convertAddress(NewsDetailsActivity.this, locations.getLatitude(), locations.getLongitude()));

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
                            getPresenter().requstCommentReplies(requestBean, isHasChild, position);
                        } else {
                            addComment(text, Constants.COMMENT_TYPE_NORMAL);
                        }
                    }
                });
    }

    @Override
    public void setDetailsDataFail() {

    }

    @Override
    public void setDetailsData(BaseSearchResponse baseSearchResponse) {
        baseSearchBean = baseSearchResponse.getData().get(0);
        visionCommentExpandAdp.setBaseSearchBean(baseSearchBean);
        String strCommentCount = baseSearchBean.getCommentCount();
        commentCount = Integer.valueOf(StringUtil.setIntText(strCommentCount));
        if (commentCount == 0) {
            tvCommentNum.setText(getString(R.string.comment));
        } else {
            tvComment.setText("(" + StringUtil.getRoundNumber(commentCount + "") + ")");
            tvCommentNum.setText(StringUtil.getRoundNumber(commentCount + ""));
            tvCommentNum.setVisibility(View.VISIBLE);
        }
//        wvNewsContent.loadUrl("http://test-mk.haiwainet.cn/special_html/hk_page/article/hknews-article/20213/17/E_1214794275478724668.html?id=E_1214794275478724668&contentType=CT001#/");
        wvNewsContent.loadUrl(baseSearchBean.getShareUrl());
        if (isHideLoading) {
            linLoading.setVisibility(View.GONE);
        }
        setAttention(baseSearchBean);
        StringUtil.setMediaAndVIP(baseSearchBean, civHeader, tvAuthor, ivVip, imgAttention);
        StringUtil.setTypeFaceBold(tvAuthor, this);
        if (StringUtil.isOriginUnInderfy(baseSearchBean)) {
            relHeader.setVisibility(View.GONE);
            /**
             * 20241023  新需求-来源为CMS模板中，吸顶显示的白名单去掉
             */
            tvAuthor.setVisibility(View.GONE);
            if (StringUtil.setStrText(baseSearchBean.getIsOriginal()).equals("0")) {
                tvStatement.setText(StringUtil.setStrText(baseSearchBean.getDisclaimers()));
            } else {
                llStatement.setVisibility(View.GONE);
            }
        } else {
            tvStatement.setText(StringUtil.setStrText(baseSearchBean.getDisclaimers()));
            tvAuthor.setVisibility(View.VISIBLE);
        }

        if (llStatement.getVisibility() == View.VISIBLE) {
            viewShareTop.setVisibility(View.GONE);
        } else {
            viewShareTop.setVisibility(View.VISIBLE);
        }
        updateLikeView();

        setCollectState();
        List<String> tagList = baseSearchBean.getTag();
        String id = baseSearchBean.getId();
        wvNewsContent.setAudio(id, baseSearchBean.getContentType());

//        if (!id.equals(contentId)) {
//            dialogDismiss();
//        }
        initWord(tagList);
        if (tagList == null || tagList.size() == 0) {
            tagFlowLayout.setVisibility(View.GONE);
        } else {
            tagFlowLayout.setVisibility(View.VISIBLE);
        }
        List<BaseSearchBean.RelatedNewsBean> relatedNews = baseSearchBean.getRelatedNews();

        if (relatedNews == null || relatedNews.size() == 0) {
            llRecommend.setVisibility(View.GONE);
            viewRecommendDivider.setVisibility(View.GONE);
        } else {
            llRecommend.setVisibility(View.VISIBLE);
            viewRecommendDivider.setVisibility(View.VISIBLE);
        }
        if (relatedNews != null) {
            relatedNewsAdp = new RelatedNewsAdp(this, relatedNews, mrvRecommend, this);
            mrvRecommend.setAdapter(relatedNewsAdp);
        }
        List<BaseSearchBean> breakingList = baseSearchBean.getBreakingList();
        if (breakingList == null || breakingList.size() == 0) {
            llBreak.setVisibility(View.GONE);
            viewBrokeNewsDivider.setVisibility(View.GONE);
        } else {
            llBreak.setVisibility(View.VISIBLE);
            viewRecommendDivider.setVisibility(View.GONE);
        }


        if ((relatedNews == null || relatedNews.size() == 0) && (breakingList == null || breakingList.size() == 0)) {
            viewRecommendDivider.setVisibility(View.VISIBLE);
        } else if ((relatedNews != null && relatedNews.size() > 0) && (breakingList == null || breakingList.size() == 0)) {
            viewRecommendDivider.setVisibility(View.VISIBLE);
            viewBrokeNewsDivider.setVisibility(View.VISIBLE);
        }
        if (breakingList != null) {
            adapter = new BrokeNewsAdapter(this, breakingList, this);
            adapter.showOnlyBoldOrThinDivide(true);
            mrvBrokeNews.setAdapter(adapter);
        }

        //获取闪评列表
        RetrofitUtils.getBaseAppInstance().loadNewsFlashList(newsId, contentType).subscribe(new RxSubscriberCallBack<BaseDataResponse<List<NewsFlashBean>>>(null) {


            @Override
            public void onFailed(String message) {
                ToastUtil.showShort(StringUtil.setStrText(message));
                isVisibleIvFlash(null, null);
            }

            @Override
            public void onSuccess(BaseDataResponse<List<NewsFlashBean>> baseResponse) {
                if (baseResponse == null || baseResponse.getData() == null) {
                    return;
                }
                flashBeans = baseResponse.getData();
                isVisibleIvFlash(flashBeans, baseSearchBean);
                if (mEditTextDialog != null) {
                    mEditTextDialog.setFlashCommentListener(flashBeans, text -> {
                        addComment(text, Constants.COMMENT_TYPE_FLASH);
                    });
                }
            }
        });
    }


    void isVisibleIvFlash(List<NewsFlashBean> flashBeans, BaseSearchBean baseSearchBean) {
        if (baseSearchBean.getFlashSwitch() != null && baseSearchBean.getFlashSwitch().equals("1")) {
            if (flashBeans != null && flashBeans.size() > 0) {
                ivFlashComment.setVisibility(View.VISIBLE);
            } else {
                ivFlashComment.setVisibility(View.GONE);
            }
        } else {
            ivFlashComment.setVisibility(View.GONE);
        }

    }


    public void setCollectState() {
        if (baseSearchBean != null) {
            if (baseSearchBean.isCollect) {
                ivCollect.setImageResource(R.mipmap.icon_collected);
            } else {
                ivCollect.setImageResource(R.mipmap.icon_collect);
            }
            if (moreShareDialog != null)
                moreShareDialog.setShareContent(baseSearchBean, business);
        }
    }


    @Override
    public void setCommentListData(CommentListBean commentListBean) {
        if (isRefresh) {
            isRefresh = false;
            dataMoreList.clear();
        }
        if (commentListBean.getCode() != null) {
            dataList = commentListBean.getData();
            if (dataList == null || dataList.size() == 0) {
                if (pageNum == 1) {
                    celComment.setNoreGone();
                    llNoComment.setVisibility(View.VISIBLE);
                    llCommentTitle.setVisibility(View.GONE);
                } else {
                    celComment.loadNoMore();
                }
            } else {
                if (dataList.size() < 10) {
                    celComment.loadNoMore();
                } else {
                    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.LOLLIPOP) {
                        celComment.loadMoreAction();
                    }
                }
                dataMoreList.addAll(dataList);
            }
            visionCommentExpandAdp.setDataList(dataMoreList);

            int size = dataMoreList.size();
            for (int i = 0; i < size; i++) {
                celComment.expandGroup(i);
            }
        }
    }

    @Override
    public void setCommentRepliesData(ReplyCommentBean replyCommentBean, boolean isHasChild,
                                      int position) {
        ReplyCommentBean.DataBean data = replyCommentBean.getData();
        int commentCount = Integer.valueOf(StringUtil.setIntText(baseSearchBean.getCommentCount()));
        ++commentCount;
        baseSearchBean.setCommentCount(String.valueOf(commentCount));
        setCommentNum(commentCount);
        int childCommentCount1 = dataMoreList.get(position).getCommentCount();
        ++childCommentCount1;
        dataMoreList.get(position).setCommentCount(childCommentCount1);
        long createTime = data.getCreateTime();
        String isAuthor = StringUtil.isUser(baseSearchBean) ? "1" : "0";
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

    @Override
    public void deleteUgcSucc() {

    }

    @Override
    public void setRecommendVideo(BaseSearchResponse baseSearchResponse) {

    }

    @Override
    public void setRelateVideo(BaseSearchResponse baseSearchResponse) {

    }

    /**
     * 设置点赞样式
     */
    public void updateLikeView() {

        if (!StringUtil.isNotNull(baseSearchBean.getUpCount()) || (StringUtil.isNotNull(baseSearchBean.getUpCount()) && Long.parseLong(baseSearchBean.getUpCount()) < 1)) {
            baseSearchBean.setUpCount("0");
        }
        if (baseSearchBean.getUpSwitch() != null && baseSearchBean.getUpSwitch().equals("0")) {
            ll_like.setVisibility(View.GONE);
            rlFavorite.setVisibility(View.GONE);
        }
        if (!TextUtils.isEmpty(baseSearchBean.getUpCount())) {
            if ("0".equals(baseSearchBean.getUpCount())) {
                tvPraiseNum.setText("0");
                tvLikeNum.setText("点赞");
            } else {
                tvPraiseNum.setText(StringUtil.getRoundNumber(baseSearchBean.getUpCount()));
                tvLikeNum.setText(StringUtil.getRoundNumber(baseSearchBean.getUpCount()));
            }
        } else {
            tvPraiseNum.setText("0");
            tvLikeNum.setText("点赞");
        }
        ivLike.setVisibility(View.VISIBLE);
        ivFavorite.setVisibility(View.INVISIBLE);
        if (baseSearchBean.isUp != null && baseSearchBean.isUp) {
            imgPraise.setSelected(true);
            ivLike.setImageResource(R.mipmap.icon_like_red);
        } else {
            imgPraise.setSelected(false);
            ivLike.setImageResource(R.mipmap.icon_greate_gray);
        }

        if (moreShareDialog != null) {
            if (moreShareDialog != null)
                moreShareDialog.setShareContent(baseSearchBean, business);
        }
    }

    public void setData(Object obj, String followType) {
        if (obj instanceof BaseSearchBean) {
            baseSearchBean = (BaseSearchBean) obj;
            if ("0".equals(baseSearchBean.getFollowType()) || "3".equals(baseSearchBean.getFollowType())) {
                imgAttention.setImageResource(R.mipmap.guanzhu_video);
                requestNoticeWeb(followType);
            } else {
                requestNoticeWeb(followType);
                imgAttention.setImageResource(R.mipmap.icon_news_followed);
            }
        }
    }

    public void setAttention(Object obj) {
        if (obj instanceof BaseSearchBean) {
            baseSearchBean = (BaseSearchBean) obj;
            if (baseSearchBean.getFollowType() == null || "0".equals(baseSearchBean.getFollowType()) || "3".equals(baseSearchBean.getFollowType())) {
                imgAttention.setImageResource(R.mipmap.guanzhu_video);
            } else {
                imgAttention.setImageResource(R.mipmap.icon_news_followed);
            }
        }
    }

    public String noticeWeb(String state) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("code", 200);
        map.put("eventType", "attentionStatus");
        map.put("isAttention", state);
        return new Gson().toJson(map);
    }

    public String noticeWebAudioPlayerStatus(String state) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("code", 200);
        map.put("eventType", "audioPlayerStatus");
        map.put("audioPlayerStatus", state);
        return new Gson().toJson(map);
    }

    public String noticeWebFont(String state) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("code", 200);
        map.put("eventType", "fontSizeChange");
        map.put("fontSize", state);
        return new Gson().toJson(map);
    }

    public void requestNoticeWeb(String state) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
            wvNewsContent.evaluateJavascript("javascript:hk.method(" + "'noticeWeb'," + noticeWeb(state) + ")", new ValueCallback<String>() {
                @Override
                public void onReceiveValue(String value) { //此处为 js 返回的结果
                }
            });
        } else {
            wvNewsContent.loadUrl("javascript:hk.method(" + "'noticeWeb'," + noticeWeb(state) + ")");
        }
    }

    private void addComment(String text, String commentType) {
        if (baseSearchBean != null) {
            if (commentType.equals(Constants.COMMENT_TYPE_NORMAL) && StringUtil.setStrText(baseSearchBean.getCommentSwitch()).equals("0")) {
                ToastUtil.showShort("当前内容不支持评论");
                return;
            }
            if (commentType.equals(Constants.COMMENT_TYPE_FLASH) && !StringUtil.setStrText(baseSearchBean.getFlashSwitch()).equals("1")) {
                ToastUtil.showShort("当前内容不支持发布闪评");
                return;
            }
        }
        CommentRequestBean requestBean = CommentRequestBean.getInstance();

        requestBean.setContentType(Constants.TYPE_ARTICLE);
        if (baseSearchBean == null) {
            return;
        }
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

        Location locations = UNBDLocationUtil.getInstance().getLocations(this);
        if (locations != null) {
            requestBean.setLongitude(locations.getLongitude());
            requestBean.setLatitude(locations.getLatitude());
            requestBean.setAddress(UNBDLocationUtil.getInstance().convertAddress(this, locations.getLatitude(), locations.getLongitude()));
        }
        if (commentType.equals(Constants.COMMENT_TYPE_FLASH)) {
            if (UserData.getNowToken() != null) {
                requestBean.setMediaId(UserData.getUserInfo().getMediaId());
                requestBean.setMediaType(UserData.getUserInfo().getMediaType());
            } else if (UserData.getSgcLoginInfo() != null) {
                requestBean.setMediaId(UserData.getSgcLoginInfo().getMediaId());
                requestBean.setMediaType(UserData.getSgcLoginInfo().getMediaType());
            }
            requestBean.setProductCode(Constants.PRODUCTCODE);
            requestBean.setSourceType(Constants.SOURCETYPE);
            requestBean.setFlashCommentId(text);
            business.sendFlashComment(requestBean, -1, new CommentListener() {
                @Override
                public void comment(PublishCommentBean commentBean, int position) {
                    commentSuccess(commentBean, commentType);
                }

                @Override
                public void deleteComment(int position) {
                }
            });
        } else {
            requestBean.setContent(text);
            business.sendComment(requestBean, -1, new CommentListener() {
                @Override
                public void comment(PublishCommentBean commentBean, int position) {
                    commentSuccess(commentBean, commentType);
                }

                @Override
                public void deleteComment(int position) {
                }
            });
        }


    }

    private void commentSuccess(PublishCommentBean commentBean, String commentType) {
        String country = commentBean.getAddress();
        int upCount = Integer.valueOf(StringUtil.setIntText(commentBean.getUpNum()));
        String mediaId = commentBean.getMediaId();
        String isAuthor = StringUtil.isUser(baseSearchBean) ? "1" : "0";
        UserBean userBean;
        if (UserData.getNowToken() != null) {
            userBean = UserData.getUserInfo();
        } else {
            LoginBean sgc = UserData.getSgcLoginInfo();
            userBean = new UserBean();
            userBean.setName(sgc.getMediaName());
            userBean.setIcon(sgc.getIcon());
            userBean.setIsIdentification("");
        }
        String mediaName = userBean.getName();
        String mediaType = commentBean.getMediaType();
        String content = commentBean.getContent();
        String mediaIcon = userBean.getIcon();
        long createTime = commentBean.getCreateTime();
        String isIdentification = userBean.getIsIdentification();
        int fromIsIdentification = 0;
        if (!TextUtils.isEmpty(isIdentification)) {
            fromIsIdentification = Integer.valueOf(StringUtil.setIntText(isIdentification));
        }
        String id = commentBean.getId();
        CommentListBean.DataBean dataBean = new CommentListBean.DataBean(StringUtil.setStrText(country), upCount, createTime,
                content, isAuthor, mediaName, mediaType, mediaId, mediaIcon, fromIsIdentification, id, commentType);
        if (commentType.equals(Constants.COMMENT_TYPE_FLASH)) {
            dataBean.setAuditStatus("AUDIT-01");
        }
        dataMoreList.add(0, dataBean);
        visionCommentExpandAdp.setDataList(dataMoreList);
        int size = dataMoreList.size();
        for (int i = 0; i < size; i++) {
            celComment.expandGroup(i);
        }
        llNoComment.setVisibility(View.GONE);
        llCommentTitle.setVisibility(View.VISIBLE);
        int commentCount = Integer.valueOf(StringUtil.setIntText(baseSearchBean.getCommentCount()));
        ++commentCount;
        baseSearchBean.setCommentCount(commentCount + "");
        setCommentNum(commentCount);
        baseSearchBean.setCommentCount(String.valueOf(commentCount));
        celComment.loadNoMore();
    }

    public void setCommentNum(int commentCount) {
        tvCommentNum.setText(StringUtil.getRoundNumber(commentCount + ""));
        tvComment.setText("(" + StringUtil.getRoundNumber(commentCount + "") + ")");
        tvComment.setVisibility(View.VISIBLE);
        if (isChangeComment) {
            tvCommentNum.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public void deleteSucc(String newsId) {
        if (baseSearchBean != null)
            EventBus.getDefault().post(new MessageEvent(MessageEvent.DELETE_SUCC_ALL, baseSearchBean.getId()));
        finish();
    }


    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == ALL_PERMISSION_REQUEST_CODE && resultCode == Activity.RESULT_OK) {
            intentFresh();
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        PermissonDialog.releaseInstance();
        PermissonDialog.releaseInstance();
        if (requestCode == PERMISSION_REQUEST_CODE) {
            boolean isAllGranted = true;

            // 判断是否所有的权限都已经授予了
            for (int grant : grantResults) {
                if (grant != PackageManager.PERMISSION_GRANTED) {
                    isAllGranted = false;
                    break;
                }
            }

            if (isAllGranted) {
                // 如果所有的权限都授予了
                intentFresh();
            }
        } else if (requestCode == PERMISSION_REQUEST_CODE_SAVE) {
            boolean isAllGranted = true;

            // 判断是否所有的权限都已经授予了
            for (int grant : grantResults) {
                if (grant != PackageManager.PERMISSION_GRANTED) {
                    isAllGranted = false;
                    break;
                }
            }

            if (isAllGranted) {
                // 如果所有的权限都授予了
                String imageType = ".jpg";
                if (imageUrl.contains(".gif")) {
                    imageType = ".gif";
                }
                SDcardUtil.url2bitmap(this, imageUrl, imageType);
            }
        }
    }

    @Override
    public void onPlayFinishPause() {
        if (baseSearchBean != null&&getPlayService()!=null) {
            String audioStatus = getPlayService().isPlaying() ? "play" : "pause";
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
                wvNewsContent.evaluateJavascript("javascript:hk.method(" + "'noticeWeb'," + noticeWebAudioPlayerStatus(audioStatus) + ")", new ValueCallback<String>() {
                    @Override
                    public void onReceiveValue(String value) { //此处为 js 返回的结果
                    }
                });
            } else {
                wvNewsContent.loadUrl("javascript:hk.method(" + "'noticeWeb'," + noticeWebAudioPlayerStatus(audioStatus) + ")");
            }
        }
    }

    @Override
    public void onPlayerPause() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
            wvNewsContent.evaluateJavascript("javascript:hk.method(" + "'noticeWeb'," + noticeWebAudioPlayerStatus("pause") + ")", new ValueCallback<String>() {
                @Override
                public void onReceiveValue(String value) { //此处为 js 返回的结果
                }
            });
        } else {
            wvNewsContent.loadUrl("javascript:hk.method(" + "'noticeWeb'," + noticeWebAudioPlayerStatus("pause") + ")");
        }
    }

    @Override
    public void onPlayerResume() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
            wvNewsContent.evaluateJavascript("javascript:hk.method(" + "'noticeWeb'," + noticeWebAudioPlayerStatus("play") + ")", new ValueCallback<String>() {
                @Override
                public void onReceiveValue(String value) { //此处为 js 返回的结果
                }
            });
        } else {
            wvNewsContent.loadUrl("javascript:hk.method(" + "'noticeWeb'," + noticeWebAudioPlayerStatus("play") + ")");
        }
    }

    private void sendFlashComment() {
        if (baseSearchBean == null) {
            return;
        }
        if (flashBeans == null) {
            ToastUtil.showShort("闪评为空");
            return;
        }
        String cover = null;
        if (baseSearchBean.getCover() != null && !TextUtils.isEmpty(baseSearchBean.getCover().get(0))) {
            cover = baseSearchBean.getCover().get(0);
        }
        DetailFlashDialogFragment detailFlashDialogFragment = DetailFlashDialogFragment.newInstance(NewsDetailsActivity.this, baseSearchBean.getId(), flashBeans)
                .setOnItemClick(new IAdapterListener() {
                    @Override
                    public void onClick(Object o, int pos) {
                        if (o instanceof NewsFlashBean) {
                            NewsFlashBean flashBean = (NewsFlashBean) o;
                            if (flashBean != null) {
                                addComment(flashBean.getId(), Constants.COMMENT_TYPE_FLASH);
                            }
                        }
                    }
                });
//        detailFlashDialogFragment.getDialog().getWindow().getDecorView().getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
//            @Override
//            public void onGlobalLayout() {
//                ViewGroup.LayoutParams params = detailFlashDialogFragment.getDialog().getWindow().getDecorView().findViewById(android.R.id.content).getLayoutParams();
//                int contentHeight = dialogView.getMeasuredHeight();
//                int dialogHeight = Math.max(minHeight, Math.min(maxHeight, contentHeight));
//
//                if (params.height != dialogHeight) {
//                    params.height = dialogHeight;
//                    dialog.getWindow().getDecorView().findViewById(android.R.id.content).setLayoutParams(params);
//                }
//
//                // Remove the listener to avoid redundant calls
//                dialog.getWindow().getDecorView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
//            }
//        });
        detailFlashDialogFragment.show(getSupportFragmentManager(), "flash_comment");

    }

}
