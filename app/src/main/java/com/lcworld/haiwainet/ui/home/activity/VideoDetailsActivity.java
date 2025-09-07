package com.lcworld.haiwainet.ui.home.activity;

import static android.view.View.GONE;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.aliyun.svideo.common.utils.PermissonDialog;
import com.aliyun.svideo.common.utils.ScreenUtils;
import com.bumptech.glide.Glide;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.bean.CommentRequestBean;
import com.lcworld.haiwainet.framework.bean.LikeRequestBean;
import com.lcworld.haiwainet.framework.bean.PublishCommentBean;
import com.lcworld.haiwainet.framework.bean.SensorsShareBean;
import com.lcworld.haiwainet.framework.livedata.BaseViewModel;
import com.lcworld.haiwainet.framework.livedata.ItemLiveData;
import com.lcworld.haiwainet.framework.livedata.ItemViewModel;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.DateUtil;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.LogUtils;
//import com.lcworld.haiwainet.framework.util.SensorsUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.framework.util.UNBDLocationUtil;
import com.lcworld.haiwainet.framework.widget.dialog.SmallVideoCommentPop;
import com.lcworld.haiwainet.framework.widget.jzvd.ChangeUiListener;
import com.lcworld.haiwainet.framework.widget.jzvd.DetailsVideo;
import com.lcworld.haiwainet.framework.widget.MyRecycleView;
import com.lcworld.haiwainet.framework.widget.jzvd.VideoChangeUiLisnter;
import com.lcworld.haiwainet.framework.widget.mediainfoview.UgcMediaInfoView;
import com.lcworld.haiwainet.framework.widget.share.MoreShareDialog;
import com.lcworld.haiwainet.framework.widget.video.AudioSpeedPopW;
import com.lcworld.haiwainet.framework.widget.video.SmallVideoDetailsPopWindow;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.attention.adapter.VisionCommentExpandAdp;
import com.lcworld.haiwainet.ui.attention.bean.CommentBean;
import com.lcworld.haiwainet.ui.comment.CExpandableListView;
import com.lcworld.haiwainet.ui.haike.view.EditTextDialog;
import com.lcworld.haiwainet.ui.home.adapter.BrokeNewsAdapter;
import com.lcworld.haiwainet.ui.home.adapter.DetailRecommendVideoAdapter;
import com.lcworld.haiwainet.ui.home.adapter.NewsInfoAdapter;
import com.lcworld.haiwainet.ui.home.bean.CommentListBean;
import com.lcworld.haiwainet.ui.home.bean.ReplyCommentBean;
import com.lcworld.haiwainet.ui.home.bean.VideoBean;
import com.lcworld.haiwainet.ui.home.busines.AutoPlayNextVideoListener;
import com.lcworld.haiwainet.ui.home.busines.SensorViewWebNewsDetailEvent;
import com.lcworld.haiwainet.ui.home.model.NewsDetailsModel;
import com.lcworld.haiwainet.ui.home.modelimpl.NewsDetailsImpl;
import com.lcworld.haiwainet.ui.home.presenter.NewsDetailsPresenter;
import com.lcworld.haiwainet.ui.home.view.NewsDetailsView;
import com.lcworld.haiwainet.ui.home.view.ObservableScrollView;
import com.lcworld.haiwainet.ui.huodong.widget.CommonDialog;
import com.lcworld.haiwainet.ui.login.bean.UserBean;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.nearby.listener.CollectListener;
import com.lcworld.haiwainet.ui.nearby.listener.CommentListener;
import com.lcworld.haiwainet.ui.nearby.listener.LikeListener;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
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

import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import cn.jzvd.Jzvd;
import cn.jzvd.JzvdStd;
import cn.sharesdk.sina.weibo.SinaWeibo;
import cn.sharesdk.wechat.friends.Wechat;
import cn.sharesdk.wechat.moments.WechatMoments;

import static com.lcworld.haiwainet.framework.application.SoftApplication.getPlayService;

@Route(path = ConstantUtils.ACTIVITY_HOME_VIDEODETAILSACTIVITY)
public class VideoDetailsActivity extends BaseActivity<NewsDetailsModel, NewsDetailsView, NewsDetailsPresenter> implements NewsDetailsView, VideoChangeUiLisnter {

