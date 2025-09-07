package com.lcworld.haiwainet.framework.widget.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.aliyun.svideo.downloader.DownloaderManager;
import com.aliyun.svideosdk.AlivcSdkCore;
import com.aliyun.vod.common.httpfinal.QupaiHttpFinal;
//import com.huawei.agconnect.common.network.AccessNetworkManager;
//import com.huawei.hms.analytics.HiAnalytics;
//import com.huawei.hms.analytics.HiAnalyticsInstance;
//import com.huawei.hms.analytics.HiAnalyticsTools;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper;
import com.lcworld.haiwainet.framework.util.CacheConfig;
import com.lcworld.haiwainet.framework.util.HandleCrash;
import com.lcworld.haiwainet.framework.util.SensorsUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.ui.main.bean.ProtocolBeanAbstract;
import com.lcworld.haiwainet.ui.mine.view.XQJustifyTextView;
import com.lcworld.haiwainet.ui.mine.view.textalign.JustTextView;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.adapter.IAdapterListener;
import com.mob.MobSDK;
import com.mob.OperationCallback;
import com.nostra13.universalimageloader.cache.disc.impl.UnlimitedDiskCache;
import com.nostra13.universalimageloader.cache.disc.naming.Md5FileNameGenerator;
import com.nostra13.universalimageloader.core.ImageLoader;
import com.nostra13.universalimageloader.core.ImageLoaderConfiguration;
import com.nostra13.universalimageloader.core.assist.QueueProcessingType;
//import com.transsion.athenacust.AthenaCust;
//import com.transsion.ga.AthenaAnalytics;
import com.umeng.commonsdk.UMConfigure;

import java.io.File;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import cn.sharesdk.framework.ShareSDK;
import xyz.doikki.videoplayer.exo.ExoMediaPlayerFactory;
import xyz.doikki.videoplayer.player.VideoViewConfig;
import xyz.doikki.videoplayer.player.VideoViewManager;

/**
 * Created by zhao
 */
public class SecretDailog extends Dialog {

    @BindView(R.id.tv_content)
    JustTextView tvContent;
    @BindView(R.id.tv_link)
    XQJustifyTextView tvLink;
    @BindView(R.id.tv_top)
    TextView tvTop;
    private Context mContext;
    private String linkUrl;
    private IAdapterListener iCallBack;

