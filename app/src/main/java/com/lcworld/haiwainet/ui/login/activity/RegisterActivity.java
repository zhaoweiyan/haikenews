package com.lcworld.haiwainet.ui.login.activity;

import static com.lcworld.haiwainet.R.id.et_captcha;
import static com.lcworld.haiwainet.R.id.et_pwd1;
import static com.lcworld.haiwainet.R.id.et_pwd2;
import static com.lcworld.haiwainet.contant.Constants.isThirdPatyLogin;

import android.graphics.Color;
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
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.SensorsUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.TimeCountUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.login.bean.LoginBean;
import com.lcworld.haiwainet.ui.login.bean.UserBean;
import com.lcworld.haiwainet.ui.login.model.RegisterModel;
import com.lcworld.haiwainet.ui.login.modelimpl.RegisterImpl;
import com.lcworld.haiwainet.ui.login.presenter.RegistPresenter;
import com.lcworld.haiwainet.ui.login.view.RegisterView;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;
import com.lcworld.haiwainet.ui.utils.TransitIntent;

import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.Calendar;
import java.util.List;

/**
 * 注册第二步：输入密码
 */
@Route(path = ConstantUtils.ACTIVITY_REGISTER)
public class RegisterActivity extends BaseActivity<RegisterModel, RegisterView, RegistPresenter> implements RegisterView, View.OnClickListener {

    private ImageView ivBack;
    private EditText etCaptcha;
    private TextView tvSend;
    private LinearLayout llCaptcha;
    private TextView tvCaptchaError;
    private EditText etPwd1;
    private EditText etPwd2;
    private TextView tvPwd;
    private Button btnRegister;
    private WebView webview;
    private WebSettings webSettings;
    private String phoneNo;   //用户名，上个页面传过来
    private String phoneCode;
    private String countryId;
    private String countryName;
    private int type;

    @Override
    public void onCreate() {
        barColor = R.color.day_page_base;
        setContentView(R.layout.act_register_pwd);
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
        phoneNo = getIntent().getStringExtra("phoneNo");
        phoneCode = getIntent().getStringExtra("phoneCode");
        countryId = getIntent().getStringExtra("countryId");
        countryName = getIntent().getStringExtra("countryName");
        webview = findViewById(R.id.webview);
        ivBack = findViewById(R.id.iv_back);
        ivBack.setOnClickListener(this);
        etCaptcha = findViewById(et_captcha);
        tvSend = findViewById(R.id.tv_send);
        tvSend.setOnClickListener(this);
        llCaptcha = findViewById(R.id.ll_captcha);
        tvCaptchaError = findViewById(R.id.tv_captcha_error);
        etPwd1 = findViewById(et_pwd1);
        etPwd2 = findViewById(et_pwd2);
        tvPwd = findViewById(R.id.tv_pwd);
        btnRegister = findViewById(R.id.btn_register);
        btnRegister.setOnClickListener(this);
        showMusicControl();
        initWebSetting();
    }

