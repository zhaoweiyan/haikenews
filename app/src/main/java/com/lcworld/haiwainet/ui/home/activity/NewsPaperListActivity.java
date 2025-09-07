package com.lcworld.haiwainet.ui.home.activity;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentTransaction;

import com.aliyun.svideo.common.utils.PermissonDialog;
import com.aliyun.svideo.editor.util.ActivitiesAdd;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.ScreenUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.framework.widget.dialog.HaibaoDailog;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.home.bean.newspapers.TitleBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.layout.LayoutBean;
import com.lcworld.haiwainet.ui.home.fragment.newspapers.NewspapersListViewFragment;
import com.lcworld.haiwainet.ui.home.fragment.newspapers.NewspapersViewPagerFragment;
import com.lcworld.haiwainet.ui.home.model.NewspapersDateModel;
import com.lcworld.haiwainet.ui.home.modelimpl.NewspapersDateImpl;
import com.lcworld.haiwainet.ui.home.presenter.NewspapersDatePresenter;
import com.lcworld.haiwainet.ui.home.view.NewspapersDateView;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import butterknife.BindView;
import butterknife.OnClick;


/**
 * 报纸页
 */
public class NewsPaperListActivity extends BaseActivity<NewspapersDateModel, NewspapersDateView, NewspapersDatePresenter> implements NewspapersDateView {

    @BindView(R.id.view_top)
    public View viewTop;
    @BindView(R.id.iv_bg)
    public ImageView ivBg;

    @BindView(R.id.iv_fanhui)
    public ImageView ivFanhui;
    @BindView(R.id.iv_close)
    public ImageView iv_close;
    @BindView(R.id.tv_time)
    public TextView tvTime;


    @BindView(R.id.iv_paper)
    public ImageView ivPaper;
    @BindView(R.id.iv_logo)
    public ImageView ivLogo;
    @BindView(R.id.iv_share)
    public ImageView ivShare;

    @BindView(R.id.newspaper_container)
    public FrameLayout mShowLinear;


    private List<TitleBean> mTitleList;    //版面的日日期集合
    public boolean isHw = true;    // 报系切换状态值，false：人民日报，true:海外版
    public boolean isListView_Paper = false;   // 目录和版面切换状态值，false:版面，true:目录
    public String currDate;
    public String selectDate;
    public String fromDate;
    public String pageNum;

    private NewspapersViewPagerFragment mViewPagerFragment;// 版面
    private NewspapersListViewFragment mListViewFragment;// 目录

    private SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd");

    private ArrayList<LayoutBean> mLayoutList;// 人民日报数据集合

    protected int show_width = 0;// 可显示区域的宽度
    protected int show_height = 0;// 可显示区域的高度

    private static int CALENDAR_CODE = 10001;
    private boolean fromScrollerCalendarActivity = false;
    private HaibaoDailog haibaoDailog;


    @Override
    public void onCreate() {
        setContentView(R.layout.act_newspaper_list);
    }

    @Override
    public NewspapersDatePresenter createPresenter() {
        return new NewspapersDatePresenter();
    }

    @Override
    public NewspapersDateModel createModel() {
        return new NewspapersDateImpl();
    }