    @BindView(R.id.img_audio)
    ImageView imgAudio;
    @BindView(R.id.tv_comment_num)
    TextView tvCommentNum;
    @BindView(R.id.ll_comment)
    LinearLayout llComment;
    @BindView(R.id.iv_collect)
    ImageView ivCollect;
    @BindView(R.id.ll_collect)
    LinearLayout llCollect;
    @BindView(R.id.iv_favorite)
    LottieAnimationView ivFavorite;
    @BindView(R.id.iv_like)
    ImageView ivLike;
    @BindView(R.id.ll_favorite)
    LinearLayout llFavorite;
    @BindView(R.id.ll_share)
    LinearLayout llShare;
    @BindView(R.id.video)
    DetailsVideo detailsVideo;
    @BindView(R.id.img_back)
    ImageView imgBack;
    @BindView(R.id.img_more)
    ImageView imgMore;
    @BindView(R.id.rel_video)
    RelativeLayout relVideo;
    @BindView(R.id.media_view)
    UgcMediaInfoView mediaView;
    @BindView(R.id.tv_content_title)
    TextView tvContentTitle;
    @BindView(R.id.tv_content)
    TextView tvContent;
    @BindView(R.id.id_flowlayout)
    TagFlowLayout idFlowlayout;
    @BindView(R.id.tv_praise_num)
    TextView tvPraiseNum;
    @BindView(R.id.recycler_relatenews)
    MyRecycleView recyclerRelatenews;
    @BindView(R.id.sv_news_details)
    ObservableScrollView svNewsDetails;
    @BindView(R.id.lin_title_content)
    LinearLayout linTitleContent;
    @BindView(R.id.img_broke)
    ImageView imgBroke;
    @BindView(R.id.act_home_video_details)
    RelativeLayout actHomeVideoDetails;

    @BindView(R.id.tv_source)
    TextView tvSource;
    @BindView(R.id.tv_yuanchuang)
    TextView tvYuanchuang;
    @BindView(R.id.tv_create_time)
    TextView tvCreateTime;
    @BindView(R.id.rv_recommend_video)
    RecyclerView rvRecommendVideo;
    @BindView(R.id.ll_video_common)
    LinearLayout llVideoCommon;
    @BindView(R.id.ll_recommend_video)
    LinearLayout llRecommendVideo;

    @BindView(R.id.rl_loading)
    RelativeLayout rlLoading;
    @BindView(R.id.img_loading)
    ImageView imgLoading;

    private String videoUrl;
    private String newsId;
    private boolean isfullscreen = false;
    private static final int UPDATE_UI = 1000;
    private BaseSearchBean baseSearchBean;
    public EditTextDialog mEditTextDialog;
    private List<CommentListBean.DataBean> dataList;
    protected ContentServiceBusiness business;
    private NewsInfoAdapter adapter;
    private MoreShareDialog moreShareDialog;
    private BaseSwitch baseSwitch;
    private int pageNum = 1;
    List<BaseSearchBean> mBaseSearchBeanList = new ArrayList<>();
    private List<String> tagList;
    private String originMediaName;
    private String summary;
    private int playCompletionTimes;
    private SmallVideoDetailsPopWindow smallVideoDetailsPop;

    Handler mHandler = new Handler() {

        @Override
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case UPDATE_UI:

                    break;
            }
            super.handleMessage(msg);
        }
    };
    private AutoPlayNextVideoListener autoPlayNextVideoListener;
    private DetailRecommendVideoAdapter recommendVideoAdapter;
    private String mediaId, pgcId, mediaType;

    private static final int PERMISSION_REQUEST_CODE = 1001;
    private static final int ALL_PERMISSION_REQUEST_CODE = 1002;
    private AudioSpeedPopW audioSpeedPop;

    @Override
    public void onCreate() {
        setContentView(R.layout.act_home_video_details);
        ButterKnife.bind(this);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        showMusicControl();
    }

    @Override
    public void dealLogicAfterInits() {
    }

    @Override
    public void initView() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            svNewsDetails.setNestedScrollingEnabled(false);
        }
        Glide.with(this).asGif().load(R.drawable.loading).into(imgLoading);
        business = new ContentServiceBusiness(this, this);
        mImmersionBar.fitsSystemWindows(true).statusBarColor(R.color.black).statusBarDarkFont(false).init();
        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            newsId = bundle.getString("id");
            mediaId = bundle.getString("mediaId");
            pgcId = bundle.getString("pgcId");
            mediaType = bundle.getString("mediaType");
        }
        imgAudio.setVisibility(View.VISIBLE);
        recyclerRelatenews.setLayoutManager(new LinearLayoutManager(this));
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) relVideo.getLayoutParams();
        layoutParams.height = (int) ((float) ScreenUtils.getRealWidth(this) / 375 * 221);
        relVideo.setLayoutParams(layoutParams);
        detailsVideo.setChangeUiListener(this);
        ivFavorite.addAnimatorListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationStart(Animator animation) {

            }

            @Override
            public void onAnimationEnd(Animator animation) {
                updateLikeView();
            }
        });
        /**
         *  Jzvd这个框架不调用这个的话(无网络时会不调用)，会导致无法创建JZDataSource ->urlsMap ,那么当点击播放按钮，则出现urlsMap空指针
         */
        detailsVideo.setUp(null, "", JzvdStd.SCREEN_NORMAL);
        baseSwitch = new BaseSwitch();
        baseSwitch.replySwitch = true;
        baseSwitch.commentSwitch = true;
        baseSwitch.collectSwitch = true;
        baseSwitch.upSwitch = true;
        baseSwitch.breakingSwitch = true;
        baseSwitch.isFollowSwitch = true;
        baseSwitch.countSwitch = true;
        getPresenter().requstQueryAllType(1, mediaType, mediaId, pgcId, Constants.TYPE_VIDEO, "", newsId, baseSwitch);
        mHandler.sendEmptyMessageDelayed(UPDATE_UI, 1000);


        setjzvdLisnter();


    }

    private void setjzvdLisnter() {

        detailsVideo.imgAudioScreen.setVisibility(View.VISIBLE);
        detailsVideo.imgMoreScreen.setVisibility(View.VISIBLE);
        detailsVideo.imgAudioScreen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                nextAudio();
            }
        });
        detailsVideo.imgMoreScreen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showMoreDialog(false);
            }
        });
    }


    public void updateVideo(String id) {
        pageNum = 1;
        newsId = id;
        presenter.requstQueryAllType(1, mediaType, mediaId, pgcId, Constants.TYPE_VIDEO, "", newsId, baseSwitch);
        presenter.getRecommendVideo("CT003", newsId);
        llRecommendVideo.setVisibility(GONE);
        llVideoCommon.setBackgroundColor(Color.TRANSPARENT);
        autoPlayNextVideoListener.reset();
    }

    @OnClick({R.id.img_back, R.id.ll_share, R.id.lin_title_content,
            R.id.img_more, R.id.img_audio, R.id.ll_comment,
            R.id.ll_collect, R.id.ll_favorite, R.id.img_broke,
            R.id.ll_replay,R.id.img_back_loading})
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.img_back:
            case R.id.img_back_loading:
