package com.lcworld.haiwainet.framework.widget.video;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.ScreenUtil;
import com.lcworld.haiwainet.ui.home.bean.newspapers.layout.LayoutBean;
import com.lcworld.haiwainet.ui.home.view.ScrollAutoPlayListener;
import com.youth.banner.BannerConfig;

import java.util.ArrayList;
import java.util.List;

public class IndicatorManger extends FrameLayout {

    private int indicatorSize;
    private DisplayMetrics dm;
    private List<ImageView> indicatorImages;
    private Context context;
    private int mIndicatorWidth;
    private int mIndicatorHeight;
    private int mIndicatorMargin;
    private int mIndicatorSelectedResId;
    private int mIndicatorUnselectedResId;
    private LinearLayout indicator;
    private int gravity;
    private int count;
    private int currentItem;
    int currentIndex = 0;
    private Boolean halfWidth = true;
    private TextView tvDate;
    private List<LayoutBean> mList;

    public IndicatorManger(Context context) {
        this(context, null);
    }

    public IndicatorManger(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public IndicatorManger(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.context = context;
        indicatorImages = new ArrayList<>();
        dm = context.getResources().getDisplayMetrics();
        indicatorSize = dm.widthPixels / 80;
        initView(context, attrs);
    }


    private void initView(Context context, AttributeSet attrs) {
        handleTypedArray(context, attrs);
        View view = LayoutInflater.from(context).inflate(R.layout.indicator_point, this, true);
        indicator = view.findViewById(R.id.circleIndicator);
    }


    private void handleTypedArray(Context context, AttributeSet attrs) {
        if (attrs == null) {
            return;
        }
        TypedArray typedArray = context.obtainStyledAttributes(attrs, R.styleable.Indicator);
        mIndicatorWidth = typedArray.getDimensionPixelSize(R.styleable.Indicator_indicator_width, indicatorSize);
        mIndicatorHeight = typedArray.getDimensionPixelSize(R.styleable.Indicator_indicator_height, indicatorSize);
        mIndicatorMargin = typedArray.getDimensionPixelSize(R.styleable.Indicator_indicator_margin, BannerConfig.PADDING_SIZE);
        mIndicatorSelectedResId = typedArray.getResourceId(R.styleable.Indicator_indicator_drawable_selected, com.youth.banner.R.drawable.gray_radius);
        mIndicatorUnselectedResId = typedArray.getResourceId(R.styleable.Indicator_indicator_drawable_unselected, com.youth.banner.R.drawable.white_radius);
        typedArray.recycle();
    }

    public IndicatorManger setIndicatorGravity(int type) {
        switch (type) {
            case BannerConfig.LEFT:
                this.gravity = Gravity.LEFT | Gravity.CENTER_VERTICAL;
                break;
            case BannerConfig.CENTER:
                this.gravity = Gravity.CENTER;
                break;
            case BannerConfig.RIGHT:
                this.gravity = Gravity.RIGHT | Gravity.CENTER_VERTICAL;
                break;
        }
        return this;
    }

    public IndicatorManger setIndicatorSize(int size) {
        this.count = size;
        return this;
    }

    public IndicatorManger start() {
        createIndicator();
        setData();
        return this;
    }

    public IndicatorManger start(Boolean halfWidth) {
        this.halfWidth = halfWidth;
        createIndicator();
        setData();
        return this;
    }


    public IndicatorManger start2() {
        createIndicator2();
        setData();
        return this;
    }

    private void setData() {
        currentItem = 1;
        if (gravity != -1) {
            indicator.setGravity(gravity);
        }
    }


    private void createIndicator() {
        indicatorImages.clear();
        indicator.removeAllViews();
        for (int i = 0; i < count; i++) {
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            LinearLayout.LayoutParams params;
            if (i == 0) {
                params = new LinearLayout.LayoutParams(mIndicatorWidth, mIndicatorHeight);
                imageView.setImageResource(mIndicatorSelectedResId);
            } else {
                if (halfWidth) {
                    params = new LinearLayout.LayoutParams(mIndicatorWidth / 2, mIndicatorHeight);
                } else {
                    params = new LinearLayout.LayoutParams(mIndicatorWidth, mIndicatorHeight);
                }
                imageView.setImageResource(mIndicatorUnselectedResId);
            }
            params.leftMargin = mIndicatorMargin;
            params.rightMargin = mIndicatorMargin;
            indicatorImages.add(imageView);
            indicator.addView(imageView, params);
        }
    }

    private void createIndicator2() {
        indicatorImages.clear();
        indicator.removeAllViews();
        for (int i = 0; i < count; i++) {
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            LinearLayout.LayoutParams params;
            params = new LinearLayout.LayoutParams(mIndicatorWidth / 2, mIndicatorHeight);
            imageView.setImageResource(mIndicatorUnselectedResId);
            params.leftMargin = mIndicatorMargin;
            params.rightMargin = mIndicatorMargin;
            indicatorImages.add(imageView);
            indicator.addView(imageView, params);
        }
    }

    public IndicatorManger setCurrentPosition(int currentPosition) {
        if (currentPosition - 1 >= 0) {
            ImageView imageView = indicatorImages.get(currentPosition - 1);
            LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) imageView.getLayoutParams();
            if (halfWidth) {
                params.width = mIndicatorWidth / 2;
            } else {
                params.width = mIndicatorWidth;
            }
            imageView.setImageResource(mIndicatorUnselectedResId);
            imageView.setLayoutParams(params);
        }
        if (currentPosition + 1 < count) {
            ImageView imageView2 = indicatorImages.get(currentPosition + 1);
            LinearLayout.LayoutParams params2 = (LinearLayout.LayoutParams) imageView2.getLayoutParams();
            if (halfWidth) {
                params2.width = mIndicatorWidth / 2;
            } else {
                params2.width = mIndicatorWidth;
            }
            imageView2.setImageResource(mIndicatorUnselectedResId);
            imageView2.setLayoutParams(params2);
        }

        if (indicatorImages != null) {
            if (indicatorImages.get(currentPosition) != null) {
                ImageView imageView1 = indicatorImages.get(currentPosition);
                LinearLayout.LayoutParams params1 = (LinearLayout.LayoutParams) imageView1.getLayoutParams();
                params1.width = mIndicatorWidth;
                imageView1.setImageResource(mIndicatorSelectedResId);
                imageView1.setLayoutParams(params1);
            } else if (indicatorImages.get(0) != null) {
                ImageView imageView1 = indicatorImages.get(currentPosition);
                LinearLayout.LayoutParams params1 = (LinearLayout.LayoutParams) imageView1.getLayoutParams();
                params1.width = mIndicatorWidth;
                imageView1.setImageResource(mIndicatorSelectedResId);
                imageView1.setLayoutParams(params1);
            }

        }

        if (tvDate != null && mList != null && mList.size() >= 2) {
            tvDate.setText(mList.get(currentPosition).getPeriodNum());
        }

        return this;
    }

