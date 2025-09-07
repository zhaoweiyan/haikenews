package com.lcworld.haiwainet.ui.video.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper;
import com.lcworld.haiwainet.framework.widget.video.HorizontallViewpager;
import com.lcworld.haiwainet.framework.widget.video.MyScroller;
import com.lcworld.haiwainet.ui.attention.fragment.PersonDetailFragment;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;
import com.lcworld.haiwainet.ui.video.adapter.ViewFragmentAdapter;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.fragment.SmallDetailFragment;
import com.lcworld.haiwainet.ui.video.model.SmallVideoImpl;
import com.lcworld.haiwainet.ui.video.presenter.SmallVideoPresenter;
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import cn.jzvd.Jzvd;
import mvp.cn.common.MvpPresenter;
import mvp.cn.rx.MvpModel;

@Route(path = ConstantUtils.ACTIVITY_VIDEO_SMALLVIDEOACTIVITY)
public class SmallVideoActivtiy extends BaseActivity {

    private FragmentManager mFragmentManager;

    @BindView(R.id.viewpager)
    HorizontallViewpager mViewPager;
    private ArrayList<Fragment> fragmentArrayList;
    private SmallDetailFragment samllFragment;

    private String mid;

    @BindView(R.id.rl_left)
    RelativeLayout rlLeft;

    @Override
    public void onCreate() {
        setContentView(R.layout.small_video_activity);
        ButterKnife.bind(this);
        Intent intent = getIntent();
        if (intent != null && intent.getExtras() != null) {
            Bundle bundle = intent.getExtras();
            mid = bundle.getString("mid");
        }
    }




    @Override
    public void initView() {
        fragmentArrayList = new ArrayList<>();
    }

    @Override
    public void setStatusBar(int color) {
        mImmersionBar.fitsSystemWindows(false)
                .statusBarColor(R.color.transparent)
                .statusBarDarkFont(false)
                .init();
    }

    @Override
    public void dealLogicAfterInits() {
        if (SharedPrefHelper.getInstance(SmallVideoActivtiy.this).getFirstStart()) {
            rlLeft.setVisibility(View.VISIBLE);
            initLisenter();
        } else {
            rlLeft.setVisibility(View.GONE);
        }
        RetrofitUtils.getBaseAppInstance().queryAllType(1, Constants.TYPE_SMALL_VIDEO, "", "", "", "", "", mid, null).subscribe(new RxSubscriberCallBack<BaseSearchResponse>(getMvpView()) {
            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(BaseSearchResponse mResponse) {
                if (mResponse.getData() != null) {
                    List<BaseSearchBean> responseData = mResponse.getData();
                    BaseSearchBean baseSearchBean = responseData.get(0);
                    if (baseSearchBean != null) {
                        samllFragment = SmallDetailFragment.newInstance(SmallVideoActivtiy.this, mid);
                        fragmentArrayList.add(samllFragment);

                        fragmentArrayList.add(PersonDetailFragment.newInstance(SmallVideoActivtiy.this, baseSearchBean.getMediaId(), baseSearchBean.getPgcId(), baseSearchBean.getMediaType()));

                        /**mViewPager页面直接跳转时候设置缓慢滑动时间*/
                        MyScroller myScroller = new MyScroller(SmallVideoActivtiy.this);
                        myScroller.initViewPagerScroll(mViewPager);
                        mFragmentManager = getSupportFragmentManager();
                        mViewPager.setAdapter(new ViewFragmentAdapter(mFragmentManager, fragmentArrayList));

                        mViewPager.setCurrentItem(0);
                        mViewPager.setOffscreenPageLimit(2);
                    }
                }
            }
        });

    }


    @OnClick(R.id.rl_left)
    public void click(View view) {
        switch (view.getId()) {
            case R.id.rl_left:
                rlLeft.setVisibility(View.GONE);
                SharedPrefHelper.getInstance(SmallVideoActivtiy.this).saveFirstStart(false);
                break;
        }
    }

    private void initLisenter() {
        mViewPager.setOnTouchListener(new View.OnTouchListener() {
            float startX;
            float endX;

            @Override
            public boolean onTouch(View v, MotionEvent event) {
                switch (event.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                        startX = event.getX();
                        break;
                    case MotionEvent.ACTION_UP:
                        endX = event.getX();
                        //首先要确定的是，是否到了最后一页，然后判断是否向左滑动，并且滑动距离是否符合
                        if (Math.abs(endX - startX) >= 20) {
                            rlLeft.setVisibility(View.GONE);
                            SharedPrefHelper.getInstance(SmallVideoActivtiy.this).saveFirstStart(false);
                        }

                        break;
                }
                return false;
            }
        });
    }


    @Override
    public MvpModel createModel() {
        return new SmallVideoImpl();
    }

    @Override
    public MvpPresenter createPresenter() {
        return new SmallVideoPresenter();
    }

    @Override
    protected void onResume() {
        try {
            Jzvd.goOnPlayOnResume();
        }catch (Exception e){
            e.printStackTrace();
        }
        super.onResume();
    }

    @Override
    protected void onPause() {
        super.onPause();
        try {
            Jzvd.goOnPlayOnPause();
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        try {
            Jzvd.releaseAllVideos();
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
