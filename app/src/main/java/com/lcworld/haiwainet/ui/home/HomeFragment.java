package com.lcworld.haiwainet.ui.home;

import android.Manifest;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;

import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.alibaba.android.arouter.launcher.ARouter;
import com.alibaba.sdk.android.oss.OSS;
import com.aliyun.common.global.AliyunTag;
import com.aliyun.svideo.common.utils.PermissionUtils;
import com.aliyun.svideo.common.utils.PermissonDialog;
import com.aliyun.svideo.common.utils.ScreenUtils;
import com.aliyun.svideo.common.utils.ThreadUtils;
import com.aliyun.svideo.editor.publish.ComposeFactory;
import com.aliyun.svideosdk.editor.AliyunIVodCompose;
import com.aliyun.svideosdk.editor.impl.AliyunVodCompose;
import com.flyco.tablayout.ImgSlidingTabLayout;
import com.flyco.tablayout.listener.OnTabSelectListener;
import com.google.android.material.appbar.AppBarLayout;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.cache.LitePalUtils;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.base.BaseFragment;
import com.lcworld.haiwainet.framework.manager.UIManager;
import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.DateUtils;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.ImageUtils;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.ScreenUtil;
//import com.lcworld.haiwainet.framework.util.SensorsUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ThemeConfig;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.framework.widget.NewsPaperViewPager;
import com.lcworld.haiwainet.framework.widget.gaosiutil.UtilScreenCapture;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.receiver.StickyEvent;
import com.lcworld.haiwainet.ui.circle.fragment.MyCircleNewsFragment;
import com.lcworld.haiwainet.ui.home.activity.ChannelActivity;
import com.lcworld.haiwainet.ui.home.activity.NewsPaperActivity;
import com.lcworld.haiwainet.ui.home.activity.SearchActivity;
import com.lcworld.haiwainet.ui.home.adapter.HomeFragmentStatePagerAdapter;
import com.lcworld.haiwainet.ui.home.bean.NewChannelBean;
import com.lcworld.haiwainet.ui.home.bean.NewChannelData;
import com.lcworld.haiwainet.ui.home.bean.TemplateTypeBean;
import com.lcworld.haiwainet.ui.home.bean.TopChannelBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdContentBean;
import com.lcworld.haiwainet.ui.home.busines.SensorViewWebNewsDetailEvent;
import com.lcworld.haiwainet.ui.home.busines.TipAnimate;
import com.lcworld.haiwainet.ui.home.fragment.AbroadFragment;
import com.lcworld.haiwainet.ui.home.fragment.ConsulFragment;
import com.lcworld.haiwainet.ui.home.fragment.HomeAttentionFragment;
import com.lcworld.haiwainet.ui.home.fragment.OtherFragment;
import com.lcworld.haiwainet.ui.home.fragment.RecommendFragment;
import com.lcworld.haiwainet.ui.home.fragment.SessionFragment;
import com.lcworld.haiwainet.ui.home.fragment.StudyAbroadFragment;
import com.lcworld.haiwainet.ui.home.fragment.WebFragment;
import com.lcworld.haiwainet.ui.home.fragment.newspapers.NewspapersFragment;
import com.lcworld.haiwainet.ui.home.model.HomeModel;
import com.lcworld.haiwainet.ui.home.modelimpl.HomeImpl;
import com.lcworld.haiwainet.ui.home.presenter.HomePresenter;
import com.lcworld.haiwainet.ui.home.response.SearchHotKeyResponse;
import com.lcworld.haiwainet.ui.home.view.BGAProgressBar;
import com.lcworld.haiwainet.ui.home.view.HomeView;
import com.lcworld.haiwainet.ui.main.MainActivity;
import com.lcworld.haiwainet.ui.main.activity.HttpParamsManager;
import com.lcworld.haiwainet.ui.main.bean.ImageAuthInfo;
import com.lcworld.haiwainet.ui.main.bean.PublishVideoParams;
import com.lcworld.haiwainet.ui.main.bean.VideoInfoBean;
import com.lcworld.haiwainet.ui.main.bean.VideoUploadBean;
import com.lcworld.haiwainet.ui.nearbyNew.WebViewActivity;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;
import com.lcworld.haiwainet.ui.utils.OSSManager;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import cn.jzvd.Jzvd;
import mvp.cn.common.DoClickRefreshMvpView;
import rx.Observable;
import rx.Subscriber;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 首页
 */
public class HomeFragment extends BaseFragment<HomeModel, HomeView, HomePresenter> implements HomeView, View.OnClickListener {

    private TextView etSearch;
    private ImgSlidingTabLayout tabLayout;
    private NewsPaperViewPager viewpage;
    private LinearLayout llMore;
    private ImageView ivColumn;
    private ImageView imgQrCode;
    private LinearLayout tabLinear;
    private HomeFragmentStatePagerAdapter mAdapter;
    //地址相关
    private ImageView ivLogo;
    private SharedPrefHelper mPreference;
    private String cityStr;
    private RelativeLayout rlPublish;
    private ImageView ivPublish;
    private TextView tvRefreshTip;
    private BGAProgressBar progressCircle;

    //搜索相关
    private RelativeLayout relSearch;
    private ImageView ivIconSearch;

    private Animation rotate;
    private View viewOccupy;
    private AppBarLayout appBarLayout;
    private LinearLayout llTopContent;
    private View viewTopDivider;
    private ImageView bgOccupy;

    private RelativeLayout rlSubscribePaper;
    private LinearLayout linSubscribePaper;
    private ImageView ivSubscribePaper, ivPaperClose;


    public static final int REQUEST_COLUMN = 1000;  //栏目
    private static final int REQUEST_COUNTRY = 0;
    public static final String SPECIAL_CHANNEL = "17";
    public static final int PERMISSION_REQUEST_HOMECODE = 0x1001;


    private int currentPage;
    //记录上一次滑动的positionOffsetPixels值
    private int lastValue = -1;
    private int mViewPagerIndex = -1;
    private boolean isLeft = true;

    private List<TopChannelBean> mList = new ArrayList<>();
    private List<NewChannelBean> showList;
    private List<NewChannelBean> hiddenList;
    private HomeAttentionFragment mediaFreshFragment;
    private MainActivity activity;