    public SecretDailog(@NonNull Context context, ProtocolBeanAbstract.DataBean data) {
        super(context, R.style.dialog_update);
        this.mContext = context;
        initView(data);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    private void initView(ProtocolBeanAbstract.DataBean data) {
        View view = LayoutInflater.from(mContext).inflate(R.layout.dialog_service, null);
        ButterKnife.bind(this, view);
        StringUtil.setViewGray(view);
        StringUtil.setTypeFaceBold(tvTop, mContext);
        setContentView(view);
        setCanceledOnTouchOutside(false);// 设置点击屏幕Dialog不消失
        setCancelable(false);
        String protocol = data.getProtocol();
        String privacyPolicy = data.getPrivacyPolicy().getTitle();
        String userAgreement = data.getUserAgreement().getTitle();
        SpannableString spanString = new SpannableString(protocol);
        getMobIndexFromString(protocol, "www.mob.com", spanString);
        getPrivacyIndexFromString(protocol, privacyPolicy, spanString);
        getProtocolIndexFromString(protocol, userAgreement, spanString);

        tvContent.setMovementMethod(LinkMovementMethod.getInstance());
        tvContent.setText(spanString);

        String downloadChannel = StringUtil.getChannelName(mContext);
        if (downloadChannel != null && downloadChannel.contains("Google")) {
            try {
                linkUrl = "http://www.mob.com/about/policy/en";
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            linkUrl = "http://www.mob.com/about/policy";
        }
        tvLink.setText(linkUrl);

    }

    @OnClick({R.id.tv_protocol, R.id.tv_privacy, R.id.tv_disagree, R.id.tv_agree, R.id.tv_link})
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.tv_protocol:
                Bundle bundle = new Bundle();
                bundle.putString("protocol", "protocol");
                TransitIntent.intentProtocolActivity(bundle);
                break;
            case R.id.tv_privacy:
                Bundle bun = new Bundle();
                bun.putString("privacy", "privacy");
                TransitIntent.intentProtocolActivity(bun);
                break;
            case R.id.tv_disagree:
                dismiss();
                ((Activity) mContext).finish();
                System.exit(0);
                break;
            case R.id.tv_agree:
                StringUtil.initOaid(mContext);
                /**
                 * 阿里云短视频sdk初始化
                 */
                QupaiHttpFinal.getInstance().initOkHttpFinal();
                DownloaderManager.getInstance().init(mContext);
                AlivcSdkCore.register(mContext);
                AlivcSdkCore.setLogLevel(AlivcSdkCore.AlivcLogLevel.AlivcLogDebug);

                String channel = StringUtil.getChannelName(mContext);
                UMConfigure.init(mContext, "548c4237fd98c5f18200141f", channel, UMConfigure.DEVICE_TYPE_PHONE, "");
                /**
                 * snowball 初始化 Athena  SDK
                 * setDebug 开启日志，上线时设置false
                 */
//                AthenaAnalytics.init(mContext, StringUtil.getChannelName(mContext), 4987, false, true);
//                AthenaAnalytics.setDebug(false);
//                new AthenaCust("register", 4987).submit();

                submitPrivacyGrantResult(true);
                ShareSDK.setCloseGppService(true);//关闭gpp弹窗

                //神策初始化 -初始化完成以后开启自动采集
//                SensorsUtils.initSensorsData(mContext);
                /**
                 * 华为分析
                 */
//                AccessNetworkManager.getInstance().setAccessNetwork(true);

//                HiAnalyticsTools.enableLog();
//                HiAnalyticsInstance instance = HiAnalytics.getInstance(mContext);

                initImageLoader(mContext, CacheConfig.getImageCachePath());
                //记录崩溃日志，全局处理未捕获异常防止崩溃
                HandleCrash crashHandler = HandleCrash.getInstance();
                crashHandler.init(mContext);
                if (iCallBack != null) {
                    iCallBack.onClick(null, 0);
                }
                VideoViewManager.setConfig(VideoViewConfig.newBuilder()
//                            .setLogEnabled(xyz.doikki.videoplayer.BuildConfig.DEBUG) //调试的时候请打开日志，方便排错
                        /** 软解，支持格式较多，可通过自编译so扩展格式，结合 {@link xyz.doikki.dkplayer.widget.videoview.IjkVideoView} 使用更佳 */
//                           .setPlayerFactory(IjkPlayerFactory.create())
//                            .setPlayerFactory(AndroidMediaPlayerFactory.create()) //不推荐使用，兼容性较差
                        /** 硬解，支持格式看手机，请使用CpuInfoActivity检查手机支持的格式，结合 {@link xyz.doikki.dkplayer.widget.videoview.ExoVideoView} 使用更佳 */
                        .setPlayerFactory(ExoMediaPlayerFactory.create())
                        // 设置自己的渲染view，内部默认TextureView实现
//                          .setRenderViewFactory(SurfaceRenderViewFactory.create())
                        // 根据手机重力感应自动切换横竖屏，默认false
//                          .setEnableOrientation(true)
                        // 监听系统中其他播放器是否获取音频焦点，实现不与其他播放器同时播放的效果，默认true
//                          .setEnableAudioFocus(false)
                        // 视频画面缩放模式，默认按视频宽高比居中显示在VideoView中
//                          .setScreenScaleType(VideoView.SCREEN_SCALE_MATCH_PARENT)
//                             适配刘海屏，默认true
//                          .setAdaptCutout(false)
                        // 移动网络下提示用户会产生流量费用，默认不提示，
                        // 如果要提示则设置成false并在控制器中监听STATE_START_ABORT状态，实现相关界面，具体可以参考PrepareView的实现
//                          .setPlayOnMobileNetwork(false)
                        // 进度管理器，继承ProgressManager，实现自己的管理逻辑
//                          .setProgressManager(new ProgressManagerImpl())
                        .build());
                dismiss();
                break;
            case R.id.tv_link:
                if (linkUrl == null) {
                    return;
                }
                Intent intent = new Intent();
                intent.setAction(Intent.ACTION_VIEW);
                intent.setData(Uri.parse(linkUrl));
                ((Activity) mContext).startActivity(intent);
                break;
        }
    }


