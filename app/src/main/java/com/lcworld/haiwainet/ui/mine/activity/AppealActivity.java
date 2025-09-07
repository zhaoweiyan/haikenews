package com.lcworld.haiwainet.ui.mine.activity;

import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.aliyun.svideo.editor.util.ActivitiesAdd;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.util.FullScreenUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.framework.widget.TitleBarView;
import com.lcworld.haiwainet.ui.mine.model.AppealModel;
import com.lcworld.haiwainet.ui.mine.modelimpl.AppealImpl;
import com.lcworld.haiwainet.ui.mine.presenter.AppealPresenter;
import com.lcworld.haiwainet.ui.mine.view.AppealView;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;

import butterknife.BindView;
import butterknife.OnClick;

/**
 * 意见反馈
 */
@Route(path = ConstantUtils.ACTIVITY_APPEAL)
public class AppealActivity extends BaseActivity<AppealModel, AppealView, AppealPresenter> implements AppealView, TextWatcher {
    @BindView(R.id.titlebar_view)
    TitleBarView titlebarView;

    @BindView(R.id.tv_email)
    TextView tvEmail;

    @BindView(R.id.et_email)
    EditText etEmail;
    @BindView(R.id.et_nickname)
    EditText etNickname;
    @BindView(R.id.et_content)
    EditText etContent;
    @BindView(R.id.et_true_name)
    EditText etTrueName;
    @BindView(R.id.et_iphone)
    EditText etIphone;

    @BindView(R.id.lin_un_ugc)
    LinearLayout linUnUgc;
    @BindView(R.id.tv_submit)
    TextView tvSubmit;
    private boolean isUgc;

    @Override
    public void onCreate() {
        //解决遮挡软键盘
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
        //只用下面这一行弹出对话框时需要点击输入框才能弹出软键盘
        setContentView(R.layout.act_mine_appeal);
        showMusicControl();
    }

    @Override
    public AppealModel createModel() {
        return new AppealImpl();
    }

    @Override
    public AppealPresenter createPresenter() {
        return new AppealPresenter();
    }

    @Override
    public void initView() {
        if (FullScreenUtil.isXiaomi()) {
            showProgressDialog();
        }
        getPre();
        linstner();
    }


    private void getPre() {
        Bundle bundle = getIntent().getExtras();
        isUgc = bundle.getBoolean("isUgc");
        if (isUgc) {
            titlebarView.setTitleName("个人账号");
            tvEmail.setText("手机号");
            linUnUgc.setVisibility(View.GONE);
        } else {
            titlebarView.setTitleName("海客号");
            tvEmail.setText("登录邮箱");
            linUnUgc.setVisibility(View.VISIBLE);
        }
    }

    private void linstner() {
        etEmail.addTextChangedListener(this);
        etNickname.addTextChangedListener(this);
        etContent.addTextChangedListener(this);
        etIphone.addTextChangedListener(this);
        etTrueName.addTextChangedListener(this);

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                dismissProgressDialog();
            }
        }, 2000);
    }

    @Override
    public void dealLogicAfterInits() {
        titlebarView.setLineVisible(View.GONE);
        titlebarView.setTitleBold();
    }


    @OnClick(R.id.tv_submit)
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.tv_submit:
                submit();
                break;
        }
    }

    private void submit() {
        String strEmail = etEmail.getText().toString();
        String strNickname = etNickname.getText().toString();
        String strContent = etContent.getText().toString();
        String strIphone = etIphone.getText().toString();
        String strTrueName = etTrueName.getText().toString();

        if (strNickname.length() == 0) {
            ToastUtil.showShort("填写昵称，后提交");
            return;
        }

        if (strContent.length() == 0) {
            ToastUtil.showShort("填写申诉说明，后提交");
            return;
        }
        if (isUgc) {
            if (strEmail.length() == 0) {
                ToastUtil.showShort("填写手机号，后提交");
                return;
            }
        } else {
            if (strEmail.length() == 0) {
                ToastUtil.showShort("填写登录邮箱，后提交");
                return;
            }
            if (strIphone.length() == 0) {
                ToastUtil.showShort("填写联系方式，后提交");
                return;
            }
            if (strTrueName.length() == 0) {
                ToastUtil.showShort("填写真实姓名，后提交");
                return;
            }
        }

        if (isUgc) {
            getPresenter().submitAppeal(strContent, "ugc", strEmail, strNickname, null, null, null);
        } else {
            getPresenter().submitAppeal(strContent, "pgc", null, strNickname, strEmail, strIphone, strTrueName);
        }
    }


    @Override
    public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

    }

    @Override
    public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

    }

    @Override
    public void afterTextChanged(Editable editable) {
        if (isUgc) {
            if (etEmail.getText().toString().length() > 0 && etContent.getText().toString().length() > 0 && etNickname.getText().toString().length() > 0) {
                tvSubmit.setBackground(getResources().getDrawable(R.drawable.shape_60bdff));
            } else {
                tvSubmit.setBackground(getResources().getDrawable(R.drawable.shape_8060bdff));
            }
        } else {
            if (etEmail.getText().toString().length() > 0 && etContent.getText().toString().length() > 0 && etNickname.getText().toString().length() > 0
                    && etIphone.getText().toString().length() > 0 && etTrueName.getText().toString().length() > 0) {
                tvSubmit.setBackground(getResources().getDrawable(R.drawable.shape_60bdff));
            } else {
                tvSubmit.setBackground(getResources().getDrawable(R.drawable.shape_8060bdff));
            }
        }
    }

    @Override
    public void submitSucc() {
        ActivitiesAdd.finishAllActivity();
        finish();
        ToastUtil.showShort("提交申诉成功");
    }
}
