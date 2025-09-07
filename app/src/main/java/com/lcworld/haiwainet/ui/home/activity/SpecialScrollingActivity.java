package com.lcworld.haiwainet.ui.home.activity;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.OvershootInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.aliyun.svideo.common.utils.NotchScreenUtil;
import com.bumptech.glide.Glide;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.util.DensityUtils;
import com.lcworld.haiwainet.framework.util.ScreenUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.share.MoreShareDialog;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.home.adapter.NewsInfoAdapter;
import com.lcworld.haiwainet.ui.home.bean.ChildSpecialVoCBean;
import com.lcworld.haiwainet.ui.home.bean.NewsInfoBean;
import com.lcworld.haiwainet.ui.home.busines.SensorViewWebNewsDetailEvent;
import com.lcworld.haiwainet.ui.home.model.SpecialModel;
import com.lcworld.haiwainet.ui.home.modelimpl.SpecialImpl;
import com.lcworld.haiwainet.ui.home.presenter.SpecialPresenter;
import com.lcworld.haiwainet.ui.home.response.SpecialDetailResponse;
import com.lcworld.haiwainet.ui.home.view.SpecialView;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import net.lucode.hackware.magicindicator.FragmentContainerHelper;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.UIUtil;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
@Route(path = ConstantUtils.ACTIVITY_SPECIAL)
public class SpecialScrollingActivity extends BaseActivity<SpecialModel, SpecialView, SpecialPresenter> implements SpecialView, View.OnClickListener {
    private AppBarLayout layout;
    private CollapsingToolbarLayout toolbarLayout;
    private TextView tvTitle;
    private CollapsingToolbarLayoutState state;
    private NestedScrollView scrollView;
    private String shareTile;
    private String shareContent;
    private String shareImg;
    private String shareLink;
    private LinearLayout llBack;
    private LinearLayout llMore;
    private LinearLayout llColumn;
    private String specialId;
    private TextView tvName;
    private TextView tvContent;
    private ImageView banners;
    private RelativeLayout rlTop;

    private MagicIndicator specialTab;
    private LinearLayout desLayout;
    private Toolbar toolbar;
    private boolean hasBanner;
    private boolean hasSubTitle;
    private boolean hasTitle;
    private boolean hasContent;
    private ArrayList<String> mTabEntities = new ArrayList<>();
    private ArrayList<View> listViews = new ArrayList<>();
    private ArrayList<NewsInfoAdapter> listAdapters = new ArrayList<>();
    private List<ChildSpecialVoCBean.SpecialNews> list;
    private FragmentContainerHelper fragmentContainerHelper;

    private boolean scrollBySelect = false;
    private int offsetY = 0;
    private boolean stopSroll = false;
    private NewsInfoBean bean;
    private MoreShareDialog moreShareDialog;

