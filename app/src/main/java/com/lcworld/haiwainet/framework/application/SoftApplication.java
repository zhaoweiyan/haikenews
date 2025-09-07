package com.lcworld.haiwainet.framework.application;


import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Environment;
import android.os.IBinder;
import android.os.Looper;
import android.telephony.AccessNetworkConstants;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;

import androidx.multidex.MultiDex;

import com.alibaba.android.arouter.launcher.ARouter;
import com.aliyun.svideo.downloader.DownloaderManager;
import com.aliyun.svideosdk.AlivcSdkCore;
import com.aliyun.vod.common.httpfinal.QupaiHttpFinal;
import com.blankj.utilcode.util.Utils;
import com.bun.miitmdid.core.MdidSdkHelper;
import com.danikula.videocache.HttpProxyCacheServer;
//import com.huawei.agconnect.common.network.AccessNetworkManager;
//import com.huawei.hms.analytics.HiAnalytics;
//import com.huawei.hms.analytics.HiAnalyticsInstance;
//import com.huawei.hms.analytics.HiAnalyticsTools;
import com.lcworld.haiwainet.BuildConfig;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.ActivityLifecycleUtil;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.CacheConfig;
import com.lcworld.haiwainet.framework.util.HandleCrash;
import com.lcworld.haiwainet.framework.util.JpushNotifictionUtil;
import com.lcworld.haiwainet.framework.util.LogUtils;
//import com.lcworld.haiwainet.framework.util.SensorsUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.ui.main.MainActivity;
import com.lcworld.haiwainet.ui.main.audio.PlayService;
import com.lcworld.haiwainet.ui.utils.FontsManger;
import com.mob.MobSDK;
import com.nostra13.universalimageloader.cache.disc.impl.UnlimitedDiskCache;
import com.nostra13.universalimageloader.cache.disc.naming.Md5FileNameGenerator;
import com.nostra13.universalimageloader.core.ImageLoader;
import com.nostra13.universalimageloader.core.ImageLoaderConfiguration;
import com.nostra13.universalimageloader.core.assist.QueueProcessingType;
import com.squareup.leakcanary.LeakCanary;
import com.squareup.leakcanary.RefWatcher;
//import com.transsion.athenacust.AthenaCust;
//import com.transsion.ga.AthenaAnalytics;
import com.umeng.analytics.MobclickAgent;
import com.umeng.commonsdk.UMConfigure;

import org.litepal.LitePal;

import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

import cn.sharesdk.framework.ShareSDK;
import mvp.cn.common.QuickApplication;
import xyz.doikki.videoplayer.exo.ExoMediaPlayerFactory;
import xyz.doikki.videoplayer.player.VideoViewConfig;
import xyz.doikki.videoplayer.player.VideoViewManager;


public class SoftApplication extends QuickApplication {
    /**
     * 存放活动状态的(未被销毁)的Activity列表
     */
    public static List<WeakReference<Activity>> unDestroyActivityList = new LinkedList<>();
    public static SoftApplication softApplication;
    public static boolean isHaikeHao=false;
    private static boolean isLogin;// 判断是否已经登录
    private static final int MSG_SET_ALIAS = 1001;
    public static Object object;
    private RefWatcher refWatcher;
    private static PlayService mPlayService;

    public final static boolean SURROUND_DEBUG = false;


    //                public static String BASE_URL = "https://api.haiwainet.cn/news/";//张彬https--生产环境
    public static String BASE_URL = BuildConfig.API_HOST;
    public static String BASE_ADVERT_URL = BuildConfig.SA_ADVERT_URL;
    public static String BASE_ADVERT_STATISTICS_URL = BuildConfig.SA_ADVERT_STATISTICS_URL;

    public static String API_NEWSPAPERS_HN = "http://vweb.people.cn/";

    public static int THEME_STYLE = 0;//是否置灰 0 正常  2置灰  1飘红  但是飘红是首页那里处理
//    public LoadAd loadAd;
    /**
     * 是否分享成功
     */
    public static boolean shareSuccess;

