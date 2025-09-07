package com.lcworld.haiwainet.ui.login.activity;

import static com.lcworld.haiwainet.R.id.et_captcha;

import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;

import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.TimeCountUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.ui.login.bean.LoginBean;
import com.lcworld.haiwainet.ui.login.bean.UserBean;
import com.lcworld.haiwainet.ui.login.model.RegisterModel;
import com.lcworld.haiwainet.ui.login.modelimpl.RegisterImpl;
import com.lcworld.haiwainet.ui.login.presenter.RegistPresenter;
import com.lcworld.haiwainet.ui.login.view.RegisterView;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.List;

/**
 * 找回密码第二步：输入密码 weiyan git
 */
@Route(path = ConstantUtils.ACTIVITY_FIND_PWD)
public class FindPwdActivity extends BaseActivity<RegisterModel, RegisterView, RegistPresenter> implements RegisterView, View.OnClickListener {


    private ImageView ivBack;
    private TextView tvTitle;
    private EditText etCaptcha;
    private TextView tvSend;
    private LinearLayout llCaptcha;
    private TextView tvCaptchaError;
    private EditText etPwd1;
    private Button btnSubmit;
    private WebView webview;
    private WebSettings webSettings;
    private String verifyType;
    private String typePwd;  //注册时获取验证码:type=register; 修改密码时获取验证码:type=modify_pwd; 重置密码时获取验证码:type=retrieve_pwd
    private String phoneNo;
    private String countryId;
    private String phoneCode;

    @Override
    public void onCreate() {
        barColor = R.color.day_page_base;
        setContentView(R.layout.act_find_pwd);
    }

    @Override
    public RegistPresenter createPresenter() {
        return new RegistPresenter();
    }

    @Override
    public RegisterModel createModel() {
        return new RegisterImpl();
    }

    public void initView() {
        if (getIntent() != null && getIntent().getExtras() != null) {
            Bundle bundle = getIntent().getExtras();
            verifyType = bundle.getString("verifyType");
            phoneNo = bundle.getString("phoneNo");
            countryId = bundle.getString("countryId", "1");
            phoneCode = bundle.getString("phoneCode");
        }
        webview = findViewById(R.id.webview);
        ivBack = (ImageView) findViewById(R.id.iv_back);
        ivBack.setOnClickListener(this);
        tvTitle = (TextView) findViewById(R.id.tv_title);
        tvTitle.setOnClickListener(this);
        etCaptcha = (EditText) findViewById(et_captcha);
        etCaptcha.setOnClickListener(this);
        tvSend = (TextView) findViewById(R.id.tv_send);
        tvSend.setOnClickListener(this);
        llCaptcha = (LinearLayout) findViewById(R.id.ll_captcha);
        llCaptcha.setOnClickListener(this);
        tvCaptchaError = (TextView) findViewById(R.id.tv_captcha_error);
        tvCaptchaError.setOnClickListener(this);
        etPwd1 = (EditText) findViewById(R.id.et_pwd1);
        etPwd1.setOnClickListener(this);
        btnSubmit = (Button) findViewById(R.id.btn_submit);
        btnSubmit.setOnClickListener(this);
        showMusicControl();
        initWebSetting();
    }

