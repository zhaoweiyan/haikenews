package com.lcworld.haiwainet.ui.main;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.app.ActivityCompat;
import androidx.core.view.GestureDetectorCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.aliyun.apsara.alivclittlevideo.constants.LittleVideoParamConfig;
import com.aliyun.svideo.common.utils.PermissionUtils;
import com.aliyun.svideo.common.utils.PermissonDialog;
import com.aliyun.svideo.common.utils.ScreenUtils;
import com.aliyun.svideo.common.utils.ToastUtils;
import com.aliyun.svideo.recorder.RecorderConfig;
import com.aliyun.svideo.recorder.activity.AlivcSvideoRecordActivity;
import com.aliyun.svideo.recorder.bean.AlivcRecordInputParam;
import com.google.gson.Gson;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.application.SoftApplication;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.JpushNotifictionUtil;
import com.lcworld.haiwainet.framework.util.LogUtils;
//import com.lcworld.haiwainet.framework.util.SensorsUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ThemeConfig;
import com.lcworld.haiwainet.framework.widget.dialog.PublishDailog;
import com.lcworld.haiwainet.framework.widget.dialog.SecretDailog;
import com.lcworld.haiwainet.framework.widget.video.SpalshJzvdstd;
import com.lcworld.haiwainet.jpush.JpushUtil;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.alerts.AlertsFragment;
import com.lcworld.haiwainet.ui.circle.bean.CircleBean;
import com.lcworld.haiwainet.ui.discover.fragment.DiscoverFragment;
import com.lcworld.haiwainet.ui.home.HomeFragment;
import com.lcworld.haiwainet.ui.home.bean.PushData;
import com.lcworld.haiwainet.ui.main.audio.PlayService;
import com.lcworld.haiwainet.ui.main.audio.UiUtils;
import com.lcworld.haiwainet.ui.main.bean.AppUpdateResponse;
import com.lcworld.haiwainet.ui.main.bean.OSSBean;
import com.lcworld.haiwainet.ui.main.bean.OSSResponse;
import com.lcworld.haiwainet.ui.main.bean.PingNetEntity;
import com.lcworld.haiwainet.ui.main.bean.ProtocolBeanAbstract;
import com.lcworld.haiwainet.ui.main.bean.ShieldItemDataResponse;
import com.lcworld.haiwainet.ui.main.bean.ThemeColor;
import com.lcworld.haiwainet.ui.main.model.MainModle;
import com.lcworld.haiwainet.ui.main.modelimpl.Mainlmpl;
import com.lcworld.haiwainet.ui.main.presenter.MainPresenter;
import com.lcworld.haiwainet.ui.main.view.MainView;
import com.lcworld.haiwainet.ui.mine.MineFragment;
import com.lcworld.haiwainet.ui.mine.adapter.UpdateAppAdp;
import com.lcworld.haiwainet.ui.mine.view.HeightLimitRecyclerView;
import com.lcworld.haiwainet.ui.update.DownLoadAppService;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;
import com.lcworld.haiwainet.ui.utils.OSSManager;
import com.lcworld.haiwainet.ui.utils.PingNet;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.utils.Utils;
import com.lcworld.haiwainet.ui.video.adapter.IAdapterListener;
import com.lcworld.haiwainet.ui.video.fragment.VideoFragment;
//import com.sensorsdata.analytics.android.sdk.SensorsDataAPI;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

import cn.jzvd.Jzvd;
import cn.jzvd.JzvdStd;
import me.leolin.shortcutbadger.ShortcutBadger;
import rx.Subscriber;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 主页
 * <p>
 * 画中画demo  https://github.com/Doikki/DKVideoPlayer
 */
@Route(path = ConstantUtils.ACTIVITY_MAIN)
public class MainActivity extends BaseActivity<MainModle, MainView, MainPresenter> implements MainView, View.OnClickListener {
    private RelativeLayout fragmentcontainer;
    private LinearLayout lltabbottom;
    private LinearLayout line;
    private LinearLayout btHome;
    private LinearLayout btAlerts;
    private LinearLayout btNearby;
    private LinearLayout btAttention;
    private LinearLayout btMine;
    private LinearLayout llBottom;
    private RelativeLayout llAll;
    private FragmentManager manager;
    private Fragment currFrag;   //当前显示的Fragment
    private HomeFragment frag1;    //首页
    private AlertsFragment frag2;    //快讯
    private DiscoverFragment frag3;    //附近
    private VideoFragment frag4;     //视频
    private MineFragment frag5;     //我的
    private SharedPrefHelper mPreference;
    public static final int REQUEST_SEARCH = 1001;//搜索
    public static final int RESULT_SEARCH_LOCAL = 1002;//搜索地点
    public static final int RESULT_LOGIN = 1003;//搜索地点
    private String themeColor = "0";

    private TextView tv_update;
    private TextView tv_content;
    private ImageView iv_cncel;
    public static int lltabbottomHeight;

    private LottieAnimationView ivHome;
    private LottieAnimationView ivAlerts;
    private TextView tvHome;
    private TextView tvAlerts;
    private LottieAnimationView ivFind;
    private TextView tvNear;
    private ImageView ivMore;
    private LottieAnimationView ivVideo;
    private TextView tvHaikehao;
    private LottieAnimationView ivMine;
    private TextView tvMine;

    private TextView tv_update_google;
    private ImageView mFloatingView;
    private GestureDetectorCompat mDetector;
    private WindowManager mWindowManager;
    private List<PushData> pushDataList;
    private ScheduledExecutorService scheduler;
    private int pollingTime = 30;
    private ScheduledFuture<?> scheduledFuture;
    private Dialog dialog;

    public void setThemeColor(String themeColor) {
        this.themeColor = themeColor;
    }

    public String getThemeColor() {
        return themeColor;
    }

    private LottieComposition homeComposition;
    private LottieComposition refreshComposition;
    private LottieComposition tipComposition;
    /**
     * ----android 11  需要读取权限而且需要下载的地方，做新权限申请处理-----
     * <p>
     * 草稿页
     * 下载海报图片
     * 新鲜事大图的保存按钮
     * 视频发布
     * <p>
     * ----需要读取权限，未做新权限申请处理-----
     * <p>
     * 下载更新（特殊情况，还得沟通，暂时无法自测）
     * 扫码
     * 读取图片（新鲜事和意见反馈、编辑资料头像）
     * <p>
     * 是否有漏掉的不清楚
     */
    private static final int PERMISSION_REQUEST_CODE = 1001;
    private static final int ALL_PERMISSION_REQUEST_CODE = 1002;

    private static final int NOTIFY_PERMISSION_REQUEST_CODE = 1003;

    /**
     * 系统授权设置的弹框
     */
    AlertDialog openAppDetDialog;

