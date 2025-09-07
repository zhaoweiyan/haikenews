package com.lcworld.haiwainet.ui.home.activity;

import android.view.View;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.ViewPager;

import com.airbnb.lottie.LottieAnimationView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.bean.LikeRequestBean;
import com.lcworld.haiwainet.framework.bean.SensorsShareBean;
import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.ScreenUtil;
//import com.lcworld.haiwainet.framework.util.SensorsUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.framework.widget.dialog.VideoCommentPop;
import com.lcworld.haiwainet.framework.widget.share.MoreShareDialog;
import com.lcworld.haiwainet.framework.widget.video.AudioSpeedPopW;
import com.lcworld.haiwainet.framework.widget.video.SmallVideoDetailsPopWindow;
import com.lcworld.haiwainet.ui.home.adapter.PagerVideo2Adapter;
import com.lcworld.haiwainet.ui.home.bean.NewsFlashBean;
import com.lcworld.haiwainet.ui.home.busines.SensorViewWebNewsDetailEvent;
import com.lcworld.haiwainet.ui.home.manager.IOnClickTikTokCallBack;
import com.lcworld.haiwainet.ui.home.manager.PagerLayoutManager;
import com.lcworld.haiwainet.ui.home.manager.TikTokVideoView;
import com.lcworld.haiwainet.ui.home.manager.TikTokView;
import com.lcworld.haiwainet.ui.home.manager.TimeListManager;
import com.lcworld.haiwainet.ui.home.manager.VerticalViewPager;
import com.lcworld.haiwainet.ui.home.manager.cache.PreloadManager;
import com.lcworld.haiwainet.ui.home.manager.controller.StandardVideoController;
import com.lcworld.haiwainet.ui.home.manager.controller.component.CompleteView;
import com.lcworld.haiwainet.ui.home.manager.controller.component.ErrorView;
import com.lcworld.haiwainet.ui.home.manager.controller.component.GestureView;
import com.lcworld.haiwainet.ui.home.manager.controller.component.TitleView;
import com.lcworld.haiwainet.ui.home.manager.controller.component.VodControlView;
import com.lcworld.haiwainet.ui.home.manager.rander.TikTokRenderViewFactory;
import com.lcworld.haiwainet.ui.home.model.NewsDetailModel;
import com.lcworld.haiwainet.ui.home.modelimpl.NewsDetailImpl;
import com.lcworld.haiwainet.ui.home.presenter.NewsDetailPresenter;
import com.lcworld.haiwainet.ui.home.view.NewsDetailView;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.nearby.listener.LikeListener;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.inteface.AttentionListener;
import com.lcworld.haiwainet.ui.video.inteface.ISelectHuatiListner;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import xyz.doikki.videoplayer.player.BaseVideoView;
import xyz.doikki.videoplayer.player.VideoView;
import xyz.doikki.videoplayer.util.L;

/**
 * 厉害了，竟然平移动画基本完成了
 */
@Route(path = ConstantUtils.ACTIVITY_VIDEODETAILSACTIVITY)
public class VideoDetailActivity extends BaseActivity<NewsDetailModel, NewsDetailView, NewsDetailPresenter> implements NewsDetailView, IOnClickTikTokCallBack, AttentionListener, BaseVideoView.OnStateChangeListener {

    @BindView(R.id.vertical_viewpager)
    VerticalViewPager mVerticalViewpager;
    @BindView(R.id.swipeup_lottie)
    LottieAnimationView swipeupLottie;
    @BindView(R.id.rl_lottie)
    RelativeLayout rlLottie;
    private List<BaseSearchBean> videoBeanList = new ArrayList<>();
    /**
     * 当前选中位置
     */
    private int mCurrentPosition;

    /**
     * 预加载位置, 默认离底部还有3条数据时请求下一页视频列表
     */
    private static final int DEFAULT_PRELOAD_NUMBER = 3;
    /**
     * 判断是否处于加载数据的状态中
     */
    private boolean isLoadingData;
    /**
     * 数据是否到达最后一页
     */
    private boolean isEnd;
    public static final String VIDEO_CONTENTCODE = "video_contentcode";
    public static final String VIDEO_CONTENTTYPE = "video_contenttype";
    private PagerVideo2Adapter mPagerVideo2Adapter;
    private PagerLayoutManager pagerLayoutManager;
    private String contentCode, contentType;
    private int currentPage = 0, size = 10;
    private TikTokVideoView mVideoView;

