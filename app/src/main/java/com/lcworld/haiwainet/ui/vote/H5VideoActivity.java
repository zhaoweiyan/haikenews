package com.lcworld.haiwainet.ui.vote;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;

import com.aliyun.svideo.common.utils.NotchScreenUtil;
import com.bumptech.glide.Glide;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.ui.login.bean.UserBean;
import com.lcworld.haiwainet.ui.main.model.TestModel;
import com.lcworld.haiwainet.ui.main.modelimpl.TestImpl;
import com.lcworld.haiwainet.ui.main.presenter.TestPresenter;
import com.lcworld.haiwainet.ui.main.view.TestView;
import com.lcworld.haiwainet.ui.utils.StatusBarUtil;

import cn.jzvd.Jzvd;
import cn.jzvd.JzvdStd;

public class H5VideoActivity extends BaseActivity<TestModel, TestView, TestPresenter> implements TestView {

   private JzvdStd jzvdStd;

    @Override
    public void setStatusBar(int color) {
        mImmersionBar.fitsSystemWindows(false)
                .statusBarColor(R.color.transparent)
                .statusBarDarkFont(false)
                .init();
    }

    @Override
    public void onCreate() {
        setContentView(R.layout.activity_h5_video);
    }


    @Override
    public void initView() {
        String videoUrl = getIntent().getStringExtra("videoUrl");
        String imageUrl = getIntent().getStringExtra("imageUrl");
        jzvdStd = findViewById(R.id.jzvdstd);
        if (!TextUtils.isEmpty(imageUrl)) {
            Glide.with(this).load(imageUrl).into(jzvdStd.posterImageView);
        }
        jzvdStd.setUp(videoUrl, "", Jzvd.SCREEN_NORMAL);
    }

    @Override
    public void dealLogicAfterInits() {

    }

    @Override
    public TestModel createModel() {
        return new TestImpl();
    }

    @Override
    public TestPresenter createPresenter() {
        return new TestPresenter();
    }


    @Override
    protected void onPause() {
        super.onPause();
        JzvdStd.goOnPlayOnPause();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
    }
}
