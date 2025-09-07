package com.lcworld.haiwainet.ui.login.activity;

import android.Manifest;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.net.Uri;
import android.provider.Settings;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.aliyun.svideo.common.utils.PermissionUtils;
import com.aliyun.svideo.common.utils.PermissonDialog;
import com.aliyun.svideo.editor.util.ActivitiesAdd;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.TimeCountUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.framework.util.UNBDLocationUtil;
import com.lcworld.haiwainet.framework.widget.TitleBarView;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.haike.view.SoftKeyboardStateHelper;
import com.lcworld.haiwainet.ui.login.bean.LoginBean;
import com.lcworld.haiwainet.ui.login.model.ChangePhoneModel;
import com.lcworld.haiwainet.ui.login.modelimpl.ChangePhoneImpl;
import com.lcworld.haiwainet.ui.login.presenter.ChangePhonePresenter;
import com.lcworld.haiwainet.ui.login.view.ChangePhoneView;
import com.lcworld.haiwainet.ui.mine.bean.AddressResponse;
import com.lcworld.haiwainet.ui.mine.bean.CountryCodeBean;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.zaaach.citypicker.LocationListener;
import com.zaaach.citypicker.citycode.AddressDictionaryBean;
import com.zaaach.citypicker.citycode.CityCodePicker;
import com.zaaach.citypicker.citycode.OnCodePickListener;
import com.zaaach.citypicker.model.CountryBean;

import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

@Route(path = ConstantUtils.ACTIVITY_CHANGE_PHONE)
public class ChangePhoneActivity extends BaseActivity<ChangePhoneModel, ChangePhoneView, ChangePhonePresenter> implements ChangePhoneView, TextWatcher {

    @BindView(R.id.lin_root)
    LinearLayout linRoot;
    @BindView(R.id.title_bar)
    TitleBarView titleBar;
    @BindView(R.id.login_countrycode)
    TextView loginCountrycode;
    @BindView(R.id.iv_country_code)
    ImageView ivCountryCode;
    @BindView(R.id.et_name)
    EditText etName;
    @BindView(R.id.et_code)
    EditText etCode;
    @BindView(R.id.tv_code)
    TextView tvCode;
    @BindView(R.id.tv_next)
    TextView tvNext;
    @BindView(R.id.tv_input)
    TextView tvInput;
    @BindView(R.id.webview)
    WebView webview;
    @BindView(R.id.change_phone_container)
    public FrameLayout changePhoneContainer;
    private WebSettings webSettings;
    private int fromPage = -1;
    private boolean isCode;
    private CountryBean countryBean;
    private static final int PERMISSION_REQUEST_CODE = 1001;

    @Override
    public void onCreate() {
        setContentView(R.layout.act_change_phone);
        ButterKnife.bind(this);
        initWebSetting();
    }

    @Override
    public void initView() {
        StringUtil.setTypeFaceBold(tvNext, this);
        titleBar.setLineVisible(View.GONE);
        inintLisnter();
        countryBean = new CountryBean();
    }