    private StandardVideoController mController;

    protected ErrorView mErrorView;
    protected CompleteView mCompleteView;
    private PreloadManager mPreloadManager;
    private TitleView mTitleView;
    private MoreShareDialog moreShareDialog;
    private ContentServiceBusiness business;
    private VodControlView vodControlView;
    private SmallVideoDetailsPopWindow smallVideoDetailsPop;
    //    private PagerVideoAdapter adapter;
    private AudioSpeedPopW audioSpeedPop;
    private boolean isVideoPlay;
    private boolean isFirst;
    private List<NewsFlashBean> flashBeans;
    private TimeListManager timeListManager;
    private VideoCommentPop videoCommentPop;
    private TikTokView tikTokView;

    public void onCreate() {
        setContentView(R.layout.act_video_details);
        ButterKnife.bind(this);
        showMusicControl();
    }

    @Override
    public void dealLogicAfterInits() {
        mImmersionBar.fitsSystemWindows(false).statusBarColor(R.color.transparent)
                .statusBarDarkFont(false).init();
    }


    @Override
    public void initView() {
        contentCode = getIntent().getStringExtra(VIDEO_CONTENTCODE);
        contentType = getIntent().getStringExtra(VIDEO_CONTENTTYPE);
        business = new ContentServiceBusiness(this, this);
        isFirst = true;
        initVideoView();
        initViewPager();
        mPreloadManager = PreloadManager.getInstance(this);
        loadMore();

        initLottie();

    }

    private void initLottie() {
        if (SharedPrefHelper.getInstance(this).getFirstInVideoSwipe()) {
            rlLottie.setVisibility(View.VISIBLE);
            swipeupLottie.playAnimation();
            swipeupLottie.loop(true);
        } else {
            rlLottie.setVisibility(View.GONE);
        }
    }


    private void initVideoView() {
        mVideoView = new TikTokVideoView(this);
        mVideoView.setLooping(true);
        mVideoView.addOnStateChangeListener(this);
        //以下只能二选一，看你的需求
        mVideoView.setRenderViewFactory(TikTokRenderViewFactory.create());
//        mVideoView.setScreenScaleType(VideoView.SCREEN_SCALE_CENTER_CROP);

//        mController = new TikTokController(this);

        mController = new StandardVideoController(this);
        //根据屏幕方向自动进入/退出全屏
//        mErrorView = new ErrorView(this);
//        mController.addControlComponent(mErrorView);
        mCompleteView = new CompleteView(this);
        mController.addControlComponent(mCompleteView);
        mTitleView = new TitleView(this);
        mController.addControlComponent(mTitleView);
        vodControlView = new VodControlView(this);
        mController.addControlComponent(vodControlView);
        mController.addControlComponent(new GestureView(this));
        mController.setEnableOrientation(false);

        mVideoView.setVideoController(mController);
    }