    @Override
    public void onCreate() {
        /**
         * 饺子播放器几种播放内核：JZMediaSystem、 JZMediaIjk、MediaExo
         */
//        (new JzvdStd(this)).setMediaInterface(JZMediaIjk.class);
        homeComposition = LottieComposition.Factory.fromFileSync(this, "home.json");
        refreshComposition = LottieComposition.Factory.fromFileSync(this, "home_refresh.json");
        tipComposition = LottieComposition.Factory.fromFileSync(this, "home_tip.json");
        mPreference = SharedPrefHelper.getInstance(this);

        Configuration config = getResources().getConfiguration();
        if (Constants.MODE_LANGUAGE_EN.equals(mPreference.getLanguageMode())) {
            config.locale = Locale.ENGLISH;
        } else if (Constants.MODE_LANGUAGE_CH.equals(mPreference.getLanguageMode())) {
            config.locale = Locale.SIMPLIFIED_CHINESE;
        } else if (Constants.MODE_LANGUAGE_TW.equals(mPreference.getLanguageMode())) {
            config.locale = Locale.TRADITIONAL_CHINESE;
        } else {
            config.locale = Locale.SIMPLIFIED_CHINESE;
        }
        getResources().updateConfiguration(config, getResources().getDisplayMetrics());
        setContentView(R.layout.act_main);
        EventBus.getDefault().register(this);


        fromBrowsable(getIntent());
        manager = getSupportFragmentManager();
//        SensorsUtils.appInstall(this);
        getPresenter().getSplashContent((SpalshJzvdstd) findViewById(R.id.jzvdstd), ScreenUtils.getRealWidth(this) * 1.0f / ScreenUtils.getRealHeight(this));

        if (!SharedPrefHelper.getInstance(this).getFirstLogin()) {
//            SensorsDataAPI.sharedInstance().logout();
            UserData.setUgcLoginInfo(null);
            UserData.setUserInfo(null);
            UserData.setUgcToken(null);
            UserData.setNowToken(null);
            UserData.setPgcTokenList(null);
            EventBus.getDefault().post(new MessageEvent(MessageEvent.LOGIN_LOGOUT));

            SharedPrefHelper.getInstance(this).saveFirstLogin();

        }
        setJzvdInit();


        showMusicControl();


    }


    private void setJzvdInit() {
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Jzvd.SAVE_PROGRESS = true;
            }
        }, 2000);

    }


    private void jumpFragment(Intent intent) {
        Bundle bundle = intent.getExtras();
        if (bundle == null || bundle.getString("jumpType") == null || bundle.getString("rootType") == null) {
            return;
        }
        String rootType = bundle.getString("rootType");
        /**
         * 留学慕课跳转视频模块，
         * 其他跳转首页模块
         */
        if (rootType.equals(Constants.JUMP_ROOT_VIDEO)) {
            setCurrentPage(1, bundle);
        } else if (rootType.equals(Constants.JUMP_ROOT_FIND)) {
            setCurrentPage(3, bundle);
        } else if (rootType.equals(Constants.JUMP_ROOT_FLASH)) {
            setCurrentPage(2, bundle);
        } else {
            setCurrentPage(0, bundle);
        }
    }

    private void fromBrowsable(Intent intent) {
        Bundle bundle = intent.getExtras();
        if (bundle != null) {
            PushData pushData = (PushData) bundle.getSerializable("pushData");
            if (pushData != null) {
                TransitIntent.intentDetailsActivity(pushData.getContentType(), pushData.getContentCode(), pushData);
            }
        }
    }

    private void checkTheme() {
        RetrofitUtils.getBaseAppInstance().themeColor().subscribe(new RxSubscriberCallBack<ThemeColor>(this) {

            @Override
            public void onFailed(String message) {
                ivHome.setComposition(homeComposition);
                if (frag1 != null) {
                    frag1.changeTheme();
                }
            }

            @Override
            public void onSuccess(ThemeColor mResponse) {
                if (mResponse != null && "200".equals(mResponse.getCode())) {
                    ThemeColor.Theme data = mResponse.getData();
                    if (data != null) {
                        String style = data.getStyle();
                        ThemeConfig.getInstance().setTheme(data);
                        changeBottomTheme(style);
                        if (frag1 != null) {
                            frag1.changeTheme();
//                            frag1.notifyDataChange();
                        }
                    }
                }
            }
        });
    }

    private void getOSSList() {
        RetrofitUtils.getBaseAppInstance().getOssList().subscribe(new Subscriber<BaseDataResponse<OSSResponse>>() {
            @Override
            public void onCompleted() {
            }

            @Override
            public void onError(Throwable e) {
                //数据库没有记录时回走这里，是正常的
                e.printStackTrace();
            }

            @Override
            public void onNext(BaseDataResponse<OSSResponse> mResponse) {
                OSSResponse ossResponse = mResponse.getData();
                String accessServer = ossResponse.getAccessServer();
                OSSManager.setOSSDomainName(accessServer);
                if (ossResponse != null && ossResponse.getRegionList() != null) {
                    /**
                     * 域名测速
                     *
                     */
                    List<OSSBean> ossBeanList = ossResponse.getRegionList();
                    if (ossBeanList != null && ossBeanList.size() > 0) {
                        AsyncTask<Void, String, List<Float>> task = new AsyncTask<Void, String, List<Float>>() {
                            @Override
                            protected List<Float> doInBackground(Void... voids) {
                                List<Float> timeList = new ArrayList<>();
                                for (int i = 0; i < ossBeanList.size(); i++) {
                                    OSSBean ossBean = ossBeanList.get(i);
                                    if (ossBean != null) {
                                        PingNetEntity pingNetEntity = new PingNetEntity(ossBean.getDomain(), 3, 5, new StringBuffer());
                                        pingNetEntity = PingNet.ping(pingNetEntity);
                                        if (!TextUtils.isEmpty(pingNetEntity.getPingTime()) && pingNetEntity.getPingTime().contains("ms")) {
                                            String ms = pingNetEntity.getPingTime().split("ms")[0].trim();
                                            timeList.add(Float.parseFloat(StringUtil.setIntText(ms)));
                                        } else {
                                            timeList.add(100000f);
                                        }
                                    }
                                }
                                return timeList;
                            }

                            @Override
                            protected void onPostExecute(List<Float> mList) {
                                OSSManager.setOSSInfo(ossBeanList.get(mList.indexOf(Collections.min(mList))));
                                //暂时写死美国西部
//                                    OSSManager.setOSSInfo(ossBeanList.get(0));
                            }

                        };
                        task.execute();
                    }
                }
            }
        });
    }

    private void checkVer() {
        RetrofitUtils.getBaseAppInstance().appUpdate().subscribe(new Subscriber<AppUpdateResponse>() {
            @Override
            public void onCompleted() {
            }

            @Override
            public void onError(Throwable e) {
                //数据库没有记录时回走这里，是正常的
                e.printStackTrace();
            }

            @Override
            public void onNext(AppUpdateResponse mResponse) {
                if (mResponse != null && mResponse.getData() != null) {
                    if (!mResponse.getData().isHaveUpdated()) {
                        showUpdateDialog(MainActivity.this, mResponse.getData());
                    }
                }
            }
        });
    }

    /**
     * 获取屏蔽内容并保存
     */
    private void getShieldItemData() {
        RetrofitUtils.getBaseAppInstance().getShieldItem().subscribe(new Subscriber<ShieldItemDataResponse>() {
            @Override
            public void onCompleted() {
            }

            @Override
            public void onError(Throwable e) {
                e.printStackTrace();
            }

            @Override
            public void onNext(ShieldItemDataResponse mResponse) {
                if (mResponse != null) {
                    SharedPrefHelper.getInstance(MainActivity.this).saveShieldItemData(new Gson().toJson(mResponse));
                }
            }
        });
    }

    private void showUpdateDialog(final Context context, final AppUpdateResponse.AppVersionCheckBean mResponse) {
        String umeng_channel = StringUtil.getChannelName(context);
        final Dialog dialog = new Dialog(this, R.style.dialog_update);
        LayoutInflater inflater = (LayoutInflater) getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View diaView = inflater.inflate(R.layout.dialog_update, null);
        tv_update = diaView.findViewById(R.id.tv_update);
        HeightLimitRecyclerView rv_content = diaView.findViewById(R.id.rv_content);
        rv_content.setLayoutManager(new LinearLayoutManager(this));
//        tv_update_google = diaView.findViewById(R.id.tv_update_google);
        UpdateAppAdp updateAppAdp = new UpdateAppAdp(this, mResponse.getChangeLogList());
        rv_content.setAdapter(updateAppAdp);
        iv_cncel = diaView.findViewById(R.id.iv_cancel);
        dialog.setContentView(diaView);
        dialog.setCanceledOnTouchOutside(false);// 设置点击屏幕Dialog不消失
        dialog.setCancelable(false);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.TOP);
        int matchParent = ViewGroup.LayoutParams.MATCH_PARENT;//父布局的宽度
        Window dialogWindow = dialog.getWindow();
        dialogWindow.setGravity(Gravity.CENTER);
        WindowManager.LayoutParams lp = dialogWindow.getAttributes();
        lp.width = matchParent;
        lp.height = matchParent;
        lp.x = matchParent;
        lp.y = -UiUtils.dpToPx(this, 12);  //设置出现的高度，距离顶部
        window.setAttributes(lp);
        window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        StringUtil.setViewGray(diaView);
        dialog.show();
