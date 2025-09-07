package com.lcworld.haiwainet.ui.main;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.palette.graphics.Palette;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import com.google.gson.Gson;
import com.gyf.immersionbar.BarHide;
import com.gyf.immersionbar.ImmersionBar;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.application.SoftApplication;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.bean.SensorsShareBean;
import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.framework.spfs.SharePreferenceUtils;
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper;
import com.lcworld.haiwainet.framework.util.DateUtil;
import com.lcworld.haiwainet.framework.util.LogUtils;
//import com.lcworld.haiwainet.framework.util.SensorsUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.video.SmallJzvdstd;
import com.lcworld.haiwainet.framework.widget.video.SpalshJzvdstd;
import com.lcworld.haiwainet.ui.circle.activitiy.CircleDetailActivity;
import com.lcworld.haiwainet.ui.home.activity.H5SpecialActivity;
import com.lcworld.haiwainet.ui.home.activity.NewsDetailsActivity;
import com.lcworld.haiwainet.ui.home.activity.ShowImagesActivity;
import com.lcworld.haiwainet.ui.home.activity.SpecialScrollingActivity;
import com.lcworld.haiwainet.ui.home.activity.UGCDetailsActivity;
import com.lcworld.haiwainet.ui.home.activity.VideoDetailActivity;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdContentBean;
import com.lcworld.haiwainet.ui.home.busines.SensorViewWebNewsDetailEvent;
import com.lcworld.haiwainet.ui.home.holder.ContentDetailsType;
import com.lcworld.haiwainet.ui.main.activity.HuatiDetaisActivity;
import com.lcworld.haiwainet.ui.main.model.TestModel;
import com.lcworld.haiwainet.ui.main.modelimpl.TestImpl;
import com.lcworld.haiwainet.ui.main.presenter.TestPresenter;
import com.lcworld.haiwainet.ui.main.view.TestView;
import com.lcworld.haiwainet.ui.nearbyNew.WebViewActivity;
import com.lcworld.haiwainet.ui.utils.ImageTailerUtils;
import com.lcworld.haiwainet.ui.utils.Utils;
import com.lcworld.haiwainet.ui.video.activity.SmallVideoActivtiy;
import com.lcworld.haiwainet.ui.vote.VoteActivity;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import cn.jzvd.Jzvd;
import cn.jzvd.JzvdStd;
import rx.Subscriber;

public class SplashActivity extends BaseActivity<TestModel, TestView, TestPresenter> implements TestView {


    @BindView(R.id.jzvdstd)
    SpalshJzvdstd jzvdstd;
    @BindView(R.id.iv_content)
    ImageView ivContent;
    @BindView(R.id.tv_title)
    TextView tvTitle;
    @BindView(R.id.tv_origin)
    TextView tvOrigin;
    @BindView(R.id.ll_bottom_content)
    LinearLayout llBottomContent;
    @BindView(R.id.ll_content)
    ConstraintLayout llContent;
    @BindView(R.id.lin_ad)
    LinearLayout linAd;
    @BindView(R.id.tv_ad_type)
    TextView tvAdType;
    @BindView(R.id.tv_ad_tips)
    TextView tvAdTips;
    @BindView(R.id.tv_ad_tips_bottom)
    TextView tvAdTipsBottom;
    @BindView(R.id.view_gradient)
    View viewGradient;
    @BindView(R.id.bg_view)
    View bgView;
    @BindView(R.id.view_day_night)
    View viewDayNight;
    @BindView(R.id.tv_time_delay)
    TextView tvTimeDelay;
    private Gson gson = new Gson();
    private AdBean adBean;
    private CountDownTimer timer;
    private AdContentBean adContentBean;
    private SharePreferenceUtils.SplashSp splashSp;
    private int dayNightMode;
    private boolean isTaskRoot;
    private boolean isClick = false;

    private int playCompletionTimes;
    private Handler handler;
    @Override
    public TestModel createModel() {
        return new TestImpl();
    }

