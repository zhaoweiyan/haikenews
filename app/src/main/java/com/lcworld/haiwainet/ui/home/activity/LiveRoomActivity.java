package com.lcworld.haiwainet.ui.home.activity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;

import com.airbnb.lottie.LottieAnimationView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.flyco.tablayout.SlidingTabLayout;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.application.SoftApplication;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.bean.LikeRequestBean;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.DateUtil;
import com.lcworld.haiwainet.framework.util.DensityUtils;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.ScreenUtil;
//import com.lcworld.haiwainet.framework.util.SensorsUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.framework.widget.ChristmasView;
import com.lcworld.haiwainet.framework.widget.CircleImageView;
import com.lcworld.haiwainet.framework.widget.jzvd.LiveJzvdStd;
import com.lcworld.haiwainet.framework.widget.customlive.JZMediaIjk;
import com.lcworld.haiwainet.framework.widget.customlive.Jzvd;
import com.lcworld.haiwainet.framework.widget.customlive.JzvdStd;
import com.lcworld.haiwainet.framework.widget.share.MoreShareDialog;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.haike.view.EditTextDialogLive;
import com.lcworld.haiwainet.ui.home.bean.AppointmentBean;
import com.lcworld.haiwainet.ui.home.bean.FlashBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdContentBean;
import com.lcworld.haiwainet.ui.home.busines.SensorViewWebNewsDetailEvent;
import com.lcworld.haiwainet.ui.home.fragment.FlashDialogFragment;
import com.lcworld.haiwainet.ui.home.fragment.LiveRoomCommentFragment;
import com.lcworld.haiwainet.ui.home.fragment.LiveRoomIntroductionFragment;
import com.lcworld.haiwainet.ui.home.manager.DkVideoView;
import com.lcworld.haiwainet.ui.home.manager.controller.StandardVideoController;
import com.lcworld.haiwainet.ui.home.manager.controller.component.BaseTitleView;
import com.lcworld.haiwainet.ui.home.manager.controller.component.BaseVodControlView;
import com.lcworld.haiwainet.ui.home.manager.controller.component.CompleteView;
import com.lcworld.haiwainet.ui.home.manager.controller.component.ErrorView;
import com.lcworld.haiwainet.ui.home.manager.controller.component.GestureView;
import com.lcworld.haiwainet.ui.home.manager.controller.component.PrepareView;
import com.lcworld.haiwainet.ui.home.manager.controller.component.TitleView;
import com.lcworld.haiwainet.ui.home.manager.controller.component.VodControlView;
import com.lcworld.haiwainet.ui.home.manager.rander.TikTokRenderViewFactory;
import com.lcworld.haiwainet.ui.home.model.LiveModel;
import com.lcworld.haiwainet.ui.home.modelimpl.LiveImpl;
import com.lcworld.haiwainet.ui.home.presenter.LivePresenter;
import com.lcworld.haiwainet.ui.home.view.LiveView;
import com.lcworld.haiwainet.ui.main.audio.MarqueeTextview;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.utils.BlurTransformation;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;
import com.lcworld.haiwainet.ui.utils.StatusBarUtil;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.adapter.IAdapterListener;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;
import com.lcworld.haiwainet.ui.video.response.AttentionBean;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;
import xyz.doikki.videoplayer.player.BaseVideoView;
import xyz.doikki.videoplayer.player.VideoView;
import xyz.doikki.videoplayer.util.L;

/**
 * Author      : <Dr_dong>
 * Date        : 2018/10/23
 * Description : 直播详情页 Activity
 */
@Route(path = ConstantUtils.ACTIVITY_HOME_LIVEDETAILSACTIVITY)
public class LiveRoomActivity extends BaseActivity<LiveModel, LiveView, LivePresenter> implements LiveView, BaseVideoView.OnStateChangeListener {

    @BindView(R.id.ll_live_net_error)
    LinearLayout netErrorLayout;
    /**
     * 顶部区域
     */
    @BindView(R.id.lin_top)
    LinearLayout linTop;
    @BindView(R.id.tv_title)
    MarqueeTextview tvTitle;
    @BindView(R.id.tv_person_num)
    TextView tvPersonNum;
    @BindView(R.id.tv_visible)
    TextView tvVisible;
    @BindView(R.id.iv_close)
    ImageView ivClose;
    @BindView(R.id.iv_avatar)
    CircleImageView ivAvatar;
    @BindView(R.id.tv_name)
    TextView tvName;
    @BindView(R.id.tv_attation)
    TextView tvAttation;
    @BindView(R.id.tv_video)
    TextView tvVideo;
    /**
     * 底部区域
     */
    @BindView(R.id.tv_send_comment)
    public TextView tvSendComment;
    @BindView(R.id.like_lottie)
    LottieAnimationView likeLottie;
    @BindView(R.id.tv_up_num)
    TextView tvUpNum;
    @BindView(R.id.rl_up_num)
    RelativeLayout rlUpNum;
    @BindView(R.id.view_line)
    View viewLine;
    @BindView(R.id.iv_flash_comment)
    ImageView ivFlashComment;

    @BindView(R.id.iv_live_state_bg)
    ImageView liveStateImg;
    @BindView(R.id.tv_live_state)
    TextView liveStateTv;
    @BindView(R.id.stl_live)
    SlidingTabLayout tabLayout;
    @BindView(R.id.vp_live)
    ViewPager mViewPager;
    public long initTime;
    @BindView(R.id.view_appointment_mask_bg)
    View viewAppointmentMaskBg;