//        tv_content = diaView.findViewById(R.id.tv_content);
//        if (umeng_channel != null && umeng_channel.contains("Google")) {
////            tv_update_google.setVisibility(View.VISIBLE);
//            tv_update.setVisibility(View.GONE);
//        } else {
////            tv_update_google.setVisibility(View.GONE);
//            tv_update.setVisibility(View.VISIBLE);
//        }
//        tv_content.setText(Html.fromHtml(mResponse.getChangeLog()));

        tv_update.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPrefHelper.getInstance(MainActivity.this).saveNotificationOpen(false);
                String umeng_channel = StringUtil.getChannelName(context);
                if (umeng_channel != null && umeng_channel.contains("Google")) {
                    Intent intent = new Intent();
                    intent.setAction(Intent.ACTION_VIEW);
                    intent.setData(Uri.parse("https://play.google.com/store/apps/details?id=com.lcworld.haiwainet"));
                    startActivity(intent);
                } else {
                    //兼容8.0
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                        boolean hasInstallPermission = MainActivity.this.getPackageManager().canRequestPackageInstalls();
                        if (!hasInstallPermission) {
                            startInstallPermissionSettingActivity();
                            return;
                        }
                    }
                    DownLoadAppService.startDownLoadAppService(MainActivity.this, "haike.apk", mResponse.getAppUrl());
                    tv_update.setText("下载中...");
                }
            }
        });
        iv_cncel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
                if (mResponse.isForceUpgrade()) {
                    String umeng_channel = StringUtil.getChannelName(context);
                    if (umeng_channel != null && umeng_channel.contains("Google")) {
                    } else {
                        if (!SoftApplication.SURROUND_DEBUG) {
                            finish();
                        }
                    }
                }
            }
        });
    }


    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        handleShortcutIntent(intent);
        jumpFragment(intent);
    }

    public void handleShortcutIntent(Intent intent) {
        if (intent != null && Intent.ACTION_VIEW == intent.getAction()) {
            // 获取附加的数据
            String shortCutsId = intent.getStringExtra("shortcutId");
            if (shortCutsId != null) {
                Bundle bundle = new Bundle();
                switch (shortCutsId) {
                    case "HaiCircle":
                        bundle.putString("rootType", Constants.JUMP_ROOT_VIDEO);
                        bundle.putString("jumpType", Constants.JUMP_HAI_CIRCLE);
                        intent.putExtras(bundle);
                        jumpFragment(intent);
                        break;
                    case "Flash":
                        bundle.putString("rootType", Constants.JUMP_ROOT_FLASH);
                        // jumpType不能为null，所以这里设置和rootType相同的值
                        bundle.putString("jumpType", Constants.JUMP_ROOT_FLASH);
                        intent.putExtras(bundle);
                        jumpFragment(intent);
                        break;
                    case "HaikeHao":
                        bundle.putString("rootType", Constants.JUMP_ROOT_FIND);
                        //  jumpType不能为null，所以这里设置和rootType相同的值
                        bundle.putString("jumpType", Constants.JUMP_ROOT_FIND);
                        intent.putExtras(bundle);
                        jumpFragment(intent);
                        break;
                    default:
                        break;
                }
            }

        }
    }

    @Override
    public MainPresenter createPresenter() {
        return new MainPresenter();
    }

    @Override
    public MainModle createModel() {
        return new Mainlmpl();
    }

    private void quitFullScreen() {
        final WindowManager.LayoutParams attrs = getWindow().getAttributes();
        attrs.flags &= (~WindowManager.LayoutParams.FLAG_FULLSCREEN);
        getWindow().setAttributes(attrs);
        getWindow().clearFlags(WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS);
    }

    @SuppressLint("WrongViewCast")
    @Override
    public void initView() {
        mImmersionBar.fitsSystemWindows(false).transparentStatusBar().init();
//        View viewBar = findViewById(R.id.view_bar);
//        if (Build.VERSION.SDK_INT >= 19) {
//            viewBar.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT,
//                    AppUtils.getStatusBarHeight(this)));
//        }
        fragmentcontainer = findViewById(R.id.fragment_container);
        lltabbottom = findViewById(R.id.ll_tab_bottom);
        ViewTreeObserver vto = lltabbottom.getViewTreeObserver();
        vto.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {
                lltabbottom.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                lltabbottomHeight = lltabbottom.getHeight();
            }
        });
        line = findViewById(R.id.line);
        btHome = findViewById(R.id.bt_home);
        btHome.setOnClickListener(this);
        btAlerts = findViewById(R.id.bt_alerts);
        btAlerts.setOnClickListener(this);
        btNearby = findViewById(R.id.bt_discover);
        btNearby.setOnClickListener(this);
        btAttention = findViewById(R.id.bt_attention);
        btAttention.setOnClickListener(this);
        btMine = findViewById(R.id.bt_mine);
        btMine.setOnClickListener(this);
        llBottom = findViewById(R.id.ll_bottom);
        llBottom.post(new Runnable() {
            @Override
            public void run() {
                int[] location = new int[2];
                llBottom.getLocationOnScreen(location);
                int y = location[1];
                UiUtils.setShowMusicControlY(y);
            }
        });

        llBottom.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {

            @Override
            public void onGlobalLayout() {
                // TODO Auto-generated method stub
                llBottom.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                int h = llBottom.getMeasuredHeight();
                SharedPrefHelper.getInstance(MainActivity.this).saveBOttomHeight(h);
            }
        });
        btAlerts = findViewById(R.id.bt_alerts);
        btAlerts.setOnClickListener(this);
        llAll = findViewById(R.id.ll_all);
        ivHome = findViewById(R.id.iv_home);
        ivAlerts = findViewById(R.id.iv_alerts);
        tvAlerts = findViewById(R.id.tv_alerts);
        tvHome = findViewById(R.id.tv_home);
        ivFind = findViewById(R.id.iv_find);
        tvNear = findViewById(R.id.tv_discover);
        ivMore = findViewById(R.id.iv_more);
        ivVideo = findViewById(R.id.iv_video);
        tvHaikehao = findViewById(R.id.tv_haikehao);
        ivMine = findViewById(R.id.iv_mine);
        tvMine = findViewById(R.id.tv_mine);
        quitFullScreen();
        btHome.setSelected(true);