    private void submitPrivacyGrantResult(boolean granted) {
        MobSDK.submitPolicyGrantResult(true, null);
        MobSDK.submitPolicyGrantResult(granted, new OperationCallback<Void>() {
            @Override
            public void onComplete(Void data) {
                SharedPrefHelper.getInstance(mContext).saveFirstProtocol();
            }

            @Override
            public void onFailure(Throwable t) {
                ToastUtil.showShort("MobShareSDK隐私协议授权失败" + t);
            }
        });
    }

    /**
     * 初始化图片加载器
     *
     * @param context
     */
    protected static void initImageLoader(Context context, String cachePath) {
        ImageLoaderConfiguration config = new ImageLoaderConfiguration.Builder(context)
                .threadPriority(Thread.NORM_PRIORITY - 2)
                .threadPoolSize(3)//配置加载图片的线程数
                .threadPriority(1000)//配置线程的优先级
                .memoryCacheSize(2 * 1024 * 1024)//配置内存缓存的大小
                .diskCacheFileCount(50)//配置sdcard缓存文件的数量
                .diskCacheFileNameGenerator(new Md5FileNameGenerator())//MD5这种方式生成缓存文件的名字
                .diskCacheSize(50 * 1024 * 1024)//在sdcard缓存50MB
                .denyCacheImageMultipleSizesInMemory()
                .diskCache(new UnlimitedDiskCache(new File(cachePath)))
                .tasksProcessingOrder(QueueProcessingType.LIFO)
                .writeDebugLogs() // Remove for release app
                .build();
        ImageLoader.getInstance().init(config);
    }


    private class TextAgreementClick extends ClickableSpan {
        @Override
        public void onClick(@NonNull View widget) {
            Bundle bundle = new Bundle();
            bundle.putString("protocol", "protocol");
            TransitIntent.intentProtocolActivity(bundle);
        }
    }

    private class TextPrivacyClick extends ClickableSpan {
        @Override
        public void onClick(@NonNull View widget) {
            Bundle bun = new Bundle();
            bun.putString("privacy", "privacy");
            TransitIntent.intentProtocolActivity(bun);
        }
    }

    private class TextMobClick extends ClickableSpan {
        @Override
        public void onClick(@NonNull View widget) {
            if (linkUrl == null) {
                return;
            }
            Intent intent = new Intent();
            intent.setAction(Intent.ACTION_VIEW);
            intent.setData(Uri.parse(linkUrl));
            ((Activity) mContext).startActivity(intent);
        }
    }

    private void getProtocolIndexFromString(String parent, String child, SpannableString spanString) {
        int startIndex = 0;
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(Color.parseColor("#4A7EB0"));
        while (parent.indexOf(child, startIndex) != -1) {
            startIndex = parent.indexOf(child, startIndex);
            int endIndex = startIndex + child.length();
            spanString.setSpan(new TextAgreementClick(), startIndex, endIndex, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
            spanString.setSpan(foregroundColorSpan, startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
            startIndex = endIndex;
        }
    }

    private void getPrivacyIndexFromString(String parent, String child, SpannableString spanString) {
        int startIndex = 0;
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(Color.parseColor("#4A7EB0"));
        while (parent.indexOf(child, startIndex) != -1) {
            startIndex = parent.indexOf(child, startIndex);
            int endIndex = startIndex + child.length();
            spanString.setSpan(new TextPrivacyClick(), startIndex, endIndex, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
            spanString.setSpan(foregroundColorSpan, startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
            startIndex = endIndex;
        }
    }

    private void getMobIndexFromString(String parent, String child, SpannableString spanString) {
        int startIndex = 0;
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(Color.parseColor("#4A7EB0"));
        while (parent.indexOf(child, startIndex) != -1) {
            startIndex = parent.indexOf(child, startIndex);
            int endIndex = startIndex + child.length();
            spanString.setSpan(new TextMobClick(), startIndex, endIndex, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
            spanString.setSpan(foregroundColorSpan, startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
            startIndex = endIndex;
        }
    }

    public void setICallback(IAdapterListener iCallback) {
        this.iCallBack = iCallback;
    }
}
