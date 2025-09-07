package com.lcworld.haiwainet.framework.widget.video;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.viewpager2.widget.ViewPager2;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.ui.circle.bean.CircleBean;
import com.lcworld.haiwainet.ui.home.adapter.BaseViewAdapter;
import com.lcworld.haiwainet.ui.home.adapter.ViewPager2Adapter;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.utils.TransitIntent;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

/**
 * @author 86156
 */
public class HotCircleCardView extends LinearLayout {

    private final Context context;
    private int currentPage = 0;
    @BindView(R.id.iv_left)
    ImageView ivLeft;
    @BindView(R.id.iv_right)
    ImageView ivRight;
    @BindView(R.id.viewpager2)
    ViewPager2 viewPager2;
    private ContentServiceBusiness business;
    private BaseViewAdapter adapter;
    private View rootView;
    private ViewPager2Adapter viewPager2Adapter;
    private int hotSize = 0;


    public void setBusiness(BaseViewAdapter adapter, ContentServiceBusiness business, View rootView) {
        this.business = business;
        this.adapter = adapter;
        this.rootView = rootView;
    }

    public HotCircleCardView(Context context) {
        this(context, null);
    }

    public HotCircleCardView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public HotCircleCardView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.context = context;
        initView(context, attrs);
    }


    private void initView(Context context, AttributeSet attrs) {
        handleTypedArray(context, attrs);
        View view = LayoutInflater.from(context).inflate(R.layout.hot_circle_view, this, true);
        ButterKnife.bind(this, view);
        initPagerAdapter();
    }

    private void initPagerAdapter() {
        viewPager2Adapter = new ViewPager2Adapter(new ArrayList<>());
        viewPager2.setAdapter(viewPager2Adapter);
        viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                currentPage = position;
                hotCircleNum(currentPage, hotSize);
            }
        });
    }

    private void handleTypedArray(Context context, AttributeSet attrs) {
        if (attrs == null) {
            return;
        }
        TypedArray typedArray = context.obtainStyledAttributes(attrs, R.styleable.Behavior);
        typedArray.recycle();
    }


    @OnClick({R.id.iv_left, R.id.iv_right})
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.iv_left:
                viewPager2.setCurrentItem(currentPage - 1);
                break;
            case R.id.iv_right:
                viewPager2.setCurrentItem(currentPage + 1);
                break;
        }
    }

    public void setData(@NotNull List<CircleBean> hotCircleCarList) {
        viewPager2Adapter.setData(hotCircleCarList);
        if (hotCircleCarList != null && hotCircleCarList.size() > 0) {
            hotSize = hotCircleCarList.size();
        }
        hotCircleNum(currentPage, hotSize);
    }

    /**
     * hotsize
     * 1个值，热门的左右箭头置灰
     * 2个值，热门的左右箭头根据情况置灰
     * 3个值，热门的左右箭头根据情况置灰
     * 最多3个值
     */
    private void hotCircleNum(int currentPage, int hotsize) {
        switch (currentPage) {
            case 0:
                ivLeft.setEnabled(false);
                ivRight.setEnabled(hotsize > 1);
                break;
            case 1:
                ivLeft.setEnabled(true);
                ivRight.setEnabled(hotsize > 2);
                break;
            case 2:
                ivLeft.setEnabled(true);
                ivRight.setEnabled(false);
                break;

        }
        if (ivLeft.isEnabled()) {
            ivLeft.setImageResource(R.mipmap.left_click_true);
        } else {
            ivLeft.setImageResource(R.mipmap.left_click_false);
        }

        if (ivRight.isEnabled()) {
            ivRight.setImageResource(R.mipmap.right_click_true);
        } else {
            ivRight.setImageResource(R.mipmap.right_click_false);
        }

    }

}
