package com.lcworld.haiwainet.ui.mine.activity;

import android.os.Bundle;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.widget.RoundAngleImageView;
import com.lcworld.haiwainet.ui.main.model.TestModel;
import com.lcworld.haiwainet.ui.main.modelimpl.TestImpl;
import com.lcworld.haiwainet.ui.main.presenter.TestPresenter;
import com.lcworld.haiwainet.ui.main.view.TestView;

/**
 * QQ:1294668228
 * 微信：lzq1294668228
 * 作用：
 */
public class HuodongDetailsActivity extends BaseActivity<TestModel, TestView, TestPresenter> implements TestView{
    /**
     * 本次活动雨撒娇，方式咖哩鸡饭咖哩鸡饭饭撒进来了。两位撒点点滴滴儿打死我的点点滴滴青蛙啊！啊呃绥芬河市放假啊上飞机啊是繁花似锦开发刷卡机反抗撒娇 呃就会拜拜了风…
     */
    private TextView mTvTitle;
    /**
     * 本次活动雨撒娇，方式咖哩鸡饭咖哩鸡饭。饭撒进来了。两位撒点点滴滴儿打死我的点点滴滴青蛙啊！
     */
    private TextView mTvContent;
    private RoundAngleImageView mIvNewsImag;
    /**
     * 发生的范德萨范德快把斑斑驳驳萨范德萨光。
     */
    private TextView mTvNewsTitle;
    /**
     * 14:22
     */
    private TextView mTvTime;


    @Override
    public TestPresenter createPresenter() {
        return new TestPresenter();
    }

    @Override
    public TestModel createModel() {
        return new TestImpl();
    }

    @Override
    public void onCreate() {
        setContentView(R.layout.act_huodong_details);
        showMusicControl();
        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {

            String title = bundle.getString("title");
            String time = bundle.getString("time");
            String image = bundle.getString("image");
            String content = bundle.getString("content");

            mTvTitle.setText(title);
            mTvContent.setText(content);
            mTvTime.setText(time);
            GlideUtil.showImage(image, mIvNewsImag);
        }
    }

    @Override
    public void initView() {
        mTvTitle = (TextView) findViewById(R.id.tv_title);
        mTvContent = (TextView) findViewById(R.id.tv_content);
        mIvNewsImag = (RoundAngleImageView) findViewById(R.id.iv_news_imag);
        mTvNewsTitle = (TextView) findViewById(R.id.tv_news_title);
        mTvTime = (TextView) findViewById(R.id.tv_time);
    }

    @Override
    public void dealLogicAfterInits() {

    }
}
