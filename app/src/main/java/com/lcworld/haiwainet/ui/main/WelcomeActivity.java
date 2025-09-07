package com.lcworld.haiwainet.ui.main;

import android.content.Context;
import android.graphics.Point;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;

import androidx.viewpager.widget.ViewPager;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.application.SoftApplication;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.manager.UIManager;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.framework.spfs.SharePreferenceUtils;
import com.lcworld.haiwainet.ui.main.adapter.GuideViewPagerAdapter;
import com.lcworld.haiwainet.ui.main.bean.ThemeColor;
import com.lcworld.haiwainet.ui.main.modelimpl.TestImpl;
import com.lcworld.haiwainet.ui.main.presenter.TestPresenter;

import java.util.ArrayList;
import java.util.List;

import mvp.cn.common.MvpPresenter;
import mvp.cn.rx.MvpModel;

/**
 * Created by Iveon 10/01/2018.
 * 引导页
 */

public class WelcomeActivity extends BaseActivity implements View.OnClickListener {
    private ViewPager vp;
    private GuideViewPagerAdapter adapter;
    private List<View> views;
    private PrefManager prefManager;
    private SharePreferenceUtils.SplashSp splashSp;
    private boolean isTaskRoot;
    // 引导页面图片资源
    private static final int[] pics = {
            // 设置引导页面
            R.layout.guide_view_1,
            R.layout.guide_view_1,
            R.layout.guide_view_1,
            R.layout.guide_view_1,
    };

    // 记录当前选中位置
    private int currentIndex;


    @Override
    public void onCreate() {
        splashSp = SharePreferenceUtils.getSplashSp();
        if (!isTaskRoot()) {
            long adShowTime = splashSp.getAdShowTime();
            if (System.currentTimeMillis() < adShowTime || adShowTime == 0) {
                isFinishActivity = true;
                finish();
                return;
            }
            isTaskRoot = false;
        } else {
            isTaskRoot = true;
        }
        setContentView(R.layout.act_welcome);
        checkTheme();
    }

    @Override
    public void initView() {
        mImmersionBar.fitsSystemWindows(false).statusBarColor(R.color.transparent).statusBarDarkFont(false).init();
        prefManager = new PrefManager(this);
        if (prefManager.isFirstTimeLaunch()) {
            setViewPager();
        } else {
//            if (isTaskRoot) {   重启app没有一小时逻辑
//                long adRootShowTime = splashSp.getRootAdShowTime();
//                LogUtils.d("mFinalCount adShowTime==" + adRootShowTime);
//                if (System.currentTimeMillis() < adRootShowTime) {
//                    startActivity(new Intent(this, MainActivity.class));
//                    finish();
//                    return;
//                } else {
//                    enterMainActivity();
//                }
//            } else {
                enterMainActivity();
//            }

        }
    }
    private void checkTheme() {
        if (nbtstat()) {
            RetrofitUtils.getBaseAppInstance().themeColor().subscribe(new RxSubscriberCallBack<ThemeColor>(this) {

                @Override
                public void onFailed(String message) {
                }

                @Override
                public void onSuccess(ThemeColor mResponse) {
                    //展示风格（0--普通的、1--红、2--灰----红色在主界面那里设置，全局不设置)
                    if (mResponse.getData() != null && "2".equals(mResponse.getData().getStyle())) {
                        SoftApplication.THEME_STYLE = 2;
                    } else {
                        SoftApplication.THEME_STYLE = 0;
                    }
                }
            });
        }

    }
    private void setViewPager() {
        prefManager.setFirstTimeLaunch(false);
        views = new ArrayList<>();
        // 初始化引导页视图列表
        int[] imgs = new int[]{R.mipmap.pic_guidepage_1, R.mipmap.pic_guidepage_2, R.mipmap.pic_guidepage_3, R.mipmap.pic_guidepage_4};
        for (int i = 0; i < pics.length; i++) {
            View view = LayoutInflater.from(this).inflate(pics[i], null);
            ImageView iv_welcome = (ImageView) view.findViewById(R.id.iv_welcome);
            iv_welcome.setImageResource(imgs[i]);
            views.add(view);
            if (i == pics.length - 1) {
                iv_welcome.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        enterMainActivity();
                    }
                });
            }
        }

        vp = (ViewPager) findViewById(R.id.vp_guide);
        // 初始化adapter
        adapter = new GuideViewPagerAdapter(views);
        vp.setAdapter(adapter);
        vp.setOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

            }

            @Override
            public void onPageSelected(int position) {
                currentIndex = position;
            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });
        vp.setOnTouchListener(new View.OnTouchListener() {
            float startX;
            float startY;//没有用到
            float endX;
            float endY;//没有用到

            @Override
            public boolean onTouch(View v, MotionEvent event) {
                switch (event.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                        startX = event.getX();
                        startY = event.getY();
                        break;
                    case MotionEvent.ACTION_UP:
                        endX = event.getX();
                        endY = event.getY();
                        WindowManager windowManager = (WindowManager) getApplicationContext().getSystemService(Context.WINDOW_SERVICE);
                        //获取屏幕的宽度
                        Point size = new Point();
                        windowManager.getDefaultDisplay().getSize(size);
                        int width = size.x;
                        //首先要确定的是，是否到了最后一页，然后判断是否向左滑动，并且滑动距离是否符合，我这里的判断距离是屏幕宽度的4分之一（这里可以适当控制）
                        if (currentIndex == (pics.length - 1) && startX - endX >= (width / 4)) {
                            enterMainActivity();
                        }
                        break;
                }
                return false;
            }
        });
    }

    @Override
    public MvpModel createModel() {
        return new TestImpl();
    }

    @Override
    public MvpPresenter createPresenter() {
        return new TestPresenter();
    }

    @Override
    protected void onResume() {
        super.onResume();
    }

    @Override
    protected void onPause() {
        super.onPause();
        // 如果切换到后台，就设置下次不进入功能引导页
//        prefManager.setFirstTimeLaunch(false);

    }


    @Override
    public void dealLogicAfterInits() {

    }

    @Override
    protected void onStop() {
        super.onStop();
    }


    @Override
    protected void onDestroy() {
        super.onDestroy();
    }


    /**
     * 设置当前view
     *
     * @param position
     */
    private void setCurView(int position) {
        if (position < 0 || position >= pics.length) {
            return;
        }
        vp.setCurrentItem(position);
    }


    @Override
    public void onClick(View v) {
        if ("enter".equals(v.getTag())) {
            enterMainActivity();
            return;
        }
        int position = (Integer) v.getTag();
        setCurView(position);
    }


    private void enterMainActivity() {
        prefManager.setFirstTimeLaunch(false);
        UIManager.turnToAct(WelcomeActivity.this, SplashActivity.class, "isTaskRoot", isTaskRoot);
//        UIManager.turnToAct(WelcomeActivity.this, SettingPwdActivity.class, "isTaskRoot", isTaskRoot);
//        UIManager.turnToAct(WelcomeActivity.this, LoginRegisterActivity.class, "isTaskRoot", isTaskRoot);
        finish();
    }
}