//        ivHome.playAnimation();  这段代码多余，会导致长按桌面图标快捷键启动视频fragment的时候，首页和视频图标都是蓝色
        btNearby.setSelected(false);
        btAttention.setSelected(false);
        btMine.setSelected(false);
        checkTheme();
        getShieldItemData();
        getOSSList();
        initNightModeTheme(SharedPrefHelper.getInstance(this).getNightMode());
        if (!SharedPrefHelper.getInstance(this).getFirstProtocol()) {
            getPresenter().getProductProtocol();
        } else {
            beginMainData();
        }
        checkVer();


    }


    private void beginMainData() {
        initFragment();
        setPollingMessageNotification();
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                getPresenter().visitorLogin(MainActivity.this);
            }
        }, 2000);
        handleShortcutIntent(getIntent());
    }

    @Override
    public void dealLogicAfterInits() {
    }

    /**
     * 0：默认 1：红丝 2：灰色
     */
    private void changeBottomTheme(String type) {
        ThemeConfig.getInstance().setReallyTheme(type);
        if ("1".equals(type)) {//红色主题
            homeComposition = LottieComposition.Factory.fromFileSync(this, "home_red.json");
            refreshComposition = LottieComposition.Factory.fromFileSync(this, "home_refresh_red.json");
            tipComposition = LottieComposition.Factory.fromFileSync(this, "home_tip_red.json");
            ivHome.setComposition(homeComposition);
            compositionType = 0;
            tvHome.setTextColor(getResources().getColorStateList(R.color.btn_bottom_red));
            ivAlerts.setComposition(LottieComposition.Factory.fromFileSync(this, "home_alerts_red.json"));
            tvAlerts.setTextColor(getResources().getColorStateList(R.color.btn_bottom_red));
            ivFind.setComposition(LottieComposition.Factory.fromFileSync(this, "home_find_red.json"));
            tvNear.setTextColor(getResources().getColorStateList(R.color.btn_bottom_red));
            ivVideo.setComposition(LottieComposition.Factory.fromFileSync(this, "home_video_red.json"));
            tvHaikehao.setTextColor(getResources().getColorStateList(R.color.btn_bottom_red));
            ivMine.setComposition(LottieComposition.Factory.fromFileSync(this, "home_mine_red.json"));
            tvMine.setTextColor(getResources().getColorStateList(R.color.btn_bottom_red));
        } else if ("2".equals(type)) {//灰色主题
            ivHome.setImageResource(R.drawable.rb_main_home_gray);
            tvHome.setTextColor(getResources().getColorStateList(R.color.btn_bottom));
            ivAlerts.setImageResource(R.drawable.rb_main_alerts_gray);
            tvAlerts.setTextColor(getResources().getColorStateList(R.color.btn_bottom));
            ivFind.setImageResource(R.drawable.rb_main_find_gray);
            tvNear.setTextColor(getResources().getColorStateList(R.color.btn_bottom));
            ivVideo.setImageResource(R.drawable.rb_main_video_gray);
            tvHaikehao.setTextColor(getResources().getColorStateList(R.color.btn_bottom));
            ivMine.setImageResource(R.drawable.rb_main_mine_gray);
            tvMine.setTextColor(getResources().getColorStateList(R.color.btn_bottom));
        } else {
            ivHome.setComposition(homeComposition);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessage(MessageEvent event) {
        if (event != null) {
            if (event.getCode() == MessageEvent.LANGUAGE_SWITH) {
                changeLanguage();
            } else if (event.getCode() == MessageEvent.TYPE_LIVE_SEE_BACK_GOTO_FULL_SCREEN) {
                //从AndroidMediaController中接收过来的消息，显示全屏
                //clickFullScreen();
            } else if (event.getCode() == MessageEvent.TURN_TO_NEARBY) {
                setCurrentPage(2);
            } else if (event.getCode() == MessageEvent.DOWN_SUCCESS) {
                tv_update.setText("马上更新");
            } else if (event.getCode() == MessageEvent.PUBLISH_CIRCLE) {
                CircleBean circleBean = (CircleBean) event.getData();
                setpublishDialog(circleBean);
            } else if (event.getCode() == MessageEvent.JPUSH_SEND) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && !PermissionUtils.checkPermission(this, Manifest.permission.POST_NOTIFICATIONS)) {
                    pushDataList = (List<PushData>) event.getData();
                    ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.POST_NOTIFICATIONS}, NOTIFY_PERMISSION_REQUEST_CODE);
                }

            }
        }
    }


    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.bt_home:
