package com.lcworld.haiwainet.ui.home.activity;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.aliyun.svideo.editor.util.ActivitiesAdd;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.DensityUtils;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.ScreenUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.video.IndicatorManger;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.home.adapter.NewsPaperAdapter;
import com.lcworld.haiwainet.ui.home.bean.newspapers.layout.LayoutBean;
import com.lcworld.haiwainet.ui.home.model.NewspapersCoverModel;
import com.lcworld.haiwainet.ui.home.modelimpl.NewspapersCoverImpl;
import com.lcworld.haiwainet.ui.home.presenter.NewspapersCoverPresenter;
import com.lcworld.haiwainet.ui.home.view.NewspapersCoverView;
import com.youth.banner.BannerConfig;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;


/**
 * 报纸页
 */
public class NewsPaperActivity extends BaseActivity<NewspapersCoverModel, NewspapersCoverView, NewspapersCoverPresenter> implements NewspapersCoverView {

    @BindView(R.id.view_top)
    public View viewTop;
    @BindView(R.id.iv_bg)
    public ImageView ivBg;
    @BindView(R.id.recycler_view)
    public RecyclerView mRecyclerview;

    @BindView(R.id.indiator)
    public IndicatorManger indiator;

    @BindView(R.id.tv_date)
    public TextView tvDate;

    private NewsPaperAdapter newsPaperAdapter;

    public String currDate;
    public String currDateHw;
    private SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
    protected int show_width = 0;// 可显示区域的宽度
    protected int show_height = 0;// 可显示区域的高度
    List<LayoutBean> mList = new ArrayList<>();

    @Override
    public void onCreate() {
        setContentView(R.layout.act_news_paper);
    }

    @Override
    public NewspapersCoverModel createModel() {
        return new NewspapersCoverImpl();
    }

    @Override
    public NewspapersCoverPresenter createPresenter() {
        return new NewspapersCoverPresenter();
    }


    public void initView() {

        ActivitiesAdd.addActivity(this);

        mImmersionBar.fitsSystemWindows(false)
                .statusBarColor(R.color.transparent)
                .statusBarDarkFont(false)
                .init();

        if (Build.VERSION.SDK_INT >= 19) {
            viewTop.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT,
                    AppUtils.getStatusBarHeight(this)));
        }

        initAdapter();
        initDate();
        getData();
        showMusicControl();
    }


    Boolean draw=true;
    private void initAdapter() {
        mRecyclerview.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        newsPaperAdapter = new NewsPaperAdapter(this);


        mRecyclerview.getViewTreeObserver().addOnDrawListener(new ViewTreeObserver.OnDrawListener() {
            @Override
            public void onDraw() {
                if(draw) {
                    int imageWidth = (int) (mRecyclerview.getHeight() * 0.68);
//                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(imageWidth, mRecyclerview.getHeight());
//                    layoutParams.setMargins((mRecyclerview.getWidth() - imageWidth) / 2, 0, 0, 0);
//                    mViewPager.setLayoutParams(layoutParams);
                    show_width = imageWidth;
                    show_height = mRecyclerview.getHeight();
                    draw = false;
                    LogUtils.d("measureHeight=2=="+show_height);
                }
            }
        });




        indiator.setIndicatorGravity(BannerConfig.CENTER);
        indiator.setIndicatorSize(2);
        indiator.start(false);
        indiator.setScrollListener(mRecyclerview, this);

        mRecyclerview.addItemDecoration(new RecyclerView.ItemDecoration() {
            @Override
            public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                LinearLayoutManager layoutManager = (LinearLayoutManager) parent.getLayoutManager();
                int position = layoutManager.getPosition(view);
                if (position == 0) {
                    outRect.left = DensityUtils.dip2px(NewsPaperActivity.this, 6);
                } else if (position == 1) {
                    outRect.left = -DensityUtils.dip2px(NewsPaperActivity.this, 8);
                    outRect.right = DensityUtils.dip2px(NewsPaperActivity.this, 6);
                }
            }
        });
        mRecyclerview.setAdapter(newsPaperAdapter);
    }

    private void initDate() {
        StringUtil.setTypeFaceBold(tvDate, this);
        show_width = ScreenUtil.dip2px(this, 316);
        show_height = ScreenUtil.getScreenHeight(this) - ScreenUtil.dip2px(NewsPaperActivity.this, 56 + 28 + 20 + 20 + 44 + 135)
                - AppUtils.getStatusBarHeight(this);
        currDate = sdf.format(new Date());
    }

    private void getData() {
        getPresenter().getNewsPaperCover(currDate);
    }


    @Override
    public void dealLogicAfterInits() {

    }

    public void setFontSize() {

    }


    @OnClick(R.id.iv_comment_close)
    public void click(View view) {
        switch (view.getId()) {
            case R.id.iv_comment_close:
                ActivitiesAdd.finishAllActivity();
                finish();
                break;
        }
    }

    @Override
    public void finish() {
        super.finish();
        this.overridePendingTransition(0, R.anim.bottom_end);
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
                if (newsPaperAdapter != null) {
                    newsPaperAdapter.setBitmap(bitmap);
                }
//                // 将ImageView进行高斯模糊【25是最高模糊等级】【0x77000000是蒙上一层颜色，此参数可不填】
//                UtilBitmap.blurImageView(this, ivBg, 25, 0xCCffffff);
            } else {
                // 获取的Bitmap为null时，用半透明代替
                ivBg.setBackgroundColor(0xB3343435);
            }
        }
    }

    // 取消订阅
    @Override
    public void onStop() {
        EventBus.getDefault().unregister(this);
        super.onStop();
    }

    @Override
    public void setPaperData(List<LayoutBean> list) {
        mList.clear();
        mList.addAll(list);
        indiator.setViewTitle(tvDate, mList);
        newsPaperAdapter.setData(mList);
    }
}