    @Override
    public void onCreate() {
        dayNightMode = SharedPrefHelper.getInstance(this).getDayNightMode();
        if (SoftApplication.getPlayService() != null && !TextUtils.isEmpty(SoftApplication.getPlayService().getPlayingTitle())) {
            SharedPrefHelper.getInstance(this).saveIsShowPlayControl(true);
        } else {
            SharedPrefHelper.getInstance(this).saveIsShowPlayControl(false);
        }
        splashSp = SharePreferenceUtils.getSplashSp();
        isTaskRoot = getIntent().getBooleanExtra("isTaskRoot", true);
        setContentView(R.layout.spalsh_activity);
        ButterKnife.bind(this);
        showMusicControl();
    }

    @Override
    public void initView() {
        if (dayNightMode == 1) {
            viewDayNight.setVisibility(View.VISIBLE);
        }
        mImmersionBar.fitsSystemWindows(false).statusBarColor(R.color.transparent).statusBarDarkFont(false).init();
        String string = splashSp.getAdContent();
        StringUtil.setTypeFaceBiao(tvAdTipsBottom, this);
        StringUtil.setTypeFaceBiao(tvAdTips, this);
        StringUtil.setTypeFaceBiao(tvTitle, this);
        StringUtil.setTypeFaceBiao(tvTimeDelay, this);
        handler = new Handler(Looper.getMainLooper());
        checkTheme(string);
    }


    @Override
    public void dealLogicAfterInits() {

    }

    /**
     * 启动页经常白屏的原因是这个主题颜色的接口偶尔请求不下来数据，一直在请求，直到超时
     *
     * @param string
     */
    private void checkTheme(String string) {
        gotoMain(string);
    }

    private void gotoMain(String string) {
        if (!TextUtils.isEmpty(string)) {
            dealData(string);
        } else {
            llContent.setVisibility(View.GONE);
            goMain();
        }
    }

    private void dealData(String spString) {
        AdContentBean cacheAdContentBean = null;
        if (!TextUtils.isEmpty(spString)) {
            cacheAdContentBean = gson.fromJson(spString, AdContentBean.class);
        }
        List<AdBean> contentMaterialList = new ArrayList<>();
        long time = System.currentTimeMillis();
        boolean isModify = false;
        if (cacheAdContentBean != null) {
            List<AdBean> cacheContentMaterialList = cacheAdContentBean.getContentMaterialList();
            if (cacheContentMaterialList != null) {
                Iterator<AdBean> iterator = cacheContentMaterialList.iterator();
                while (iterator.hasNext()) {
                    AdBean adBean = iterator.next();
                    /**
                     * 如果是广告，就使用广告的判断方式，如果不是广告，则使用过期时间判断方式
                     */
                    if ("advert".equals(StringUtil.setStrText(adBean.getMaterialType())) && !DateUtil.isVisibleAdDate(adBean.getStartDate(), adBean.getEndDate(), adBean.getStartHour(), adBean.getEndHour())) {
                        iterator.remove();
                        isModify = true;
                        continue;
                    } else {
                        if (!"advert".equals(StringUtil.setStrText(adBean.getMaterialType()))) {
                            String overTime = adBean.getOverTime();
                            //先删除已过期广告
                            if (!TextUtils.isEmpty(overTime)) {
                                long ot = Long.parseLong(overTime);
                                if (time > ot) {
                                    iterator.remove();
                                    isModify = true;
                                    continue;
                                }
                            }
                        }
                    }
                    contentMaterialList.add(adBean);
                }
            }
        }
        if (isModify) {
            splashSp.saveAdContent(gson.toJson(cacheAdContentBean));
        }
        if (contentMaterialList.size() > 0) {
            this.adContentBean = cacheAdContentBean;
            AdBean adBean = contentMaterialList.get(0);
            if (adBean != null && !"advert".equals(StringUtil.setStrText(adBean.getMaterialType()))) {
                adBean = contentMaterialList.get(new Random().nextInt(contentMaterialList.size()));
            }

            AdBean finalAdBean = adBean;
            final Runnable stayTimeRunnable = new Runnable() {
                @Override
                public void run() {
                    // 执行停留 3 秒后的操作，例如打印日志
                    if (finalAdBean != null && "advert".equals(StringUtil.setStrText(finalAdBean.getMaterialType()))) {
                        RetrofitUtils.getAdStatisticsInstance().advertStatisticsValidRead(finalAdBean.getId(), finalAdBean.getOrderId(), finalAdBean.getMaterialId()).subscribe();
                    }
                }
            };
            handler.postDelayed(stayTimeRunnable, 3000); // 延迟 3 秒
            ivContent.setTag(stayTimeRunnable);
            setSuccess(adBean);
        } else {
            goMain();
        }
    }