//                SensorsUtils.tabClick(getString(R.string.home));
                setCurrentPage(0);
                break;
            case R.id.bt_attention:
//                SensorsUtils.tabClick(getString(R.string.attention));
                setCurrentPage(1);
                break;
            case R.id.bt_alerts:
//              SensorsUtils.tabClick(getString(R.string.discover));
                setCurrentPage(2);
                break;
            case R.id.bt_discover:
//                SensorsUtils.tabClick(getString(R.string.discover));
                setCurrentPage(3);
                break;
            case R.id.bt_mine:
//                SensorsUtils.tabClick(getString(R.string.mine));
                setCurrentPage(4);
                break;
//
            default:
                break;
        }
    }


    public void initFragment() {
        frag1 = new HomeFragment();
        frag1.setActivity(this);
        Bundle extras = getIntent().getExtras();
        if (extras != null && extras.getBoolean("fromeSplash", false)) {
            frag1.setArguments(extras);
        }
        FragmentTransaction transaction = manager.beginTransaction();
        transaction.add(R.id.fragment_container, frag1).commit();
        currFrag = frag1;
    }

    public void setRefreshTip(int refreshTip, int fragmentPosition) {
        if (frag1 != null) {
            frag1.setRefreshTip(refreshTip, fragmentPosition);
        }
    }

    public void setCurrentPage(int index) {
        setCurrentPage(index, null);
    }

    /**
     * 20210527  视频放在了底部的第二个，快讯是第三个，海客号是第四个
     *
     * @param index
     * @param bundle
     */
    public void setCurrentPage(int index, Bundle bundle) {
        JzvdStd.releaseAllVideos();
        switch (index) {
            case 0:
                if (null == frag1) {
                    frag1 = new HomeFragment();
                }
                setMenuBackground(frag1, true, false, false, false, false);
                if (bundle == null) {
                    switchContent(currFrag, frag1);
                } else {
                    switchContent(currFrag, frag1, bundle);
                }
                /**
                 * 和董良商量，只有在打开的时候再判断是否更换主题，这里注释了，如果每次点击都获取主题色，这里会出现home动画失效
                 */
//                checkTheme();
//                mImmersionBar.reset().init();
//                if (mImmersionBar != null)
//                    mImmersionBar.fitsSystemWindows(false).statusBarDarkFont(true).statusBarColor(R.color.blue_v2).init();
                break;
            case 1:
                if (null == frag4) {
                    frag4 = new VideoFragment();
                }
                setMenuBackground(frag4, false, false, false, true, false);
                if (bundle == null) {
                    switchContent(currFrag, frag4);
                } else {
                    switchContent(currFrag, frag4, bundle);
                }
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN | View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
                }
//                if (mImmersionBar != null)
//                    mImmersionBar.fitsSystemWindows(false).statusBarDarkFont(true).statusBarColor(R.color.blue_v2).init();
                break;
            case 2:
                if (null == frag2) {
                    frag2 = new AlertsFragment();
                }
                setMenuBackground(frag2, false, true, false, false, false);
                if (bundle == null) {
                    switchContent(currFrag, frag2);
                } else {
                    switchContent(currFrag, frag2, bundle);
                }
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN | View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
                }
//                if (mImmersionBar != null)
//                    mImmersionBar.fitsSystemWindows(false).statusBarDarkFont(true).statusBarColor(R.color.blue_v2).init();
                break;
            case 3:
                if (null == frag3) {
                    frag3 = new DiscoverFragment();
                }
                setMenuBackground(frag3, false, false, true, false, false);
                if (bundle == null) {
                    switchContent(currFrag, frag3);
                } else {
                    switchContent(currFrag, frag3, bundle);
                }
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN | View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
                }
//                if (mImmersionBar != null)
//                    mImmersionBar.fitsSystemWindows(false).statusBarDarkFont(true).statusBarColor(R.color.blue_v2).init();
                break;

            case 4:
                if (null == frag5) {
                    frag5 = new MineFragment();
                }
                setMenuBackground(frag5, false, false, false, false, true);
                switchContent(currFrag, frag5);
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN | View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
                }
                /**
                 * 沉浸式状态栏，设置状态栏白底黑字
                 * .fitsSystemWindows(true)    //解决状态栏和布局重叠问题，任选其一，默认为 false，当为 true 时一定要指定 statusBarColor()，不然状态栏为透明色，还有一些重载方法
                 * barColor 同时自定义状态栏和导航栏颜色，不写默认状态栏为透明色，导航栏为黑色
                 * keyboardEnable 解决软键盘与底部输入框冲突问题，默认为 false，还有一个重载方法，可以指定软键盘 mode
                 *   .statusBarDarkFont(true)   //状态栏字体是深色，不写默认为亮色
                 */