//                if (baseSearchBean != null) {
//                    long publishTime;
//                    if (TextUtils.isEmpty(baseSearchBean.getCreateTimeStamp())) {
//                        publishTime = 0;
//                    } else {
//                        publishTime = Long.parseLong(baseSearchBean.getCreateTimeStamp());
//                    }
//                    SensorsShareBean shareBean = SensorsUtils.getShareBean(baseSearchBean.getCreateTime(), publishTime, baseSearchBean.getId(), baseSearchBean.getTitle(), baseSearchBean.getContentType(), baseSearchBean.getChannel(), baseSearchBean.getChannelTitle(), baseSearchBean.getCategory());
//                    if (baseSearchBean.getVideo() != null && baseSearchBean.getVideo().get(0) != null) {
//                        VideoBean videoBean = baseSearchBean.getVideo().get(0);
//                        shareBean.setAuthor_mediaId(baseSearchBean.getMediaId());
//                        shareBean.setAuthor_type(baseSearchBean.getMediaType());
//                        shareBean.setAuthor_pgcId(baseSearchBean.getPgcId());
//                        shareBean.setAuthor_medianame(baseSearchBean.getMediaName());
//
//                        SensorsUtils.videoEnd(shareBean, baseSearchBean.getChannel(), baseSearchBean.getChannelTitle(), Double.parseDouble(StringUtil.setIntText(videoBean.getLength())), Integer.valueOf(baseSearchBean.getPlayCount()), playCompletionTimes, detailsVideo.getCurrentPositionWhenPlaying());
//                    }
//                }
                finish();
                return;