    public IndicatorManger setScrollListener(RecyclerView recyclerView, Context mContext) {
        int screenWidth = ScreenUtil.getScreenWidth(mContext);

        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
                int adapterNowPos = linearLayoutManager.findFirstVisibleItemPosition();
                View viewFirst = linearLayoutManager.findViewByPosition(adapterNowPos);
                if (screenWidth != 0 && viewFirst != null) {
                    float right = viewFirst.getRight();
                    float ratio = right / screenWidth;
                    if (dx > 0) {
                        // 左滑
                        if (ratio > 0.6) {
                            if (currentIndex != adapterNowPos) {
                                currentIndex = adapterNowPos;
                                setCurrentPosition(currentIndex);
                            }
                        } else if (ratio < 0.6) {
                            if (currentIndex != adapterNowPos + 1) {
                                currentIndex = adapterNowPos + 1;
                                setCurrentPosition(currentIndex);
                            }
                        }
                    } else if (dx < 0) {
                        // 右滑
                        if (ratio > 0.4) {
                            if (currentIndex != adapterNowPos) {
                                currentIndex = adapterNowPos;
                                setCurrentPosition(currentIndex);
                            }
                        } else if (ratio < 0.4) {
                            if (currentIndex != adapterNowPos + 1) {
                                currentIndex = adapterNowPos + 1;
                                setCurrentPosition(currentIndex);
                            }
                        }
                    }

                }

            }

            @Override
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                super.onScrollStateChanged(recyclerView, newState);
                switch (newState) {
                    case RecyclerView.SCROLL_STATE_IDLE://停止滚动
                        RecyclerView.SmoothScroller smoothScroller = new LinearSmoothScroller(mContext) {
                            @Override protected int getVerticalSnapPreference() {
                                return LinearSmoothScroller.SNAP_TO_START;
                            }

                            @Override
                            protected float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                                //平滑滚动-默认值是25F(MILLISECONDS_PER_INCH)，值越小滑动速度越快,值越大则越慢
                                return 200F / displayMetrics.densityDpi;
                            }
                        };
                        smoothScroller.setTargetPosition(currentIndex);
                        ((LinearLayoutManager)recyclerView.getLayoutManager()).startSmoothScroll(smoothScroller);
                        break;
                }
            }
        });
        return this;
    }

    /**
     * 20220927  读报主页面切换页面时左上角日期跟着切换，不删除，留待以后使用
     *
     * @param tvDate
     * @param mList
     */
    public void setViewTitle(TextView tvDate, List<LayoutBean> mList) {
        this.tvDate = tvDate;
        this.mList = mList;
        currentIndex = 0;
        setCurrentPosition(currentIndex);
    }

}