    private int duration = 3000;

    private void setSuccess(AdBean adBean) {
        if (adBean == null) {
            return;
        }
        this.adBean = adBean;
//        SensorsUtils.advertView(StringUtil.setStrText(adContentBean != null ? adContentBean.getAdvertName() : ""), StringUtil.setStrText(adContentBean != null ? adContentBean.getAdvertCode() : ""), StringUtil.setStrText(adBean.getId()), StringUtil.setStrText(adBean.getContentCode()), StringUtil.setStrText(adBean.getTitle()), StringUtil.setStrText(adBean.getContentType()), adBean.getPublishTime(), StringUtil.setStrText(adBean.getAccessUrl()));
        ImmersionBar.with(this).hideBar(BarHide.FLAG_HIDE_BAR).init();
        String materialType = adBean.getMaterialType();
        if (!TextUtils.isEmpty(adBean.getDuration())) {
            duration = Integer.parseInt(adBean.getDuration());
            duration = Math.max(duration, 0);
        }
        if (adBean.getContentDetailsType() == ContentDetailsType.NULL || (adBean.getContentDetailsType() == ContentDetailsType.OUT_LINK && adBean.getAccessUrl() == null)) {
            tvAdTips.setVisibility(View.GONE);
        }


        String vertical = adBean.getVertical();
        if ("content".equals(materialType)) {//内容
            if (!TextUtils.isEmpty(adBean.getTitle())) {
                tvTitle.setText(adBean.getTitle());
            } else {
                tvTitle.setVisibility(View.GONE);
            }
            if (!TextUtils.isEmpty(adBean.getMediaName())) {
                tvOrigin.setText(adBean.getMediaName());
            } else {
                tvOrigin.setVisibility(View.GONE);
            }
            jzvdstd.setVisibility(View.GONE);
            imageAndJump(vertical, true, adBean.getTitle());
        } else if ("advert".equals(materialType)) {//广告
            StringUtil.setAdShieldVisible(adBean,tvAdType);
            if (StringUtil.isNotNull(adBean.getVideoUrl())) {
                setVideoUp(vertical, adBean);
                if (adBean != null && "advert".equals(StringUtil.setStrText(adBean.getMaterialType()))) {
                    RetrofitUtils.getAdStatisticsInstance().advertStatisticsPlay(adBean.getId(),adBean.getOrderId(),adBean.getMaterialId()).subscribe();
                }
            } else {
                jzvdstd.setVisibility(View.GONE);
                imageAndJump(vertical, false, adBean.getTitle());
                if (adBean != null && "advert".equals(StringUtil.setStrText(adBean.getMaterialType()))) {
                    RetrofitUtils.getAdStatisticsInstance().advertStatisticsRead(adBean.getId(),adBean.getOrderId(),adBean.getMaterialId()).subscribe();
                }
            }
        } else {
            goMain();
        }
    }