    /**
     * 起始页
     */
    public int startPage = 1;
    /**
     * 加载页
     */
    public int pageNum;
    @BindView(R.id.img_bg)
    ImageView imgBg;

    //播放器
    @BindView(R.id.jz_hor_video)
    DkVideoView jzHorVideo;
    @BindView(R.id.jz_vertica_video)
    DkVideoView jzVerticaVideo;

    @BindView(R.id.fram_vertica_video)
    FrameLayout framVerticaVideo;
    @BindView(R.id.fram_video)
    FrameLayout framVideo;
    @BindView(R.id.rel_tab_layout)
    RelativeLayout relTabLayout;
    @BindView(R.id.live_full_screen_loading)
    LottieAnimationView liveFullScreenLoading;
    @BindView(R.id.tv_appointment)
    TextView tvAppointment;
    @BindView(R.id.ll_appointment)
    LinearLayout llAppointment;
    @BindView(R.id.tv_full_appointment)
    TextView tvFullAppointment;
    @BindView(R.id.ll_full_appointment)
    LinearLayout llFullAppointment;
    @BindView(R.id.tv_appointment_time)
    TextView tvAppointmentTime;
    @BindView(R.id.tv_full_appointment_time)
    TextView tvFullAppointmentTime;
    @BindView(R.id.img_appointment_bg)
    ImageView imgAppointmentBg;
    @BindView(R.id.tv_full_live_state)
    TextView tvFullLiveState;
    @BindView(R.id.christmasView)
    ChristmasView christmasView;


    private List<String> mTitles = new ArrayList<>();
    private ArrayList<Fragment> mFragments = new ArrayList<>();
    private LiveRoomCommentFragment liveRoomCommentFragment;
    private LiveRoomIntroductionFragment liveRoomIntroductionFragment;

    //    private SensorManager mSensorManager;
//    private Jzvd.JZAutoFullscreenListener mSensorEventListener;
    public boolean isVerticalVideo;
    public boolean isLive;
    private String contentId;
    private String contentType;
    private BaseSwitch baseSwitch;
    private String appointmentStatus;
    private boolean hasGoods = false;
    private BaseSearchBean baseSearchBean;
    private String skuNo;
    private boolean isInit;
    private Boolean isLiving;
    private ContentServiceBusiness business;
    List<String> mShareList = new ArrayList<>();
    private MoreShareDialog moreShareDialog;
    private StandardVideoController mController;
    private BaseVodControlView vodControlView;
    private PrepareView prepareView;

    @Override
    public void onCreate() {
        setContentView(R.layout.activity_live_room);
    }