    private enum CollapsingToolbarLayoutState {
        EXPANDED,
        COLLAPSED,
        INTERNEDIATE
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.ll_back:
                finish();
                break;
            case R.id.ll_more:
                showMoreDialog();
                break;
        }
    }

    /**
     */
    private void showMoreDialog() {
        if (columnSpecial != null) {
            if (moreShareDialog == null) {
                moreShareDialog = new MoreShareDialog(this);
            }
            moreShareDialog.setOnlyTop(true);
            BaseSearchBean baseSearchBean = new BaseSearchBean();
            baseSearchBean.setId(specialId);
            baseSearchBean.setTitle(columnSpecial.getSpecialName());
            List<String> cover = new ArrayList<>();
            cover.add(columnSpecial.getImgUrl());
            baseSearchBean.setCover(cover);
            baseSearchBean.setSummary(columnSpecial.getSummary());
            baseSearchBean.setShareUrl(columnSpecial.getShareUrl());
            baseSearchBean.setContentType(Constants.TYPE_SPECIAL);
            moreShareDialog.setShareContent(baseSearchBean, null);
            moreShareDialog.show();

//            SensorsShareBean shareBean = SensorsUtils.getShareBean(StringUtil.setStrText(baseSearchBean.getId()), StringUtil.setStrText(baseSearchBean.getTitle()), "13", baseSearchBean.getChannelTitle(), baseSearchBean.getTags());
//            SensorsUtils.shareClick(shareBean);
        }
    }

    @Override
    public SpecialPresenter createPresenter() {
        return new SpecialPresenter();
    }

    @Override
    public SpecialModel createModel() {
        return new SpecialImpl();
    }

    @Override
    public void onCreate() {
        setContentView(R.layout.activity_special_scrolling);
        EventBus.getDefault().register(this);
        showMusicControl();
    }

    @Override
    public void setStatusBar(int color) {
        if (NotchScreenUtil.checkNotchScreen(this)) {
            mImmersionBar.fitsSystemWindows(true)
                    .statusBarColor(R.color.black)
                    .statusBarDarkFont(false)
                    .init();
        } else {
            mImmersionBar.fitsSystemWindows(false)
                    .transparentStatusBar().init();
        }
    }

    @Override
    public void initView() {
        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            specialId = bundle.getString("specialId");
            bean = (NewsInfoBean) bundle.getSerializable("newsInfo");

//            if (bean != null) {
//                SensorViewWebNewsDetailEvent.getInstance().specialDetailsEvent(bean);
//            }
        }
        scrollView = findViewById(R.id.nest_scroll_view);
        tvName = (TextView) findViewById(R.id.tv_name);
        specialTab = (MagicIndicator) findViewById(R.id.special_tab);
        desLayout = (LinearLayout) findViewById(R.id.special_des);
        tvContent = (TextView) findViewById(R.id.tv_content);
        banners = (ImageView) findViewById(R.id.banners);
        llBack = (LinearLayout) findViewById(R.id.ll_back);
        llBack.setOnClickListener(this);
        llMore = (LinearLayout) findViewById(R.id.ll_more);
        llMore.setOnClickListener(this);
        toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        llColumn = (LinearLayout) findViewById(R.id.ll_column);
        layout = (AppBarLayout) findViewById(R.id.app_bar);
        toolbarLayout = (CollapsingToolbarLayout) findViewById(R.id.toolbar_layout);
        tvTitle = (TextView) findViewById(R.id.button_bar_title);
        final ImageView ivSpecialBack = (ImageView) findViewById(R.id.iv_special_back);
        layout.setExpanded(true, true);
        rlTop = findViewById(R.id.rl_top);
        if (!NotchScreenUtil.checkNotchScreen(this)) {
            Toolbar.LayoutParams layoutParams = (Toolbar.LayoutParams) rlTop.getLayoutParams();
            layoutParams.topMargin = layoutParams.topMargin + ScreenUtil.dip2px(this,10);
            rlTop.setLayoutParams(layoutParams);
        }
        layout.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() {
            @Override
            public void onOffsetChanged(AppBarLayout appBarLayout, int verticalOffset) {
                if (verticalOffset == 0) {
                    if (state != CollapsingToolbarLayoutState.EXPANDED) {
                        state = CollapsingToolbarLayoutState.EXPANDED;//修改状态标记为展开
                        toolbarLayout.setTitle("");
                    }
                } else if (Math.abs(verticalOffset) >= appBarLayout.getTotalScrollRange()) {
                    if (state != CollapsingToolbarLayoutState.COLLAPSED) {

                        tvTitle.setVisibility(View.VISIBLE);
                        if (hasSubTitle) {
                            specialTab.setVisibility(View.VISIBLE);
                        }
                        toolbarLayout.setTitle("");
                        banners.setVisibility(View.INVISIBLE);
                        desLayout.setVisibility(View.INVISIBLE);
                        ivSpecialBack.setImageResource(R.mipmap.titlebar_back);
                        state = CollapsingToolbarLayoutState.COLLAPSED;//修改状态标记为折叠
                    }
                } else {
                    if (state != CollapsingToolbarLayoutState.INTERNEDIATE) {
                        if (state == CollapsingToolbarLayoutState.COLLAPSED) {
                            tvTitle.setVisibility(View.GONE);//由折叠变为中间状态
                            if (hasSubTitle) {
                                specialTab.setVisibility(View.GONE);
                            }
                        }
                        banners.setVisibility(View.VISIBLE);
                        desLayout.setVisibility(View.VISIBLE);
                        ivSpecialBack.setImageResource(R.mipmap.botton_picture_return);
                        toolbarLayout.setTitle("");
                        state = CollapsingToolbarLayoutState.INTERNEDIATE;//修改状态标记为中间
                    }
                }
            }
        });

        scrollView.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() {

            @Override
            public void onScrollChange(NestedScrollView v, int scrollX, int scrollY, int oldScrollX, int oldScrollY) {
                if (!scrollBySelect && !stopSroll) {
                    if (hasSubTitle) {
                        int[] viewY = new int[listViews.size()];
                        for (int i = 0; i < listViews.size(); i++) {
                            if (i == 0) {
                                viewY[0] = 0;
                            } else {
                                viewY[i] = viewY[i - 1] + listViews.get(i - 1).getMeasuredHeight();
                            }
                        }
                        fragmentContainerHelper.handlePageSelected(setTabByY(scrollY, viewY));
//                        if(specialTab.getCurrentTab() != setTabByY(scrollY, viewY)) {
//                            specialTab.setCurrentTab(setTabByY(scrollY, viewY));
//                        }
                    }
                } else {
                    int scrollViewHeight = 0;
                    for (int i = 0; i < listViews.size(); i++) {
                        scrollViewHeight = scrollViewHeight + listViews.get(i).getMeasuredHeight();
                    }
                    if (Math.abs(scrollY - offsetY) <= 1 || Math.abs(scrollY + scrollView.getHeight() - scrollViewHeight) <= 1) {
                        scrollBySelect = false;
                        stopSroll = true;
                        offsetY = 0;
                        new Handler().postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                stopSroll = false;
                            }
                        }, 100);
                    }
                }
                //滚动时停止视频播放