    /**
     * 填充方式--和勇哥讨论的结果，用切图，可以不完全显示
     * <p>
     * Jzvd.setVideoImageDisplayType(Jzvd.VIDEO_IMAGE_DISPLAY_TYPE_ADAPTER);
     * Jzvd.setVideoImageDisplayType(Jzvd.VIDEO_IMAGE_DISPLAY_TYPE_FILL_PARENT);
     * Jzvd.setVideoImageDisplayType(Jzvd.VIDEO_IMAGE_DISPLAY_TYPE_FILL_SCROP);
     * Jzvd.setVideoImageDisplayType(Jzvd.VIDEO_IMAGE_DISPLAY_TYPE_ORIGINAL);
     * <p>
     * getProxyUrl视频缓存策略，
     * <p>
     * Jzvd.SAVE_PROGRESS=false;  不保存视频记忆，每次都从头播放
     */
    private void setVideoUp(String vertical, AdBean adBean) {
        Jzvd.SAVE_PROGRESS = false;
        Jzvd.setVideoImageDisplayType(Jzvd.VIDEO_IMAGE_DISPLAY_TYPE_FILL_SCROP);
        jzvdstd.setBottomProgressVisible(false);
        String videoUrl = StringUtil.setStrText(adBean.getVideoUrl());
        String proxyUrl = SoftApplication.getProxy(this).getProxyUrl(videoUrl);
        jzvdstd.setUp(proxyUrl, "", JzvdStd.SCREEN_NORMAL);
        jzvdstd.startVideo();
        countDown();
        jzvdstd.setVideoFragmentHelper(new SmallJzvdstd.VideoFragmentHelper() {
            @Override
            public void onComplete() {
//                if (adBean != null) {
//                    StringUtil.sensorUtils(adBean);
//                    long publishTime = adBean.getPublishTime();
//
//                    SensorsShareBean sensorsBean = SensorsUtils.getShareBean("", publishTime, adBean.getId(), adBean.getTitle(), adBean.getContentType(), null, null, null);
//                    sensorsBean.setAuthor_mediaId(adBean.getMediaId());
//                    sensorsBean.setAuthor_type(adBean.getMediaType());
//                    sensorsBean.setAuthor_pgcId(adBean.getPgcId());
//                    sensorsBean.setAuthor_medianame(adBean.getMediaName());
//                    SensorsUtils.videoEnd(sensorsBean, null, null, Double.parseDouble(StringUtil.setIntText(adBean.getVideoLength())), Integer.valueOf(StringUtil.setIntText(adBean.getViewCount())), playCompletionTimes, jzvdstd.getCurrentPositionWhenPlaying());
//                }
                ++playCompletionTimes;
            }

            @Override
            public void onDoubleClick(int mDownX, int mDownY) {
            }

            @Override
            public void onLongClick() {

            }

            @Override
            public void onClickPoster() {
                if (adBean == null || adBean.getContentDetailsType() == ContentDetailsType.NULL) {
                    return;
                } else {
                    jumpToDetail();
                }

            }
        });
    }

    /**
     * 广告和内容的展示并倒计时跳转
     *
     * @param vertical      图片或者gif地址
     * @param visibleBottom 是否展示底部色块
     */
    private void imageAndJump(String vertical, boolean visibleBottom, String title) {
        if (!TextUtils.isEmpty(vertical)) {
            if (vertical.endsWith(".gif")) {
                Glide.with(this).load(vertical).into(ivContent);
                countDown();
            } else {
                Target localSimpleTarget = new LocalSimpleTarget(visibleBottom, title);
                Glide.with(this).load(vertical).into(localSimpleTarget);
            }
        } else {
            goMain();
        }
    }


    private void setControl() {
        jzvdstd.setAllControlsVisiblity();
    }

    private void goMain() {
        if (isClick == false) {
            Utils.setIsDayNight(true);
            startActivity(new Intent(SplashActivity.this, MainActivity.class));
            finish();
        }
    }

    private class LocalSimpleTarget extends SimpleTarget<Drawable> {
        private boolean isContent;
        private String title;

        private LocalSimpleTarget(boolean isContent, String title) {
            this.isContent = isContent;
            this.title = title;
        }

        @Override
        public void onResourceReady(@NonNull Drawable resource, @Nullable Transition<? super Drawable> transition) {
            ivContent.setImageDrawable(resource);
            if (isContent && resource instanceof BitmapDrawable) {
                /**
                 * 20240902新增需求-如果内容无标题，则变成广告样式的页面，但是去掉广告俩字
                 */
                if (StringUtil.isNotNull(title)) {
                    viewGradient.setVisibility(View.VISIBLE);
                    linAd.setVisibility(View.GONE);
                    llBottomContent.setVisibility(View.VISIBLE);
                    //避免过多的干扰，所以缩小取色范围，截取靠近色块处图片的1/4进行计算
                    Bitmap myBitmap = ImageTailerUtils.centerSquareScaleBitmap(((BitmapDrawable) resource).getBitmap());
                    Palette.from(myBitmap).maximumColorCount(10).generate(palette -> {
                        if (palette != null) {
                            Palette.Swatch swatch = getSwatch(palette);
                            if (swatch != null) {
                                bgView.setBackgroundColor(swatch.getRgb());
                                bgView.setVisibility(View.VISIBLE);
                            }
                        }
                    });
                } else {
                    viewGradient.setVisibility(View.GONE);
                    linAd.setVisibility(View.VISIBLE);
                    tvAdType.setVisibility(View.GONE);
                    llBottomContent.setVisibility(View.GONE);
                }

            }
            countDown();
        }

