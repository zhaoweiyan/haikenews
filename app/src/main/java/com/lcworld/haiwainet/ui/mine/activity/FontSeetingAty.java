package com.lcworld.haiwainet.ui.mine.activity;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.ui.main.model.TestModel;
import com.lcworld.haiwainet.ui.main.modelimpl.TestImpl;
import com.lcworld.haiwainet.ui.main.presenter.TestPresenter;
import com.lcworld.haiwainet.ui.main.view.TestView;
import com.lcworld.haiwainet.ui.mine.view.XQJustifyTextView;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

@Route(path = ConstantUtils.ACTIVITY_MINE_FONTSEETINGACTIVITY)
public class FontSeetingAty extends BaseActivity<TestModel, TestView, TestPresenter> {

    @BindView(R.id.img_back)
    ImageView imgBack;
    @BindView(R.id.tv_title)
    TextView tvTitle;
    @BindView(R.id.tv_little)
    TextView tvLittle;
    @BindView(R.id.iv_little)
    ImageView ivLittle;
    @BindView(R.id.iv_little_press)
    ImageView ivLittlePress;
    @BindView(R.id.rl_little)
    RelativeLayout rlLittle;
    @BindView(R.id.tv_normal)
    TextView tvNormal;
    @BindView(R.id.iv_normal)
    ImageView ivNormal;
    @BindView(R.id.iv_normal_press)
    ImageView ivNormalPress;
    @BindView(R.id.rl_normal)
    RelativeLayout rlNormal;
    @BindView(R.id.tv_big)
    TextView tvBig;
    @BindView(R.id.iv_big)
    ImageView ivBig;
    @BindView(R.id.iv_big_press)
    ImageView ivBigPress;
    @BindView(R.id.rl_big)
    RelativeLayout rlBig;
    @BindView(R.id.tv_bigger)
    TextView tvBigger;
    @BindView(R.id.iv_bigger)
    ImageView ivBigger;
    @BindView(R.id.iv_bigger_press)
    ImageView ivBiggerPress;
    @BindView(R.id.rl_bigger)
    RelativeLayout rlBigger;
    @BindView(R.id.tv_finish)
    TextView tvFinish;
    @BindView(R.id.bottom_container)
    FrameLayout bottomContainer;
    @BindView(R.id.tv_font_result)
    XQJustifyTextView tvFontResult;
    @BindView(R.id.tv_font_content)
    XQJustifyTextView tvFontContent;
    public static final int SETTING = 1009;
    private String font_mode;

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
        setContentView(R.layout.activity_font_seeting);
        ButterKnife.bind(this);
        StringUtil.setTypeFaceBold(tvTitle, this);
        StringUtil.setTypeFaceBold(tvFontResult, this);
        checkSize();
    }

    @Override
    public void initView() {

    }

    @Override
    public void dealLogicAfterInits() {

    }

    @Override
    public void onBackPressed() {
        Intent intent = new Intent(this, SettingActivity.class);
        intent.putExtra("font_mode", font_mode);
        setResult(Activity.RESULT_OK, intent);
        finish();
    }

    @OnClick({R.id.img_back, R.id.ll_little, R.id.ll_normal, R.id.tv_finish, R.id.ll_big, R.id.ll_bigger})
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.img_back:
                Intent intent = new Intent(this, SettingActivity.class);
                intent.putExtra("font_mode", font_mode);
                setResult(Activity.RESULT_OK, intent);
                finish();
                break;
            case R.id.ll_little:
                setLittle();
                break;
            case R.id.ll_normal:
            case R.id.tv_finish:
                setNormal();
                break;
            case R.id.ll_big:
                setBig();
                break;
            case R.id.ll_bigger:
                setBigger();
                break;
        }
    }

    private void checkSize() {
        // 获取本地保存的字体大小，进行初始化显示
        if (!TextUtils.isEmpty(SharedPrefHelper.getInstance(this).getFontMode())) {
            if (SharedPrefHelper.getInstance(this).getFontMode().equals(Constants.MODE_FONT_LARGE)) {
                setBig();
            } else if (SharedPrefHelper.getInstance(this).getFontMode().equals(
                    Constants.MODE_FONT_MIDDLE)) {
                setNormal();
            } else if (SharedPrefHelper.getInstance(this).getFontMode().equals(
                    Constants.MODE_FONT_SMALL)) {
                setLittle();
            } else if (SharedPrefHelper.getInstance(this).getFontMode().equals(
                    Constants.MODE_FONT_LARGEST)) {
                setBigger();
            }
        } else {
            setNormal();
        }
    }

    private void setBigger() {
        ivLittle.setVisibility(View.VISIBLE);
        ivLittlePress.setVisibility(View.GONE);
        ivNormal.setVisibility(View.VISIBLE);
        ivNormalPress.setVisibility(View.GONE);
        ivBig.setVisibility(View.VISIBLE);
        ivBigPress.setVisibility(View.GONE);
        ivBigger.setVisibility(View.GONE);
        ivBiggerPress.setVisibility(View.VISIBLE);
        tvFontResult.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 30);
        tvFontContent.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 25);
        tvLittle.setTextColor(Color.parseColor("#19191B"));
        tvNormal.setTextColor(Color.parseColor("#19191B"));
        tvBig.setTextColor(Color.parseColor("#19191B"));
        tvBigger.setTextColor(Color.parseColor("#44A8FE"));
        tvFinish.setTextColor(Color.parseColor("#44A8FE"));
        font_mode = "超大";
        SharedPrefHelper.getInstance(this).saveFontMode(Constants.MODE_FONT_LARGEST);

    }

    private void setBig() {
        ivLittle.setVisibility(View.VISIBLE);
        ivLittlePress.setVisibility(View.GONE);
        ivNormal.setVisibility(View.VISIBLE);
        ivNormalPress.setVisibility(View.GONE);
        ivBig.setVisibility(View.GONE);
        ivBigPress.setVisibility(View.VISIBLE);
        ivBigger.setVisibility(View.VISIBLE);
        ivBiggerPress.setVisibility(View.GONE);
        tvFontResult.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 28);
        tvFontContent.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 21);
        tvLittle.setTextColor(Color.parseColor("#19191B"));
        tvNormal.setTextColor(Color.parseColor("#19191B"));
        tvBig.setTextColor(Color.parseColor("#44A8FE"));
        tvBigger.setTextColor(Color.parseColor("#19191B"));

        font_mode = "大";
        tvFinish.setTextColor(Color.parseColor("#44A8FE"));
        SharedPrefHelper.getInstance(this).saveFontMode(Constants.MODE_FONT_LARGE);
    }

    private void setNormal() {
        ivLittle.setVisibility(View.VISIBLE);
        ivLittlePress.setVisibility(View.GONE);
        ivNormal.setVisibility(View.GONE);
        ivNormalPress.setVisibility(View.VISIBLE);
        ivBig.setVisibility(View.VISIBLE);
        ivBigPress.setVisibility(View.GONE);
        ivBigger.setVisibility(View.VISIBLE);
        ivBiggerPress.setVisibility(View.GONE);
        tvFontResult.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 26);
        tvFontContent.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 17);
        tvLittle.setTextColor(Color.parseColor("#19191B"));
        tvNormal.setTextColor(Color.parseColor("#44A8FE"));
        tvBig.setTextColor(Color.parseColor("#19191B"));
        tvBigger.setTextColor(Color.parseColor("#19191B"));
        tvFinish.setTextColor(Color.parseColor("#A0A3AF"));
        font_mode = "标准";
        SharedPrefHelper.getInstance(this).saveFontMode(Constants.MODE_FONT_MIDDLE);
    }

    private void setLittle() {
        ivLittle.setVisibility(View.GONE);
        ivLittlePress.setVisibility(View.VISIBLE);
        ivNormal.setVisibility(View.VISIBLE);
        ivNormalPress.setVisibility(View.GONE);
        ivBig.setVisibility(View.VISIBLE);
        ivBigPress.setVisibility(View.GONE);
        ivBigger.setVisibility(View.VISIBLE);
        ivBiggerPress.setVisibility(View.GONE);
        tvFontResult.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 22);
        tvFontContent.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 15);
        tvLittle.setTextColor(Color.parseColor("#44A8FE"));
        tvNormal.setTextColor(Color.parseColor("#19191B"));
        tvBig.setTextColor(Color.parseColor("#19191B"));
        tvBigger.setTextColor(Color.parseColor("#19191B"));
        tvFinish.setTextColor(Color.parseColor("#44A8FE"));
        font_mode = "小";
        SharedPrefHelper.getInstance(this).saveFontMode(Constants.MODE_FONT_SMALL);
    }

}