    @Override
    public void dealLogicAfterInits() {
//        if (verifyType.equals(Constants.Verify_Find_Pwd)) {
//            tvTitle.setText(getResources().getText(R.string.find_pwd));
//        } else if (verifyType.equals(Constants.Verify_Modify_Pwd)) {
//            tvTitle.setText(getResources().getText(R.string.account));
//        }
        tvTitle.setText("密码重置");
        etCaptcha.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                tvCaptchaError.setVisibility(View.INVISIBLE);
                llCaptcha.setBackgroundResource(R.drawable.bg_login_gray_frame);
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });
    }

    @Override
    public void onClick(View v) {
        String captcha = etCaptcha.getText().toString();
        switch (v.getId()) {
            case R.id.iv_back:
                finish();
                break;
            case R.id.tv_send:
                webview.setVisibility(View.VISIBLE);
                webview.loadUrl("file:///android_asset/tcaptcha.html");
                break;
            case R.id.btn_submit:
                if (TextUtils.isEmpty(captcha)) {
                    showToast(getString(R.string.enter_captcha));
                    return;
                }
                String pwd1 = etPwd1.getText().toString();
                if (TextUtils.isEmpty(pwd1)) {
                    showToast(getString(R.string.login_pwd));
                    return;
                }
                if (TextUtils.isEmpty(pwd1)) {
                    showToast(getString(R.string.login_pwd));
                    return;
                }
                //执行修改  captcha是验证码(weiyan)   客户端不再控制密码字数，让后端来控制，更加灵活
                getPresenter().resetpassword(phoneNo, etPwd1.getText().toString(), etPwd1.getText().toString(), captcha);
                break;
        }
    }

    @Override
    public void resetpasswordsucc(BaseResponse mResponse) {
        ToastUtil.showShort(getString(R.string.find_pwd_success));
        finish();
    }

    @Override
    public void resetpasswordfail() {
        ToastUtil.showShort(getString(R.string.find_pwd_fail));
    }

    @Override
    public void bindPhoneSucc(LoginBean loginBean) {

    }


    @Override
    public void loginSucc(LoginBean bean) {

    }

    @Override
    public void registSucc(LoginBean bean) {

    }

    @Override
    public void registError(String message) {
    }

    @Override
    public void getUserInfoSucc(List<UserBean> mList) {

    }


    @Override
    public void loginError(String message) {
        if (StringUtil.setStrText(message).contains("1202@#%ABC")) {
            ToastUtil.showShort(message.split("@#%ABC")[1]);
        } else if (StringUtil.setStrText(message).contains("1205@#%ABC")) {
            ToastUtil.showShort(message.split("@#%ABC")[1]);
        }
    }


    @Override
    public void getVerificationCodesucc() {
        tvCaptchaError.setText(R.string.getverificationcodesucc);
        tvCaptchaError.setTextColor(this.getResources().getColor(R.color.getcode_success));
        tvCaptchaError.setVisibility(View.VISIBLE);
    }

    @Override
    public void getVerificationCodefail(String message) {
        if ("".equals(message)) {
            tvCaptchaError.setText(getString(R.string.getverificationcodefail));
        } else {
            tvCaptchaError.setText(message);
        }
        tvCaptchaError.setTextColor(Color.RED);
        tvCaptchaError.setVisibility(View.VISIBLE);
    }

    private void initWebSetting() {
        webview.setBackgroundColor(0);
        // 设置填充透明度
        webview.getBackground().setAlpha(0);
        webSettings = webview.getSettings();
        webSettings.setUseWideViewPort(true);
        webSettings.setLoadWithOverviewMode(true);
        // 禁用缓存
        webSettings.setCacheMode(WebSettings.LOAD_NO_CACHE);
        webview.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                view.loadUrl(url);
                return true;
            }
        });
        // 开启js支持
        webSettings.setJavaScriptEnabled(true);
        webview.addJavascriptInterface(new JsBridge(), "jsBridge");
    }

    public class JsBridge {
        @JavascriptInterface
        public void getData(String data) {
            try {
                JSONObject jsonObject = new JSONObject(data);
                String ticket = jsonObject.getString("ticket");
                String randstr = jsonObject.getString("randstr");

                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        new TimeCountUtil(FindPwdActivity.this, 60000, 1000, tvSend).start();
//                    SensorsUtils.getCode("找回密码");
                        getPresenter().getCode(ticket, randstr, phoneNo, phoneCode, verifyType);
                        webview.setVisibility(View.GONE);
                    }
                });
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }

        @JavascriptInterface
        public void cancelCaptcha() {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    webview.setVisibility(View.GONE);
                }
            });
        }
        @JavascriptInterface
        public void captchaError() {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    ToastUtil.showShort("发生错误，请重试");
                    webview.setVisibility(View.GONE);
                }
            });
        }
    }
}