    private void inintLisnter() {
        etName.addTextChangedListener(this);
        etCode.addTextChangedListener(this);

        SoftKeyboardStateHelper softKeyboardStateHelper = new SoftKeyboardStateHelper(linRoot);
        softKeyboardStateHelper.addSoftKeyboardStateListener(new SoftKeyboardStateHelper.SoftKeyboardStateListener() {
            @Override
            public void onSoftKeyboardOpened(int keyboardHeightInPx) {
                tvInput.setVisibility(View.VISIBLE);
                if (isCode) {
                    tvInput.setText("请输入验证码");
                } else {
                    tvInput.setText("请输入新手机号");
                }
            }

            @Override
            public void onSoftKeyboardClosed() {
                tvInput.setVisibility(View.GONE);
            }
        });


        etCode.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View view, boolean b) {
                isCode = b;
            }
        });
    }

    @OnClick({R.id.iv_country_code, R.id.login_countrycode, R.id.tv_code, R.id.tv_next})
    public void click(View view) {
        switch (view.getId()) {
            case R.id.iv_country_code:
            case R.id.login_countrycode:
                if (PermissionUtils.checkPermissionLocation(this, PERMISSION_REQUEST_CODE)) {
                    showCountry();
                }
                break;
            case R.id.tv_code:
                getVerCode();
                break;
            case R.id.tv_next:
                gotoNext();
                break;
        }
    }
    private void defalutCountry() {
        countryBean.setCountryName("中国");
        countryBean.setCountryCode2("CN");
        countryBean.setPhoneCode("86");
        showCountryPop();
    }


    private void showCountry() {
        changePhoneContainer.setVisibility(View.VISIBLE);
        if (UNBDLocationUtil.getInstance().getLocations(ChangePhoneActivity.this) != null) {
            Location locations = UNBDLocationUtil.getInstance().getLocations(this);
            getPresenter().getCountryCode(locations.getLatitude(), locations.getLongitude());
        } else {
          defalutCountry();
        }
    }

    @Override
    public void dealLogicAfterInits() {
        getPre();
    }

    /**
     * fromPage
     * 1: 来自账号安全页，具有原始号码
     * 2：来自账号安全页，没有原始号码
     * 3：来自修改手机号页，具有原始号码
     */
    private void getPre() {
        Intent intent = getIntent();
        if (intent != null) {
            fromPage = intent.getIntExtra("fromPage", -1);
        }
        switch (fromPage) {
            case 1:
                titleBar.setTitleName("变更手机号");
                etName.setTextColor(getResources().getColor(R.color.color_A0A3AF));
                etName.setText(StringUtil.setStarMyPhone());
                loginCountrycode.setText(StringUtil.setStrText(UserData.getUgcLoginInfo().getCountryCode()));
                etName.setEnabled(false);
                loginCountrycode.setEnabled(false);
                ivCountryCode.setEnabled(false);
                break;
            case 2:
                titleBar.setTitleName("绑定手机号");
                tvNext.setText("完成");
                break;
            case 3:
                titleBar.setTitleName("变更手机号");
                etName.setTextColor(getResources().getColor(R.color.a19191B));
                etName.setEnabled(true);
                ivCountryCode.setEnabled(true);
                loginCountrycode.setEnabled(true);
                tvNext.setText("完成");
                break;
        }
        tvNext.setClickable(false);
    }

    @Override
    public ChangePhoneModel createModel() {
        return new ChangePhoneImpl();
    }

    @Override
    public ChangePhonePresenter createPresenter() {
        return new ChangePhonePresenter();
    }


    /**
     * 获取验证码
     */
    private void getVerCode() {
        String name = etName.getText().toString();
        if (TextUtils.isEmpty(name)) {
            showToast(getString(R.string.enter_phone));
            return;
        }
        if("86".equals(loginCountrycode.getText().toString())&&name.length()!=11){
            ToastUtil.showShort("请输入正确的手机号");
            return;
        }
        webview.setVisibility(View.VISIBLE);
        webview.loadUrl("file:///android_asset/tcaptcha.html");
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
                        new TimeCountUtil(ChangePhoneActivity.this, 60000, 1000, tvCode).start();
                        switch (fromPage) {
                            case 1:
                                getPresenter().getCode(ticket, randstr, StringUtil.setStrText(UserData.getUgcLoginInfo().getPhone()), loginCountrycode.getText().toString(), Constants.Verify_Login);
                                break;
                            case 2:
                            case 3:
                                getPresenter().getCode(ticket, randstr, etName.getText().toString(), loginCountrycode.getText().toString(), Constants.Verify_Login);
                                break;
                        }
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

    //显示国家列表
    private void showCountryPop() {
        getPresenter().getCountry();
    }

    /**
     * fromPage
     * 1: 来自账号安全页，具有原始号码
     * 2：来自账号安全页，没有原始号码
     * 3：来自修改手机号页，具有原始号码
     */
    private void gotoNext() {
        switch (fromPage) {
            case 1:
                getPresenter().testCode(UserData.getUgcLoginInfo().getPhone(), etCode.getText().toString(), loginCountrycode.getText().toString(), Constants.Verify_Login);
                break;
            case 2:
                getPresenter().changePhone(null, etName.getText().toString(), loginCountrycode.getText().toString(), etCode.getText().toString());
            case 3:
                getPresenter().changePhone(UserData.getUgcLoginInfo().getPhone(), etName.getText().toString(), loginCountrycode.getText().toString(), etCode.getText().toString());
                break;
        }

    }


    @Override
    public void getCountrySucc(AddressResponse addressResponse) {
        CityCodePicker.getInstance()
                .setFragmentManager(getSupportFragmentManager())    //此方法必须调用
                .setContainer(R.id.change_phone_container)
                .setLocalCountry(countryBean)
                .setCountries(addressResponse.getData())
                .setOnPickListener(new OnCodePickListener() {
                    @Override
                    public void onPick(int position, AddressDictionaryBean data) {
                        loginCountrycode.setText(StringUtil.setStrText(data.getPhoneCode()));
                        changePhoneContainer.setVisibility(View.GONE);
                    }

                    @Override
                    public void onBack() {
                        changePhoneContainer.setVisibility(View.GONE);
                    }

                    @Override
                    public void pickLocationAddress() {
                    }
                })
                .setLocationListener(new LocationListener() {
                    @Override
                    public String onLocation() {
                        return null;
                    }
                })
                .show();

    }

    @Override
    public void getVerificationCodesucc() {
        ToastUtil.showShort(getString(R.string.getverificationcodesucc));
    }

    @Override
    public void getVerificationCodefail(String message) {
        if ("".equals(message)) {
            ToastUtil.showShort(getString(R.string.getverificationcodefail));
        } else {
            ToastUtil.showLong(message);
        }
    }

    @Override
    public void testCodesucc() {
        ActivitiesAdd.addActivity(this);
//        TransitIntent.getInstance().intentChangePhone(3);
        TransitIntent.getInstance().intentLoginRegister(3,"",loginCountrycode.getText().toString());
    }

    @Override
    public void testCodefail(String message) {
        ToastUtil.showShort(StringUtil.setStrText(message));
    }

    @Override
    public void changePhonesucc() {
        LoginBean loginInfo = UserData.getUgcLoginInfo();
        loginInfo.setPhone(etName.getText().toString());
        loginInfo.setCountryCode(loginCountrycode.getText().toString());
        UserData.setUgcLoginInfo(loginInfo);
        EventBus.getDefault().post(new MessageEvent(MessageEvent.CHHANGE_PHONE_SUCC, etName.getText().toString(), fromPage));
        ActivitiesAdd.finishAllActivity();
        finish();
    }

    @Override
    public void getCountryCode(CountryCodeBean countryCodeBean) {
        countryBean.setCountryName(StringUtil.setStrText(countryCodeBean.getCountryName()));
        countryBean.setCountryCode2(StringUtil.setStrText(countryCodeBean.getCountryCode2()));
        countryBean.setPhoneCode(StringUtil.setStrText(countryCodeBean.getPhoneCode()));
        showCountryPop();
    }

    @Override
    public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

    }

    @Override
    public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

    }

    @Override
    public void afterTextChanged(Editable editable) {
        if (etName.getText().toString().length() > 0 && etCode.getText().toString().length() > 0) {
            tvNext.setBackground(this.getResources().getDrawable(R.drawable.shape_60bdff));
            tvNext.setClickable(true);
        } else {
            tvNext.setBackground(this.getResources().getDrawable(R.drawable.shape_8060bdff));
            tvNext.setClickable(false);
        }

        if (etName.getText().toString().length() > 0) {
            tvCode.setClickable(true);
            tvCode.setTextColor(getResources().getColor(R.color.a19191B));
        } else {
            tvCode.setClickable(false);
            tvCode.setTextColor(getResources().getColor(R.color.color_A0A3AF));
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults); PermissonDialog.releaseInstance();
        if (requestCode == PERMISSION_REQUEST_CODE) {
            boolean isAllGranted = true;

            // 判断是否所有的权限都已经授予了
            for (int grant : grantResults) {
                if (grant != PackageManager.PERMISSION_GRANTED) {
                    isAllGranted = false;
                    break;
                }
            }

            if (isAllGranted) {
                // 如果所有的权限都授予了
                showCountry();
            } else {
                // 弹出对话框告诉用户需要权限的原因, 并引导用户去应用权限管理中手动打开权限按钮
                showPermissionDialog();
            }
        }
    }

    /**
     * 系统授权设置的弹框
     */
    AlertDialog openAppDetDialog;

    private void showPermissionDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage(getString(com.aliyun.apsara.alivclittlevideo.R.string.app_name)
                + "需要访问 \"位置读写权限\",否则会影响获取位置的功能使用, 请到 \"应用信息 -> 权限\" 中设置！");
        builder.setPositiveButton("去设置", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                Intent intent = new Intent();
                intent.setAction(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                intent.addCategory(Intent.CATEGORY_DEFAULT);
                intent.setData(Uri.parse("package:" + getPackageName()));
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                intent.addFlags(Intent.FLAG_ACTIVITY_NO_HISTORY);
                intent.addFlags(Intent.FLAG_ACTIVITY_EXCLUDE_FROM_RECENTS);
                startActivity(intent);
            }
        });
        builder.setCancelable(false);
        builder.setNegativeButton("暂不设置", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
              defalutCountry();
            }
        });
        if (null == openAppDetDialog) {
            openAppDetDialog = builder.create();
        }
        if (null != openAppDetDialog && !openAppDetDialog.isShowing()) {
            openAppDetDialog.show();
        }
    }

}