    @Override
    public void initView() {

        business = new ContentServiceBusiness(this, this);

        initTime = System.currentTimeMillis();
        liveFullScreenLoading.setVisibility(View.VISIBLE);
        liveFullScreenLoading.setAlpha(0.8f);
        liveFullScreenLoading.playAnimation();
        liveFullScreenLoading.loop(true);


        likeLottie.setImageAssetsFolder("liveimages");
        initMarginPadding();
        initPre();
        initVideoView();
        initData();
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_HARDWARE_ACCELERATED,
                WindowManager.LayoutParams.FLAG_HARDWARE_ACCELERATED);
        setStatusBar();
    }

    private void initData() {
        baseSwitch = new BaseSwitch();
        baseSwitch.replySwitch = true;
        baseSwitch.commentSwitch = true;
        baseSwitch.collectSwitch = true;
        baseSwitch.upSwitch = true;
        baseSwitch.breakingSwitch = true;
        baseSwitch.isFollowSwitch = true;
        baseSwitch.countSwitch = true;
        baseSwitch.remindSwitch = true;
        if (!EventBus.getDefault().isRegistered(this))
            EventBus.getDefault().register(this);
        liveRoomCommentFragment = LiveRoomCommentFragment.newInstance(this);
        if (nbtstat()) {
            getPresenter().queryLiveNews(1, 1, Constants.TYPE_LIVE, contentId, baseSwitch, false);
        } else {
            netErrorLayout.setVisibility(View.VISIBLE);
        }
    }

    private void initPre() {
        Intent intent = getIntent();
        if (intent != null && intent.getExtras() != null) {
            Bundle bundle = intent.getExtras();
            contentId = bundle.getString("contentCode");
            contentType = bundle.getString("contentType");
        }
    }

    private void initMarginPadding() {
        int statusBarHeight = StatusBarUtil.getStatusBarHeight(this);
        int dp16 = DensityUtils.dip2px(this, 16);
        int dp12 = DensityUtils.dip2px(this, 12);
        int dp220 = DensityUtils.dip2px(this, 220);
        linTop.setPadding(dp16, statusBarHeight, dp16, dp12);
        /**
         * 设置画面比16:9，不然会有黑边
         */
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) framVideo.getLayoutParams();
        layoutParams.width = ViewGroup.LayoutParams.MATCH_PARENT;
        int screenWidth = ScreenUtil.getScreenWidth(this);
        if (screenWidth > 0) {
            layoutParams.height = screenWidth * 9 / 16;
        } else {
            layoutParams.height = dp220;
        }
        framVideo.setLayoutParams(layoutParams);
    }

    /**
     * 拆开了，做了两个initVideoView，防止空指针
     */
    private void initVideoView() {
        jzHorVideo.setLooping(true);
        jzVerticaVideo.setLooping(true);

        /**
         * 直播這裡只能是這個TikTokRenderViewFactory.create()，因為闪评的高斯模糊也需要这里的 TextureRenderView
         * 注释了，会导致显示被裁剪
         */
//        jzHorVideo.setRenderViewFactory(TikTokRenderViewFactory.create());
//        jzVerticaVideo.setRenderViewFactory(TikTokRenderViewFactory.create());
//        jzHorVideo.setScreenScaleType(VideoView.SCREEN_SCALE_DEFAULT);
        mController = new StandardVideoController(this);
        vodControlView = new BaseVodControlView(this);

        prepareView = new PrepareView(this);
        prepareView.setClickStart();
        mController.addControlComponent(prepareView);
    }

    private void initVideoView(Boolean isLive, Boolean isVerticalVideo) {

        BaseTitleView mTitleView = new BaseTitleView(this);
        mController.addControlComponent(vodControlView);
        vodControlView.setIsLiveVertical(isLive,isVerticalVideo);
        //根据屏幕方向自动进入/退出全屏
        if (!isLive && !isVerticalVideo) {
            mController.addControlComponent(mTitleView);
            mController.addControlComponent(new GestureView(this));
        }
        ErrorView mErrorView = new ErrorView(this);
        mController.addControlComponent(mErrorView);
        CompleteView mCompleteView = new CompleteView(this);
        mController.addControlComponent(mCompleteView);
        mController.setEnableOrientation(false);

        if (!isVerticalVideo) {
            jzHorVideo.setVideoController(mController);
        } else {
            jzVerticaVideo.setVideoController(mController);
        }
    }

    @Override
    public void dealLogicAfterInits() {
        setLisnter();

    }

    /**
     * 使用海客视频的setTransparentForImageViewInFragment无效，换成海客新闻自己的，状态栏色值
     */
    protected void setStatusBar() {
        mImmersionBar.fitsSystemWindows(false)
                .statusBarColor(R.color.transparent)
                .statusBarDarkFont(false)
                .init();
    }


    @OnClick({R.id.ll_live_net_error, R.id.iv_close, R.id.tv_appointment, R.id.tv_full_appointment, R.id.tv_send_comment
            , R.id.iv_flash_comment, R.id.tv_attation, R.id.iv_share, R.id.like_lottie, R.id.lin_avatar})
    //评论编辑
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.ll_live_net_error:
                if (nbtstat()) {
                    getPresenter().queryLiveNews(1, 1, Constants.TYPE_LIVE, contentId, baseSwitch, false);
                } else {
                    netErrorLayout.setVisibility(View.VISIBLE);
                }
                break;
            case R.id.iv_close:
                finish();
                break;
            case R.id.tv_appointment:
            case R.id.tv_full_appointment:
                if (nbtstat()) {
                    if (UserData.getNowToken() == null) {
                        TransitIntent.intentLoginActivity(this, Constants.TYPE_LIVE);
                    } else {
                        getPresenter().getMessageSubrecords(contentId, contentType, "sysMsg", "R_sub_CT017", appointmentStatus);
                    }
                } else {
                    Toast.makeText(this, "无网络连接", Toast.LENGTH_SHORT).show();
                }
                break;
            case R.id.tv_send_comment:
                sendComment();
                break;
            case R.id.iv_flash_comment:
                if (UserData.getNowToken() == null) {
                    TransitIntent.intentLoginActivity(this, Constants.TYPE_LIVE);
                } else {
                    sendFlashComment();
                }
                break;
            case R.id.tv_attation:
                if (UserData.getNowToken() == null) {
                    TransitIntent.intentLoginActivity(this, Constants.TYPE_LIVE);
                } else {
                    getPresenter().attention(baseSearchBean.getMediaId(), baseSearchBean.getPgcId(), baseSearchBean.followType, baseSearchBean.getMediaType());
                }
                break;
            case R.id.iv_share:
                addShare();
                break;
            case R.id.like_lottie:
                upLive();
                break;
            case R.id.lin_avatar:
                if (baseSearchBean != null) {
                    if (StringUtil.canJumpPersonal(baseSearchBean)) {
                        TransitIntent.intentPersonalActivity(baseSearchBean.isBlack, StringUtil.setStrText(baseSearchBean.getPgcId()), StringUtil.setStrText(baseSearchBean.getMediaId()), StringUtil.setStrText(baseSearchBean.getMediaType()));
                    }
                }
                break;

        }
    }

    private void sendFlashComment() {
        if (baseSearchBean != null) {
            String cover = null;
            if (baseSearchBean.getCover() != null && !TextUtils.isEmpty(baseSearchBean.getCover().get(0))) {
                cover = baseSearchBean.getCover().get(0);
            }
            if (StringUtil.setStrText(baseSearchBean.getCommentSwitch()).equals("0")) {
                ToastUtil.showShort("当前内容不支持评论");
            } else {
                FlashDialogFragment.newInstance(LiveRoomActivity.this, cover, baseSearchBean.getId(), baseSearchBean.getFlashCommentType(), jzHorVideo, jzVerticaVideo, isVerticalVideo)
                        .setOnItemClick(new IAdapterListener() {
                            @Override
                            public void onClick(Object o, int pos) {
                                if (o instanceof FlashBean) {
                                    FlashBean flashBean = (FlashBean) o;
                                    if (flashBean != null) {
                                        liveRoomCommentFragment.sendMessage("2", StringUtil.setStrText(flashBean.getFlashCommentContent()), StringUtil.isUser(baseSearchBean) ? "1" : "0", StringUtil.setStrText(flashBean.getFlashCommentId()));
                                    }
                                }
                            }
                        })
                        .show(getSupportFragmentManager(), "shop_list");
            }

        }
    }


    private void upLive() {
        if (baseSearchBean != null) {
            LikeRequestBean likeRequestBean = LikeRequestBean.getInstance();

            likeRequestBean.setContentType(baseSearchBean.getContentType());
            likeRequestBean.setRelationId(baseSearchBean.getId());
            likeRequestBean.setRelatedMediaId(baseSearchBean.getMediaId());
            likeRequestBean.setRelatedMediaType(baseSearchBean.getMediaType());
            likeRequestBean.setRelatedPgcId(baseSearchBean.getPgcId());
            likeRequestBean.setType(1);

            likeRequestBean.setPosition(0);
            likeRequestBean.setChannel_id(baseSearchBean.getChannel());
            likeRequestBean.setChannel_name(baseSearchBean.getChannelTitle());
            likeRequestBean.setCategory(baseSearchBean.getCategory());
            likeRequestBean.setSensorType(baseSearchBean.getSensorType());
            likeRequestBean.setLikeType("icon");
            likeRequestBean.setContentTitle(baseSearchBean.getTitle());

            likeRequestBean.setMediaId(baseSearchBean.getMediaId());
            likeRequestBean.setMediaType(baseSearchBean.getMediaType());
            likeRequestBean.setPgcId(baseSearchBean.getPgcId());
            likeRequestBean.setPublishTime(Long.parseLong(baseSearchBean.getCreateTimeStamp()));
            likeRequestBean.setMediaNam(baseSearchBean.getMediaName());
            getPresenter().up(likeRequestBean);
        }

    }

    private void addShare() {
        if (baseSearchBean != null) {
            if (baseSearchBean == null) {
                return;
            }
            if (moreShareDialog == null) {
                moreShareDialog = new MoreShareDialog(this);
            }
            List<String> mShareList = new ArrayList<>();
            mShareList.add(MoreShareDialog.REPORT);
            moreShareDialog.setShareVisible(mShareList);
            moreShareDialog.setOnlyTop(false);
            moreShareDialog.setShareContent(baseSearchBean, business);
            moreShareDialog.show();
        }
    }


    public void initLiveData(BaseSearchBean baseSearchBean) {
        isVerticalVideo = StringUtil.setStrText(baseSearchBean.getScreenType()).equals("2");
        isLive = !StringUtil.setStrText(baseSearchBean.getLiveStatus()).equals("8");
        liveRoomCommentFragment.setLiveStatus(baseSearchBean.getLiveStatus());
        if (!isVerticalVideo) {
            mTitles.add("评论");
            mTitles.add("直播简介");
            mFragments.add(liveRoomCommentFragment);
            liveRoomIntroductionFragment = LiveRoomIntroductionFragment.newInstance(this);
            mFragments.add(liveRoomIntroductionFragment);
            mViewPager.setAdapter(new LivePagerAdapter(getSupportFragmentManager()));
            tabLayout.setViewPager(mViewPager);
            mViewPager.setCurrentItem(0);
            initVideoView(isLive, isVerticalVideo);
        } else {
            framVideo.setVisibility(View.GONE);
            framVerticaVideo.setVisibility(View.VISIBLE);
            relTabLayout.setVisibility(View.GONE);
            initVideoView(isLive, isVerticalVideo);
            getSupportFragmentManager().beginTransaction().add(R.id.fragment_live, liveRoomCommentFragment).commit();
        }
        if (mController != null) {
            mController.setData(baseSearchBean);
        }
    }


    private void setLisnter() {
        jzHorVideo.addOnStateChangeListener(this);
        jzVerticaVideo.addOnStateChangeListener(this);
    }

    @Override
    public void onPlayerStateChanged(int playerState) {

    }

    @Override
    public void onPlayStateChanged(int playState) {
        switch (playState) {
            case VideoView.STATE_IDLE:
                break;
            case VideoView.STATE_PREPARING:
                break;
            case VideoView.STATE_PREPARED:
                break;
            case VideoView.STATE_PLAYING:

                if (baseSearchBean != null && StringUtil.setStrText(baseSearchBean.getLiveStatus()).equals("8")) {
                    /*神策统计*/
//                    SensorsUtils.videoPlayLiveTrack(LiveRoomActivity.this, baseSearchBean, 1);
                    SensorViewWebNewsDetailEvent.getInstance().newsDetailsEvent(baseSearchBean);
                    UserData.putMyHistory(baseSearchBean);
                }
                break;
            case VideoView.STATE_PAUSED:
                break;
            case VideoView.STATE_BUFFERING:
                break;
            case VideoView.STATE_BUFFERED:
                break;
            case VideoView.STATE_PLAYBACK_COMPLETED:
                break;
            case VideoView.STATE_ERROR:
                break;
        }
    }

    private void sendComment() {
        if (UserData.getNowToken() != null) {
            if (baseSearchBean != null && StringUtil.setStrText(baseSearchBean.getCommentSwitch()).equals("0")) {
                ToastUtil.showShort("当前内容不支持评论");
            } else {
                FragmentManager manager = getSupportFragmentManager();//区分是v4的Fragment还是app包里面的
                EditTextDialogLive editTextDialog = EditTextDialogLive.getEditTextDialogInstance().initView(this, tvSendComment, "");
                editTextDialog.show(manager, "custom");
                editTextDialog.setMyOnClickListener((text) -> {
                    if (liveRoomCommentFragment != null) {
                        liveRoomCommentFragment.sendMessage("1", text, StringUtil.isUser(baseSearchBean) ? "1" : "0", null);
                    }
                });
            }

        } else {
            TransitIntent.intentLoginActivity(this, Constants.TYPE_LIVE);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if (SoftApplication.shareSuccess) {
            SoftApplication.shareSuccess = false;
            liveRoomCommentFragment.sendMessage("6", "分享", StringUtil.isUser(baseSearchBean) ? "1" : "0", null);
        }
        try {
            if (isVerticalVideo) {
                jzVerticaVideo.resume();
            } else {
                jzHorVideo.resume();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        try {
            if (isVerticalVideo) {
                jzVerticaVideo.pause();
            } else {
                jzHorVideo.pause();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setPersonCountVisible(List<BaseSearchBean> dataBean, Boolean isLiving) {
        this.isLiving = isLiving;
        if (isLiving) {
            /**
             * VISIBLE改为GONE   20221017  隐藏直播观看人数(等待再次升级的时候更改)
             */
            if (dataBean != null && dataBean.get(0) != null && dataBean.get(0).getIsOnlineCount() != 1) {
                tvPersonNum.setVisibility(View.GONE);
                tvVisible.setVisibility(View.GONE);
            } else {
                tvPersonNum.setVisibility(View.VISIBLE);
                tvVisible.setVisibility(View.VISIBLE);
            }

        } else {
            tvPersonNum.setVisibility(View.GONE);
            tvVisible.setVisibility(View.GONE);
        }
    }

    @Override
    public void setData(List<BaseSearchBean> dataBean, boolean onlyUpdate) {
        netErrorLayout.setVisibility(View.GONE);
        if (dataBean == null || dataBean.size() <= 0 || dataBean.get(0) == null) {
            Toast.makeText(this, "该直播已不存在", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        liveFullScreenLoading.setVisibility(View.GONE);
        intoTime = System.currentTimeMillis();
        playVideo(dataBean, onlyUpdate);
//        viewPersonBeautify   在线人数 20221128 张威宇鹏讨论，最终直播的列表和详情全部用这个美化后的字段，不再使用这个onlineCount
        Long playCountI = Long.valueOf(StringUtil.setIntText(dataBean.get(0).getViewPersonBeautify()));
        personNum(dataBean, playCountI);
    }

    @Override
    public void appointmentSuccess(AppointmentBean.DataBean data) {
        if (data.getStatus().equals("1")) {
            appointmentStatus = "2";
            if (isVerticalVideo) {
                tvFullAppointment.setSelected(true);
                tvFullAppointment.setText("已预约");
                ToastUtil.showShort("预约成功");

            } else {
                tvAppointment.setSelected(true);
                tvAppointment.setText("已预约");
                ToastUtil.showShort("预约成功");
            }
        } else {
            appointmentStatus = "1";
            if (isVerticalVideo) {
                tvFullAppointment.setSelected(false);
                tvFullAppointment.setText("预约");
                ToastUtil.showShort("取消预约成功");
            } else {
                tvAppointment.setSelected(false);
                tvAppointment.setText("预约");
                ToastUtil.showShort("取消预约成功");
            }
        }
        EventBus.getDefault().post(new MessageEvent(MessageEvent.LIVE_APPOINTMENT_SUCC));
    }

    @Override
    public void followSuccess(AttentionBean data) {
        tvAttation.setVisibility(View.GONE);
        ToastUtil.showShort("关注成功");
        if (liveRoomCommentFragment != null) {
            liveRoomCommentFragment.sendMessage("5", "关注", StringUtil.isUser(baseSearchBean) ? "1" : "0", null);
        }
    }

    @Override
    public void upLiveSuccess(String relatedId, int type) {
        if (liveRoomCommentFragment != null) {
            if (baseSearchBean.isUp) {
                //LiveRoomCommentFragment  addMessage 取消点赞不显示在评论列表
                liveRoomCommentFragment.sendMessage("11", "取消点赞", StringUtil.isUser(baseSearchBean) ? "1" : "0", null);  //barrageContent  点赞取消点赞内容
            } else {
                liveRoomCommentFragment.sendMessage("4", "赞了你", StringUtil.isUser(baseSearchBean) ? "1" : "0", null);
            }
        }

        if (baseSearchBean != null) {
            if (type == 1) {
                baseSearchBean.isUp = true;
                christmasView.setOnClick();
                likeLottie.playAnimation();
                tvUpNum.setVisibility(View.VISIBLE);
                rlUpNum.setVisibility(View.VISIBLE);
                baseSearchBean.setUpCount(Integer.parseInt(baseSearchBean.getUpCount()) + 1 + "");
                baseSearchBean.setUpCount(baseSearchBean.getUpCount());
                ToastUtil.showShort("点赞成功");
            } else {
                baseSearchBean.isUp = false;
                likeLottie.setProgress(0);
                tvUpNum.setVisibility(View.GONE);
                rlUpNum.setVisibility(View.GONE);
                baseSearchBean.setUpCount(Integer.parseInt(baseSearchBean.getUpCount()) - 1 + "");
                baseSearchBean.setUpCount(baseSearchBean.getUpCount());
                ToastUtil.showShort("取消点赞成功");
            }
            setUpNum(baseSearchBean.getUpCount());
        }
    }

    @Override
    public void setAdData(AdContentBean data) {

    }

    @Override
    public void setAdDataFail() {

    }


    public void setUpNum(String count) {
        tvUpNum.setText(count);
    }

    /**
     * 海客视频--LiveRoomCommentFragment类---eventMessage方法里的
     * 因为不再使用融云，所以这里没调用，留着，为融云备用
     */
    public void startLive() {
        new Handler().postDelayed(new Runnable() {
            public void run() {
                if (nbtstat()) {
                    getPresenter().queryLiveNews(1, 1, Constants.TYPE_LIVE, contentId, baseSwitch, false);
                } else {
                    netErrorLayout.setVisibility(View.VISIBLE);
                }
            }
        }, 3000);
    }

    /**
     * 直播围观人数
     */
    public void personNum(List<BaseSearchBean> dataBean, long personNum) {
        if (tvPersonNum != null) {
            tvPersonNum.setText(StringUtil.setNumChinaString(personNum + ""));
        }
        setPersonCountVisible(dataBean, isLiving);
    }

    @Override
    public void stopRefresh() {

    }

    @Override
    public void doClickRefresh() {

    }

    @Override
    public LivePresenter createPresenter() {
        return new LivePresenter();
    }

    @Override
    public LiveModel createModel() {
        return new LiveImpl();
    }


    private int playTimes;
    private long intoTime;

    private void videoEnd() {
//        if (baseSearchBean != null && StringUtil.setStrText(baseSearchBean.getLiveStatus()).equals("8")) {
//            if (!isVerticalVideo) {
//                if (jzHorVideo != null)
//                    SensorsUtils.videoEndLiveTrack(this, baseSearchBean, StringUtil.getPlayLength(jzHorVideo.currentTimeTextView.getText().toString()), playTimes);
//            } else {
//                if (jzVerticaVideo != null)
//                    SensorsUtils.videoEndLiveTrack(this, baseSearchBean, StringUtil.getPlayLength(jzVerticaVideo.currentTimeTextView.getText().toString()), playTimes);
//            }
//
//        } else {
//            SensorsUtils.exitLiveTrack(baseSearchBean, System.currentTimeMillis() - intoTime);
//        }
    }


    @Override
    public void onBackPressed() {
        if (Jzvd.backPress()) {
            return;
        }
        super.onBackPressed();
    }

    private void playVideo(List<BaseSearchBean> dataBean, boolean onlyUpdate) {
        //直播状态 3：未开始，4:直播中,5:暂停 6:已结束,8回顾 显示对应UI
        if (dataBean == null) {
            return;
        }
        BaseSearchBean baseSearchBean = null;
        if (dataBean.size() > 0) {
            baseSearchBean = dataBean.get(0);
        }
        if (baseSearchBean == null) {
            return;
        }
        this.baseSearchBean = baseSearchBean;
        if (onlyUpdate) {
            updateUpAndAttation(baseSearchBean);
        } else {
            if (!isInit) {
                initLiveData(baseSearchBean);
                liveRoomCommentFragment.joinChartRoom(baseSearchBean.getId(), baseSearchBean.getLiveNotice(), baseSearchBean.getLiveNoticeSwitch(), baseSearchBean.getCommentSwitch(), baseSearchBean.getTitle());
            }
            if (!isVerticalVideo) {
                liveRoomIntroductionFragment.setSummary(baseSearchBean.getSummary());
            }
//        liveRoomCommentFragment.joinChartRoom("12310", "147881");
            //标题超出一行才会左右滚动
            tvTitle.setText(StringUtil.setStrText(baseSearchBean.getTitle()));
            GlideUtil.loadRound(this, baseSearchBean.getMediaIcon(), ivAvatar);
            tvName.setText(StringUtil.setStrText(baseSearchBean.getMediaName()));

            if (StringUtil.setStrText(baseSearchBean.getFlashCommentType()).equals("FCT03")) {
                viewLine.setVisibility(View.GONE);
                ivFlashComment.setVisibility(View.GONE);
            } else {
                viewLine.setVisibility(View.VISIBLE);
                ivFlashComment.setVisibility(View.VISIBLE);
            }

            updateUpAndAttation(baseSearchBean);

            if (baseSearchBean.getCover() != null && !TextUtils.isEmpty(baseSearchBean.getCover().get(0))) {
                String cover = baseSearchBean.getCover().get(0);
                Glide.with(this)
                        .load(cover)
                        .apply(RequestOptions.bitmapTransform(new BlurTransformation(25, 15)))
                        .into(imgBg);
            }

//        String playUrl = baseSearchBean.getLive().get(0).getUrl();

            String palyUrl = null;
            int liveStatus = 0;
            if (!TextUtils.isEmpty(baseSearchBean.getLiveStatus())) {
                liveStatus = Integer.valueOf(baseSearchBean.getLiveStatus());
            }
            if (isInit) {
                liveStatus = 4;
                isLiving = true;
            }
            if (liveStatus == 8) {
                if (baseSearchBean.getVideo() != null && baseSearchBean.getVideo().size() > 0 && baseSearchBean.getVideo().get(0) != null && baseSearchBean.getVideo().get(0).getUrl() != null)
                    palyUrl = baseSearchBean.getVideo().get(0).getUrl();
                tvVideo.setVisibility(View.VISIBLE);
            } else {
                if (baseSearchBean.getLive() != null && baseSearchBean.getLive().size() > 0 && baseSearchBean.getLive().get(0) != null && baseSearchBean.getLive().get(0).getUrl() != null)
                    palyUrl = baseSearchBean.getLive().get(0).getUrl();
                tvVideo.setVisibility(View.GONE);
            }

            if (liveStatus == 4) {
                isLiving = true;
            } else {
                isLiving = false;
            }
//            palyUrl="http://test.mk.haiwainet.cn/video/2020/5/29/c948da13-c611-4e02-a3d2-057ffc871774.mp4";  竖屏直播地址
//            palyUrl="https://play-sh.quklive.com/live/1729579197128210.m3u8";
            if (palyUrl != null) {
                if (isVerticalVideo) {
                    jzVerticaVideo.setVisibility(View.VISIBLE);
                    jzVerticaVideo.setUrl(palyUrl);
                } else {
                    jzHorVideo.setVisibility(View.VISIBLE);
                    jzHorVideo.setUrl(palyUrl);
                }
//                jzHorVideo.setUrl("http://test.mk.haiwainet.cn/video/2022/12/28/a83f9aeb39b4b707ac6b77321c34ee25.mp4");
                loadLiveState(liveStatus);

//                if (!StringUtil.setStrText(baseSearchBean.getLiveStatus()).equals("8")) {
//                    SensorsUtils.joinLiveTrack(baseSearchBean);
//                }
            }
        }

    }

    private void updateUpAndAttation(BaseSearchBean baseSearchBean) {
        if (StringUtil.isOriginUnInderfy(baseSearchBean)) {
            tvAttation.setVisibility(View.GONE);
        } else {
            if (!TextUtils.isEmpty(baseSearchBean.getFollowType())) {
                tvAttation.setVisibility(("0".equals(baseSearchBean.getFollowType()) || "3".equals(baseSearchBean.getFollowType())) ? View.VISIBLE : View.GONE);
            } else {
                tvAttation.setVisibility(View.VISIBLE);
            }
        }


        if (baseSearchBean.isUp) {
            likeLottie.setProgress(1);
            tvUpNum.setVisibility(View.VISIBLE);
            rlUpNum.setVisibility(View.VISIBLE);
        } else {
            likeLottie.setProgress(0);
            tvUpNum.setVisibility(View.GONE);
            rlUpNum.setVisibility(View.GONE);
        }

        if (baseSearchBean.getUpSwitch() != null && baseSearchBean.getUpSwitch().equals("0")) {
            likeLottie.setVisibility(View.INVISIBLE);
            rlUpNum.setVisibility(View.GONE);
        }
        tvUpNum.setText(baseSearchBean.getUpCount() == null ? "0" : baseSearchBean.getUpCount() + "");
    }

    public void setLiveState(int status) {
        loadLiveState(status);
        Jzvd.goOnPlayOnPause();
        isPlay = false;
    }

    private boolean isPlay;

    /**
     * 1:待审核 2:未通过 3:未开始（审核通过）4:直播中 5:暂停中 6:已结束 7:删除 8:回放中
     */
    private void loadLiveState(int liveStatus) {
        isInit = true;
        switch (liveStatus) {
            case 3:
                Boolean isRemind = baseSearchBean.getIsRemind();
                if (isVerticalVideo) {
                    jzVerticaVideo.setVisibility(View.GONE);
                    if (baseSearchBean.getCover() != null && !TextUtils.isEmpty(baseSearchBean.getCover().get(0))) {
                        String cover = baseSearchBean.getCover().get(0);
                        Glide.with(this)
                                .load(cover)
                                .apply(RequestOptions.bitmapTransform(new BlurTransformation(10, 4)))
                                .into(imgBg);
                    }
                    tvFullAppointmentTime.setText(String.format("开播时间: %1$s", DateUtil.getLiveStartTime(Long.parseLong(StringUtil.setIntText(baseSearchBean.getBeginTimeStamp())))));
                    llFullAppointment.setVisibility(View.VISIBLE);
                    if (isRemind) {
                        if (UserData.getNowToken() != null) {
                            appointmentStatus = "2";
                            tvFullAppointment.setSelected(true);
                            tvFullAppointment.setText("已预约");
                        }

                    } else {
                        appointmentStatus = "1";
                    }
                } else {
                    if (baseSearchBean.getCover() != null && !TextUtils.isEmpty(baseSearchBean.getCover().get(0))) {
                        String cover = baseSearchBean.getCover().get(0);
                        Glide.with(this)
                                .load(cover)
                                .apply(RequestOptions.bitmapTransform(new BlurTransformation(10, 4)))
                                .into(imgAppointmentBg);
                    }
                    viewAppointmentMaskBg.setVisibility(View.VISIBLE);
                    tvAppointmentTime.setText(String.format("开播时间: %1$s", DateUtil.getLiveStartTime(Long.parseLong(StringUtil.setIntText(baseSearchBean.getBeginTimeStamp())))));
                    llAppointment.setVisibility(View.VISIBLE);
                    jzHorVideo.setVisibility(View.GONE);
                    if (isRemind) {
                        appointmentStatus = "2";
                        tvAppointment.setSelected(true);
                        tvAppointment.setText("已预约");
                    } else {
                        appointmentStatus = "1";
                    }
                }
                vodControlView.fullScreenClicked(false);
                jzHorVideo.pause();
                break;
            case 4:
                liveStateImg.setVisibility(View.GONE);
                liveStateTv.setVisibility(View.GONE);

                if (baseSearchBean != null && baseSearchBean.getCover() != null && baseSearchBean.getCover().size() > 0 && baseSearchBean.getCover().get(0) != null) {
                    if (isVerticalVideo) {
                        //控制底部播放进度条是否显示
                        if (isInit) {
                            llFullAppointment.setVisibility(View.GONE);
                            jzVerticaVideo.setVisibility(View.VISIBLE);
                        }
                        if (!TextUtils.isEmpty(baseSearchBean.getCover().get(0))) {
                            String cover = baseSearchBean.getCover().get(0);
                            prepareView.setCover(cover);
                        }
                        vodControlView.fullScreenClicked(true);
                    } else {
                        if (isInit) {
                            imgAppointmentBg.setVisibility(View.GONE);
                            viewAppointmentMaskBg.setVisibility(View.GONE);
                            llAppointment.setVisibility(View.GONE);
                            jzHorVideo.setVisibility(View.VISIBLE);
                        }
                        if (!TextUtils.isEmpty(baseSearchBean.getCover().get(0))) {
                            String cover = baseSearchBean.getCover().get(0);
                            prepareView.setCover(cover);
                        }
                        vodControlView.fullScreenClicked(true);
                    }
                    if (!isPlay) {
                        if (isVerticalVideo) {
                            jzVerticaVideo.start();
                        } else {
                            jzHorVideo.start();
                        }
                        isPlay = true;
                    }
                }
                break;
            case 5:
                liveStateImg.setVisibility(View.VISIBLE);
                if (isVerticalVideo) {
                    tvFullLiveState.setVisibility(View.VISIBLE);
                    tvFullLiveState.setText("休息一会儿，马上回来");
                    jzVerticaVideo.setVisibility(View.GONE);
                    if (baseSearchBean.getCover() != null && !TextUtils.isEmpty(baseSearchBean.getCover().get(0))) {
                        String cover = baseSearchBean.getCover().get(0);
                        Glide.with(this)
                                .load(cover)
                                .apply(RequestOptions.bitmapTransform(new BlurTransformation(10, 4)))
                                .into(imgBg);
                    }
                } else {
                    liveStateTv.setVisibility(View.VISIBLE);
                    liveStateTv.setText("休息一会儿，马上回来");
                    if (baseSearchBean.getCover() != null && !TextUtils.isEmpty(baseSearchBean.getCover().get(0))) {
                        String cover = baseSearchBean.getCover().get(0);
                        Glide.with(this)
                                .load(cover)
                                .apply(RequestOptions.bitmapTransform(new BlurTransformation(10, 4)))
                                .into(imgAppointmentBg);
                    }
                    viewAppointmentMaskBg.setVisibility(View.VISIBLE);
                    jzHorVideo.setVisibility(View.GONE);
                }
                vodControlView.fullScreenClicked(false);
                jzHorVideo.pause();
                break;
            case 6:
                liveStateImg.setVisibility(View.VISIBLE);
                if (isVerticalVideo) {
                    tvFullLiveState.setVisibility(View.VISIBLE);
                    tvFullLiveState.setText("很遗憾，该直播已结束");
                    jzVerticaVideo.setVisibility(View.GONE);
                    if (baseSearchBean.getCover() != null && !TextUtils.isEmpty(baseSearchBean.getCover().get(0))) {
                        String cover = baseSearchBean.getCover().get(0);
                        Glide.with(this)
                                .load(cover)
                                .apply(RequestOptions.bitmapTransform(new BlurTransformation(10, 4)))
                                .into(imgBg);
                    }
                } else {
                    liveStateTv.setVisibility(View.VISIBLE);
                    liveStateTv.setText("很遗憾，该直播已结束");
                    if (baseSearchBean.getCover() != null && !TextUtils.isEmpty(baseSearchBean.getCover().get(0))) {
                        String cover = baseSearchBean.getCover().get(0);
                        Glide.with(this)
                                .load(cover)
                                .apply(RequestOptions.bitmapTransform(new BlurTransformation(10, 4)))
                                .into(imgAppointmentBg);
                    }
                    viewAppointmentMaskBg.setVisibility(View.VISIBLE);
                    jzHorVideo.setVisibility(View.GONE);
                }
                vodControlView.fullScreenClicked(false);
                jzHorVideo.pause();
                break;
            case 8:
                vodControlView.fullScreenClicked(true);
                if (!isPlay) {
                    if (isVerticalVideo) {
                        jzVerticaVideo.start();
                    } else {
                        jzHorVideo.start();
                    }
                    isPlay = true;
                }
                break;
        }
    }


    private class LivePagerAdapter extends FragmentPagerAdapter {
        public LivePagerAdapter(FragmentManager fm) {
            super(fm);
        }

        @Override
        public int getCount() {
            return mFragments.size();
        }

        @Override
        public CharSequence getPageTitle(int position) {
            return mTitles.get(position);
        }

        @Override
        public Fragment getItem(int position) {
            return mFragments.get(position);
        }
    }


    /**
     * 刷新登录信息
     */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessage(MessageEvent event) {
        if (event != null) {
            if (event.getCode() == MessageEvent.LOGIN_SUCC_ || event.getCode() == MessageEvent.LOGIN_LOGOUT) {
                getPresenter().queryLiveNews(1, 1, Constants.TYPE_LIVE, contentId, baseSwitch, true);
            }
        }
    }

    @Override
    public void onDestroy() {
        videoEnd();
        try {
            Jzvd.releaseAllVideos();
        } catch (Exception e) {
            e.printStackTrace();
        }
        EventBus.getDefault().unregister(this);
        super.onDestroy();
        christmasView.ondestroy();
        if (jzHorVideo != null) {
            jzHorVideo = null;
        }
        if (jzVerticaVideo != null) {
            jzVerticaVideo = null;
        }
    }


}