//                for (int i=0;i<listAdapters.size();i++) {
//                    if (listAdapters.get(i).playposition>-1) {
//                        if (videoItemView != null) {
//                            videoItemView.stop();
//                            videoItemView.release();
//                            FrameLayout frameLayout = (FrameLayout) ((RelativeLayout) lastplayrl.getParent()).findViewById(R.id.layout_video);
//                            frameLayout.removeAllViews();
//                            (((RelativeLayout) lastplayrl.getParent()).findViewById(R.id.rl_showview)).setVisibility(View.VISIBLE);
//                            lastplayrl = null;
//                            listAdapters.get(i).playposition = -1;
//                        }
//                    }
//                }
            }
        });
    }

    private int setTabByY(int scrollY, int[] viewTitleY) {
        int index = 0;
        int temp = 0;
        int[] viewTitleYs = new int[viewTitleY.length + 1];
        for (int i = 0; i < viewTitleY.length; i++) {
            viewTitleYs[i] = viewTitleY[i];
        }
        viewTitleYs[viewTitleY.length] = scrollY;

        int size = viewTitleYs.length;
        for (int i = 0; i < size - 1; i++) {
            for (int j = 0; j < size - 1 - i; j++) {
                if (viewTitleYs[j] > viewTitleYs[j + 1])  //交换两数位置
                {
                    temp = viewTitleYs[j];
                    viewTitleYs[j] = viewTitleYs[j + 1];
                    viewTitleYs[j + 1] = temp;
                }
            }
        }

        for (int i = 0; i < size; i++) {
            if (scrollY == viewTitleYs[i]) {
                index = i;
                break;
            }
        }
        if (index == 0) {
            return 0;
        } else {
            return index - 1;
        }
    }

    @Override
    public void dealLogicAfterInits() {
        ActionBar bar = getSupportActionBar();
        if (bar != null) {
            bar.show();
        }
        CollapsingToolbarLayout.LayoutParams layoutParams = (CollapsingToolbarLayout.LayoutParams) banners.getLayoutParams();
        layoutParams.width = ScreenUtil.getScreenWidth(this);
        layoutParams.height = (int) ((23f / 72) * ScreenUtil.getScreenWidth(this));
        banners.setLayoutParams(layoutParams);
        getPresenter().categoryDetail(specialId);
    }

    private boolean isAutoTop;
    private ChildSpecialVoCBean.ColumnSpecial columnSpecial;

    @Override
    public void setData(SpecialDetailResponse mResponse) {
        if (isAutoTop) {
            listAdapters.clear();
            mTabEntities.clear();
            listViews.clear();
            scrollView.scrollTo(0, 0);
            layout.setExpanded(true, true);
            if (llColumn.getChildCount() > 0) {
                llColumn.removeAllViews();
            }
            isAutoTop = false;
        }
        ChildSpecialVoCBean cmsCategory = mResponse.getData();
        SensorViewWebNewsDetailEvent.getInstance().specialDetailsEvent(cmsCategory);
        list = cmsCategory.getSubSpecialList();
        columnSpecial = cmsCategory.getColumnSpecial();
        if (columnSpecial == null) {
            return;
        }
        if (!TextUtils.isEmpty(columnSpecial.getSpecialName())) {
            shareTile = columnSpecial.getSpecialName();
            tvName.setVisibility(View.VISIBLE);
            tvName.setText(shareTile);
            tvTitle.setText(shareTile);
            hasTitle = true;
        } else {
            tvName.setVisibility(View.GONE);
            tvTitle.setText("");
            hasTitle = false;
        }
        shareLink = StringUtil.NulltoString(columnSpecial.getShareUrl());
        shareContent = StringUtil.NulltoString(columnSpecial.getSummary());
        shareImg = StringUtil.NulltoString(columnSpecial.getImgUrl());
        if (!TextUtils.isEmpty(columnSpecial.getSummary())) {
            tvContent.setText(columnSpecial.getSummary());
            tvContent.setVisibility(View.VISIBLE);
            hasContent = true;
        } else {
            tvContent.setVisibility(View.GONE);
            hasContent = false;
        }
        String imgUrl1 = null;
        if (!StringUtil.isNullOrEmpty(columnSpecial.getThumbnail())) {
            imgUrl1 = columnSpecial.getThumbnail();
        } else {
            imgUrl1 = columnSpecial.getImgUrl();
        }
        if (imgUrl1 != null) {
            List<String> imgUrl = new ArrayList<>();
            imgUrl.add(imgUrl1);
            Glide.with(this).load(imgUrl.get(0)).into(banners);
            banners.setVisibility(View.VISIBLE);
            hasBanner = true;
        } else {
            hasBanner = false;
            banners.setVisibility(View.VISIBLE);
        }
        if (list != null && list.size() > 0) {
            hasSubTitle = true;
        }
        calculateHeight();
        if (list != null && list.size() > 0) {
            setColumb(cmsCategory, list);
        }
        if (hasSubTitle) {
            CommonNavigator commonNavigator = new CommonNavigator(this);
            commonNavigator.setAdapter(new CommonNavigatorAdapter() {
                @Override
                public int getCount() {
                    return mTabEntities.size();
                }

                @Override
                public IPagerTitleView getTitleView(Context context, final int index) {
                    SimplePagerTitleView simplePagerTitleView = new ColorTransitionPagerTitleView(context);
                    simplePagerTitleView.setNormalColor(Color.GRAY);
                    simplePagerTitleView.setSelectedColor(Color.GRAY);
                    simplePagerTitleView.setTextSize(16);
                    simplePagerTitleView.setText(mTabEntities.get(index));
                    simplePagerTitleView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            scrollView.smoothScrollTo(0, 0);
                            scrollBySelect = true;
                            fragmentContainerHelper.handlePageSelected(index);
                            int offset = 0;
                            if (index > 0) {
                                for (int i = 0; i < index; i++) {
                                    offset = offset + listViews.get(i).getMeasuredHeight();
                                }
                            }
                            offsetY = offset;
//                            LogUtils.i("offset==" + offsetY);
//                            int scrollViewHeight = 0;
//                            for (int i = 0; i < listViews.size(); i++) {
//                                scrollViewHeight = scrollViewHeight + listViews.get(i).getMeasuredHeight();
//                            }

//                            int maxOffsetY = scrollViewHeight - scrollView.getHeight();
//                            if (offsetY >= maxOffsetY && Math.abs(scrollView.getScrollY() - maxOffsetY) <= 1) {
//                                scrollBySelect = false;
//                            } else {
//                                scrollView.post(new Runnable() {
//                                    @Override
//                                    public void run() {
//                                        LogUtils.i("offsetY==" + offsetY);
                            scrollView.smoothScrollTo(0, offsetY);
//                                    }
//                                });
//                            }
                        }
                    });
                    return simplePagerTitleView;
                }

                @Override
                public IPagerIndicator getIndicator(Context context) {
                    LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
                    linePagerIndicator.setMode(LinePagerIndicator.MODE_EXACTLY);
                    linePagerIndicator.setLineWidth(UIUtil.dip2px(context, 10));
                    linePagerIndicator.setColors(getResources().getColor(R.color.blue));
                    return linePagerIndicator;
                }
            });
            specialTab.setNavigator(commonNavigator);
            LinearLayout titleContainer = commonNavigator.getTitleContainer(); // must after setNavigator
            titleContainer.setShowDividers(LinearLayout.SHOW_DIVIDER_MIDDLE);
            titleContainer.setDividerDrawable(new ColorDrawable() {
                @Override
                public int getIntrinsicWidth() {
                    return UIUtil.dip2px(SpecialScrollingActivity.this, 15);
                }
            });
            fragmentContainerHelper = new FragmentContainerHelper(specialTab);
            fragmentContainerHelper.setInterpolator(new OvershootInterpolator(2.0f));
            fragmentContainerHelper.setDuration(300);
        }


    }

    @Override
    public void setMoreData(List<BaseSearchBean> list, int index) {
        List<BaseSearchBean> lists = listAdapters.get(index).getLists();
        if (lists != null) {
            lists.addAll(list);
        }
        listAdapters.get(index).notifyDataSetChanged();
        View view = listViews.get(index);
        TextView tvMore = view.findViewById(R.id.tv_more);
        if (list.size() < 5) {
            tvMore.setVisibility(View.GONE);
        } else {
            tvMore.setVisibility(View.VISIBLE);
        }
    }

    private SparseIntArray pageNos = new SparseIntArray();

    /**
     * 设置栏目数据
     */
    public void setColumb(final ChildSpecialVoCBean mResponse, final List<ChildSpecialVoCBean.SpecialNews> list) {
        mTabEntities.clear();
        listViews.clear();
        for (int i = 0; i < list.size(); i++) {
            View view = View.inflate(this, R.layout.item_specia_column, null);
            TextView tvNum = view.findViewById(R.id.tv_num);
            TextView tvTotalNum = view.findViewById(R.id.tv_totalNum);
            TextView tvColumn = view.findViewById(R.id.tv_column);
            LinearLayout layout = view.findViewById(R.id.layout_title);
            RecyclerView lvContent = view.findViewById(R.id.lv_content);
            lvContent.setNestedScrollingEnabled(false);
            lvContent.setLayoutManager(new LinearLayoutManager(this));
            TextView tvMore = view.findViewById(R.id.tv_more);
            final String specialCode = list.get(i).getSpecialCode();
            final int index = i;

            if (hasSubTitle) {
                layout.setVisibility(View.VISIBLE);
                tvNum.setText((i + 1) + "");
                tvTotalNum.setText("" + list.size());
                tvColumn.setText(list.get(i).getSpecialName());
            } else {
                layout.setVisibility(View.GONE);
            }

            setColumnData(list.get(i).getNewsInfoList(), lvContent);
            if (list.get(i).getNewsInfoList() == null || list.get(i).getNewsInfoList().size() < 5) {
                tvMore.setVisibility(View.GONE);
            } else {
                tvMore.setVisibility(View.VISIBLE);
            }

            tvMore.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    int pageNo = pageNos.get(index, 1);
                    pageNo++;
                    pageNos.put(index, pageNo);
                    loadMore(specialCode, pageNo, index);
                }
            });
            llColumn.addView(view);
            listViews.add(view);
            mTabEntities.add(list.get(i).getSpecialName());
        }
    }


    public void changeListViewHeight(ListView listView, int addHeight) {
        ViewGroup.LayoutParams params = listView.getLayoutParams();

        params.height += addHeight;

        listView.setLayoutParams(params);
    }

    /**
     * 设置新闻栏目数据
     */
    public void setColumnData(List<BaseSearchBean> cmsContentList, RecyclerView lvContent) {
        if (cmsContentList == null) {
            cmsContentList = new ArrayList<>();
        }
        final NewsInfoAdapter adapter = new NewsInfoAdapter(this, cmsContentList, this);
        lvContent.setAdapter(adapter);
//        setListViewHeightBasedOnChildren(lvContent, adapter);
        listAdapters.add(adapter);
    }

    private int titleHeight = 0;
    private int titleTopMargin = 0;
    private int contentHeight = 0;
    private int contentTopMargin = 0;
    private int subtitleHeight = 0;
    private int bannerHeight = 0;
    private int actionBarHeight = 0;
    private int toolbarHeight = 0;
    private int desHeight = 0;
    private int lineHeight = 0;
    private Timer timer = null;

    private void calculateHeight() {

        lineHeight = DensityUtils.dip2px(SpecialScrollingActivity.this, 11);
        if (hasSubTitle) {
            subtitleHeight = DensityUtils.dip2px(SpecialScrollingActivity.this, 40);
        }
        if (hasTitle) {
            titleTopMargin = DensityUtils.dip2px(SpecialScrollingActivity.this, 10);
            ViewTreeObserver vto = tvName.getViewTreeObserver();
            vto.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                @Override
                public void onGlobalLayout() {
                    if (titleHeight > 0) {
                        tvName.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                    }
                    titleHeight = tvName.getMeasuredHeight();
                }
            });