    public void initView() {
        mImmersionBar.fitsSystemWindows(false)
                .statusBarColor(R.color.transparent)
                .statusBarDarkFont(false)
                .init();

        if (Build.VERSION.SDK_INT >= 19) {
            viewTop.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT,
                    AppUtils.getStatusBarHeight(this)));
        }
        initData();
        showMusicControl();
    }

    private void initData() {
        isHw = getIntent().getBooleanExtra("isHw", false);
        fromDate = getIntent().getStringExtra("date");
        pageNum = getIntent().getStringExtra("pageNum");

        setWidthHeight();
        currDate = sdf1.format(new Date());
        tvTime.setText(currDate);
        StringUtil.setTypeFaceBold(tvTime, this);
        mTitleList = new ArrayList<>();

        Bundle bundle = new Bundle();
        bundle.putBoolean("isHw", isHw);

        if (isHw) {
            ivLogo.setImageResource(R.mipmap.rmhwpaper_logo);
        } else {
            ivLogo.setImageResource(R.mipmap.rmpaper_logo);
        }

        mLayoutList = new ArrayList<LayoutBean>();

        mViewPagerFragment = NewspapersViewPagerFragment.getInstance(bundle);
        mListViewFragment = new NewspapersListViewFragment();
        getSupportFragmentManager().beginTransaction()
                .add(R.id.newspaper_container, mViewPagerFragment, "NewspapersLayout")
                .add(R.id.newspaper_container, mListViewFragment, "NewspapersDirectory")
                .commit();
    }

    @Override
    public void dealLogicAfterInits() {

        getSupportFragmentManager().beginTransaction().hide(mListViewFragment).show(mViewPagerFragment).commit();

        isListView_Paper = false;
        postData();
    }

    boolean draw = true;

    private void setWidthHeight() {
        mShowLinear.getViewTreeObserver().addOnDrawListener(new ViewTreeObserver.OnDrawListener() {
            @Override
            public void onDraw() {
                if (draw) {

                    setViewPagerWidthHeight();

                    draw = false;
                }
            }
        });
    }


    private void setViewPagerWidthHeight() {
        /**
         * 针对读报页二次登录出现白页的情况，做出了优化
         */
        int llNewspapersHeight = mShowLinear.getHeight();
        int llNewspapersWidth = mShowLinear.getWidth();
        LogUtils.d("llNewspapersHeight=1=" + llNewspapersHeight + "  " + AppUtils.getScreenHeight(this));
        if (llNewspapersHeight <= 0) {
            llNewspapersHeight = AppUtils.getScreenHeight(this) - ScreenUtil.dip2px(this, 44 * 2) - ScreenUtil.dip2px(this, 40 + 32);
            llNewspapersWidth = AppUtils.getScreenWidth(this) - ScreenUtil.dip2px(this, 16 * 2 + 12);
            LogUtils.d("llNewspapersHeight=2=" + llNewspapersHeight);
        }

        if (llNewspapersHeight > 0) {
            if (!isHw) {
                llNewspapersHeight = llNewspapersHeight - ScreenUtil.dip2px(this, 24 + 40);
                llNewspapersWidth = llNewspapersWidth - ScreenUtil.dip2px(this, 12 * 2 + 12);
            } else {
                llNewspapersHeight = llNewspapersHeight - ScreenUtil.dip2px(this, 28 + 26);
                llNewspapersWidth = llNewspapersWidth - ScreenUtil.dip2px(this, 20 * 2 + 12);
            }
        }

        /**
         *
         *  设置宽高比0.68是行得通的，但是必然导致现有的UI无法适配---1230 使用0.68
         */
//        int imageWidth = (int) (llNewspapersHeight * 0.68);//
//        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(imageWidth, llNewspapersHeight);
//        mShowLinear.setLayoutParams(layoutParams);
        show_height = llNewspapersHeight;
        show_width = (int) (llNewspapersHeight * 0.68);
        Constants.PAPER_HEIGHT = show_height;
        Constants.PAPER_WIDTH = show_width;
    }


    @OnClick({R.id.iv_fanhui, R.id.iv_logo, R.id.iv_close, R.id.tv_time, R.id.iv_paper, R.id.iv_share})
    public void click(View view) {
        switch (view.getId()) {
            case R.id.iv_fanhui:
            case R.id.iv_logo:
                finish();
                break;
            case R.id.iv_close:
                ActivitiesAdd.finishAllActivity();
                finish();
                this.overridePendingTransition(0, R.anim.bottom_end);
                break;
            case R.id.tv_time:
                Intent intent = new Intent(this, ScrollerCalendarActivity.class);
                intent.putExtra("currDate", currDate);
                startActivityForResult(intent, CALENDAR_CODE);
                overridePendingTransition(R.anim.top_open, 0);
                break;
            case R.id.iv_paper:
                changePaper();
                break;
            case R.id.iv_share:
                haibaoDailog = new HaibaoDailog(this);
                if (isListView_Paper) {
                    if (mListViewFragment != null && mListViewFragment.getPostUrl() != null) {
                        haibaoDailog.show(mListViewFragment.getPostUrl());
                    }
                } else {
                    if (mViewPagerFragment != null && mViewPagerFragment.getPostUrl() != null) {
                        haibaoDailog.show(mViewPagerFragment.getPostUrl());
                    }
                }
                break;
        }
    }

    private void changePaper() {
        if (isListView_Paper) {
            // 界面从目录切到版面
            isListView_Paper = false;
            FragmentTransaction mTransaction = getSupportFragmentManager().beginTransaction();
            if (!mViewPagerFragment.isAdded()) {
                mTransaction.add(R.id.newspaper_container, mViewPagerFragment);
            }
            mTransaction.hide(mListViewFragment).show(mViewPagerFragment).commit();
            mViewPagerFragment.setData(mListViewFragment.getCurrentItem());
            ivPaper.setImageResource(R.mipmap.tab_paper);
        } else {
            // 界面从版面切到目录
            isListView_Paper = true;
            FragmentTransaction mTransaction = getSupportFragmentManager().beginTransaction();
            if (!mListViewFragment.isAdded()) {
                mTransaction.add(R.id.newspaper_container, mListViewFragment);
            }
            mTransaction.hide(mViewPagerFragment).show(mListViewFragment).commit();
            mListViewFragment.setData(mViewPagerFragment.getCurrentPage());
            ivPaper.setImageResource(R.mipmap.tab_list);

        }
    }

    /**
     * 获取人民日报日期信息
     * 这里的宽高，没用上
     */
    public void postData() {
        getPresenter().getDate(isHw);
    }

    @Override
    public void setTitleData(List<TitleBean> list) {
        mTitleList.clear();
        if (list != null) {
            mTitleList.addAll(list);
        }
        if(fromDate!=null&&pageNum!=null){
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd", Locale.CHINA);
                SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd");
                currDate = sdf1.format(sdf.parse(fromDate));
            } catch (ParseException e) {
                e.printStackTrace();
                return;
            }
            tvTime.setText(currDate);
        }else{
            if (mTitleList != null && mTitleList.size() != 0) {
                // 设置当前日期
                currDate = mTitleList.get(0).getTitle();
                tvTime.setText(currDate);
            }
        }
        getLayoutBeanList();
    }

    private void getLayoutBeanList() {

        if (show_height <= 0) {

            if (show_height <= 0) {
                show_height = AppUtils.getScreenHeight(this) - ScreenUtil.dip2px(this, 44 * 2) - ScreenUtil.dip2px(this, 40 + 32);
                show_width = AppUtils.getScreenWidth(this) - ScreenUtil.dip2px(this, 16 * 2 + 12);
            }
            if (show_height > 0) {
                if (!isHw) {
                    show_height = show_height - ScreenUtil.dip2px(this, 24 + 40);
                    show_width = show_width - ScreenUtil.dip2px(this, 12 * 2 + 12);
                } else {
                    show_height = show_height - ScreenUtil.dip2px(this, 18 + 36);
                    show_width = show_width - ScreenUtil.dip2px(this, 20 * 2 + 12);
                }
            }
        }
        getPresenter().getNewsPaper(currDate, isHw, String.valueOf(show_width), String.valueOf(show_height));
    }

    @Override
    public void setLayoutData(List<LayoutBean> list) {
        if (list != null && list.size() > 0) {
            mLayoutList.clear();
            mLayoutList.addAll(list);

            if (mViewPagerFragment != null) {
                mViewPagerFragment.setData(mLayoutList, isHw);
            }

            if (mListViewFragment != null) {
                mListViewFragment.setData(mLayoutList, isHw);
            }
            if(pageNum!=null){
                mViewPagerFragment.setData(Integer.valueOf(pageNum)-1);
                pageNum=null;
                fromDate=null;
            }

            if (fromScrollerCalendarActivity) {
                currDate = selectDate;
                tvTime.setText(currDate);
                fromScrollerCalendarActivity = false;
            }
        } else {
//            ToastUtil.showShort("今日休刊，暂无数据");
        }


    }


    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK && requestCode == CALENDAR_CODE) {
            selectDate = data.getStringExtra("selectDate");
            fromScrollerCalendarActivity = true;
            getPresenter().getNewsPaper(selectDate, isHw, String.valueOf(show_width), String.valueOf(show_height));
        }
    }

    // 订阅
    @Override
    public void onStart() {
        super.onStart();
        EventBus.getDefault().register(this);
    }


    // 接收粘性事件的方法
    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public void onEvent(MessageEvent event) {
        if (event.getCode() == MessageEvent.Bitmap_SUCC) {
            Bitmap bitmap = (Bitmap) event.getData();
            if (ivBg == null) {
                return;
            }
            if (bitmap != null) {
                // 将截屏Bitma放入ImageView
                ivBg.setImageBitmap(bitmap);
            } else {
                // 获取的Bitmap为null时，用半透明代替
                ivBg.setBackgroundColor(0xB3343435);
            }
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults); PermissonDialog.releaseInstance();
        if (haibaoDailog != null) {
            haibaoDailog.onRequestPermissionsResult(requestCode, permissions, grantResults);
        }
    }

    // 取消订阅
    @Override
    public void onStop() {
        EventBus.getDefault().unregister(this);
        super.onStop();
    }
}