    /**
     * 系统授权设置的弹框
     */
    AlertDialog openAppDetDialog;
    private int paperPostion = -10;
    private boolean isOnResume = true;
    private LottieAnimationView publishLottie;
    private String linkUrl;
    private AdBean adBean;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container) {
        mView = inflater.inflate(R.layout.fra_home, container, false);
        return mView;
    }

    public void setActivity(MainActivity mainActivity) {
        this.activity = mainActivity;
    }

    @Override
    public HomePresenter createPresenter() {
        return new HomePresenter();
    }

    @Override
    public HomeModel createModel() {
        return new HomeImpl();
    }

    @Override
    public void initView(View view) {
        EventBus.getDefault().register(this);


        linSubscribePaper = view.findViewById(R.id.lin_subscribe_paper);
        rlSubscribePaper = view.findViewById(R.id.rl_subscribe_paper);
        ivSubscribePaper = view.findViewById(R.id.iv_subscribe_paper);
        ivPaperClose = view.findViewById(R.id.iv_paper_close);

        llTopContent = view.findViewById(R.id.ll_top_content);
        appBarLayout = view.findViewById(R.id.ll_app_bar);
        viewOccupy = view.findViewById(R.id.view_occupy);
        ivLogo = view.findViewById(R.id.iv_logo);
        rlPublish = view.findViewById(R.id.rl_publish);
        ivPublish = view.findViewById(R.id.iv_publish);
        progressCircle = view.findViewById(R.id.progress_circle);
        relSearch = view.findViewById(R.id.rel_search);
        llMore = view.findViewById(R.id.ll_more);
        tabLayout = view.findViewById(R.id.layout_top);
        tabLayout.setMarginTop(4);
        ivColumn = view.findViewById(R.id.iv_column);
        imgQrCode = view.findViewById(R.id.img_qr_code);
        tabLinear = view.findViewById(R.id.tab_linear);
        publishLottie = view.findViewById(R.id.publish_lottie);
        ivIconSearch = view.findViewById(R.id.iv_icon_search);
        etSearch = view.findViewById(R.id.et_search);
        etSearch.setMaxLines(1);
        etSearch.setEllipsize(TextUtils.TruncateAt.valueOf("END"));
        viewTopDivider = view.findViewById(R.id.view_top_divider);
        bgOccupy = view.findViewById(R.id.bg_occupy);
        ViewGroup.LayoutParams ivThemeLayoutParams = bgOccupy.getLayoutParams();
        ViewGroup.LayoutParams bgOccupyThemeLayoutParams = bgOccupy.getLayoutParams();
        AppBarLayout.LayoutParams layoutParams = (AppBarLayout.LayoutParams) llTopContent.getLayoutParams();
        if (Build.VERSION.SDK_INT >= 19) {
            layoutParams.topMargin = AppUtils.getStatusBarHeight(mActivity) - ScreenUtil.dip2px(mActivity, 44);
            AppBarLayout.LayoutParams layoutParams1 = (AppBarLayout.LayoutParams) viewOccupy.getLayoutParams();
            layoutParams1.height = ScreenUtil.dip2px(mActivity, 44);
            viewOccupy.setLayoutParams(layoutParams1);
            ivThemeLayoutParams.height = ScreenUtil.dip2px(mActivity, 44) * 2 + AppUtils.getStatusBarHeight(mActivity);
            bgOccupyThemeLayoutParams.height = AppUtils.getStatusBarHeight(mActivity) + ScreenUtil.dip2px(mActivity, 44);
        } else {
            layoutParams.topMargin = -ScreenUtil.dip2px(mActivity, 44);
            ivThemeLayoutParams.height = ScreenUtil.dip2px(mActivity, 44) * 2;
            bgOccupyThemeLayoutParams.height = ScreenUtil.dip2px(mActivity, 44);
        }
        bgOccupy.setLayoutParams(bgOccupyThemeLayoutParams);
        llTopContent.setLayoutParams(layoutParams);
        appBarLayout.addOnOffsetChangedListener((appBarLayout, verticalOffset) -> {
            int absVerticalOffset = Math.abs(verticalOffset);
            int totalScrollRange = appBarLayout.getTotalScrollRange();
            float rate = 1 - Float.intBitsToFloat(absVerticalOffset) / Float.intBitsToFloat(totalScrollRange);
            if (ivLogo.getAlpha() != rate) {
                ivLogo.setAlpha(rate);
                ivPublish.setAlpha(rate);
                relSearch.setAlpha(rate);
            }
            String themeColor = ((MainActivity) mActivity).getThemeColor();
            if ("0".equals(themeColor) || "1".equals(themeColor)) {
                if (verticalOffset > -viewOccupy.getHeight()) {
                    ThemeConfig.getInstance().setTopScrollerImg(getActivity(), bgOccupy, false);
                } else if (verticalOffset == -viewOccupy.getHeight()) {
                    ThemeConfig.getInstance().setTopScrollerImg(getActivity(), bgOccupy, true);
                }
            }
        });


        //发布相关
        rlPublish.setOnClickListener(this);
        ivSubscribePaper.setOnClickListener(this);
        ivPaperClose.setOnClickListener(this);

        publishLottie.addAnimatorListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                super.onAnimationEnd(animation);
                mActivity.runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        rlPublish.setEnabled(true);
                        ivPublish.setVisibility(View.VISIBLE);
                        publishLottie.setVisibility(View.GONE);
                        progressCircle.setVisibility(View.GONE);
                    }
                });

            }
        });

        mPreference = SharedPrefHelper.getInstance(getActivity());
        cityStr = mPreference.getCity();
        tvRefreshTip = view.findViewById(R.id.tv_refresh_tip);


        //搜索相关
        relSearch.setOnClickListener(this);
        viewpage = view.findViewById(R.id.viewpage);
        mAdapter = new HomeFragmentStatePagerAdapter(getChildFragmentManager(), mList);
        //        预加载  这个要放在setAdapter前面，不然会出现 fragment is already  add错误
        viewpage.setOffscreenPageLimit(3);

        viewpage.setAdapter(mAdapter);
        llMore.setOnClickListener(this);
        tabLinear.setOnClickListener(this);
        imgQrCode.setOnClickListener(this);

        mComposeClient = ComposeFactory.INSTANCE.getAliyunVodCompose();
        mComposeClient.init(mActivity);

        rotate = AnimationUtils.loadAnimation(mActivity, R.anim.rotating);
        rotate.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {

            }

            @Override
            public void onAnimationEnd(Animation animation) {
                //监听动画结束之后，弹出栏目页面
                UIManager.turnToActForresult(mActivity, ChannelActivity.class, REQUEST_COLUMN);
                mActivity.overridePendingTransition(R.anim.bottom_open, R.anim.bottom_open_in);
            }

            @Override
            public void onAnimationRepeat(Animation animation) {

            }
        });


        viewpage.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                if (mViewPagerIndex == position) {
                    //左滑
                    isLeft = true;
                } else {
                    //右滑
                    isLeft = false;
                }

            }

            @Override
            public void onPageSelected(int position) {
                currentPage = position;
                whenJumpPaper();
                if (mList != null && mList.size() > 0 && mList.get(currentPage) != null) {
                    Fragment fragment = mList.get(currentPage).getFragment();
                    if (!(fragment instanceof NewspapersFragment)) {//除了读报，其他fragment需要刷新
                        changeTheme();
//                        TopChannelBean topChannelBean = mList.get(currentPage);
//                        SensorsUtils.channelClick(topChannelBean.getColumnId(), topChannelBean.getName());
                    }

                    if (fragment instanceof RecommendFragment) {
                        linSubscribePaper.setVisibility(View.VISIBLE);
                    } else {
                        linSubscribePaper.setVisibility(View.GONE);
                    }
                }
            }

            @Override
            public void onPageScrollStateChanged(int state) {
                //state有三种状态下文会将，当手指刚触碰屏幕时state的值为1，我们就在这个时候给mViewPagerIndex 赋值。
                if (state == ViewPager.SCROLL_STATE_DRAGGING) {
                    mViewPagerIndex = viewpage.getCurrentItem();
                }

            }
        });
        tabLayout.setOnTabSelectListener(new OnTabSelectListener() {
            @Override
            public void onTabSelect(int position) {
//                currentPage = position;//这里值不切换，因为实际viewpager没切到这里
                jumpPaper(position);

            }

            @Override
            public void onTabReselect(int position) {
                refresh();
            }
        });
    }

    /**
     * viewpager滑动到读报时候的处理
     */
    private void whenJumpPaper() {
        if (isLeft && paperPostion == currentPage) {
            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    tabLayout.setCurrentTab(currentPage + 1);
                }
            }, 500);
            jumpPaper(paperPostion);
        }
        if (!isLeft && paperPostion == currentPage) {
            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    tabLayout.setCurrentTab(currentPage - 1);
                }
            }, 500);
            jumpPaper(paperPostion);
        }

    }

    private void jumpPaper(int position) {
        if (position == paperPostion) {
            Intent intent = new Intent(mActivity, NewsPaperActivity.class);
            Bitmap bitmap = ImageUtils.setFilterBlur(UtilScreenCapture.getDrawing(mActivity));
            EventBus.getDefault().postSticky(new MessageEvent(MessageEvent.Bitmap_SUCC, bitmap));
            mActivity.startActivity(intent);
            //bottom_open_in  这个换成0，会出现黑背景
            mActivity.overridePendingTransition(R.anim.bottom_open, R.anim.bottom_open_in);
        } else {
            viewpage.setCurrentItem(position);
        }

    }

    public void setRefreshTip(int refreshTip, int fragmentPosition) {
        if (fragmentPosition == currentPage && tvRefreshTip != null) {
            tvRefreshTip.setVisibility(View.VISIBLE);
            tvRefreshTip.setText("已为您加载了" + refreshTip + "条新信息");
            TipAnimate.animateTip(mActivity, tvRefreshTip, 110, 130);
        }
    }

    public void refresh() {
        appBarLayout.setExpanded(true);
        if (mList != null && mList.size() > 0) {
            Fragment fragment = mList.get(currentPage).getFragment();
            if (!(fragment instanceof NewspapersFragment)) {//除了读报，其他fragment需要刷新
                ((DoClickRefreshMvpView) fragment).doClickRefresh();
            }
        }

    }

    @Override
    public void dealLogicAfterInits() {
        //请求栏目数据
        getData();
        //搜索热词
        getSearchWorld();
    }

    private void getSearchWorld() {
        RetrofitUtils.getBaseAppInstance().searchHotWordData().subscribe(new RxSubscriberCallBack<SearchHotKeyResponse>(this) {

            @Override
            public void onFailed(String message) {
                return;
            }

            @Override
            public void onSuccess(SearchHotKeyResponse myResponse) {
                if (myResponse.getData() != null && myResponse.getData().size() > 0) {
                    etSearch.setText(myResponse.getData().get(0).getWord());
                }
            }
        });
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessage(MessageEvent event) {
        if (event != null) {
            if (event.getCode() == MessageEvent.LOGIN_SUCC_ || event.getCode() == MessageEvent.LOGIN_LOGOUT) {
                getData();
            } else if (event.getCode() == MessageEvent.REFRE_REFRESH_HOME_MODE) {
                String title = event.getParam1();
                final String position = event.getParam2();
                new Handler().post(new Runnable() {
                    @Override
                    public void run() {
                        jumpPaper(Integer.parseInt(position));
//                        viewpage.setCurrentItem(Integer.parseInt(position));

                    }
                });
            } else if (event.getCode() == MessageEvent.UPDATE_CHANNELS) {
                List catchChannels = (List) event.getData();
                if (event.getData1() != null) {
                    hiddenList = (List) event.getData1();
                }
                addData(catchChannels);
            } else if (event.getCode() == MessageEvent.REFRESH_PULISHVIDEO_PROGRESS) {
                publishVideoParams = (PublishVideoParams) event.getData();
                if (publishVideoParams != null) {
                    mVideoPath = publishVideoParams.mVideoPath;
                    ivPublish.setVisibility(View.GONE);
                    rlPublish.setEnabled(false);
                    publishLottie.setVisibility(View.GONE);
                    progressCircle.setVisibility(View.VISIBLE);
                    createObjectPath(null);
                    getPresenter().getVideoAuthInfo(StringUtil.setStrText(publishVideoParams.etPublisTitle), objectVideoName, objectVideoPath, objectImagePath);
                    if (publishVideoParams.coverList != null && publishVideoParams.coverList.size() > 0 && publishVideoParams.coverList.get(0) != null) {
                        EventBus.getDefault().post(new MessageEvent(MessageEvent.Publish_Cover, publishVideoParams.coverList.get(0)));
                    }
                }

            }
        }
    }

    /**
     * 改变主题颜色 0正常1红色2飘灰
     */
    public void changeTheme() {
        String reallyTheme = preSetTheme();
        if (bgOccupy != null) {
            ThemeConfig.getInstance().setTopImg(getActivity(), bgOccupy, reallyTheme);
        }
        if ("0".equals(reallyTheme) && !"0".equals(((MainActivity) mActivity).getThemeColor())) {
            if (ivPublish != null) {
                ivPublish.setImageResource(R.mipmap.icon_publish);
            }
            if (ivIconSearch != null) {
                ivIconSearch.setImageResource(R.mipmap.sousuo_white);
            }
            if (imgQrCode != null) {
                imgQrCode.setImageResource(R.mipmap.icon_qr_code);
            }
            if (etSearch != null) {
                etSearch.setTextColor(Color.WHITE);
            }
            if (ivLogo != null) {
                ivLogo.setImageResource(R.mipmap.logo);
            }
            if (relSearch != null) {
                relSearch.setBackgroundResource(R.drawable.shape_channel_gray_circle);
            }
            if (tabLayout != null) {
                tabLayout.setImgIndicator(R.mipmap.indicator);
            }
            publishLottie.setComposition(LottieComposition.Factory.fromFileSync(getActivity(), "publish_succ.json"));
        } else if ("1".equals(reallyTheme) && !"1".equals(((MainActivity) mActivity).getThemeColor())) {
            if (ivPublish != null) {
                ivPublish.setImageResource(R.mipmap.icon_publish_red);
            }
            if (ivIconSearch != null) {
                ivIconSearch.setImageResource(R.mipmap.search_glod);
            }
            if (imgQrCode != null) {
                imgQrCode.setImageResource(R.mipmap.saomiao_yellow);
            }
            if (etSearch != null) {
                etSearch.setTextColor(Color.parseColor("#FFE8BF"));
            }
            if (ivLogo != null) {
                ivLogo.setImageResource(R.mipmap.logo_yellow);
            }
            if (relSearch != null) {
                relSearch.setBackgroundResource(R.drawable.shape_channel_red_circle);
            }
            if (tabLayout != null) {
                tabLayout.setImgIndicator(R.mipmap.xuanzhong_red);
            }
            publishLottie.setComposition(LottieComposition.Factory.fromFileSync(getActivity(), "publish_succ_red.json"));
            progressCircle.setReachedColor(getActivity().getResources().getColor(R.color.F4D8A7));
            progressCircle.setTextColor(getActivity().getResources().getColor(R.color.F4D8A7));
            progressCircle.setUnReachedColor(getActivity().getResources().getColor(R.color.color_F4D8A7_80));

        } else if ("2".equals(reallyTheme) && !"2".equals(((MainActivity) mActivity).getThemeColor())) {
            if (ivPublish != null) {
                ivPublish.setImageResource(R.mipmap.icon_publish_grey);
            }
            if (ivIconSearch != null) {
                ivIconSearch.setImageResource(R.mipmap.sousuo_gray);
            }
            if (imgQrCode != null) {
                imgQrCode.setImageResource(R.mipmap.saomiao_gray);
            }
            if (etSearch != null) {
                etSearch.setTextColor(Color.parseColor("#A0A3AF"));
            }
            if (ivLogo != null) {
                ivLogo.setImageResource(R.mipmap.logo_black);
            }
            if (relSearch != null) {
                relSearch.setBackgroundResource(R.drawable.shape_channel_gray_circle_100);
            }
            if (tabLayout != null) {
                tabLayout.setImgIndicator(R.mipmap.xuanzhong_gray);
            }
            publishLottie.setComposition(LottieComposition.Factory.fromFileSync(getActivity(), "publish_succ_gray.json"));
            progressCircle.setReachedColor(getActivity().getResources().getColor(R.color.a434448));
            progressCircle.setTextColor(getActivity().getResources().getColor(R.color.a434448));
            progressCircle.setUnReachedColor(getActivity().getResources().getColor(R.color.color_98989C_80));
        }
        ((MainActivity) mActivity).setThemeColor(reallyTheme);
    }

    private String preSetTheme() {
        String reallyTheme = ThemeConfig.getInstance().mainTheme;
        ThemeConfig.getInstance().resetConfig();
        if (mList.size() > currentPage) {
            TemplateTypeBean templateTypeBean = mList.get(currentPage).getBean().getTemplateTypeBean();
            if (templateTypeBean != null) {//以单个频道主题为主
                String style = templateTypeBean.getStyle();
                String imgUrl = templateTypeBean.getImgUrl();
                if (!TextUtils.isEmpty(imgUrl)) {
                    ThemeConfig.getInstance().setImgResource(imgUrl);
                }
                if (!TextUtils.isEmpty(style)) {
                    reallyTheme = style;
                } else {
                    reallyTheme = ThemeConfig.getInstance().mainTheme;
                }
            }
        }
        return reallyTheme;
    }

    @Override
    public void onPause() {
        super.onPause();
    }


    public void getData() {
        getPresenter().column(mActivity, "PRD001");

    }

    @Override
    public void setData(List<NewChannelBean> list, List<NewChannelBean> hiddenList) {
        if (initNeedTurnOtherChannel) {
            setTurnData(list, hiddenList);
        }
        //请求数据成功后
        this.showList = list;
        this.hiddenList = hiddenList;
        addData(list, true);
    }

    private void setTurnData(List<NewChannelBean> list, List<NewChannelBean> hiddenList) {
        if (!TextUtils.isEmpty(needTurnChannelTemplateType) && !"channel".equals(needTurnChannelTemplateType)) {
            for (int i = 0; i < list.size(); i++) {
                NewChannelBean newChannelBean = list.get(i);
                if (newChannelBean != null && newChannelBean.getTemplateTypeBean() != null) {
                    if (StringUtil.setStrText(newChannelBean.getTemplateTypeBean().getTemplateType()).equals(needTurnChannelTemplateType)) {
                        initNeedTurnChannelPosition = i;
                        return;
                    }
                }
            }
            for (NewChannelBean bean : hiddenList) {
                TemplateTypeBean templateTypeBean = bean.getTemplateTypeBean();
                if (templateTypeBean != null && templateTypeBean.getTemplateType().equals(needTurnChannelTemplateType)) {
                    hiddenList.remove(bean);
                    list.add(bean);
                    initNeedTurnChannelPosition = list.size() - 1;
                    saveChannel(list, hiddenList);
                    return;
                }
            }
        } else if (!TextUtils.isEmpty(needTurnChannelId)) {
            for (int i = 0; i < list.size(); i++) {
                NewChannelBean newChannelBean = list.get(i);
                if (newChannelBean != null && newChannelBean.getChannelCode() != null && newChannelBean.getChannelCode().equals(needTurnChannelId)) {
                    initNeedTurnChannelPosition = i;
                    return;
                }
            }
            for (NewChannelBean bean : hiddenList) {
                if (bean != null && bean.getChannelCode() != null && bean.getChannelCode().equals(needTurnChannelId)) {
                    hiddenList.remove(bean);
                    list.add(bean);
                    initNeedTurnChannelPosition = list.size() - 1;
                    saveChannel(list, hiddenList);
                    return;
                }
            }
        }
    }

    /**
     * 添加数据
     */
    public void addData(List<NewChannelBean> list) {
        addData(list, false);
    }

    public void addData(List<NewChannelBean> list, Boolean isReQuest) {
        String originColumnId = null;
        if (mList != null && mList.size() > 0) {
            TopChannelBean topChannelBean = mList.get(currentPage);
            originColumnId = topChannelBean.getColumnId();
        }

        mList.clear();
        showList = list;
        for (int i = 0; i < list.size(); i++) {
            addColumn(i, list.get(i));
        }
        changeTheme();
        mAdapter.notifyDataSetChanged();
        tabLayout.setViewPager(viewpage);

        if (isReQuest) {
            tabLayout.setCurrentTab(0);
        } else {
            int position = 0;
            for (int i = 0; i < mList.size(); i++) {
                TopChannelBean topChannelBean1 = mList.get(i);
                if (StringUtil.setStrText(originColumnId).equals(topChannelBean1.getColumnId())) {
                    position = i;
                    break;
                }
            }
            if (position == paperPostion) {
                tabLayout.setCurrentTab(0);
            } else {
                tabLayout.setCurrentTab(position);
            }
        }
        if (initNeedTurnOtherChannel) {
            viewpage.setCurrentItem(initNeedTurnChannelPosition);
            initNeedTurnOtherChannel = false;
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        Bundle bundle = getArguments();
        if (bundle == null || !bundle.getBoolean("fromeSplash", false)) {
            isOnResume = true;
        }

        if (isOnResume) {
            jumpAttention();
        }
    }

    /**
     * 初始化时是否转到其他频道
     */
    private boolean initNeedTurnOtherChannel;
    private String needTurnChannelId;
    private String needTurnChannelTemplateType;
    private int initNeedTurnChannelPosition;

    private void jumpAttention() {
        Bundle bundle = getArguments();
        if (bundle != null && bundle.getBoolean("fromeSplash", false)) {
            String rootType = bundle.getString("rootType", null);
            initNeedTurnOtherChannel = true;
            needTurnChannelTemplateType = bundle.getString("templateType");
            needTurnChannelId = bundle.getString("channelId");
            if (!TextUtils.isEmpty(rootType)) {
                setTemplateType();
            }
            setArguments(null);
        } else if (showList != null && showList.size() > 0) {
            /**
             * 跳转相关频道
             */
            if (bundle != null && bundle.getString("jumpType") != null) {
                String jumpType = bundle.getString("jumpType");
                setTemplateType(jumpType, bundle);
            }
            setArguments(null);
        }
    }

    private void setTemplateType() {
        if (!TextUtils.isEmpty(needTurnChannelTemplateType) && Constants.JUMP_NEWSPAPER.equals(needTurnChannelTemplateType)) {
            needTurnChannelTemplateType = null;
            needTurnChannelId = null;
            isOnResume = false;
            Intent intent = new Intent(mActivity, NewsPaperActivity.class);
            Bitmap bitmap = ImageUtils.setFilterBlur(UtilScreenCapture.getDrawing(mActivity));
            EventBus.getDefault().postSticky(new MessageEvent(MessageEvent.Bitmap_SUCC, bitmap));
            mActivity.startActivity(intent);
            mActivity.overridePendingTransition(R.anim.bottom_open, R.anim.bottom_open_in);
            return;
        }
        if (!TextUtils.isEmpty(needTurnChannelTemplateType) && !"channel".equals(needTurnChannelTemplateType)) {
            if (showList == null || hiddenList == null) {
                return;
            }
            for (int i = 0; i < showList.size(); i++) {
                NewChannelBean newChannelBean = showList.get(i);
                if (newChannelBean != null && newChannelBean.getTemplateTypeBean() != null) {
                    if (StringUtil.setStrText(newChannelBean.getTemplateTypeBean().getTemplateType()).equals(needTurnChannelTemplateType)) {
                        viewpage.setCurrentItem(i);
                        return;
                    }
                }
            }
            for (NewChannelBean bean : hiddenList) {
                TemplateTypeBean templateTypeBean = bean.getTemplateTypeBean();
                if (templateTypeBean != null && templateTypeBean.getTemplateType().equals(needTurnChannelTemplateType)) {
                    hiddenList.remove(bean);
                    showList.add(bean);
                    saveChannel(showList, hiddenList);
                    TopChannelBean topChannelBean = new TopChannelBean();
                    topChannelBean.setColumnId(bean.getChannelCode());
                    topChannelBean.setName(bean.getChannelName());
                    topChannelBean.setBean(bean);
                    StudyAbroadFragment studyAbroadFragment = new StudyAbroadFragment();
                    Bundle bundle = new Bundle();
                    bundle.putString(Constants.KEY_COLUMNID, bean.getChannelCode());
                    bundle.putString(Constants.KEY_COLUMNNAME, bean.getChannelName());
                    studyAbroadFragment.setArguments(bundle);
                    topChannelBean.setFragment(studyAbroadFragment);
                    mList.add(topChannelBean);
                    mAdapter.notifyDataSetChanged();
                    tabLayout.setViewPager(viewpage);
                    viewpage.setCurrentItem(mList.size() - 1);
                    return;
                }
            }
        } else if (!TextUtils.isEmpty(needTurnChannelId)) {
            if (showList == null || hiddenList == null) {
                return;
            }
            for (int i = 0; i < showList.size(); i++) {
                NewChannelBean newChannelBean = showList.get(i);
                if (newChannelBean != null && newChannelBean.getChannelCode() != null && newChannelBean.getChannelCode().equals(needTurnChannelId)) {
                    viewpage.setCurrentItem(i);
                    return;
                }
            }
            for (NewChannelBean bean : hiddenList) {
                if (bean != null && bean.getChannelCode() != null && bean.getChannelCode().equals(needTurnChannelId)) {
                    hiddenList.remove(bean);
                    showList.add(bean);
                    saveChannel(showList, hiddenList);
                    TopChannelBean topChannelBean = new TopChannelBean();
                    topChannelBean.setColumnId(bean.getChannelCode());
                    topChannelBean.setName(bean.getChannelName());
                    topChannelBean.setBean(bean);
                    StudyAbroadFragment studyAbroadFragment = new StudyAbroadFragment();
                    Bundle bundle = new Bundle();
                    bundle.putString(Constants.KEY_COLUMNID, bean.getChannelCode());
                    bundle.putString(Constants.KEY_COLUMNNAME, bean.getChannelName());
                    studyAbroadFragment.setArguments(bundle);
                    topChannelBean.setFragment(studyAbroadFragment);
                    mList.add(topChannelBean);
                    mAdapter.notifyDataSetChanged();
                    tabLayout.setViewPager(viewpage);
                    viewpage.setCurrentItem(mList.size() - 1);
                    return;
                }
            }
        }
    }

    private void setTemplateType(String templateType, Bundle bundle) {
        for (int i = 0; i < showList.size(); i++) {
            NewChannelBean newChannelBean = showList.get(i);
            if (newChannelBean != null && newChannelBean.getTemplateTypeBean() != null) {
                if (StringUtil.setStrText(newChannelBean.getTemplateTypeBean().getTemplateType()).equals(templateType)) {
                    viewpage.setCurrentItem(i);
                    if (Constants.JUMP_REFRESH.equals(templateType) && mediaFreshFragment != null) {
                        BaseSearchBean baseSearchBean = (BaseSearchBean) bundle.getSerializable("baseSearchBean");
                        if (baseSearchBean != null) {
                            mediaFreshFragment.setBaseSearchBean(baseSearchBean);
                        }
                    }
                    return;
                }
            }
        }
        viewpage.setCurrentItem(0);
        //   21-11-30  当showList频道没有这个频道的时候，跳到推荐那，不跳到最后一个
//        if (hiddenList != null && hiddenList.size() > 0) {
//            for (NewChannelBean bean : hiddenList) {
//                TemplateTypeBean templateTypeBean = bean.getTemplateTypeBean();
//                if (templateTypeBean != null && templateTypeBean.getTemplateType().equals(templateType)) {
//                    hiddenList.remove(bean);
//                    showList.add(bean);
//                    saveChannel(showList, hiddenList);
//                    TopChannelBean topChannelBean = new TopChannelBean();
//                    topChannelBean.setColumnId(bean.getChannelCode());
//                    topChannelBean.setName(bean.getChannelName());
//                    topChannelBean.setBean(bean);
//                    StudyAbroadFragment studyAbroadFragment = new StudyAbroadFragment();
//                    bundle = new Bundle();
//                    bundle.putString(Constants.KEY_COLUMNID, bean.getChannelCode());
//                    bundle.putString(Constants.KEY_COLUMNNAME, bean.getChannelName());
//                    studyAbroadFragment.setArguments(bundle);
//                    topChannelBean.setFragment(studyAbroadFragment);
//                    mList.add(topChannelBean);
//                    mAdapter.notifyDataSetChanged();
//                    tabLayout.setViewPager(viewpage);
//                    viewpage.setCurrentItem(mList.size() - 1);
//                    break;
//                }
//            }
//        }
    }

    private void saveChannel(List<NewChannelBean> showList, List<NewChannelBean> hiddenList) {
        NewChannelData data = new NewChannelData();
        data.setShowList(showList);
        data.setHiddenList(hiddenList);
        LitePalUtils.getInstance().saveChannel(data);
        Observable observable = RetrofitUtils.getBaseAppInstance().saveColumn(showList);
        observable.subscribe(new Subscriber<BaseResponse>() {
            @Override
            public void onCompleted() {
            }

            @Override
            public void onError(Throwable e) {
            }

            @Override
            public void onNext(BaseResponse mResponse) {
            }
        });
    }

    public void notifyDataChange() {
        if (recommendFragment != null) {
            recommendFragment.notifyChange();
        }
    }

    private RecommendFragment recommendFragment;
    private ConsulFragment consulFragment;

    public void addColumn(int i, NewChannelBean bean) {
        TopChannelBean topChannelBean = new TopChannelBean();
        topChannelBean.setColumnId(bean.getChannelCode());
        topChannelBean.setName(bean.getChannelName());
        topChannelBean.setBean(bean);
        Bundle bundle = new Bundle();
        bundle.putString(Constants.KEY_COLUMNID, bean.getChannelCode());
        bundle.putString(Constants.KEY_COLUMNNAME, bean.getChannelName());
        switch (bean.getChannelCode()) {
            case "60": //两会
                SessionFragment sessionFragment = new SessionFragment();
                topChannelBean.setFragment(sessionFragment);

                break;
            default:
                TemplateTypeBean templateTypeBean = bean.getTemplateTypeBean();
                if (templateTypeBean == null) {
                    OtherFragment otherFragment = new OtherFragment();
                    otherFragment.setArguments(bundle);
                    topChannelBean.setFragment(otherFragment);
                    break;
                }
                switch (StringUtil.setStrText(templateTypeBean.getTemplateType())) {
                    case Constants.JUMP_HOME_RECOMMEND:
                        if (recommendFragment == null) {
                            recommendFragment = new RecommendFragment(this);
                        }
                        topChannelBean.setFragment(recommendFragment);
                        break;
                    case Constants.JUMP_LINGSHI:
                        ConsulFragment consulFragment = new ConsulFragment();
                        bundle.putString(Constants.KEY_CHANNELCODE, bean.getChannelCode());
                        bundle.putString(Constants.KEY_COLUMNID, bean.getTemplateTypeBean().getData());
                        bundle.putString(Constants.KEY_TIXING_URL, bean.getTemplateTypeBean().getTixingUrl());
                        consulFragment.setArguments(bundle);
                        topChannelBean.setFragment(consulFragment);
                        break;
                    case Constants.JUMP_NEWSPAPER: //读报--把活动类型删除了（和勇哥沟通）
                        paperPostion = i;
                        NewspapersFragment newsPapersfragment = (NewspapersFragment) ARouter.getInstance()
                                .build(ConstantUtils.FRAGMENT_HOME_NEWSPAPERSFRAGMENT)
                                .navigation();
                        topChannelBean.setFragment(newsPapersfragment);
                        break;
                    case Constants.JUMP_LIUXUE:
                        StudyAbroadFragment studyAbroadFragment = new StudyAbroadFragment();
                        studyAbroadFragment.setArguments(bundle);
                        topChannelBean.setFragment(studyAbroadFragment);
                        break;
                    case Constants.JUMP_FORWORD:
                        AbroadFragment abroadFragment = new AbroadFragment();
                        abroadFragment.setArguments(bundle);
                        topChannelBean.setFragment(abroadFragment);
                        break;
                    case Constants.JUMP_H5:
                        WebFragment webFragment = new WebFragment();
                        bundle.putString("linkUrl", bean.getLinkUrl());
                        webFragment.setArguments(bundle);
                        topChannelBean.setFragment(webFragment);
                        break;
                    case Constants.JUMP_REFRESH:
                        mediaFreshFragment = new HomeAttentionFragment();
                        bundle.putInt("searchType", 78);
                        bundle.putBoolean("showNoAttentionBtn", true);
                        mediaFreshFragment.setArguments(bundle);
                        topChannelBean.setFragment(mediaFreshFragment);
                        break;
                    case Constants.JUMP_SPICAL:
                        OtherFragment specialFragment = new OtherFragment();
                        bundle.putString("contentType", Constants.TYPE_SPECIAL);
                        specialFragment.setArguments(bundle);
                        topChannelBean.setFragment(specialFragment);
                        break;
                    /**
                     * 海友圈
                     */
                    case Constants.JUMP_HAI_CIRCLE:
                        MyCircleNewsFragment haiCircleFragment = new MyCircleNewsFragment();
                        topChannelBean.setFragment(haiCircleFragment);
                        break;
                    default:
                        OtherFragment otherFragment = new OtherFragment();
                        otherFragment.setArguments(bundle);
                        topChannelBean.setFragment(otherFragment);
                        break;
                }
                break;
        }
        mList.add(topChannelBean);
    }

    int progress = 0;

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.ll_more:
                //监听动画结束之后，弹出栏目页面，
//                ivColumn.startAnimation(rotate);
                UIManager.turnToActForresult(mActivity, ChannelActivity.class, REQUEST_COLUMN);
                mActivity.overridePendingTransition(R.anim.bottom_open, R.anim.bottom_open_in);
                break;
            case R.id.rl_publish:
                activity.setpublishDialog();
//
//                progressCircle.setVisibility(View.VISIBLE);
//                ivPublish.setVisibility(View.GONE);
//                EventBus.getDefault().post(new MessageEvent(MessageEvent.Publish_Progress, 100));
//                new Thread(new Runnable() {
//
//                    @Override
//                    public void run() {
//                        while (progress <= 100) {
//                            progress += 3;
//
//                            System.out.println(progress);
//                            if (progress >= 95) {
//                                progressCircle.setProgress(0);
//                                progress = 0;
//                            } else {
//                                progressCircle.setProgress(progress);
//                                EventBus.getDefault().post(new MessageEvent(MessageEvent.Publish_Progress, progress));
//                            }
//                            try {
//                                Thread.sleep(100);
//                            } catch (InterruptedException e) {
//                                e.printStackTrace();
//                            }
//                        }
//
//                    }
//                }).start();

//                Bundle bundle1 = new Bundle();
//                bundle1.putBoolean("is_from_recommend", true);
//                bundle1.putBoolean("is_location", true);
//                UIManager.turnToActForresult_Fragment(this, mActivity, CountryActivity.class, REQUEST_COUNTRY, bundle1);
                break;
            case R.id.rel_search:
//                SensorsUtils.searchColumClick();
                UIManager.turnToActForresult(mActivity, SearchActivity.class, MainActivity.REQUEST_SEARCH);
                break;
            case R.id.img_qr_code:
                checkPermission();
//                SensorsUtils.searchColumClick();
//                UIManager.turnToActForresult(mActivity, SearchActivity.class, MainActivity.REQUEST_SEARCH);
                break;
            case R.id.iv_paper_close:
                if (rlSubscribePaper != null) {
                    rlSubscribePaper.setVisibility(View.GONE);
                }
                break;
            case R.id.iv_subscribe_paper:
                if (adBean != null) {
                    TransitIntent.intoDetailPage(mActivity, adBean);
                }
                break;
        }
    }


    /**
     * 检查权限
     */
    private void checkPermission() {
        if (PermissionUtils.checkPermissionCamera(getActivity(), PERMISSION_REQUEST_HOMECODE)) {
            TransitIntent.intentScanAty();
        }
    }

    @Override
    public void onDestroyView() {
        EventBus.getDefault().unregister(this);
        super.onDestroyView();
    }