    @Override
    public void dealLogicAfterInits() {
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
        etPwd1.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                tvPwd.setVisibility(View.INVISIBLE);
                etPwd1.setBackgroundResource(R.drawable.bg_login_gray_frame);
                etPwd2.setBackgroundResource(R.drawable.bg_login_gray_frame);
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });
        etPwd2.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                tvPwd.setVisibility(View.INVISIBLE);
                etPwd1.setBackgroundResource(R.drawable.bg_login_gray_frame);
                etPwd2.setBackgroundResource(R.drawable.bg_login_gray_frame);
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });
    }


    @Override
    public void onClick(View v) {

        switch (v.getId()) {
            case R.id.iv_back:
                finish();
                break;
            case R.id.tv_send:
                //发送验证码接口
                webview.setVisibility(View.VISIBLE);
                webview.loadUrl("file:///android_asset/tcaptcha.html");
                break;
            case R.id.btn_register:
                String pwd1 = etPwd1.getText().toString();
                if (TextUtils.isEmpty(pwd1)) {
                    showToast(getString(R.string.login_pwd));
                    return;
                }

                String pwd2 = etPwd2.getText().toString();
                if (TextUtils.isEmpty(pwd2)) {
                    showToast(getString(R.string.login_pwd_again));
                    return;
                }
                //注册时密码不得少于6位--20211025  张威王勇--密码客户端不再限制，交给后端



                if (!pwd1.equals(pwd2)) {
                    tvPwd.setText(getString(R.string.login_pwd_different));
                    tvPwd.setVisibility(View.VISIBLE);
                    etPwd1.setBackgroundResource(R.drawable.bg_login_red_frame);
                    etPwd2.setBackgroundResource(R.drawable.bg_login_red_frame);
                    return;
                }
                tvPwd.setVisibility(View.INVISIBLE);
                tvPwd.setText(getString(R.string.login_pwd_different));

                //点击注册埋点
                if (UserData.getUgcLoginInfo() != null && StringUtil.setStrText(UserData.getUgcLoginInfo().getIsGrant()).equals("0")) {
                    LoginBean loginInfo = UserData.getUgcLoginInfo();
                    getPresenter().bindThirdLogin(loginInfo.getLoginType(), loginInfo.getOpenId(), loginInfo.getUnionId(), loginInfo.getMediaName(), loginInfo.getIcon(), phoneNo, phoneCode,etCaptcha.getText().toString(), pwd1);
                } else {
                    getPresenter().register(phoneNo, pwd1, phoneCode, etCaptcha.getText().toString());
                }
                break;
        }
    }

    @Override
    public void registSucc(LoginBean bean) {
        showToast(getResources().getString(R.string.register_sucess));
        isThirdPatyLogin = false;
        getPresenter().login(phoneNo, etPwd1.getText().toString(), phoneCode, Constants.Login_Pwd);
    }

    /**
     * 存储用户信息
     *
     * @param bean
     */
    @Override
    public void loginSucc(LoginBean bean) {
        UserData.setUgcLoginInfo(bean);//用于pgc列表的add（0）
        UserData.setUgcToken(bean.getTokenInfo());//用于pgc列表的获取--基本没用了，使用pgctoken也可以获取pgc列表
        UserData.setNowToken(bean.getTokenInfo());//用于token头文件
        getPresenter().getUserInfo(StringUtil.setStrText(bean.getMediaId()));//用于用户信息的存储
//        String schoolName = null;
//        if (bean.getSchool() != null) {
//            schoolName = bean.getSchool().getSchoolName();
//        }
//        SensorsUtils.profileSet(bean.getGender(), bean.getPhone(), bean.getLongitude(), bean.getLatitude(), bean.getEmail(), schoolName, bean.getCreateTime());
    }

    @Override
    public void registError(String message) {
        tvPwd.setVisibility(View.VISIBLE);
        tvPwd.setText(message);
    }

    @Override
    public void getUserInfoSucc(List<UserBean> mList) {
        refreshuser(mList.get(0));
    }

    private void refreshuser(UserBean userBean) {
        if (userBean != null) {
            Calendar c = Calendar.getInstance();//
            int mYear = c.get(Calendar.YEAR); // 获取当前年份
            int age;
            if (TextUtils.isEmpty(userBean.getAge())) {
                age = 0;
            } else {
                age = Integer.valueOf(userBean.getAge());
            }
//            SensorsUtils.profileSet(userBean.getMediaType(), userBean.getName(), userBean.getMediaId());
//            SensorsUtils.profileSet(mYear - age);
            UserData.setUserInfo(userBean);
            //登录成功后刷新我的信息
            EventBus.getDefault().post(new MessageEvent(MessageEvent.LOGIN_SUCC_));
            //登录成功后刷新首页的推荐页
            EventBus.getDefault().post(new MessageEvent(MessageEvent.REFRE_REFRESH_RECOMMEND));

            TransitIntent.intentMainActivity(null, null, null);

            finish();
        }
    }

    @Override
    public void loginError(String message) {
        if (StringUtil.setStrText(message).contains("1202@#%ABC")) {
            ToastUtil.showShort(message.split("@#%ABC")[1]);
        } else if (StringUtil.setStrText(message).contains("1205@#%ABC")) {
            ToastUtil.showShort(message.split("@#%ABC")[1]);
        }
        EventBus.getDefault().post(new MessageEvent(MessageEvent.LOGIN_FAIL_));
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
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

    @Override
    public void resetpasswordsucc(BaseResponse mResponse) {

    }

    @Override
    public void resetpasswordfail() {

    }

    @Override
    public void bindPhoneSucc(LoginBean loginBean) {
        UserData.setUgcLoginInfo(loginBean);//用于pgc列表的add（0）
        UserData.setUgcToken(loginBean.getTokenInfo());//用于pgc列表的获取
        UserData.setNowToken(loginBean.getTokenInfo());//用于token头文件
        getPresenter().getUserInfo(StringUtil.setStrText(loginBean.getMediaId()));//用于用户信息的存储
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
                        new TimeCountUtil(RegisterActivity.this, 60000, 1000, tvSend).start();
//                    SensorsUtils.getCode("注册");
                        getPresenter().getCode(ticket, randstr, phoneNo, phoneCode, Constants.Verify_Register);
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