    @Override
    public void onCreate() {
        super.onCreate();
        com.lcworld.haiwainet.ui.utils.Utils.setIsDayNight(false);

        if (SURROUND_DEBUG) {
            BASE_URL = SharedPrefHelper.getInstance(this).getBaseUrl();
        }
        softApplication = this;
        try {
            System.loadLibrary("msaoaidsec");  // TODO （3）SDK初始化操作
            Utils.init(SoftApplication.this);
            ActivityLifecycleUtil.regist(this);
            init();
            bindService();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private HttpProxyCacheServer proxy;

    public static HttpProxyCacheServer getProxy(Context context) {
        SoftApplication app = (SoftApplication) context.getApplicationContext();
        return app.proxy == null ? (app.proxy = app.newProxy()) : app.proxy;
    }

    private HttpProxyCacheServer newProxy() {
        return new HttpProxyCacheServer.Builder(this)
                .maxCacheSize(1024 * 1024 * 1024)
                .build();

    }

    public String getProcessName(Context context) {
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

    /**
     * 短视频需要的http依赖
     */
    private void initHttp() {
        QupaiHttpFinal.getInstance().initOkHttpFinal();
    }

    private void initDownLoader() {
        String filePath = Environment.getExternalStorageDirectory().getAbsolutePath() + "/aliyun/encryptedApp.dat";
        DownloaderManager.getInstance().init(this);

    }

    private void startLocation() {
//        if(AppUtils.checkPermissions(this, Manifest.permission.ACCESS_FINE_LOCATION)) {
//        if (locationUtils == null) {
//            locationUtils = new LocationUtils(this);
//            locationUtils.setNeedAddress(true);
//        }
//        locationUtils.startLocation();
//        }
//        else {
//            Acp.getInstance(this).request(new AcpOptions.Builder().setPermissions(Manifest.permission.ACCESS_FINE_LOCATION)
//            /*以下为自定义提示语、按钮文字
//            .setDeniedMessage()
//            .setDeniedCloseBtn()
//            .setDeniedSettingBtn()
//            .setRationalMessage()
//            .setRationalBtn()*/
//                            .build(),
//                    new AcpListener() {
//                        @Override
//                        public void onGranted() {
//                            if (locationUtils == null) {
//                                locationUtils = new LocationUtils(softApplication);
//                                locationUtils.setNeedAddress(true);
//                            }
//                            locationUtils.startLocation();
//                        }
//
//                        @Override
//                        public void onDenied(List<String> permissions) {
//
//                        }
//                    });
//        }

//        LogUtils.i("channel_name==" + WalleChannelReader.getChannel(this.getApplicationContext()));

    }

    @Override
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(base);
        MultiDex.install(this);
    }

    @Override
    public RefWatcher getRefWatcher() {
        return refWatcher;
    }

    public boolean isLogin() {
        return isLogin;
    }

    public WeakReference<Activity> addActivity(Activity activity) {
        synchronized (unDestroyActivityList) {
            WeakReference<Activity> reference = new WeakReference<Activity>(activity);
            unDestroyActivityList.add(reference);
            return reference;
        }
    }

    public void removeActivity(Activity activity) {
        synchronized (unDestroyActivityList) {
            unDestroyActivityList.remove(activity);
        }
    }

    public void finishAll() {
//        for (int i = 0; i < unDestroyActivityList.size(); i++) {
//            unDestroyActivityList.get(i).finish();
//            unDestroyActivityList.remove(i);
//            i--;
//        }
        synchronized (unDestroyActivityList) {
            for (WeakReference<Activity> activityRef : unDestroyActivityList) {
                Activity activity = activityRef.get();
                if (activity != null) {
                    activity.finish();
                }
            }
        }
//        System.exit(0);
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

    private void closeAndroidPDialog() {
        try {
            Class aClass = Class.forName("android.content.pm.PackageParser$Package");
            Constructor declaredConstructor = aClass.getDeclaredConstructor(String.class);
            declaredConstructor.setAccessible(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            Class cls = Class.forName("android.app.ActivityThread");
            Method declaredMethod = cls.getDeclaredMethod("currentActivityThread");
            declaredMethod.setAccessible(true);
            Object activityThread = declaredMethod.invoke(null);
            @SuppressLint("SoonBlockedPrivateApi") Field mHiddenApiWarningShown = cls.getDeclaredField("mHiddenApiWarningShown");
            mHiddenApiWarningShown.setAccessible(true);
            mHiddenApiWarningShown.setBoolean(activityThread, true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 初始化Realm数据库
     */
    private void initRealm() {
    }


    public void init() {
        ARouter.init(this);
        if (SharedPrefHelper.getInstance(SoftApplication.this).getFirstProtocol()) {
//            HiAnalyticsTools.enableLog();
//            HiAnalyticsInstance instance = HiAnalytics.getInstance(SoftApplication.this);
        }
        new Thread() {
            @Override
            public void run() {
                Looper.prepare();
                /**
                 * 全局渲染购买的字体，在2024年4月8号不再使用购买字体，所以在注释，但是保留代码，防止后期再加上
                 *
                 * @return
                 */
                FontsManger.setDefaultFont(SoftApplication.this, "SERIF", "fonts/fz_biao_ys.ttf");
                closeAndroidPDialog();//解决android 9.0的反射弹框问题
                refWatcher = LeakCanary.install(SoftApplication.this);
                LitePal.initialize(SoftApplication.this);


                //初始化emoji
                initRealm();

                //每次版本更新时，删除之前版本的数据库，防止数据库升级出现异常，根据之前版本号判断是否要删除登录
                int versionCode = SharedPrefHelper.getInstance(SoftApplication.this).getVersionCode();
                if (versionCode > 0) {
                    if (versionCode != AppUtils.getAppVersionCode(SoftApplication.this)) {
                        LitePal.deleteDatabase("haikenews");
                        SharedPrefHelper.getInstance(SoftApplication.this).saveVersionCode(AppUtils.getAppVersionCode(SoftApplication.this));
                    }
                } else {
                    LitePal.deleteDatabase("haikenews");
                    UserData.setUserInfo(null);
                    SharedPrefHelper.getInstance(SoftApplication.this).saveVersionCode(AppUtils.getAppVersionCode(SoftApplication.this));
                }

                startLocation();


//                String channel = WalleChannelReader.getChannel(SoftApplication.this.getApplicationContext());
                String channel = StringUtil.getChannelName(SoftApplication.this);

                /**
                 * 程序退出时，用于保存统计数据的API。
                 *
                 * 如果开发者调用kill或者exit之类的方法杀死进程，或者双击back键会杀死进程，请务必在此之前调用onKillProcess方法，用来保存统计数据。
                 *
                 * public static void onKillProcess(Context context);
                 */
                /**
                 * 设置组件化的Log开关
                 * 参数: boolean 默认为false，如需查看LOG设置为true
                 */
                UMConfigure.preInit(SoftApplication.this, "548c4237fd98c5f18200141f", channel);
                if (SharedPrefHelper.getInstance(SoftApplication.this).getFirstProtocol()) {
                    StringUtil.initOaid(softApplication);
                    /**
                     * 阿里云短视频sdk初始化
                     */
                    processVideo();
                    processWebview();
                    UMConfigure.init(SoftApplication.this, StringUtil.getChannelName(SoftApplication.this), channel, UMConfigure.DEVICE_TYPE_PHONE, "");
                    /**
                     * snowball 初始化 Athena  SDK
                     * setDebug 开启日志，上线时设置false
                     * 20240605  推广部门让把这行代码注释掉，说会影响到转化率 AthenaCust
                     */
//                    AthenaAnalytics.init(SoftApplication.this, "AthenaDemo", 4987, false, true);
//                    AthenaAnalytics.setDebug(false);
//                    new AthenaCust("register", 4987).submit();

                    //神策初始化 -初始化完成以后开启自动采集
//                    SensorsUtils.initSensorsData(SoftApplication.this);
                    /**
                     * 华为分析
                     */
//                    AccessNetworkManager.getInstance().setAccessNetwork(true);
                    /**
                     * 视频详情页的播放器
                     * 暂时不能用ExoMediaPlayerFactory--切换横屏全屏会出问题--
                     * 直播更改播放器的时候再单独设置吧
                     */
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


                    //初始化第三方登录
//                  MobSDK.init(SoftApplication.this);
                    MobSDK.submitPolicyGrantResult(true, null);
                    MobclickAgent.setPageCollectionMode(MobclickAgent.PageMode.AUTO);

                    UMConfigure.setLogEnabled(false);
                    /**
                     * 设置日志加密
                     * 参数：boolean 默认为false（不加密）
                     */
                    UMConfigure.setEncryptEnabled(false);
                    /**
                     * 关闭gpp弹窗
                     */
                    ShareSDK.setCloseGppService(true);


                    initImageLoader(SoftApplication.this, CacheConfig.getImageCachePath());
                    //记录崩溃日志，全局处理未捕获异常防止崩溃
                    HandleCrash crashHandler = HandleCrash.getInstance();
                    crashHandler.init(getApplicationContext());

                }

                Looper.loop();
            }
        }.start();
    }


    /**
     * 为防止出现多进程的合规问题，将获取多进程的所有相关放在同意隐私政策之后了
     */
    private void processVideo() {
        //当点击音乐按钮的时候，会再次进入这里，而且进程名称成为com.lcworld.haiwainet:filedownloader
        if (getProcessName(SoftApplication.this) != null && getProcessName(SoftApplication.this).contains("com.lcworld.haiwainet")) {
            //阿里视频
            initHttp();
            initDownLoader();
            //短视频sdk，暂时只支持api 18以上的版本
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR2) {
                AlivcSdkCore.register(getApplicationContext());
                AlivcSdkCore.setLogLevel(AlivcSdkCore.AlivcLogLevel.AlivcLogDebug);
            }
        }
    }

    private void processWebview() {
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
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            String processName = getProcessName(this);
            if (!"com.lcworld.haiwainet".equals(processName)) {//判断不等于默认进程名称
                WebView.setDataDirectorySuffix(processName);
            }
        }
    }

    public void bindService() {
        Intent intent = new Intent(this, PlayService.class);
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
//            startForegroundService(intent);
//        } else {
//            startService(intent);
//        }
        bindService(intent, mPlayServiceConnection, Context.BIND_AUTO_CREATE);
    }

    private ServiceConnection mPlayServiceConnection = new ServiceConnection() {
        @Override
        public void onServiceConnected(ComponentName name, IBinder service) {
            if (service instanceof PlayService.PlayBinder){
                mPlayService = ((PlayService.PlayBinder) service).getService();
            }
        }

        @Override
        public void onServiceDisconnected(ComponentName name) {
        }
    };

    public static PlayService getPlayService() {
        return mPlayService;
    }


}