//                if (mImmersionBar != null)
//                    mImmersionBar.fitsSystemWindows(false).statusBarDarkFont(true).statusBarColor(R.color.white).init();
                break;
        }
    }

    /**
     * 底部菜单样式
     */
    private void setMenuBackground(Fragment to, boolean home, boolean alerts, boolean find, boolean video, boolean mine) {
        btHome.setSelected(home);
        btAlerts.setSelected(alerts);
        btNearby.setSelected(find);
        btAttention.setSelected(video);
        btMine.setSelected(mine);
        SoftApplication.isHaikeHao = false;
        if (compositionType != 0) {
            ivHome.loop(false);
            ivHome.setComposition(homeComposition);
            compositionType = 0;
        }
        if (home) {
            if (currFrag != to) {
                ivHome.playAnimation();
            }
        } else {
            if (currFrag != to) {
                if (ivHome.isAnimating()) {
                    ivHome.cancelAnimation();
                }
                ivHome.setProgress(0);
            }
        }
        if (alerts) {
            if (currFrag != to) {
                ivAlerts.playAnimation();
            }
        } else {
            if (currFrag != to) {
                if (ivAlerts.isAnimating()) {
                    ivAlerts.cancelAnimation();
                }
                ivAlerts.setProgress(0);
            }
        }
        if (find) {
            if (currFrag != to) {
                SoftApplication.isHaikeHao = true;
                ivFind.playAnimation();
            }
        } else {
            if (currFrag != to) {
                if (ivFind.isAnimating()) {
                    ivFind.cancelAnimation();
                }
                ivFind.setProgress(0);
            }
        }
        if (video) {
            if (currFrag != to) {
                ivVideo.playAnimation();
            }
        } else {
            if (currFrag != to) {
                if (ivVideo.isAnimating()) {
                    ivVideo.cancelAnimation();
                }
                ivVideo.setProgress(0);
            }
        }
        if (mine) {
            if (currFrag != to) {
                ivMine.playAnimation();
            }
        } else {
            if (currFrag != to) {
                if (ivMine.isAnimating()) {
                    ivMine.cancelAnimation();
                }
                ivMine.setProgress(0);
            }
        }
    }

    /**
     * fragment 切换
     *
     * @param from
     * @param to   将要显示页面
     */
    public void switchContent(Fragment from, Fragment to) {
        if (currFrag != to) {
            currFrag = to;
            FragmentTransaction transaction = manager.beginTransaction();
            try {
                if (!to.isAdded()) { // 先判断是否被add过
                    transaction.hide(from).add(R.id.fragment_container, to).commit(); // 隐藏当前的fragment，add下一个到Activity中
                } else {
                    transaction.hide(from).show(to).commit(); // 隐藏当前的fragment，显示下一个
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            if (to == frag1) {
                frag1.refresh();
                startRefreshAnimation();
            }
            if (to == frag2) {
                frag2.refresh();
            }
            if (to == frag3) {
                frag3.doClickRefresh();
            }

            if (to == frag4) {
                frag4.refresh();
            }
        }
    }

    /**
     * 0：normal
     * 1：刷新
     * 2：提示
     */
    private int compositionType;

    public void startRefreshAnimation() {
        if (!"2".equals(ThemeConfig.getInstance().mainTheme) && currFrag == frag1) {
            if (compositionType != 1) {
                ivHome.setComposition(refreshComposition);
                ivHome.loop(true);
                compositionType = 1;
            }
            if (!ivHome.isAnimating()) {
                ivHome.playAnimation();
            }
        }
    }

    public void startTipAnimation() {
        if (!"2".equals(ThemeConfig.getInstance().mainTheme) && currFrag == frag1) {
            if (compositionType != 2) {
                ivHome.setComposition(tipComposition);
                ivHome.loop(false);
                compositionType = 2;
                if (!ivHome.isAnimating()) {
                    ivHome.playAnimation();
                }
            }
        }
    }

    public void finishRefreshAnimation() {
        if (!"2".equals(ThemeConfig.getInstance().mainTheme) && currFrag == frag1) {
            if (ivHome.isAnimating()) {
                ivHome.cancelAnimation();
            }
            if (compositionType != 0) {
                ivHome.loop(false);
                ivHome.setProgress(1);
                ivHome.setComposition(homeComposition);
                compositionType = 0;
            }
        }
    }

    public void finishTipAnimation() {
        if (!"2".equals(ThemeConfig.getInstance().mainTheme) && currFrag == frag1) {
            if (ivHome.isAnimating()) {
                ivHome.cancelAnimation();
            }
            if (compositionType != 0) {
                ivHome.loop(false);
                ivHome.setProgress(1);
                ivHome.setComposition(tipComposition);
                compositionType = 2;
            }
        }
    }

    /**
     * fragment 切换
     *
     * @param from
     * @param to   将要显示页面
     */
    public void switchContent(Fragment from, Fragment to, Bundle bundle) {
        if (bundle != null) {
            switchContentBundle(from, to, bundle);
        } else {
            if (currFrag != to) {
                switchContentBundle(from, to, bundle);
            }
        }
    }

    public void switchContentBundle(Fragment from, Fragment to, Bundle bundle) {
        currFrag = to;
        if (to != null) {
            to.setArguments(bundle);
        }
        FragmentTransaction transaction = manager.beginTransaction();
        if (!to.isAdded()) { // 先判断是否被add过
            transaction.hide(from).add(R.id.fragment_container, to).commit(); // 隐藏当前的fragment，add下一个到Activity中
        } else {
            transaction.hide(from).show(to).commit(); // 隐藏当前的fragment，显示下一个
        }
    }

    /**
     * 语言切换刷新
     */
    public void changeLanguage() {
        Intent intent = new Intent(this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
//        btHome.setText(R.string.home);
//        btNearby.setText(R.string.nearby);
//        btAttention.setText(R.string.attention);
//        btMine.setText(R.string.mine);
//        if (frag1 != null) {
//            frag1.switchLanguage();
//        }
//        if (frag2 != null) {
//            frag2.switchLanguage();
//        }
//        if (frag3 != null) {
//            frag3.switchLanguage();
//        }
//        if (frag4 != null) {
//            frag4.switchLanguage();
//        }
    }

    /**
     * 设置夜间属性
     */
    public void initNightModeTheme(String mode) {
//        if (Constants.MODE_NIGHT.equals(mode)) {
//            llAll.setBackgroundColor(getResources().getColor(R.color.night_page_base));
//            llBottom.setBackgroundColor(getResources().getColor(R.color.night_bg_content));
//        } else {
        llAll.setBackgroundColor(getResources().getColor(R.color.white));
        llBottom.setBackgroundColor(getResources().getColor(R.color.color_F9FAFD));
//        }
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == RESULT_LOGIN && resultCode == Activity.RESULT_OK) {
            setCurrentPage(4);
        }

        if (resultCode == RESULT_OK && requestCode == AlertsFragment.CALENDAR_CODE) {
            if (frag2 != null) {
                String selectDate = data.getStringExtra("selectDate");
                frag2.setJumpDate(selectDate);
            }
        }

    }

    /**
     * 退出应用
     */
    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == KeyEvent.KEYCODE_BACK) {
            exitBy2Click();
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }

    /**
     * 初始化当前app内的主题
     */
/*
    public void initTheme() {
        if (Constants.MODE_NIGHT.equals(SharedPrefHelper.getInstance(this).getNightMode())) {
            setTheme(R.style.ThemeNight);
        } else {
            setTheme(R.style.ThemeDay);
        }
    }
*/
    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        if (newConfig.orientation == Configuration.ORIENTATION_PORTRAIT) {
            lltabbottom.setVisibility(View.VISIBLE);
            AppUtils.showBottomUIMenu(MainActivity.this);
        } else {
            lltabbottom.setVisibility(View.GONE);
            AppUtils.hideBottomUIMenu(MainActivity.this);
        }
    }


    /**
     * 跳转到视频录制界面, 不经过视频参数设置, 参数取默认值
     * 在{@link LittleVideoParamConfig.Recorder}
     * 中进行配置
     *
     * @param circleBean
     */
    private void jumpToRecorder(CircleBean circleBean) {
        final AlivcRecordInputParam recordInputParam = new AlivcRecordInputParam.Builder()
                .setResolutionMode(LittleVideoParamConfig.Recorder.RESOLUTION_MODE)
                .setRatioMode(LittleVideoParamConfig.Recorder.RATIO_MODE)
                .setMaxDuration(LittleVideoParamConfig.Recorder.MAX_DURATION)
                .setMinDuration(LittleVideoParamConfig.Recorder.MIN_DURATION)
                .setVideoQuality(RecorderConfig.Companion.getInstance().getVideoQuality())
                .setGop(LittleVideoParamConfig.Recorder.GOP)
                .setVideoCodec(RecorderConfig.Companion.getInstance().getCodec())
                .build();
        if (circleBean != null) {
            UserData.setCircleBean(circleBean);
        }
        AlivcSvideoRecordActivity.startRecord(MainActivity.this, recordInputParam);
        overridePendingTransition(R.anim.bottom_open, R.anim.bottom_open_in);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        PermissonDialog.releaseInstance();
        PermissonDialog.releaseInstance();
        boolean isAllGranted = true;
        // 判断是否所有的权限都已经授予了
        for (int grant : grantResults) {
            if (grant != PackageManager.PERMISSION_GRANTED) {
                isAllGranted = false;
                break;
            }
        }

        if (requestCode == PERMISSION_REQUEST_CODE) {
            if (isAllGranted) {
                // 如果所有的权限都授予了
                Bundle bundle = new Bundle();
                bundle.putString("type", "0");
                TransitIntent.intentRefreshActivity(MainActivity.this, bundle);
            } else {
                // 弹出对话框告诉用户需要权限的原因, 并引导用户去应用权限管理中手动打开权限按钮
                showPermissionDialog();
            }
        }
        if (requestCode == HomeFragment.PERMISSION_REQUEST_HOMECODE) {
            if (isAllGranted) {
                // 如果所有的权限都授予了
                TransitIntent.intentScanAty();
            } else {
                // 弹出对话框告诉用户需要权限的原因, 并引导用户去应用权限管理中手动打开权限按钮
                showPermissionDialog();
            }
        }
        if (requestCode == NOTIFY_PERMISSION_REQUEST_CODE && isAllGranted) {
            SharedPrefHelper.getInstance(this).saveNotificationPermission(true);
            if (isAllGranted && pushDataList != null && pushDataList.size() > 0 && pushDataList.get(0) != null) {
                for (int i = 0; i < pushDataList.size(); i++) {
                    PushData pushData = pushDataList.get(i);
                    JpushNotifictionUtil.sendNotification(this, StringUtil.setStrText(pushData.getTitle()), StringUtil.setStrText(pushData.getContent()), pushData);
                }
                pushDataList = null;
            }
        }
    }

    private void showPermissionDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage(getString(com.aliyun.apsara.alivclittlevideo.R.string.app_name) + "需要访问 \"位置读写权限\",否则会影响获取位置的功能使用, 请到 \"应用信息 -> 权限\" 中设置！");
        builder.setPositiveButton("去设置", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                Intent intent = new Intent();
                intent.setAction(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                intent.addCategory(Intent.CATEGORY_DEFAULT);
                intent.setData(Uri.parse("package:" + getPackageName()));
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                intent.addFlags(Intent.FLAG_ACTIVITY_NO_HISTORY);
                intent.addFlags(Intent.FLAG_ACTIVITY_EXCLUDE_FROM_RECENTS);
                startActivity(intent);
            }
        });
        builder.setCancelable(false);
        builder.setNegativeButton("暂不设置", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
            }
        });
        if (null == openAppDetDialog) {
            openAppDetDialog = builder.create();
        }
        if (null != openAppDetDialog && !openAppDetDialog.isShowing()) {
            openAppDetDialog.show();
        }
    }

    @Override
    public void setProductProtocol(ProtocolBeanAbstract protocolBeanAbstract) {
        ProtocolBeanAbstract.DataBean data = protocolBeanAbstract.getData();
        SecretDailog secretDailog = new SecretDailog(this, data);
        Window window = secretDailog.getWindow();
        //设置弹出位置
        window.setGravity(Gravity.TOP);
        int matchParent = ViewGroup.LayoutParams.MATCH_PARENT;//父布局的宽度
        Window dialogWindow = secretDailog.getWindow();
        dialogWindow.setGravity(Gravity.CENTER);
        WindowManager.LayoutParams lp = dialogWindow.getAttributes();
        lp.width = matchParent;
        lp.height = matchParent;
        lp.x = matchParent;
        lp.y = -((UiUtils.dpToPx(this, 71) - AppUtils.getStatusBarHeight(this)) / 2);  //设置出现的高度，距离顶部
        window.setAttributes(lp);
        window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        secretDailog.show();
        secretDailog.setICallback(new IAdapterListener() {
            @Override
            public void onClick(Object o, int position) {
                beginMainData();
            }
        });
    }


    /**
     * 跳转到设置-允许安装未知来源-页面
     */
    @RequiresApi(api = Build.VERSION_CODES.O)
    private void startInstallPermissionSettingActivity() {
        //注意这个是8.0新API
        Intent intent = new Intent(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
    }

    public PlayService getPlayService() {
        return SoftApplication.getPlayService();
    }

    public void setpublishDialog() {
        setpublishDialog(null);
    }

    protected void setpublishDialog(CircleBean circleBean) {
        if (UserData.getNowToken() != null) {
            if (StringUtil.canJumpPersonal(UserData.getUserInfo())) {
                PublishDailog publishDialog = new PublishDailog(this, R.style.dialog_style, new PublishDailog.MyCallBack() {
                    @Override
                    public void novelty() {
                        if (getPlayService() != null && getPlayService().isPlaying()) {
                            getPlayService().pause();
                        }
                        Bundle bundle = new Bundle();
                        bundle.putString("type", "0");
                        if (circleBean != null) bundle.putSerializable("circleBean", circleBean);
                        TransitIntent.intentRefreshActivity(MainActivity.this, bundle);
                        dialogDismiss();
                    }

                    @Override
                    public void huodong() {
                        if (getPlayService() != null && getPlayService().isPlaying()) {
                            getPlayService().pause();
                        }
                        TransitIntent.intentActActivtiy();
                        dialogDismiss();
                    }

                    @Override
                    public void video() {
                        if (getPlayService() != null && getPlayService().isPlaying()) {
                            getPlayService().pause();
                        }
//                            5.0.2之前的拍视频
//                            new RecordVideoSelectDialog(MainActivity.this).show();
                        // 打开视频录制,短视频sdk，暂时只支持api 18以上的版本
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR2) {
                            jumpToRecorder(circleBean);
                        } else {
                            ToastUtils.show(MainActivity.this, "手机版本过低，暂不支持录制");
                        }
                        dialogDismiss();
                    }

                    @Override
                    public void dismiss() {
                        dialogDismiss();
                    }
                });
                publishDialog.show();
                publishDialog.setActivityIsVisible(false);
            }
        } else {
            TransitIntent.intentLoginActivity(this, null);
        }
    }

    /**
     * /**
     * AlarmManager：简单轮询但耗电，（android14需要时钟动态权限，用户体验不友好）
     * WorkManager：稳健但报错，最小间隔15分钟。
     * JobScheduler：灵活但只针对API 21生效，最小间隔15分钟。
     * ScheduledExecutorService，后台只有几分钟的保活，几分钟后不再轮询
     * 经对比和勇哥沟通，决定使用第二种---第二种不一定能报活15分钟，经常失效
     * 所以还是得ScheduledExecutorService，如果想一直收到消息，自己去设置电池优化，且app可后台运行
     * <p>
     * 增加抓取异常的方法，防止部分手机适配问题闪退
     * 1、没有通知权限则跳转去设置，但是设置完成后无法监听或者说监听并不准确
     * 2、所以一直轮询，但是只有有通知权限时才执行轮询里请求数据的任务，这样，随时开权限随时可以请求新消息
     * <p>
     * <p>
     * 20240805  再次更换成WorkManager方式
     * 20240806   WorkManager15分钟也不靠谱--再次换成WorkManager，和勇哥商量，还是这个最合适
     * 发现WorkManager 受充电影响才发消息，所以两个一起用
     * <p>
     * 20240812  因为隐私问题，WorkManager先不用了
     */
    private void setPollingMessageNotification() {

        scheduler = Executors.newScheduledThreadPool(1);
        scheduleFetchDataTask();

    }

    /**
     * 为什么要先取消任务再创建任务，是因为需要随时更新pollingTime
     */
    public void scheduleFetchDataTask() {
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        if (scheduler == null) {
            return;
        }
        scheduledFuture = scheduler.scheduleAtFixedRate(new Runnable() {
            @Override
            public void run() {
                /**
                 * 防止后台切换前台后突然一起请求憋在一起的接口，会出现重复
                 */
                if (AppUtils.isFastClickNoToast()) {
                    getPresenter().getJPushMessage(MainActivity.this);
                }
            }
        }, pollingTime, pollingTime, TimeUnit.SECONDS);
    }

    private void showMessageNotificationDialog(final Context context) {
        if (dialog == null || !dialog.isShowing()) {
            dialog = new Dialog(this, R.style.dialog_update);
            LayoutInflater inflater = (LayoutInflater) this.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            View diaView = inflater.inflate(R.layout.dialog_message_notification, null);
            StringUtil.setViewGray(diaView);
            TextView tvOpen = diaView.findViewById(R.id.tv_open);
            ImageView ivCancel = diaView.findViewById(R.id.iv_cancel);
            dialog.setContentView(diaView);
            dialog.setCanceledOnTouchOutside(false);// 设置点击屏幕Dialog不消失
            dialog.setCancelable(false);
            Window window = dialog.getWindow();
            window.setGravity(Gravity.TOP);
            int matchParent = ViewGroup.LayoutParams.MATCH_PARENT;//父布局的宽度
            Window dialogWindow = dialog.getWindow();
            dialogWindow.setGravity(Gravity.CENTER);
            WindowManager.LayoutParams lp = dialogWindow.getAttributes();
            lp.width = matchParent;
            lp.height = matchParent;
            lp.x = matchParent;
            window.setAttributes(lp);
            window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            dialog.show();

            SharedPrefHelper.getInstance(this).saveNotificationOpen(true);
            tvOpen.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    gotoSet();
                    dialog.dismiss();
                }
            });
            ivCancel.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dialog.dismiss();
                }
            });
        }

    }

    private void gotoSet() {
        Intent intent = new Intent();
        if (Build.VERSION.SDK_INT >= 26) {
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("android.provider.extra.APP_PACKAGE", this.getPackageName());
        } else if (Build.VERSION.SDK_INT >= 21) {
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("app_package", this.getPackageName());
            intent.putExtra("app_uid", this.getApplicationInfo().uid);
        } else {
            // 其他
            intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts("package", this.getPackageName(), null));
        }
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
    }

    /**
     * * 这里是你的轮询逻辑，比如从服务器获取数据
     */
    @Override
    public void getJPushMessageSucc(List<PushData> pushDataList) {
        /**
         *  开启通知提示弹窗先return然后下次再发送同一条消息，保证同意或者不同意开启消息栏都可以再次请求上次的接口
         */
        if (!SharedPrefHelper.getInstance(this).getNotificationOpen() && !JpushUtil.isNotificationEnabled(this)) {
            showMessageNotificationDialog(MainActivity.this);
            return;
        }
        if (JpushUtil.isNotificationEnabled(this)) {
            /**
             * 发送通知
             */
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && !PermissionUtils.checkPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                    && !SharedPrefHelper.getInstance(this).getNotificationPermission()) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                        !PermissionUtils.checkPermission(this, Manifest.permission.POST_NOTIFICATIONS)) {
                    this.pushDataList = pushDataList;
                    ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.POST_NOTIFICATIONS}, NOTIFY_PERMISSION_REQUEST_CODE);
                }
            } else {
                for (int i = 0; i < pushDataList.size(); i++) {
                    PushData pushData = pushDataList.get(i);
                    JpushNotifictionUtil.sendNotification(this, StringUtil.setStrText(pushData.getTitle()), StringUtil.setStrText(pushData.getContent()), pushData);
                }
            }
            /**
             * 再次轮询
             */
            if (pushDataList.get(0) != null) {
                SharedPrefHelper.getInstance(SoftApplication.softApplication).saveJpushLasttime(pushDataList.get(0).getSendTime());
                long pollingTime = pushDataList.get(0).getPollingTime();
                if (this.pollingTime != pollingTime) {
                    scheduleFetchDataTask();
                }
            }
        }
    }

    /**
     * 因为WelcomeActivity的特殊性，放在BaseActivity里面总是触发 WelcomeActivity的 Jzvd.releaseAllVideos();
     * 导致回到应用时视频处于暂停状态，所有Jzvd.goOnPlayOnResume();放在了自己的Activity
     */
    @Override
    protected void onResume() {
        /**
         * app桌面角标启动即清零
         */
        if (SharedPrefHelper.getInstance(this).getFirstProtocol()) {
            JpushNotifictionUtil.badgesCount = 0;
            ShortcutBadger.removeCount(this);
        }

        Utils.setIsMain(true);
        if (Utils.getIsUpdateDayNight()) {
            Utils.setIsUpdateDayNight(false);
            int readMode = mPreference.getDayNightMode();
            //是否是夜间模式
            if (readMode == 1) {
                changeToNight();
            } else {
                changeToDay();
            }
        }
        super.onResume();
    }

    @Override
    protected void onPause() {
        Utils.setIsMain(false);
        super.onPause();
        try {
            Jzvd.goOnPlayOnPause();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @Override
    protected void onDestroy() {
        // 退出时销毁定位
        EventBus.getDefault().unregister(this);
        super.onDestroy();
        // 停止定时任务
        try {
            if (scheduler != null) {
                scheduler.shutdown();
            }
            Jzvd.releaseAllVideos();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