//            case R.id.img_attention:
//                attention();
//                break;
            case R.id.ll_share:
            case R.id.img_more:
                if (baseSearchBean != null) {
                    showMoreDialog(false);
                }
                break;
            case R.id.img_audio:
                nextAudio();
                break;
            case R.id.lin_title_content:
                showSmallVideoDetails();
                break;
            case R.id.ll_favorite:
                if (AppUtils.isFastClickNoToast()) {
                    getLike();
                }
                break;
            case R.id.ll_comment:
                sendCommend();
                break;
            case R.id.ll_collect:
                collect();
                break;
            case R.id.img_broke:
                if (UserData.getNowToken() != null) {

                    pushBroke();

                } else {
                    TransitIntent.intentLoginActivity(this, Constants.TYPE_VIDEO);
                }
                break;
            case R.id.ll_replay:
                llRecommendVideo.setVisibility(GONE);
                llVideoCommon.setBackgroundColor(Color.TRANSPARENT);
                detailsVideo.startButton.performClick();
                autoPlayNextVideoListener.reset();
                break;
        }
    }

    private void showSmallVideoDetails() {
        if (smallVideoDetailsPop == null) {
            smallVideoDetailsPop = new SmallVideoDetailsPopWindow(this);
        }
        smallVideoDetailsPop.setHeight((int) (cn.qqtheme.framework.util.ScreenUtils.heightPixels(this) * 0.75f));
        smallVideoDetailsPop.setBussniss(business);//必须在setData上面，不然空指针
        smallVideoDetailsPop.setData(baseSearchBean,-1);
        smallVideoDetailsPop.show(linTitleContent, 1.0f);
        smallVideoDetailsPop.setAttentionListner(new AttentionListener() {
            @Override
            public void attention(int position, String type) {
                mediaView.setMedia(baseSearchBean);
            }
        });
    }

    private void nextAudio() {
        if (detailsVideo.screen == detailsVideo.SCREEN_FULLSCREEN) {
            detailsVideo.clickBack();
        }
        if (baseSearchBean != null) {
            if (!mBaseSearchBeanList.contains(baseSearchBean)) {
                mBaseSearchBeanList.add(0, baseSearchBean);
            }
            TransitIntent.intentAudioDetailsActivity((Serializable) mBaseSearchBeanList);
        }
    }

    private void pushBroke() {
        if (getPlayService() != null) {
            if (getPlayService().isPlaying()) {
                getPlayService().pause();
            }
        }
        Bundle bundle = new Bundle();
        bundle.putString("newsId", StringUtil.setStrText(baseSearchBean.getId()));
        bundle.putString("type", "1");
        bundle.putString("newsType", StringUtil.setStrText(baseSearchBean.getContentType()));
        bundle.putString("newsTitle", StringUtil.setStrText(baseSearchBean.getTitle()));
        if (baseSearchBean.getCover() != null && baseSearchBean.getCover().get(0) != null) {
            bundle.putString("newsImg", StringUtil.setStrText(baseSearchBean.getCover().get(0)));
        }
        TransitIntent.intentRefreshActivity(VideoDetailsActivity.this, bundle);
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == KeyEvent.KEYCODE_BACK) {
            if (isfullscreen) {
                setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
                return true;
            } else {
//                backFinish();
            }
        }
        return super.onKeyDown(keyCode, event);
    }

    /**
     * 初始化关键词
     */
    public void initWord(List<String> wordList) {
        idFlowlayout.setOnTagClickListener(new TagFlowLayout.OnTagClickListener() {
            @Override
            public boolean onTagClick(View view, int position, FlowLayout parent) {
                Bundle bundle = new Bundle();
                bundle.putString("keyword", wordList.get(position));
                TransitIntent.SearchActivity(bundle);
                return false;
            }
        });
        idFlowlayout.setAdapter(new TagAdapter<String>(wordList) {
            @Override
            public View getView(FlowLayout parent, int position, String s) {
                TextView tv = (TextView) LayoutInflater.from(VideoDetailsActivity.this).inflate(R.layout.item_news_keyword,
                        idFlowlayout, false);
                tv.setText(s);
                return tv;
            }
        });
    }

    @Override
    public void dismiss() {
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                imgAudio.setVisibility(View.INVISIBLE);
                imgMore.setVisibility(View.INVISIBLE);
            }
        });
    }

    @Override
    public void show() {
        imgAudio.setVisibility(View.VISIBLE);
        imgMore.setVisibility(View.VISIBLE);
    }

    @Override
    public void startPlay() {
        StringUtil.sensorUtils(baseSearchBean);
    }

    @Override
    public void onPlayPause() {
        imgAudio.setVisibility(View.VISIBLE);
        imgMore.setVisibility(View.VISIBLE);
    }

    @Override
    public void complete() {
        ++playCompletionTimes;

        if (recommendVideos.size() > 0) {
            if (recommendVideoAdapter == null) {
                rvRecommendVideo.setLayoutManager(new LinearLayoutManager(this, RecyclerView.HORIZONTAL, false));
                recommendVideoAdapter = new DetailRecommendVideoAdapter(this, recommendVideos);
                rvRecommendVideo.setAdapter(recommendVideoAdapter);
                autoPlayNextVideoListener = new AutoPlayNextVideoListener();
                rvRecommendVideo.addOnScrollListener(autoPlayNextVideoListener);
            } else {
                recommendVideoAdapter.notifyDataSetChanged();
            }

            llVideoCommon.setBackgroundColor(Color.parseColor("#E619191B"));
            llRecommendVideo.setVisibility(View.VISIBLE);
            autoPlayNextVideoListener.reset();
            rvRecommendVideo.postDelayed(() -> autoPlayNextVideoListener.onScrollStateChanged(rvRecommendVideo, 0), 500);
        }
    }


    @Override
    public NewsDetailsModel createModel() {
        return new NewsDetailsImpl();
    }

    @Override
    public NewsDetailsPresenter createPresenter() {
        return new NewsDetailsPresenter();
    }

    @Override
    public void setDetailsDataFail() {
        imgLoading.setVisibility(GONE);
    }

    @Override
    public void setDetailsData(BaseSearchResponse baseSearchResponse) {
        if (baseSearchResponse.getData() != null) {
            rlLoading.setVisibility(GONE);
            List<BaseSearchBean> data = baseSearchResponse.getData();
            baseSearchBean = data.get(0);
            if (baseSearchBean == null) {
                return;
            }
            getPresenter().getRecommendVideo("CT003", newsId);
            getPresenter().getRelateVideo(1, StringUtil.setIntText(baseSearchBean.getReleaseTimeStamp()), baseSwitch);
            SensorViewWebNewsDetailEvent.getInstance().newsDetailsEvent(baseSearchBean);
            UserData.putMyHistory(baseSearchBean);

            updateLikeView();

            setCollectState();

            tagList = baseSearchBean.getTag();
            if (tagList == null || tagList.size() == 0) {
                idFlowlayout.setVisibility(GONE);
            } else {
                /**
                 * 20230518  新需求，标签放在了详情弹窗里
                 */
                idFlowlayout.setVisibility(GONE);
//                initWord(tagList);
            }

            if (baseSearchBean.getOrigin() != null&&baseSearchBean.getPgcId()!=null) {
                originMediaName = StringUtil.setStrText(baseSearchBean.getOrigin().getMediaName());
            }
//            String playCount = null;
            /**
             * 数值超出整型太多，出现不显示状况，可以理解（已和岳岳沟通）
             * 20250521 xu让去掉播放量
             */
//            Long playCountI = 0l;
//            if (!TextUtils.isEmpty(baseSearchBean.getPlayCount())) {
//                playCountI = Long.parseLong(baseSearchBean.getPlayCount());
//                playCount = StringUtil.getPlayCount(playCountI, false);
//            }

            if ("0".equals(StringUtil.setStrText(baseSearchBean.getIsOriginal()))) {
                tvYuanchuang.setVisibility(View.VISIBLE);
                tvYuanchuang.setText("原创");
            } else {
                tvYuanchuang.setVisibility(GONE);
            }
            if (baseSearchBean.getOrigin() != null&&baseSearchBean.getPgcId()!=null) {
                mediaView.setVisibility(GONE);
                if (!TextUtils.isEmpty(originMediaName)) {
                    tvSource.setVisibility(View.VISIBLE);
                    if ("0".equals(StringUtil.setStrText(baseSearchBean.getIsOriginal()))) {
                        tvSource.setText(originMediaName + "·");
                    } else {
                        tvSource.setText(originMediaName);
                    }
                } else {
                    tvSource.setVisibility(GONE);
                }
                StringBuilder sb = new StringBuilder();
                if (!TextUtils.isEmpty(baseSearchBean.getReleaseTime())) {
                    sb.append(DateUtil.getStandardDetailDate(baseSearchBean.getReleaseTime()));
                }
//                if (playCountI >= 50) {
//                    if (!TextUtils.isEmpty(playCount)) {
//                        if (sb.length() > 0) {
//                            sb.append("·");
//                        }
//                        sb.append(playCount);
//                    }
//                }

                if (sb.length() > 0) {
                    tvCreateTime.setVisibility(View.VISIBLE);
                    tvCreateTime.setText(sb.toString());
                } else {
                    tvCreateTime.setVisibility(GONE);
                }
            } else {//海客号
                mediaView.setVisibility(View.VISIBLE);
                tvCreateTime.setVisibility(GONE);
                mediaView.setMedia(baseSearchBean);
                mediaView.setBusiness(business, null);
//                if (!TextUtils.isEmpty(playCount)) {
//                    if (playCountI < 50) {
//                        tvSource.setVisibility(GONE);
//                    } else {
//                        tvSource.setVisibility(View.VISIBLE);
//                        tvSource.setText(playCount);
//                    }
//
//                } else {
                    tvSource.setVisibility(GONE);
//                }
            }
            setComment();
            String title = baseSearchBean.getTitle();
            summary = baseSearchBean.getSummary();
            if (!TextUtils.isEmpty(summary)) {
                tvContent.setVisibility(View.VISIBLE);
                tvContent.setText(summary);
            } else {
                tvContent.setVisibility(GONE);
            }
            if (!TextUtils.isEmpty(title)) {
                tvContentTitle.setVisibility(View.VISIBLE);
                tvContentTitle.setText(title);
                StringUtil.setTypeFaceBold(tvContentTitle, this);
            } else {
                tvContentTitle.setVisibility(GONE);
            }
            VideoBean videoBean = baseSearchBean.getVideo().get(0);
            if (!StringUtil.isNullOrEmpty(videoBean.getUrl())) {
                videoUrl = videoBean.getUrl();
                detailsVideo.setUp(videoUrl, baseSearchBean.getTitle(), JzvdStd.SCREEN_NORMAL);
            }
            if (baseSearchBean.getCover() != null) {
                GlideUtil.showHkImage(baseSearchBean.getCover().get(0), detailsVideo.posterImageView);
            }
            detailsVideo.startButton.performClick();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessage(MessageEvent event) {
        if (event != null) {
            switch (event.getCode()) {
                case MessageEvent.VIDEO_REFRESH:
                    getPresenter().requstQueryAllType(1, mediaType, mediaId, pgcId, Constants.TYPE_VIDEO, "", newsId, baseSwitch);
                    break;
                case MessageEvent.GUANZHU_SUCC:
                    if (mediaView == null || mediaView.getVisibility() == GONE) {
                        break;
                    }
                    baseSearchBean = StringUtil.getMessageEventGuanzhuDetail(event, baseSearchBean);
                    mediaView.setMedia(baseSearchBean);
                    break;
            }
        }
    }

    @Override
    public void setCommentListData(CommentListBean commentListBean) {
    }

    @Override
    public void setCommentRepliesData(ReplyCommentBean replyCommentBean, boolean isHasChild, int position) {
    }

    @Override
    public void deleteUgcSucc() {

    }

    private List<BaseSearchBean> recommendVideos = new ArrayList<>();

    @Override
    public void setRecommendVideo(BaseSearchResponse baseSearchResponse) {
        recommendVideos.clear();
        recommendVideos.addAll(baseSearchResponse.getData());
    }

    @Override
    public void setRelateVideo(BaseSearchResponse baseSearchResponse) {
        if (baseSearchResponse.getData() != null) {
            mBaseSearchBeanList = baseSearchResponse.getData();
            if (mBaseSearchBeanList != null && mBaseSearchBeanList.size() > 0) {
                recyclerRelatenews.setVisibility(View.VISIBLE);
                adapter = new NewsInfoAdapter(this, mBaseSearchBeanList, this);
                adapter.showTopAndBottom(false, false);
                adapter.showVideoBottom(false);
                adapter.showRelateBottom(true);
                recyclerRelatenews.setAdapter(adapter);
            } else {
                recyclerRelatenews.setVisibility(GONE);
            }
        }
    }


    @Override
    public void commentAddOrDelete(CommentBean cBean, int position, boolean addOrDelete) {

    }

    /**
     * 收藏
     */
    private void collect() {
        if (baseSearchBean == null) {
            return;
        }
        business.collect(StringUtil.setStrText(baseSearchBean.getId()), Constants.TYPE_VIDEO, baseSearchBean.isCollect ? 0 : 1,
                new CollectListener() {
                    @Override
                    public void collectSuccess(int type) {
//                        SensorsShareBean shareBean = SensorsUtils.getFavoriteBean(String.valueOf(type), Long.parseLong(baseSearchBean.getCreateTimeStamp()), newsId, baseSearchBean.getTitle(), baseSearchBean.getContentType(), baseSearchBean.getChannel(), baseSearchBean.getChannelTitle(), baseSearchBean.getCategory(), baseSearchBean.getMediaId(), baseSearchBean.getPgcId(), baseSearchBean.getMediaType(), baseSearchBean.getMediaName());
//                        SensorsUtils.favorite(shareBean);
                        baseSearchBean.isCollect = type != 0;
                        setCollectState();
                    }
                }, baseSearchBean.getMediaId(), baseSearchBean.getMediaType(), baseSearchBean.getPgcId());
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

    /**
     * 因为是连续点赞，所以不需要判断点赞状态展示动画
     */
    public void getLike() {
        if (baseSearchBean == null) {
            return;
        }
        int up = 1;
        ivFavorite.setVisibility(View.VISIBLE);
        ivLike.setVisibility(GONE);
        ivFavorite.setComposition(LottieComposition.Factory.fromFileSync(this, "ui_like.json"));
        ivFavorite.playAnimation();

        LikeRequestBean likeOrCommentBean = LikeRequestBean.getInstance();
        likeOrCommentBean.setChannel_id(baseSearchBean.getChannel());//新鲜事没有频道id
        likeOrCommentBean.setChannel_name(baseSearchBean.getChannelTitle());
        likeOrCommentBean.setContent(baseSearchBean.getContent());
        likeOrCommentBean.setCategory(baseSearchBean.getCategory()); //新鲜事没有关键词
        likeOrCommentBean.setContentType(Constants.TYPE_VIDEO);
        likeOrCommentBean.setRelationId(newsId);//文章id
        likeOrCommentBean.setPosition(-1);
        likeOrCommentBean.setType(up);
        likeOrCommentBean.setLikeType("icon");
        likeOrCommentBean.setRelatedMediaId(baseSearchBean.getMediaId());
        likeOrCommentBean.setRelatedMediaType(baseSearchBean.getMediaType());
        likeOrCommentBean.setRelatedPgcId(baseSearchBean.getPgcId());
        likeOrCommentBean.setContentTitle(baseSearchBean.getTitle());
        likeOrCommentBean.setPublishTime(Long.parseLong(baseSearchBean.getReleaseTimeStamp()));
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
                            baseSearchBean.setUpCount(Integer.parseInt(baseSearchBean.getUpCount()) + 1 + "");
                        } else {
                            baseSearchBean.setUpCount(Integer.parseInt(baseSearchBean.getUpCount()) - 1 + "");
                        }

                        if (viewModel != null) {
                            viewModel.addItem(baseSearchBean);
                        }


                    }
                });

    }


    protected void showMoreDialog(boolean haveTop) {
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
        mShareList.add(MoreShareDialog.AUDIO);
        mShareList.add(MoreShareDialog.COLLECT);
        mShareList.add(MoreShareDialog.COMMENT);
        if (!(baseSearchBean.getUpSwitch() != null && baseSearchBean.getUpSwitch().equals("0"))) {
            mShareList.add(MoreShareDialog.LIKE);
        }

        mShareList.add(MoreShareDialog.SPEED);
        mShareList.add(MoreShareDialog.COPY_URL);
        if (StringUtil.isUser(baseSearchBean)) {
            mShareList.add(MoreShareDialog.DELETE);
        } else {
            mShareList.add(MoreShareDialog.REPORT);
        }
        moreShareDialog.setShareVisible(mShareList);
        moreShareDialog.setShareClickListener(new MoreShareDialog.ShareClickListener() {
            @Override
            public void shareClick(String shareWay) {
                switch (shareWay) {
                    case MoreShareDialog.COLLECT:
                        collect();
                        break;
                    case MoreShareDialog.COMMENT:
                        int delay;
                        if (detailsVideo.screen == detailsVideo.SCREEN_FULLSCREEN) {
                            detailsVideo.clickBack();
                            delay = 500;
                        } else {
                            delay = 100;
                        }
                        new Handler().postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                sendCommend();
                            }
                        }, delay);
                        break;
                    case MoreShareDialog.LIKE:
                        if (AppUtils.isFastClickNoToast()) {
                            getLike();
                        }
                        break;
                    case MoreShareDialog.DELETE:
                        deleteVideo();
                        break;
                    case MoreShareDialog.AUDIO:
                        nextAudio();
                        break;
                    case MoreShareDialog.SPEED:
                        audioSpeedPopWind();
                        break;
                }
            }
        });
        moreShareDialog.setShareContent(baseSearchBean, business);
        moreShareDialog.show();