//            titleHeight = DensityUtils.dip2px(SpecialScrollingActivity.this, 40);
        }
        if (hasContent) {
            contentTopMargin = DensityUtils.dip2px(SpecialScrollingActivity.this, 6);
            ViewTreeObserver vto = tvContent.getViewTreeObserver();
            vto.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                @Override
                public void onGlobalLayout() {
                    if (contentHeight > 0) {
                        tvContent.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                    }
                    contentHeight = tvContent.getMeasuredHeight();
                }
            });
//            contentHeight = DensityUtils.dip2px(SpecialScrollingActivity.this, 70);
        }

        TypedValue tv = new TypedValue();

        if (getTheme().resolveAttribute(android.R.attr.actionBarSize, tv, true)) {
            toolbarHeight = TypedValue.complexToDimensionPixelSize(tv.data, getResources().getDisplayMetrics());//单位是px
        }
        actionBarHeight = toolbarHeight + subtitleHeight;
        if (hasBanner) {
            bannerHeight = (int) (DensityUtils.getWidth(this) / 3.125f);
        } else {
            bannerHeight = toolbarHeight + DensityUtils.dip2px(SpecialScrollingActivity.this, 40);
        }
        if (hasTitle || hasContent) {
            if (timer == null) {
                timer = new Timer();
            }
            timer.schedule(new TimerTask() {

                public void run() {
                    if (hasTitle) {
                        if (titleHeight > 0) {
                            if (hasContent) {
                                if (contentHeight > 0) {
                                    desHeight = titleHeight + contentHeight + titleTopMargin + contentTopMargin + lineHeight;
                                    if (timer != null) {
                                        timer.cancel();
                                        timer = null;
                                    }
                                    EventBus.getDefault().post(new MessageEvent(MessageEvent.SET_TOOLBAR_LAYOUT_HEIGHT));
                                }
                            } else {
                                desHeight = titleHeight + titleTopMargin + lineHeight;
                                if (timer != null) {
                                    timer.cancel();
                                    timer = null;
                                }
                                EventBus.getDefault().post(new MessageEvent(MessageEvent.SET_TOOLBAR_LAYOUT_HEIGHT));

                            }
                        }
                    } else {
                        if (hasContent) {
                            if (contentHeight > 0) {
                                desHeight = contentHeight + contentTopMargin + lineHeight;
                                if (timer != null) {
                                    timer.cancel();
                                    timer = null;
                                }
                                EventBus.getDefault().post(new MessageEvent(MessageEvent.SET_TOOLBAR_LAYOUT_HEIGHT));
                            }
                        }
                    }
                }

            }, 300, 300);
        } else {
            desHeight = 0 + lineHeight;
            setToolbarLayoutHeight();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessage(MessageEvent event) {
        if (event != null) {
            if (event.getCode() == MessageEvent.SET_TOOLBAR_LAYOUT_HEIGHT) {
                setToolbarLayoutHeight();
            }
            if (event.getCode() == MessageEvent.NOINTEREST_NEWS_LIST) {
                isAutoTop = true;
                getPresenter().categoryDetail("4");
            }
        }
    }

    private void setToolbarLayoutHeight() {
        int appBarHeight = bannerHeight + desHeight;
        CollapsingToolbarLayout.LayoutParams bannerParams = new CollapsingToolbarLayout.LayoutParams(CollapsingToolbarLayout.LayoutParams.MATCH_PARENT, bannerHeight);
        bannerParams.setCollapseMode(CollapsingToolbarLayout.LayoutParams.COLLAPSE_MODE_PARALLAX);
        bannerParams.setParallaxMultiplier(0.7f);
        banners.setLayoutParams(bannerParams);
        CollapsingToolbarLayout.LayoutParams desParams = new CollapsingToolbarLayout.LayoutParams(CollapsingToolbarLayout.LayoutParams.MATCH_PARENT, desHeight);
        desParams.setCollapseMode(CollapsingToolbarLayout.LayoutParams.COLLAPSE_MODE_PARALLAX);
        desParams.setParallaxMultiplier(0.7f);
        desParams.gravity = Gravity.BOTTOM;
        desLayout.setLayoutParams(desParams);
        CollapsingToolbarLayout.LayoutParams toolbarParams = new CollapsingToolbarLayout.LayoutParams(CollapsingToolbarLayout.LayoutParams.MATCH_PARENT, actionBarHeight);
        toolbarParams.setCollapseMode(CollapsingToolbarLayout.LayoutParams.COLLAPSE_MODE_PIN);
        toolbar.setLayoutParams(toolbarParams);
        layout.setLayoutParams(new CoordinatorLayout.LayoutParams(CoordinatorLayout.LayoutParams.MATCH_PARENT, appBarHeight));
        layout.setVisibility(View.VISIBLE);
        scrollView.setVisibility(View.VISIBLE);
    }

    private void loadMore(String speciasCode, int pageNo, int index) {
        getPresenter().moreNews(speciasCode, pageNo, 5, index);
    }

    @Override
    public void onPause() {
        super.onPause();
    }

    @Override
    public void onDestroy() {
        if (timer != null) {
            timer.cancel();
            timer = null;
        }
        EventBus.getDefault().unregister(this);
        super.onDestroy();
    }
}
