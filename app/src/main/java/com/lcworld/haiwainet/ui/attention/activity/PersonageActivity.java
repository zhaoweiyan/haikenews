package com.lcworld.haiwainet.ui.attention.activity;

import android.content.Intent;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.ui.attention.fragment.PersonDetailFragment;
import com.lcworld.haiwainet.ui.main.model.TestModel;
import com.lcworld.haiwainet.ui.main.modelimpl.TestImpl;
import com.lcworld.haiwainet.ui.main.presenter.TestPresenter;
import com.lcworld.haiwainet.ui.main.view.TestView;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;

import cn.jzvd.Jzvd;

/**
 * 个人信息页
 */
@Route(path = ConstantUtils.ACTIVITY_PERSONAL)
public class PersonageActivity extends BaseActivity<TestModel, TestView, TestPresenter> implements TestView {
    @Override
    public void onCreate() {
        setContentView(R.layout.act_attention_personage);
    }

    @Override
    public void initView() {
        showMusicControl();
        mImmersionBar.fitsSystemWindows(false).transparentStatusBar().init();
        PersonDetailFragment fragment = new PersonDetailFragment();
        Intent intent = getIntent();
        if (intent != null) {
            fragment.setArguments(intent.getExtras());
        }
        getSupportFragmentManager().beginTransaction().add(R.id.fragment, fragment).commit();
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
    protected void onDestroy() {
        super.onDestroy();
        try {
            Jzvd.releaseAllVideos();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