//        SensorsShareBean shareBean = SensorsUtils.getShareBean(StringUtil.setStrText(baseSearchBean.getId()), StringUtil.setStrText(baseSearchBean.getTitle()), "13", baseSearchBean.getChannelTitle(), baseSearchBean.getTags());
//        SensorsUtils.shareClick(shareBean);
    }

    private void audioSpeedPopWind() {

        if (audioSpeedPop == null) {
            audioSpeedPop = new AudioSpeedPopW(this);
        }
        audioSpeedPop.show(relVideo);
        audioSpeedPop.setSpeedChangeListener(new AudioSpeedPopW.SpeedChangeListener() {
            @Override
            public void speedChange(float speed) {
                changeSpeed(speed);
            }
        });
    }

    private void changeSpeed(float speed) {
        detailsVideo.mediaInterface.setSpeed(speed);
        Toast.makeText(this, "正在以" + speed + "X倍速播放", Toast.LENGTH_SHORT).show();
    }

    private void deleteVideo() {
        new CommonDialog.Builder(VideoDetailsActivity.this)
                .setTitle("是否删除视频")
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
    }


    /**
     * 设置点赞样式
     */
    public void updateLikeView() {
        if (baseSearchBean == null) return;
        if (!StringUtil.isNotNull(baseSearchBean.getUpCount()) || (StringUtil.isNotNull(baseSearchBean.getUpCount()) && Integer.parseInt(baseSearchBean.getUpCount()) < 1)) {
            baseSearchBean.setUpCount("0");
        }

        if (!TextUtils.isEmpty(baseSearchBean.getUpCount())) {
            if ("0".equals(baseSearchBean.getUpCount())) {
                tvPraiseNum.setText("点赞");
            } else {
                tvPraiseNum.setText(baseSearchBean.getUpCount());
            }
        } else {
            tvPraiseNum.setText("点赞");
        }
        ivLike.setVisibility(View.VISIBLE);
        ivFavorite.setVisibility(GONE);
        if (baseSearchBean.isUp != null && baseSearchBean.isUp) {
            ivLike.setImageResource(R.mipmap.icon_like);
            tvPraiseNum.setTextColor(Color.parseColor("#FF3E35"));
        } else {
            ivLike.setImageResource(R.mipmap.icon_unlike);
            tvPraiseNum.setTextColor(Color.parseColor("#797E8B"));
        }

        if (moreShareDialog != null)
            moreShareDialog.setShareContent(baseSearchBean, business);

        if (baseSearchBean.getUpSwitch() != null && baseSearchBean.getUpSwitch().equals("0")) {
            llFavorite.setVisibility(View.INVISIBLE);
        }
    }


    private void sendCommend() {
        if (baseSearchBean != null && StringUtil.setStrText(baseSearchBean.getCommentSwitch()).equals("0")) {
            ToastUtil.showShort("当前内容不支持评论");
            return;
        }
        if (baseSearchBean != null && business != null) {
            SmallVideoCommentPop smallVideoCommentPop = new SmallVideoCommentPop(this, business, baseSearchBean);
            smallVideoCommentPop.setHeight((int) (cn.qqtheme.framework.util.ScreenUtils.heightPixels(this) * 0.75f));
            smallVideoCommentPop.show(llComment);
            smallVideoCommentPop.setOnDismissListener(new PopupWindow.OnDismissListener() {
                @Override
                public void onDismiss() {
                    setComment();
                }
            });
        }
    }

    /**
     * 设置评论数展示
     */
    private void setComment() {
        if (baseSearchBean == null) {
            return;
        }
        String strCommentCount = StringUtil.setIntText(baseSearchBean.getCommentCount());
        Integer commentCount = Integer.valueOf(strCommentCount);
        if (commentCount <= 0) {
            tvCommentNum.setText("评论");
        } else {
            tvCommentNum.setText(StringUtil.setWString(baseSearchBean.getCommentCount()));
        }

    }


    @Override
    public void deleteSucc(String newsId) {
        if (baseSearchBean != null)
            EventBus.getDefault().post(new MessageEvent(MessageEvent.DELETE_SUCC_ALL, baseSearchBean.getId()));
        if (baseSearchBean != null) {
            long publishTime;
            if (TextUtils.isEmpty(baseSearchBean.getCreateTimeStamp())) {
                publishTime = 0;
            } else {
                publishTime = Long.parseLong(baseSearchBean.getCreateTimeStamp());
            }
//            SensorsShareBean shareBean = SensorsUtils.getShareBean(baseSearchBean.getCreateTime(), publishTime, baseSearchBean.getId(), baseSearchBean.getTitle(), baseSearchBean.getContentType(), baseSearchBean.getChannel(), baseSearchBean.getChannelTitle(), baseSearchBean.getCategory());
//            if (baseSearchBean.getVideo() != null && baseSearchBean.getVideo().get(0) != null) {
//                VideoBean videoBean = baseSearchBean.getVideo().get(0);
//                shareBean.setAuthor_mediaId(baseSearchBean.getMediaId());
//                shareBean.setAuthor_type(baseSearchBean.getMediaType());
//                shareBean.setAuthor_pgcId(baseSearchBean.getPgcId());
//                shareBean.setAuthor_medianame(baseSearchBean.getMediaName());
//                SensorsUtils.videoEnd(shareBean, baseSearchBean.getChannel(), baseSearchBean.getChannelTitle(), Double.parseDouble(StringUtil.setIntText(videoBean.getLength())), Integer.valueOf(baseSearchBean.getPlayCount()), playCompletionTimes, detailsVideo.getCurrentPositionWhenPlaying());
//            }
        }
        finish();
    }


    /**
     * 状态同步，统一继承change方法
     *
     * @param mBaseBean The new data
     */
    @Override
    public void onChanged(List<BaseSearchBean> mBaseBean) {
        super.onChanged(mBaseBean);
        if (mBaseBean == null) return;
        if (baseSearchBean == null) return;
        for (BaseSearchBean mBean : mBaseBean) {
            if (StringUtil.setIntText(baseSearchBean.getId()).equals(StringUtil.setIntText(mBean.getId()))) {
                baseSearchBean = mBean;
                if (ivFavorite != null && !ivFavorite.isAnimating()) {
                    updateLikeView();
                }
            }
        }
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == ALL_PERMISSION_REQUEST_CODE && resultCode == Activity.RESULT_OK) {
            pushBroke();
        }
    }


    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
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
                pushBroke();
            }
        }
    }


    @Override
    protected void onResume() {
        try {
            Jzvd.goOnPlayOnResume();
        } catch (Exception e) {
            e.printStackTrace();
        }
        super.onResume();
    }

    @Override
    protected void onPause() {
        super.onPause();
        try {
            Jzvd.goOnPlayOnPause();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @Override
    protected void onDestroy() {
        super.onDestroy();
        LogUtils.d("视频声明周期==onDestroy");
        try {
            detailsVideo.mediaInterface.pause();
            detailsVideo.onStatePause();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (mEditTextDialog != null) {
            mEditTextDialog.dissmissmAlertDialog();
        }
        if (moreShareDialog != null && moreShareDialog.isShowing()) {
            moreShareDialog.dismiss();
        }
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
        if (autoPlayNextVideoListener != null)
            autoPlayNextVideoListener.reset();
    }


    @Override
    public void screenState(int screen) {
        if (detailsVideo == null) return;
        if (screen == detailsVideo.SCREEN_FULLSCREEN) {
            dialogDismiss();
        } else if (screen == detailsVideo.SCREEN_NORMAL) {
            if (mPlayFragment != null) {
                mPlayFragment.setShowPlayControl();
            }
        }
    }

}