        private Palette.Swatch getSwatch(Palette palette) {
            Palette.Swatch swatch = palette.getVibrantSwatch();//有活力的
            if (swatch == null) {
                swatch = palette.getMutedSwatch();
            }
            if (swatch == null) {
                swatch = palette.getLightVibrantSwatch();
            }
            if (swatch == null) {
                swatch = palette.getLightMutedSwatch();
            }
            if (swatch == null) {
                swatch = palette.getDarkVibrantSwatch();
            }
            if (swatch == null) {
                swatch = palette.getDarkMutedSwatch();
            }
            return swatch;
        }
    }

    private void countDown() {
        llContent.setVisibility(View.VISIBLE);
        timer = new CountDownTimer(duration, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                tvTimeDelay.setText(Html.fromHtml(String.format("<html>%ds&#8201;跳过</html>", duration / 1000)));
                duration -= 1000;
            }

            @Override
            public void onFinish() {
                tvTimeDelay.setText("跳过");
                setControl();
                goMain();
            }
        };
        timer.start();
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (jzvdstd != null) {
            jzvdstd.onPause();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (jzvdstd != null) {
            jzvdstd.onStart();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (timer != null) {
            timer.cancel();
            timer = null;
        }
        try {
            Jzvd.releaseAllVideos();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if(ivContent!=null){
            Runnable stayTimeRunnable = (Runnable) ivContent.getTag();
            if (stayTimeRunnable!= null) {
                handler.removeCallbacks(stayTimeRunnable);
            }
        }

    }

    @Override
    public TestPresenter createPresenter() {
        return new TestPresenter();
    }

    @OnClick({R.id.lin_time, R.id.ll_content})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.lin_time:
                Utils.setIsDayNight(true);
//                if (adContentBean != null) {
//                    SensorsUtils.advertSkip(StringUtil.setStrText(adContentBean.getAdvertName()), StringUtil.setStrText(adContentBean.getAdvertCode()), StringUtil.setStrText(adBean.getId()), StringUtil.setStrText(adBean.getContentCode()), StringUtil.setStrText(adBean.getTitle()), StringUtil.setStrText(adBean.getContentType()), adBean.getPublishTime(), StringUtil.setStrText(adBean.getAccessUrl()));
//                }
                startActivity(new Intent(this, MainActivity.class));
                finish();
                break;
            case R.id.ll_content:

                jumpToDetail();

                break;
            default:
                break;
        }

    }