    private void initViewPager() {

        mPagerVideo2Adapter = new PagerVideo2Adapter(videoBeanList, business,this);
        mPagerVideo2Adapter.setOnMoreShareLisnter(this);
        mPagerVideo2Adapter.setAttentionListner(this);

        mVerticalViewpager.setOffscreenPageLimit(4);
        mVerticalViewpager.setAdapter(mPagerVideo2Adapter);
        mVerticalViewpager.setOverScrollMode(View.OVER_SCROLL_NEVER);
        mVerticalViewpager.setOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() {

            private int mCurItem;

            /**
             * VerticalViewPager是否反向滑动
             */
            private boolean mIsReverseScroll;

            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                super.onPageScrolled(position, positionOffset, positionOffsetPixels);
                if (positionOffset > 0.1 && SharedPrefHelper.getInstance(VideoDetailActivity.this).getFirstInVideoSwipe()) {
                    swipeupLottie.cancelAnimation();
                    rlLottie.setVisibility(View.GONE);
                    SharedPrefHelper.getInstance(VideoDetailActivity.this).saveFirstInVideoSwipe();
                }

                if (!isVideoPlay) {
                    int count = mVerticalViewpager.getChildCount();
                    for (int i = 0; i < count; i++) {
                        View itemView = mVerticalViewpager.getChildAt(i);
                        PagerVideo2Adapter.ViewHolder viewHolder = (PagerVideo2Adapter.ViewHolder) itemView.getTag();
//                        if (viewHolder.mPosition == position) {
                        if (positionOffset == 0) {
                            viewHolder.mTikTokView.setAlphaValue(1.0f);
                        } else {
                            viewHolder.mTikTokView.setAlphaValue(0.3f);
                        }
//                        }
                    }
                }

                if (position == mCurItem) {
                    return;
                }
                mIsReverseScroll = position < mCurItem;

            }

            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                LogUtils.d("  position=onPageSelected=" + position);
                if (position == mCurrentPosition) return;
                int itemCount = mPagerVideo2Adapter.getCount();
                if (itemCount - position < DEFAULT_PRELOAD_NUMBER && !isLoadingData && !isEnd) {
                    // 正在加载中, 防止网络太慢或其他情况造成重复请求列表
                    isLoadingData = true;
                    loadMore();
                }
                if (itemCount == position + 1 && isEnd) {
                    ToastUtil.showToast(VideoDetailActivity.this, R.string.play_last_video);
                }
                startPlay(position);
            }

