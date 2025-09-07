package com.lcworld.haiwainet.ui.home.activity;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.android.material.appbar.AppBarLayout;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.DateUtil;
import com.lcworld.haiwainet.ui.comment.XRecyclerView;
import com.lcworld.haiwainet.ui.home.adapter.FirstTimeAdp;
import com.lcworld.haiwainet.ui.home.bean.FirstTimeBean;
import com.lcworld.haiwainet.ui.home.bean.FirstTimeFigureBean;
import com.lcworld.haiwainet.ui.home.bean.StickyExampleBean;
import com.lcworld.haiwainet.ui.home.model.FirstTimeModel;
import com.lcworld.haiwainet.ui.home.modelimpl.FirstTimeImpl;
import com.lcworld.haiwainet.ui.home.presenter.FirstTimePresenter;
import com.lcworld.haiwainet.ui.home.view.FirstTimeView;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

@Route(path = ConstantUtils.ACTIVITY_HOME_FIRSTTIMEATY)
public class FirstTimeAty extends BaseActivity<FirstTimeModel, FirstTimeView, FirstTimePresenter> implements FirstTimeView, AppBarLayout.OnOffsetChangedListener {
    List<StickyExampleBean> stickyExampleBeans = new ArrayList<>();
    @BindView(R.id.img_back)
    ImageView imgBack;
    @BindView(R.id.rv_first_time)
    XRecyclerView rvFirstTime;
    @BindView(R.id.tv_sticky_header)
    TextView tvStickyHeader;
    @BindView(R.id.ll_sticky_header)
    LinearLayout llStickyHeader;
    @BindView(R.id.fram_first)
    RelativeLayout framFirst;
    @BindView(R.id.bottom_container)
    FrameLayout bottomContainer;

    private FirstTimeAdp firstTimeAdp;
    private List<String> studyRecordList;
    private List<FirstTimeBean.DataBean> dataBeanList;
    private List<FirstTimeBean.DataBean> dataBeanMoreList;
    private int pageNum = 1;
    private boolean isRefresh;

    @Override
    public FirstTimePresenter createPresenter() {
        return new FirstTimePresenter();
    }

    @Override
    public FirstTimeModel createModel() {
        return new FirstTimeImpl();
    }