//    @Override
//    public void onConfigurationChanged(Configuration newConfig) {
//        super.onConfigurationChanged(newConfig);
//        if (newConfig.orientation == Configuration.ORIENTATION_PORTRAIT) {
//            //竖屏
//            llAddressAndSearcher.setVisibility(View.VISIBLE);
//            viewBar.setVisibility(View.VISIBLE);
//            tabLinear.setVisibility(View.VISIBLE);
//            tvRefreshTip.setVisibility(View.VISIBLE);
//        } else {
//            //横屏
//            llAddressAndSearcher.setVisibility(View.GONE);
//            viewBar.setVisibility(View.GONE);
//            tabLinear.setVisibility(View.GONE);
//            tvRefreshTip.setVisibility(View.GONE);
//        }
//    }


    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_COUNTRY && resultCode == Activity.RESULT_OK) {
            boolean changeCity = false;
            if (data != null) {
                String countryCode = data.getStringExtra("countryId");
                if (!TextUtils.isEmpty(countryCode)) {
                    changeCity = true;
                }
                if (changeCity) {
                    //刷新首页数据
                    EventBus.getDefault().post(new MessageEvent(MessageEvent.REFRE_REFRESH_RECOMMEND, countryCode));
                }
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN, sticky = true)
    public void onStickyMessage(StickyEvent event) {
        if (event != null) {
            if (event.getCode() == StickyEvent.LOCAL_SUCCEED) {
                cityStr = SharedPrefHelper.getInstance(mActivity).getCity();
            }
        }
    }

    /**
     * 跳转侨联
     */
    public void turnChannel(String channelId) {
        for (int i = 0; i < mList.size(); i++) {
            String type = mList.get(i).getBean().getChannelCode();
            if (type.equals(channelId)) {
                tabLayout.setCurrentTab(i);
                break;
            }
        }
    }


    //2.获取MD5
    public static String getCertificateSHA1Fingerprint(Context context) {
        //获取包管理器
        PackageManager pm = context.getPackageManager();
        //获取当前要获取MD5值的包名，也可以用其他的包名，但需要注意，
        //在用其他包名的前提是，此方法传递的参数Context应该是对应包的上下文。
        String packageName = context.getPackageName();
        //返回包括在包中的签名信息
        int flags = PackageManager.GET_SIGNATURES;
        PackageInfo packageInfo = null;
        try {
            //获得包的所有内容信息类
            packageInfo = pm.getPackageInfo(packageName, flags);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        //签名信息
        Signature[] signatures = packageInfo.signatures;
        byte[] cert = signatures[0].toByteArray();
        //将签名转换为字节数组流
        InputStream input = new ByteArrayInputStream(cert);
        //证书工厂类，这个类实现了出厂合格证算法的功能
        CertificateFactory cf = null;
        try {
            cf = CertificateFactory.getInstance("X509");
        } catch (CertificateException e) {
            e.printStackTrace();
        }
        //X509证书，X.509是一种非常通用的证书格式
        X509Certificate c = null;
        try {
            c = (X509Certificate) cf.generateCertificate(input);
        } catch (CertificateException e) {
            e.printStackTrace();
        }
        String hexString = null;
        try {
            //加密算法的类，这里的参数可以使MD4,MD5,SHA1等加密算法
            MessageDigest md = MessageDigest.getInstance("MD5");
            //获得公钥
            byte[] publicKey = md.digest(c.getEncoded());
            //字节到十六进制的格式转换
            hexString = byte2HexFormatted(publicKey);
        } catch (NoSuchAlgorithmException e1) {
            e1.printStackTrace();
        } catch (CertificateEncodingException e) {
            e.printStackTrace();
        }
        return hexString;
    }

    //这里是将获取到得编码进行16进制转换
    private static String byte2HexFormatted(byte[] arr) {
        StringBuilder str = new StringBuilder(arr.length * 2);
        for (int i = 0; i < arr.length; i++) {
            String h = Integer.toHexString(arr[i]);
            int l = h.length();
            if (l == 1){
                h = "0" + h;
            }
            if (l > 2){
                h = h.substring(l - 2, l);
            }
            str.append(h.toUpperCase());
            if (i < (arr.length - 1)){
                str.append(':');
            }
        }
        return str.toString();
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        PermissonDialog.releaseInstance();
        if (requestCode == PERMISSION_REQUEST_HOMECODE) {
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
                TransitIntent.intentScanAty();
            } else {
                // 弹出对话框告诉用户需要权限的原因, 并引导用户去应用权限管理中手动打开权限按钮
                showPermissionDialog();
            }
        }
    }

    private void showPermissionDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setMessage(getString(com.aliyun.apsara.alivclittlevideo.R.string.app_name)
                + "需要访问 \"相机以及外部存储器读写权限\",否则会影响扫码的功能使用, 请到 \"应用信息 -> 权限\" 中设置！");
        builder.setPositiveButton("去设置", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                Intent intent = new Intent();
                intent.setAction(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                intent.addCategory(Intent.CATEGORY_DEFAULT);
                intent.setData(Uri.parse("package:" + getActivity().getPackageName()));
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
                //finish();
            }
        });
        if (null == openAppDetDialog) {
            openAppDetDialog = builder.create();
        }
        if (null != openAppDetDialog && !openAppDetDialog.isShowing()) {
            openAppDetDialog.show();
        }
    }

    /**
     * 下载视频进度条
     */
    private String objectVideoName, objectImageName, objectVideoPath, objectImagePath;
    private String materialCode;
    private ImageAuthInfo videoAuthInfo;
    private AliyunVodCompose mComposeClient;

    private PublishVideoParams publishVideoParams;
    /**
     * 视频路径
     */
    private String mVideoPath;
    private long imageSize;

    private void createObjectPath(OSS oss) {

//        imageSize = new File(mCoverImagePath).length();
        String videoUUID = UUID.randomUUID().toString();
        String imageUUID = UUID.randomUUID().toString();
        if (oss != null) {
            objectVideoName = "hk60/" + videoUUID + ".mp4";
        } else {
            objectVideoName = videoUUID + ".mp4";
        }
        materialCode = objectVideoName;
        objectImageName = imageUUID + ".jpg";

        objectVideoPath = OSSManager.getOSSDomainName() + File.separator + "video" + DateUtils.getDateCatalog() + objectVideoName;
        objectImagePath = OSSManager.getOSSDomainName() + File.separator + "image" + DateUtils.getDateCatalog() + objectImageName;
    }


    private final AliyunVodCompose.AliyunIVodUploadCallBack mUploadCallback = new AliyunVodCompose.AliyunIVodUploadCallBack() {

        @Override
        public void onUploadSucceed() {
            mActivity.runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    publishMyVideo();
                }
            });

        }

        @Override
        public void onUploadFailed(String code, String message) {
            Log.e(AliyunTag.TAG, "onUploadFailed, errorCode:" + code + ", msg:" + message);
            mActivity.runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    ToastUtil.showShort(StringUtil.setStrText(message));
                    ivPublish.setVisibility(View.VISIBLE);
                    rlPublish.setEnabled(true);
                    publishLottie.setVisibility(View.GONE);
                    progressCircle.setVisibility(View.GONE);
                    progressCircle.setProgress(0);
                    EventBus.getDefault().post(new MessageEvent(MessageEvent.Publish_Progress, -1));
                }
            });

        }

        @Override
        public void onUploadProgress(final long uploadedSize, final long totalSize) {

            mActivity.runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    int progress = 0;
                    if (mComposeClient.getState() == AliyunVodCompose.AliyunComposeState.STATE_VIDEO_UPLOADING) {
                        progress = (int) (((uploadedSize + 0) * 100) / (totalSize + 0));
                        progressCircle.setProgress(progress);
                        EventBus.getDefault().post(new MessageEvent(MessageEvent.Publish_Progress, progress));
                    }
                }
            });

        }

        @Override
        public void onUploadRetry(String code, String message) {

        }

        @Override
        public void onUploadRetryResume() {

        }

        @Override
        public void onUploadTokenExpired() {
            if (mComposeClient.getState() == AliyunIVodCompose.AliyunComposeState.STATE_VIDEO_UPLOADING) {
                if (videoAuthInfo != null && videoAuthInfo.getVideoId() != null){
                    getPresenter().refreshVideoUpload(videoAuthInfo.getVideoId());
                }
            }
        }
    };


    private void publishMyVideo() {

        Map<String, Object> params = new HashMap<>();
        List<VideoInfoBean> materialList = publishVideoParams.materialList;
        VideoInfoBean videoInfoBean = materialList.get(0);
        videoInfoBean.materialCode = materialCode;
        if (mVideoPath != null && mVideoPath.contains("http")) {
            videoInfoBean.materialUrl = mVideoPath;
        } else {
            videoInfoBean.materialUrl = objectVideoPath;
        }
        /**
         * 发布视频时, 对应的音频地址规则:
         * 视频:  video/2023/3/20/rjps87qrz29.mp4
         * video -> audio
         * mp4 -> mp3
         * 音频:  audio/2023/3/20/rjps87qrz29.mp3
         */
        videoInfoBean.audioUrl = videoInfoBean.materialUrl.replace("video", "audio").replace("mp4", "mp3");
        params.put(HttpParamsManager.KEY_MATERIA_LIST, publishVideoParams.materialList);
        /**
         * 只要coverList不为空，代表封面进行了切换，那么封面必然经过上传putImage() 我们自己的接口
         * 不为空并且包含http，只有一种情况，那就是草稿进入，封面没有切换
         * 不为空并且不包含http，那么必然经过了图片上传接口
         */
        params.put("coverUrlList", publishVideoParams.coverList);

        /**
         * 标题，内容，类型，封面
         */
        params.put(HttpParamsManager.KEY_TITLE, publishVideoParams.etPublisTitle);
        params.put(HttpParamsManager.KEY_CONTENT, publishVideoParams.mMentionEditString);
        params.put(HttpParamsManager.KEY_CONTENT_TYPE, publishVideoParams.contentType);
        params.put("productCode", publishVideoParams.productCode);
        params.put("onePublish", publishVideoParams.onePublish);
        params.put("releaseTime", publishVideoParams.releaseTime);
        params.put("contentCode", publishVideoParams.contentCode);
        params.put("isPublish", false);//是否不审核直接发布
        params.put("atList", publishVideoParams.atList);
        params.put("articleList", publishVideoParams.articleList);

        params.put("circle", publishVideoParams.circle);

        if ("AUDIT-03".equals(publishVideoParams.auditStatus)) {
            params.put("auditStatus", publishVideoParams.auditStatus);
        }
        params.put("longitude", publishVideoParams.longitude);
        params.put("latitude", publishVideoParams.latitude);
        LogUtils.d("publishVideoParams==" + publishVideoParams);
        getPresenter().publishVideo(params);
    }


    @Override
    public void getVideoAuthInfoSucc(ImageAuthInfo videoAuthInfo, Boolean isRefreash) {
        this.videoAuthInfo = videoAuthInfo;
        materialCode = videoAuthInfo.getVideoId();
        //实例化VODUploadClientImpl  视频凭证uploader才能用
        if (videoAuthInfo != null && mComposeClient != null) {
            int rv = 0;
            if (isRefreash) {
                rv = mComposeClient.refreshWithUploadAuth(videoAuthInfo.getUploadAuth());
            } else {
                rv = mComposeClient.uploadVideoWithVod(mVideoPath, videoAuthInfo.getUploadAddress(), videoAuthInfo.getUploadAuth(), mUploadCallback);
            }
            if (rv < 0) {
                ThreadUtils.runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        ToastUtil.showToast(getActivity(), "上传参数错误");
                    }
                });
            } else {
//                mIsUpload = true;
            }
        }
    }

    @Override
    public void getImageAuthInfoFail() {
        rlPublish.setEnabled(true);
        ivPublish.setVisibility(View.VISIBLE);
        publishLottie.setVisibility(View.GONE);
        progressCircle.setVisibility(View.GONE);
        progressCircle.setProgress(0);
    }

    @Override
    public void publishVideoFail() {
        EventBus.getDefault().post(new MessageEvent(MessageEvent.Publish_Progress, -1));
        rlPublish.setEnabled(true);
        ivPublish.setVisibility(View.VISIBLE);
        publishLottie.setVisibility(View.GONE);
        progressCircle.setVisibility(View.GONE);
        progressCircle.setProgress(0);
    }

    @Override
    public void publishVideoSucc(VideoUploadBean videoUploadBean) {
        EventBus.getDefault().post(new MessageEvent(MessageEvent.Publish_Progress, -1000));
        rlPublish.setEnabled(false);
        ivPublish.setVisibility(View.GONE);
        publishLottie.setVisibility(View.VISIBLE);
        progressCircle.setVisibility(View.GONE);
        mActivity.runOnUiThread(new Runnable() {
            @Override
            public void run() {
                publishLottie.playAnimation();
            }
        });

        progressCircle.setProgress(0);
    }

    public void setAdData(AdContentBean data) {
        if (rlSubscribePaper == null) {
            return;
        }
        if (data != null && data.getContentMaterialList() != null && data.getContentMaterialList().size() > 0 && data.getContentMaterialList().get(0) != null) {
            AdBean adBean = data.getContentMaterialList().get(0);
            if (StringUtil.isNotNull(adBean.getHorizontal())) {
                rlSubscribePaper.setVisibility(View.VISIBLE);
                GlideUtil.showPaperIcon(adBean.getHorizontal(), ivSubscribePaper);
                this.adBean = adBean;
            } else {
                rlSubscribePaper.setVisibility(View.GONE);
                this.adBean = null;
            }
        }else{
            rlSubscribePaper.setVisibility(View.GONE);
            this.adBean = null;
        }
    }

    //监听可见状态
    @Override
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (hidden) {
            // 不在最前端显示 需要暂停fragment里的视频
            EventBus.getDefault().post(new MessageEvent(MessageEvent.HOME_HIDE));
            Jzvd.goOnPlayOnPause();
        } else {
            if (mList != null) {
                Fragment fragment = mList.get(currentPage).getFragment();
                if (fragment instanceof RecommendFragment && recommendFragment != null) {
                    recommendFragment.setAdPlay();
                }
            }

        }
    }

    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (!isVisibleToUser) {
            Jzvd.goOnPlayOnPause();
        } else {
            try {
                Jzvd.goOnPlayOnResume();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