    private void jumpToDetail() {
        Utils.setIsDayNight(true);
//        if (adContentBean != null) {
//            SensorsUtils.advertClick(StringUtil.setStrText(adContentBean.getAdvertName()), StringUtil.setStrText(adContentBean.getAdvertCode()), StringUtil.setStrText(adBean.getId()), StringUtil.setStrText(adBean.getContentCode()), StringUtil.setStrText(adBean.getTitle()), StringUtil.setStrText(adBean.getContentType()), adBean.getPublishTime(), StringUtil.setStrText(adBean.getAccessUrl()));
//        }
        if (adBean != null && "advert".equals(StringUtil.setStrText(adBean.getMaterialType()))) {
            RetrofitUtils.getAdStatisticsInstance().advertStatisticsClick(adBean.getId(),adBean.getOrderId(),adBean.getMaterialId()).subscribe();
        }
        String collectType = adBean.getCollectType();
        if ("channel".equals(collectType)) {
            isClick = true;
            Intent mainIntent = new Intent(this, MainActivity.class);
            if (!isTaskRoot) {
                mainIntent.putExtra("jumpType", adBean.getTemplateType());
            }
            mainIntent.putExtra("rootType", Constants.JUMP_ROOT_HOME);
            mainIntent.putExtra("fromeSplash", true);
            mainIntent.putExtra("templateType", adBean.getTemplateType());
            mainIntent.putExtra("channelId", adBean.getContentCode());
            startActivity(mainIntent);
        } else {
            if (adBean == null || adBean.getContentDetailsType() == ContentDetailsType.NULL) {
//                goMain();  不是跳转主页，是无响应
            } else {
                intoDetailPage();
                finish();
            }
        }

        try {
            Jzvd.releaseAllVideos();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 进入详情页
     */
    public void intoDetailPage() {
        if (adBean == null) {
            return;
        }
        Bundle bundle = new Bundle();
        Intent intent = new Intent();
        Intent mainIntent = new Intent(this, MainActivity.class);
        Intent[] intents = new Intent[2];
        intents[0] = mainIntent;
        intents[1] = intent;
        switch (adBean.getContentDetailsType()) {
            case ContentDetailsType.ATLAS:
                bundle.putString("id", adBean.getFileCode());
                intent.setClass(this, ShowImagesActivity.class);
                break;
            case ContentDetailsType.OUT_LINK:
                if (adBean.getAccessUrl() == null) {
                    break;
                }
                if ("1".equals(StringUtil.setStrText(adBean.getOpenType()))) {
                    intent.setAction(Intent.ACTION_VIEW);
                    intent.setData(Uri.parse(adBean.getAccessUrl()));
                } else {
                    bundle.putString("outLinkUrl", adBean.getAccessUrl());
                    bundle.putString("title", StringUtil.setStrText(adBean.getTitle()));
                    bundle.putString("describe", StringUtil.setStrText(adBean.getAdvertText()));
                    bundle.putString("icon", StringUtil.setStrText(adBean.getHorizontal()));
                    List<String> listId = new ArrayList<>();
                    if (adBean.getChannelList() != null && adBean.getChannelList().size() > 0) {
                        int size = adBean.getChannelList().size();
                        for (int i = 0; i < size; i++) {
                            listId.add(adBean.getChannelList().get(i).getChannelId());
                        }
                    }
                    List<String> list = new ArrayList<>();
                    if (adBean.getChannelList() != null && adBean.getChannelList().size() > 0) {
                        int size = adBean.getChannelList().size();
                        for (int i = 0; i < size; i++) {
                            list.add(adBean.getChannelList().get(i).getChannelName());
                        }
                    }
                    SensorViewWebNewsDetailEvent.getInstance().newsDetailsEvent(adBean.getContentCode(), adBean.getTitle(), null, listId, list,
                            adBean.getContentType(), String.valueOf(adBean.getPublishTime()), null, null, null, null
                    );
                    intent.setClass(this, WebViewActivity.class);
                }
                break;
            case ContentDetailsType.VIDEO:
                bundle.putString(VideoDetailActivity.VIDEO_CONTENTCODE, adBean.getFileCode());
                bundle.putString(VideoDetailActivity.VIDEO_CONTENTTYPE, Constants.TYPE_VIDEO);
                intent.setClass(this, VideoDetailActivity.class);
                break;
            case ContentDetailsType.SPECIAL:
                if ("1".equals(StringUtil.setStrText(adBean.getIsH5()))) {
                    bundle.putString("outLinkUrl", StringUtil.setStrText(adBean.getAccessUrl()));
                    intent.setClass(this, H5SpecialActivity.class);
                } else {
                    bundle.putString("specialId", adBean.getFileCode());
                    intent.setClass(this, SpecialScrollingActivity.class);
                }
                break;
            case ContentDetailsType.UGC:
                bundle.putString("id", adBean.getFileCode());
                intent.setClass(this, UGCDetailsActivity.class);
                break;
            case ContentDetailsType.SMALL_VIDEO:
                bundle.putString("mid", adBean.getFileCode());
                intent.setClass(this, SmallVideoActivtiy.class);
                break;
            case ContentDetailsType.NEWS:
                bundle.putString("id", adBean.getFileCode());
                intent.setClass(this, NewsDetailsActivity.class);
                break;
            case ContentDetailsType.CIRCLE:
                bundle.putString(CircleDetailActivity.CIRCLE_ID, adBean.getFileCode());
                intent.setClass(this, CircleDetailActivity.class);
                break;
            case ContentDetailsType.TOPIC:
                bundle.putString("topicId", adBean.getFileCode());
                intent.setClass(this, HuatiDetaisActivity.class);
                break;
            case ContentDetailsType.VOTE:
                bundle.putString(VoteActivity.VOTE_URL, adBean.getAccessUrl());
                intent.setClass(this, VoteActivity.class);
                break;
            default://默认不跳转
                break;
        }
        intent.putExtras(bundle);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.HONEYCOMB) {
            startActivities(intents);
        }
    }

}