            @Override
            public void onPageScrollStateChanged(int state) {
                super.onPageScrollStateChanged(state);
                if (state == VerticalViewPager.SCROLL_STATE_DRAGGING) {
                    mCurItem = mVerticalViewpager.getCurrentItem();
                }

                if (state == VerticalViewPager.SCROLL_STATE_IDLE) {
                    isVideoPlay = false;
                    isFirst = false;
                    mPreloadManager.resumePreload(mCurrentPosition, mIsReverseScroll);
                } else {
                    mPreloadManager.pausePreload(mCurrentPosition, mIsReverseScroll);
                }
            }
        });
    }

    public void loadMore() {
        currentPage++;
        if (presenter != null) {
            presenter.recommendVideoList(currentPage, size, contentCode, contentType);
        }

    }

    @Override
    public void setVideoDetails(List<BaseSearchBean> baseSearchBeanList) {

        if (baseSearchBeanList != null && baseSearchBeanList.size() > 0) {
            if (currentPage == 1) {
                this.videoBeanList.clear();
                this.videoBeanList.addAll(baseSearchBeanList);
            } else {
                int startPosition = this.videoBeanList.size();
                this.videoBeanList.addAll(baseSearchBeanList);
            }
            mPagerVideo2Adapter.notifyDataSetChanged();
            if (currentPage == 1) {
                startPlay(0);
            }
            if ((currentPage == 1 && baseSearchBeanList.size() < 11) || (baseSearchBeanList.size() < 10)) {
                isEnd = true;
            } else {
                isEnd = false;
            }
        } else {
            isEnd = true;
            Toast.makeText(this, "暂无数据", Toast.LENGTH_SHORT).show();
        }
        isLoadingData = false;
        /**
         * 将倒计时放入管理类
         */
        timeListManager = new TimeListManager();
        timeListManager.clearBean();
        timeListManager.addTimeBeans(videoBeanList);
    }

    @Override
    public void setVideoDetailsFail() {

    }

    @Override
    public NewsDetailPresenter createPresenter() {
        return new NewsDetailPresenter();
    }

    @Override
    public NewsDetailModel createModel() {
        return new NewsDetailImpl();
    }


    private void startPlay(int position) {
        int count = mVerticalViewpager.getChildCount();
        for (int i = 0; i < count; i++) {
            View itemView = mVerticalViewpager.getChildAt(i);
            PagerVideo2Adapter.ViewHolder viewHolder = (PagerVideo2Adapter.ViewHolder) itemView.getTag();
            if (viewHolder.mPosition == position) {
                mVideoView.release();
                StringUtil.removeViewFormParent(mVideoView);
                BaseSearchBean item = videoBeanList.get(position);

                if (vodControlView != null && viewHolder.seekBar2 != null) {
                    vodControlView.setSeekBar(viewHolder.seekBar2);
                }
                audioSpeedPop = null;
                flashBeans = null;

                viewHolder.mTikTokView.setAlphaValue(1.0f);
                /**
                 * rtmp://ns8.indexforce.com/home/mystream  美国的rtmp直播地址，可用
                 * 需要用到ExoVideoView
                 */
                String playUrl = mPreloadManager.getPlayUrl(StringUtil.getVideoUrl(item));
//                 playUrl ="rtmp://ns8.indexforce.com/home/mystream";
//                 playUrl ="http://playertest.longtailvideo.com/adaptive/bipbop/gear4/prog_index.m3u8";
                mVideoView.setUrl(playUrl);
                if (mTitleView != null) {
                    mTitleView.setData(item, position, business);
                    mTitleView.setAttentionListner(this);
                    mTitleView.setOnMoreShareLisnter(this);
                }


                //请点进去看isDissociate的解释
                mController.addControlComponent(viewHolder.mTikTokView, true);
                if (mVideoView != null) {
                    mVideoView.setIs16V9(StringUtil.is16VS9(item));
                    viewHolder.mPlayerContainer.addView(mVideoView, 0);
                    mVideoView.start();
                }

                if (!isFirst) {
                    isVideoPlay = true;
                }

                mPagerVideo2Adapter.startDownTime(item, viewHolder);
                vodControlView.startDownTime(item, viewHolder);
                mCurrentPosition = position;
                /**
                 * 纯粹为了评论弹窗弹出时顶部隐藏而做的全局，实在不可取
                 */
                tikTokView = viewHolder.mTikTokView;
                break;
            }
        }
    }


    @Override
    public void shareMoreClick(@NonNull Object obj, int position) {
        if (obj != null && obj instanceof BaseSearchBean) {
            BaseSearchBean searchBean = (BaseSearchBean) obj;
            showShareDialog(searchBean, position);
        }
    }


    private void showShareDialog(BaseSearchBean searchBean, int position) {
        if (searchBean == null) {
            return;
        }

        if (moreShareDialog == null) {
            moreShareDialog = new MoreShareDialog(this);
        }
        List<String> mShareList = new ArrayList<>();
        mShareList.add(MoreShareDialog.HAIBAO);
        mShareList.add(MoreShareDialog.AUDIO);
        mShareList.add(MoreShareDialog.SPEED);
        mShareList.add(MoreShareDialog.COLLECT);
        mShareList.add(MoreShareDialog.COMMENT);
        if (!(searchBean.getUpSwitch() != null && searchBean.getUpSwitch().equals("0"))) {
            mShareList.add(MoreShareDialog.LIKE);
        }

        if (StringUtil.isUser(searchBean)) {
            mShareList.add(MoreShareDialog.DELETE);
        } else {
            mShareList.add(MoreShareDialog.REPORT);
        }

        moreShareDialog.setShareVisible(mShareList);
        moreShareDialog.setOnlyTop(false);
        moreShareDialog.setShareClickListener(new MoreShareDialog.ShareClickListener() {
            @Override
            public void shareClick(String shareWay) {
                switch (shareWay) {
                    case MoreShareDialog.COLLECT:
                        collectClick(searchBean, position);
                        break;
                    case MoreShareDialog.COMMENT:
                        commentClick(searchBean, position);
                        break;
                    case MoreShareDialog.LIKE:
                        if (AppUtils.isFastClickNoToast()) {
                            likeClick(searchBean, position);
                        }
                        break;
                    case MoreShareDialog.AUDIO:
                        audioArouter(position);
                        break;
                    case MoreShareDialog.SPEED:
                        audioSpeedPopWind();
                        break;
                }
            }
        });
        moreShareDialog.setShareContent(searchBean, business);
        moreShareDialog.show();
    }


    @Override
    public void collectClick(@NonNull Object obj, int position) {
        if (obj != null && obj instanceof BaseSearchBean) {
            collect((BaseSearchBean) obj, position);
        }
    }

    @Override
    public void likeClick(@NonNull Object obj, int position) {
        if (obj != null && obj instanceof BaseSearchBean) {
            like((BaseSearchBean) obj, position);
        }
    }

    @Override
    public void commentClick(@NonNull Object obj, int position) {
        if (obj != null && obj instanceof BaseSearchBean) {
            sendCommend((BaseSearchBean) obj, position);
        }
    }


    @Override
    public void audioClick(@NonNull Object obj, int position) {
        if (obj != null && obj instanceof BaseSearchBean) {
            audioArouter(position);
        }
    }


    @Override
    public void titleClick(@NonNull Object obj, int position) {
        if (obj != null && obj instanceof BaseSearchBean) {
            showSmallVideoDetails((BaseSearchBean) obj, position);
        }
    }

    private void audioSpeedPopWind() {

        if (audioSpeedPop == null) {
            audioSpeedPop = new AudioSpeedPopW(this);
        }
        audioSpeedPop.show(mVerticalViewpager);
        audioSpeedPop.setSpeedChangeListener(new AudioSpeedPopW.SpeedChangeListener() {
            @Override
            public void speedChange(float speed) {
                changeSpeed(speed);
            }
        });
    }

    private void changeSpeed(float speed) {
        if (mVideoView != null) {
            mVideoView.setSpeed(speed);
            Toast.makeText(this, "正在以" + speed + "X倍速播放", Toast.LENGTH_SHORT).show();
        }
    }

    private void audioArouter(int position) {
        int pageNumber = getCurrentPage(position);
        if (videoBeanList == null || videoBeanList.size() <= 0) return;
        int startIndex = 0;
        if (pageNumber > 1) {
            startIndex = pageNumber == 2 ? 11 : 11 + (pageNumber - 2) * 10;
        }
        int endIndex = startIndex + (pageNumber == 1 ? 11 : 10);
        if (endIndex > videoBeanList.size()) {
            endIndex = videoBeanList.size();
        }
        List<BaseSearchBean> sqliteBean = new ArrayList<>(videoBeanList.subList(startIndex, endIndex));
        if (sqliteBean != null && sqliteBean.size() > 0) {
            if (pageNumber <= 1) {
                TransitIntent.intentAudioDetailsActivity((Serializable) sqliteBean, position);
            } else {
                TransitIntent.intentAudioDetailsActivity((Serializable) sqliteBean, (position - 1) % 10);
            }
            finish();
        }
    }

    private int getCurrentPage(int position) {
        if (position <= 10) {
            return 1;
        } else {
            return 2 + (position - 11) / 10;
        }
    }

    /**
     * 收藏
     */
    private void collect(BaseSearchBean searchBean, int position) {
        if (searchBean == null) {
            return;
        }
        business.collect(StringUtil.setStrText(searchBean.getId()), searchBean.getContentType(), searchBean.isCollect ? 0 : 1,
                type -> {
                    searchBean.isCollect = type != 0;
//                    SensorsShareBean shareBean = SensorsUtils.getFavoriteBean(String.valueOf(type), Long.parseLong(searchBean.getCreateTimeStamp()), searchBean.getId(), searchBean.getTitle(), searchBean.getContentType(), searchBean.getChannel(), searchBean.getChannelTitle(), searchBean.getCategory(), searchBean.getMediaId(), searchBean.getPgcId(), searchBean.getMediaType(), searchBean.getMediaName());
//                    SensorsUtils.favorite(shareBean);

                    setItemData(searchBean, position);

                }, searchBean.getMediaId(), searchBean.getMediaType(), searchBean.getPgcId());
    }

    private void like(BaseSearchBean searchBean, int position) {
        if (searchBean == null || searchBean.getUp() == null) {
            return;
        }

        LikeRequestBean likeOrCommentBean = LikeRequestBean.getInstance(searchBean, position);
        business.like(likeOrCommentBean,
                (LikeListener) (type, position1) -> {
                    searchBean.isUp = type != 0;
                    if (type == 1) {
                        searchBean.setUpCount(Integer.parseInt(searchBean.getUpCount()) + 1 + "");
                    } else {
                        searchBean.setUpCount(Integer.parseInt(searchBean.getUpCount()) - 1 + "");
                    }


                    if (!StringUtil.isNotNull(searchBean.getUpCount()) || (StringUtil.isNotNull(searchBean.getUpCount()) && Integer.parseInt(searchBean.getUpCount()) < 1)) {
                        searchBean.setUpCount("0");
                    }

                    setItemData(searchBean, position1);

                });
    }

    /**
     * 详情没有更换为bottomSheetDialog,是因为对需求说是评论列表和文章详情都不需要拖拽了
     *
     * @param bean
     * @param position
     */
    private void showSmallVideoDetails(BaseSearchBean bean, int position) {
        if (smallVideoDetailsPop == null) {
            smallVideoDetailsPop = new SmallVideoDetailsPopWindow(this);
        }
        smallVideoDetailsPop.setHeight(ScreenUtil.getScreenHeightUse(this) - AppUtils.getScreenWidth(this) * 9 / 16 );
        smallVideoDetailsPop.setBussniss(business);
        smallVideoDetailsPop.setData(bean, position);
        smallVideoDetailsPop.show(mVerticalViewpager, 1.0f);
        smallVideoDetailsPop.setAttentionListner(new AttentionListener() {
            @Override
            public void attention(int position, String type) {
                bean.setFollowType(type);
                setItemData(bean, position);
            }
        });
        smallVideoDetailsPop.setOnSelectHuati(new ISelectHuatiListner() {
            @Override
            public void onSelectHuati(@Nullable Object obj) {
                if (obj != null) {
                    switch (obj.getClass().getSimpleName()) {
                        case "BaseSearchBean":
                            setItemData((BaseSearchBean) obj, position);
                            break;
                        case "Integer":
                            if (smallVideoDetailsPop != null) {
                                smallVideoDetailsPop.dismiss();
                            }
                            shareMoreClick(bean, position);
                            break;
                    }
                }
            }

            @Override
            public void onSlide(@Nullable Float slideOffset) {
//                    if (mVideoView != null) ((TikTokVideoView) mVideoView).scrollTop(slideOffset);
            }
        });

        smallVideoDetailsPop.setOnDismissListener(new PopupWindow.OnDismissListener() {
            @Override
            public void onDismiss() {
                setTikTokViewIsVisible(true);
                if (mVideoView != null) ((TikTokVideoView) mVideoView).scrollCenter();
            }
        });
        if (mVideoView != null) ((TikTokVideoView) mVideoView).scrollTop(0f);
        setTikTokViewIsVisible(false);
        getFlashBeans(bean, null, smallVideoDetailsPop);
    }

    private void sendCommend(BaseSearchBean baseSearchBean, int position) {
        if (baseSearchBean != null && StringUtil.setStrText(baseSearchBean.getCommentSwitch()).equals("0")) {
            ToastUtil.showShort("当前内容不支持评论");
            return;
        }
        if (baseSearchBean != null && business != null) {
            videoCommentPop = new VideoCommentPop(this, business, baseSearchBean, position);
            videoCommentPop.setHeight(ScreenUtil.getScreenHeightUse(this) - AppUtils.getScreenWidth(this) * 9 / 16);
            videoCommentPop.show(mVerticalViewpager);
            videoCommentPop.setOnSelectHuati(new ISelectHuatiListner() {
                @Override
                public void onSelectHuati(@Nullable Object obj) {
                    if (obj != null) {
                        switch (obj.getClass().getSimpleName()) {
                            case "BaseSearchBean":
                                setItemData((BaseSearchBean) obj, position);
                                break;
                            case "Integer":
                                if (videoCommentPop != null) {
                                    videoCommentPop.dismiss();
                                }
                                shareMoreClick(baseSearchBean, position);
                                break;
                        }
                    }
                }

                @Override
                public void onSlide(@Nullable Float slideOffset) {
//                        if (mVideoView != null) ((TikTokVideoView) mVideoView).scrollTop(slideOffset);
                }
            });
            videoCommentPop.setOnDismissListener(new PopupWindow.OnDismissListener() {
                @Override
                public void onDismiss() {
                    if (mVideoView != null) ((TikTokVideoView) mVideoView).scrollCenter();
                    setTikTokViewIsVisible(true);
                }
            });
            if (mVideoView != null) ((TikTokVideoView) mVideoView).scrollTop(0f);
            setTikTokViewIsVisible(false);
            getFlashBeans(baseSearchBean, videoCommentPop, null);
        }

    }

    private void setTikTokViewIsVisible(boolean tikTokViewIsVisible) {
        if (tikTokView != null) {
            tikTokView.mTitleContainer.setVisibility(tikTokViewIsVisible ? View.VISIBLE : View.GONE);
        }
    }

    /**
     * 取消flashBeans非空的直接显示，一个是300ms显示会出现视觉卡顿，一个是为了闪评随时可以根据接口隐藏
     */
    private void getFlashBeans(BaseSearchBean baseSearchBean, VideoCommentPop videoCommentPop, SmallVideoDetailsPopWindow smallVideoDetailsPop) {
//        if (flashBeans != null) {
//            new Handler().postDelayed(new Runnable() {
//                @Override
//                public void run() {
//                    if (videoCommentPop != null) {
//                        videoCommentPop.setFlashComment(flashBeans);
//                    }
//                    if (smallVideoDetailsPop != null) {
//                        smallVideoDetailsPop.setFlashComment(flashBeans);
//                    }
//                }
//            }, 300);
//
//        } else {
        //获取闪评列表
        RetrofitUtils.getBaseAppInstance().loadNewsFlashList(baseSearchBean.getId(), baseSearchBean.getContentType()).subscribe(new RxSubscriberCallBack<BaseDataResponse<List<NewsFlashBean>>>(null) {


            @Override
            public void onFailed(String message) {
                ToastUtil.showShort(StringUtil.setStrText(message));
            }

            @Override
            public void onSuccess(BaseDataResponse<List<NewsFlashBean>> baseResponse) {
                if (baseResponse == null || baseResponse.getData() == null) {
                    return;
                }
                flashBeans = baseResponse.getData();
                if (videoCommentPop != null) {
                    videoCommentPop.setFlashComment(flashBeans);
                }
                if (smallVideoDetailsPop != null) {
                    smallVideoDetailsPop.setFlashComment(flashBeans);
                }
            }
        });
//        }

    }

    @Override
    public void attention(int position, String type) {
        if (videoBeanList != null && videoBeanList.size() > 0) {
            setItemData(videoBeanList.get(position), position);
        }
    }

    private void setItemData(BaseSearchBean searchBean, int position) {
        if (mVerticalViewpager == null) return;

        int count = mVerticalViewpager.getChildCount();
        for (int i = 0; i < count; i++) {
            View itemView = mVerticalViewpager.getChildAt(i);
            if (itemView != null) {
                PagerVideo2Adapter.ViewHolder viewHolder = (PagerVideo2Adapter.ViewHolder) itemView.getTag();
                if (viewHolder.mPosition == position) {
                    viewHolder.mTikTokView.setItemMedia(searchBean);
                    if (viewModel != null) {
                        viewModel.addItem(searchBean);
                    }
                }
            }

        }
    }


    @Override
    protected void onResume() {
        super.onResume();
//        if (mVideoView != null) {
//            mVideoView.resume();
//        }
    }


    @Override
    protected void onPause() {
        super.onPause();
        if (mVideoView != null) {
            mVideoView.pause();
        }
    }


    @Override
    public void onBackPressed() {
        if (mVideoView == null || !mVideoView.onBackPressed()) {
            super.onBackPressed();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mVideoView != null) {
            mVideoView.release();
        }
        mPreloadManager.removeAllPreloadTask();
        SharedPrefHelper.getInstance(VideoDetailActivity.this).saveFirstInVideoSwipe();
        //清除缓存，实际使用可以不需要清除，这里为了方便测试
//        ProxyVideoCacheManager.clearAllCache(this);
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
                if (videoBeanList != null && videoBeanList.size() > 0) {
                    StringUtil.sensorUtils(videoBeanList.get(mCurrentPosition));
                    SensorViewWebNewsDetailEvent.getInstance().newsDetailsEvent(videoBeanList.get(mCurrentPosition));
                    UserData.putMyHistory(videoBeanList.get(mCurrentPosition));
                }

                //需在此时获取视频宽高
                int[] videoSize = mVideoView.getVideoSize();
                L.d("视频宽：" + videoSize[0]);
                L.d("视频高：" + videoSize[1]);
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


}
