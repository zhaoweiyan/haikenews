package com.lcworld.haiwainet.ui.home.fragment.newspapers;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.viewpager.widget.ViewPager;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.base.BaseFragment;
import com.lcworld.haiwainet.framework.widget.VerticalViewPager;
import com.lcworld.haiwainet.ui.home.adapter.DummyAdapter;
import com.lcworld.haiwainet.ui.home.bean.newspapers.layout.LayoutBean;
import com.lcworld.haiwainet.ui.home.model.NewspapersModel;
import com.lcworld.haiwainet.ui.home.modelimpl.NewspapersImpl;
import com.lcworld.haiwainet.ui.home.presenter.NewspapersPresenter;
import com.lcworld.haiwainet.ui.home.view.NewspapersView;

import java.util.ArrayList;
import java.util.List;

/**
 * 读报-版面界面
 */
public class NewspapersViewPagerFragment extends BaseFragment<NewspapersModel, NewspapersView, NewspapersPresenter> implements NewspapersView, ViewPager.OnPageChangeListener, View.OnClickListener {

    private View mView;
    private RelativeLayout llNewspapers;
    private ImageView ivPaperArrow;
    private LinearLayout llIndex;
    private VerticalViewPager mViewPager;
    private TextView mIndexTv;
    private TextView tvTotal;
    private String currentDate = "";// 当前日期
    // 当前版面所存的点击遮罩
    // 当前第几版面
    private int currentPage = 0;
    // test
    private static final float MIN_SCALE = 0.75f;
    private static final float MIN_ALPHA = 0.75f;

    private ArrayList<LayoutBean> mLayoutList;// 人民日报数据集合

    private final float SCALE = 0.68f;
    private String selectDate;

    public static NewspapersViewPagerFragment getInstance(Bundle bundle) {
        NewspapersViewPagerFragment fragment = new NewspapersViewPagerFragment();
        if (bundle != null) {
            fragment.setArguments(bundle);
        }
        return fragment;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container) {
        mView = inflater.inflate(R.layout.newspaper_catalog, container, false);
        return mView;
    }


    @Override
    public void initView(View mView) {
        llNewspapers = (RelativeLayout) mView.findViewById(R.id.ll_newspapers);
        llIndex = (LinearLayout) mView.findViewById(R.id.ll_index);
        llIndex.setOnClickListener(this);
        mViewPager = (VerticalViewPager) mView.findViewById(R.id.newspaper_catalog_viewpager);
        startAnimal();
        mIndexTv = (TextView) mView.findViewById(R.id.tv_index);
        tvTotal = (TextView) mView.findViewById(R.id.tv_total);
        llIndex.setVisibility(View.GONE);//新需求把这里隐藏了
        mViewPager.setPageTransformer(true, new ViewPager.PageTransformer() {
            @Override
            public void transformPage(View view, float position) {
                int pageWidth = view.getWidth();
                int pageHeight = view.getHeight();
                if (position < -1) {
                    view.setAlpha(0);
                } else if (position <= 1) {
                    float scaleFactor = Math.max(MIN_SCALE, 1 - Math.abs(position));
                    float vertMargin = pageHeight * (1 - scaleFactor) / 2;
                    float horzMargin = pageWidth * (1 - scaleFactor) / 2;
                    if (position < 0) {
                        view.setTranslationY(vertMargin - horzMargin / 2);
                    } else {
                        view.setTranslationY(-vertMargin + horzMargin / 2);
                    }
                    view.setScaleX(scaleFactor);
                    view.setScaleY(scaleFactor);
                    view.setAlpha(MIN_ALPHA + (scaleFactor - MIN_SCALE) / (1 - MIN_SCALE) * (1 - MIN_ALPHA));
                } else {
                    view.setAlpha(0);
                }
            }
        });

    }


    private void startAnimal() {
        ivPaperArrow = (ImageView) mView.findViewById(R.id.iv_paper_arrow);
        Animation animation = AnimationUtils.loadAnimation(mActivity, R.anim.slide_in_top);
        ivPaperArrow.startAnimation(animation);
    }


    @Override
    public void dealLogicAfterInits() {

        mViewPager.setOnPageChangeListener(this);
        mViewPager.setPageMargin(getResources().getDimensionPixelSize(R.dimen.space_screen));


        mLayoutList = new ArrayList<LayoutBean>();

    }


    @Override
    public NewspapersPresenter createPresenter() {
        return new NewspapersPresenter();
    }

    @Override
    public NewspapersModel createModel() {
        return new NewspapersImpl();
    }

    /**
     * 获取当前目录日期，并刷新版面数据
     */

    public void setData(ArrayList<LayoutBean> mLayoutList, boolean isHw) {
        currentPage = 0;
        this.mLayoutList = mLayoutList;
        DummyAdapter adapter = new DummyAdapter(getChildFragmentManager(), isHw);
        adapter.setLayoutList(mLayoutList);
        mViewPager.setAdapter(adapter);
    }

    public void setData(int currentItem) {
        if (mLayoutList != null && mLayoutList.size() > 0) {
            currentPage = currentItem;
            if(currentPage<0){
                currentPage=0;
            }
            mViewPager.setCurrentItem(currentPage);
        }
    }

    public void postData() {


    }

    @Override
    public void onPageScrollStateChanged(int arg0) {
        // TODO Auto-generated method stub
    }

    @Override
    public void onPageScrolled(int arg0, float arg1, int arg2) {
        // TODO Auto-generated method stub
    }

    @Override
    public void onPageSelected(int arg0) {
        currentPage = arg0;
        //当页面选择时，去除阴影
        DummyAdapter dummyAdapter = (DummyAdapter) mViewPager.getAdapter();
        PlaceholderFragment fragment = (PlaceholderFragment) dummyAdapter.instantiateItem(mViewPager, arg0);
        fragment.removeBtnShade();
        fragment.addBtnShade();
    }


    @Override
    public void setLayoutData(List<LayoutBean> list) {

    }

    public int getCurrentPage() {
        return currentPage;
    }

    public String getPostUrl() {
        if (mLayoutList != null && mLayoutList.get(currentPage) != null) {
            return mLayoutList.get(currentPage).getPosterUrl();
        }
        return null;
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.ll_index:
                break;
        }
    }

}