    @Override
    public void onCreate() {
        setContentView(R.layout.act_first_time);
        ButterKnife.bind(this);
        rvFirstTime.setVisible(tvStickyHeader);
        dataBeanMoreList = new ArrayList<>();
        firstTimeAdp = new FirstTimeAdp(this, tvStickyHeader);
        rvFirstTime.setPullRefreshEnabled(true);
        final LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(LinearLayoutManager.VERTICAL);
        rvFirstTime.setLayoutManager(linearLayoutManager);
        int statusHeight = AppUtils.getStatusBarHeight(this);
//        FrameLayout.LayoutParams params = (FrameLayout.LayoutParams) toolbar.getLayoutParams();
//        params.setMargins(0, statusHeight, 0, 0);
//        toolbar.setLayoutParams(params);
//        FrameLayout.LayoutParams params2 = (FrameLayout.LayoutParams) imgWhiteBack.getLayoutParams();
//        params2.setMargins(0, statusHeight, 0, 0);
//        imgWhiteBack.setLayoutParams(params2);
//        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.M) {
//            StatusBarUtil.setColor(FirstTimeAty.this, ContextCompat.getColor(FirstTimeAty.this, R.color.colorPrimaryDark), 0);
//        } else {
//            StatusBarUtil.setColor(FirstTimeAty.this, ContextCompat.getColor(FirstTimeAty.this, R.color.white), 0);
//            getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN | View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
//        }
        rvFirstTime.setAdapter(firstTimeAdp);
        rvFirstTime.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
//                if (rvFirstTime.isOnTop()) {
//                    collapsingToolbar.setFocusable(false);
//                } else {
//                    collapsingToolbar.setFocusable(true);
//                }
                View view = recyclerView.getChildAt(0);
                if (view != null && view.getContentDescription() != null) {
                    tvStickyHeader.setText(String.valueOf(view.getContentDescription()));
                }
//                View underView =
//                        recyclerView.findChildViewUnder(tvStickyHeader.getMeasuredWidth() / 2
//                                , tvStickyHeader.getMeasuredHeight() + 1);//获取位于头部下方的itemView
//                if (underView != null && underView.getTag() != null) {
//                    int tag = (int) underView.getTag();
//                    int deltaY = underView.getTop() - tvStickyHeader.getMeasuredHeight();
//                    if (tag == FirstTimeAdp.HAS_STICKY_VIEW) {//当该item显示头部
//                        if (underView.getTop() > 0) {//当该item还未移出RecyclerView
//                            tvStickyHeader.setTranslationY(deltaY); //移动头部
//                        } else {//当Item移出顶部，粘性头部复原
//                            tvStickyHeader.setTranslationY(0);
//                        }
//                    } else {//当Item不包含粘性头部时
//                        tvStickyHeader.setTranslationY(0);
//                    }
//                }
            }
        });
        studyRecordList = new ArrayList<>();
        getPresenter().requstFirstTimeFigure("6");
        requstFirstTimePageList(pageNum);
        rvFirstTime.setLoadingListener(new XRecyclerView.LoadingListener() {
            @Override
            public void onRefresh() {
                pageNum = 1;
                isRefresh = true;

                requstFirstTimePageList(pageNum);
            }

            @Override
            public void onLoadMore() {
                ++pageNum;
                requstFirstTimePageList(pageNum);
            }
        });
        showMusicControl();
    }

    private void requstFirstTimePageList(int pageNum) {
        getPresenter().requstFirstTimeList("T_content_push_001", pageNum);
    }

    @Override
    public void initView() {

    }

    @Override
    public void dealLogicAfterInits() {

    }

    @Override
    public void setStatusBar(int color) {
        mImmersionBar.fitsSystemWindows(false)
                .statusBarColor(R.color.transparent)
                .statusBarDarkFont(true)
                .init();
    }

    @OnClick({R.id.img_back})
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.img_back:
                finish();
                break;
        }
    }


    @Override
    public void setFirstTimeListData(FirstTimeBean firstTimeBean) {
        if (isRefresh) {
            isRefresh = false;
            dataBeanMoreList.clear();
            stickyExampleBeans.clear();
            studyRecordList.clear();
        }
        dataBeanList = firstTimeBean.getData();
        if (dataBeanList == null || dataBeanList.size() == 0) {
            return;
        } else if (dataBeanList.size() < 10) {
            rvFirstTime.setNoMore(true);
        } else {
            rvFirstTime.setLoadingMoreEnabled(true);
            rvFirstTime.setNoMore(false);
        }
        if (pageNum == 1) {
            rvFirstTime.refreshComplete();
        }
        String year = DateUtil.getYear(System.currentTimeMillis());
        int size = dataBeanList.size();
        long date = 0;
        for (int i = 0; i < size; i++) {
            date = dataBeanList.get(i).getSendTime();
            String date2 = DateUtil.getDate(date);
            String monthAndDay = DateUtil.getDate(date);
            String timeFormat = DateUtil.getTimeFormat(date);
            String formatDate = DateUtil.getOnlyDateFromMilliseconds(date);
            String weekDay = DateUtil.dateToWeek(String.valueOf(formatDate));
//            if (date2.contains(year)) {
//                stickyExampleBeans.add(new StickyExampleBean(monthAndDay, monthAndDay));
//            } else {
            stickyExampleBeans.add(new StickyExampleBean(date2, monthAndDay,weekDay));
//            }
            studyRecordList.add(timeFormat);
        }
        dataBeanMoreList.addAll(dataBeanList);
        firstTimeAdp.setData(stickyExampleBeans, studyRecordList, dataBeanMoreList);
    }

    @Override
    public void setFirstTimeFailed() {

    }

    @Override
    public void setFirstTimeFigureData(FirstTimeFigureBean firstTimeFigureData) {
//        GlideUtil.showImage(firstTimeFigureData.getData().get(0).getImg(), imgFirst);
    }

    @Override
    public void onOffsetChanged(AppBarLayout appBarLayout, int verticalOffset) {
//        int absVerticalOffset = Math.abs(verticalOffset);
//        int totalScrollRange = appBarLayout.getTotalScrollRange();
//        float rate = Float.intBitsToFloat(absVerticalOffset) / Float.intBitsToFloat(totalScrollRange);
//        toolbar.setAlpha(rate);
//        if (absVerticalOffset <= 0) {
//            StatusBarUtil.setTranslucentForImageView(FirstTimeAty.this, 0, toolbar);
//            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
//                getWindow().getDecorView().setSystemUiVisibility(
//                        View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN | View.SYSTEM_UI_FLAG_VISIBLE);
//            }
//        } else if (absVerticalOffset >= totalScrollRange) {
//            if (Build.VERSION.SDK_INT < Build.VERSION_CODES.M) {
//                StatusBarUtil.setColor(FirstTimeAty.this, ContextCompat.getColor(FirstTimeAty.this, R.color.colorPrimaryDark), 0);
//            } else {
//                StatusBarUtil.setColor(FirstTimeAty.this, ContextCompat.getColor(FirstTimeAty.this, R.color.white), 0);
//                getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN | View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
//            }
//        }
//        if (rate == 1) {
//            imgBack.setImageResource(R.mipmap.titlebar_back);
//        } else {
//            imgBack.setImageResource(R.mipmap.nav_back_white);
//        }
    }

}
