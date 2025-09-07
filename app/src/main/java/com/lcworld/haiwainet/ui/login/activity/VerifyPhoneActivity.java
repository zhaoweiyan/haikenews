package com.lcworld.haiwainet.ui.login.activity;

import android.Manifest;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.aliyun.svideo.common.utils.PermissionUtils;
import com.aliyun.svideo.common.utils.PermissonDialog;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.SensorsUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.framework.util.UNBDLocationUtil;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.login.bean.LoginBean;
import com.lcworld.haiwainet.ui.login.bean.UserBean;
import com.lcworld.haiwainet.ui.login.model.VerifyPhoneModel;
import com.lcworld.haiwainet.ui.login.modelimpl.VerifyPhoneImpl;
import com.lcworld.haiwainet.ui.login.presenter.VerifyPhonePresenter;
import com.lcworld.haiwainet.ui.login.view.VerifyPhoneView;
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

import java.util.Calendar;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

/**
 * 注册或者找回密码第一步：验证手机号
 */
@Route(path = ConstantUtils.ACTIVITY_VERIFY_PHONE)
public class VerifyPhoneActivity extends BaseActivity<VerifyPhoneModel, VerifyPhoneView, VerifyPhonePresenter> implements VerifyPhoneView, View.OnClickListener {
    //之前的----//0-注册验证手机号   1-找回密码验证手机号  // 2-修改密码验证手机号 //3-三方用户注册
    private String verifyType;   //类型（注册：register，找回密码：retrieve_pwd，修改密码：modify_pwd--修改密码可登录已有账号）
    private String countryId = "1";
    private String countryName = "中国";
    private boolean agreement = false;

    @BindView(R.id.iv_back)
    public ImageView ivBack;
    @BindView(R.id.et_name)
    public EditText etName;
    @BindView(R.id.tv_error)
    public TextView tvError;
    @BindView(R.id.bt_next)
    public Button btNext;
    @BindView(R.id.tv_existing)
    public TextView tvExisting;
    @BindView(R.id.tv_title)
    public TextView tvTitle;
    @BindView(R.id.login_country)
    public TextView logincountry;

    @BindView(R.id.login_countrycode)
    public TextView logincountrycode;
    @BindView(R.id.ll_name)
    public LinearLayout llname;
    @BindView(R.id.iv_agreement)
    public ImageView ivAgreement;
    @BindView(R.id.tv_protocol)
    public TextView tvProtocol;
    @BindView(R.id.verify_container)
    public FrameLayout verifyContainer;
    private static final int PERMISSION_REQUEST_CODE = 1001;
    private CountryBean countryBean;

    @Override
    public void onCreate() {
        barColor = R.color.white;
        setContentView(R.layout.act_register_verify);
    }

    @Override
    public VerifyPhonePresenter createPresenter() {
        return new VerifyPhonePresenter();
    }

    @Override
    public VerifyPhoneModel createModel() {
        return new VerifyPhoneImpl();
    }

    public void initView() {
        verifyType = getIntent().getStringExtra("verifyType");

        ButterKnife.bind(this);
        ivBack.setOnClickListener(this);
        btNext.setOnClickListener(this);
        tvExisting.setOnClickListener(this);
        if (Constants.Verify_Modify_Pwd.equals(verifyType)) {
            tvExisting.setVisibility(View.INVISIBLE);
        }
        logincountry.setOnClickListener(this);
        protocol();
        ivAgreement.setOnClickListener(this);
        tvProtocol.setOnClickListener(this);
        countryBean = new CountryBean();
        showMusicControl();
    }

    @Override
    public void dealLogicAfterInits() {
        if (verifyType.equals(Constants.Verify_Register)) {
            tvTitle.setText(getResources().getText(R.string.verification_phone));
            tvExisting.setVisibility(View.VISIBLE);
        } else if (verifyType.equals(Constants.Verify_Find_Pwd)) {
            tvTitle.setText("密码重置");
            tvExisting.setVisibility(View.GONE);
        } else if (verifyType.equals(Constants.Verify_Modify_Pwd)) {
            tvTitle.setText("密码重置");
            tvExisting.setVisibility(View.GONE);
        }

        etName.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                tvError.setVisibility(View.INVISIBLE);
                llname.setBackgroundResource(R.drawable.bg_login_gray_frame);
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
            case R.id.tv_existing:
                TransitIntent.intentLoginActivity(this,null);
                finish();
                break;
            case R.id.bt_next:
                String phone = etName.getText().toString();
                //检测手机号是否为空
                if (TextUtils.isEmpty(phone)) {
                    showToast(getString(R.string.enter_phone));
                    return;
                }
                if (logincountrycode.getText().toString().equals("86") && phone.length() != 11) {
                    ToastUtil.showShort("请输入正确的手机号");
                    return;
                }
                if (verifyType.equals(Constants.Verify_Modify_Pwd) || verifyType.equals(Constants.Verify_Find_Pwd)) {
                    /**
                     * 不管重置还是修改，都用重置密码的类型
                     */
                    TransitIntent.getInstance().intentFindPwd(Constants.Verify_Find_Pwd, phone, countryId, logincountrycode.getText().toString());
                    finish();
                } else {
                    /**
                     * 这里肯定是ugc，pgc进不来
                     */
//                    if (UserData.getUgcLoginInfo() != null && UserData.getUgcLoginInfo().getIsGrant().equals("0")) {
//                        LoginBean loginInfo = UserData.getUgcLoginInfo();
//                        getPresenter().bindThirdLogin(loginInfo.getLoginType(), loginInfo.getOpenId(), loginInfo.getUnionId(), loginInfo.getMediaName(), loginInfo.getIcon(), phone);
//                    } else {
                    TransitIntent.getInstance().intentRegister(verifyType, phone, countryId, logincountrycode.getText().toString(), countryName);
                    finish();
//                    }
                }
                break;
            case R.id.login_country:
                if(PermissionUtils.checkPermissionLocation(this,PERMISSION_REQUEST_CODE)){
                    showCountry();
                }
                break;
            case R.id.iv_agreement:
                agreement = !agreement;
                protocol();
                break;
            case R.id.tv_protocol:
                showProtocol();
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
        verifyContainer.setVisibility(View.VISIBLE);
        if (UNBDLocationUtil.getInstance().getLocations(VerifyPhoneActivity.this) != null) {
            Location locations = UNBDLocationUtil.getInstance().getLocations(this);
            getPresenter().getCountryCode(locations.getLatitude(), locations.getLongitude());
        } else {

            defalutCountry();

        }
    }

    /**
     * 查看用户协议
     */
    private void showProtocol() {
        Bundle bundle = new Bundle();
        bundle.putString("protocol", "protocol");
        TransitIntent.intentProtocolActivity(bundle);
    }

    /**
     * 同意用户协议
     */
    private void protocol() {

        ivAgreement.setImageDrawable(agreement ? getResources().getDrawable(R.mipmap.agreement) :
                getResources().getDrawable(R.drawable.bg_agreement));
        btNext.setEnabled(agreement);
        btNext.setBackground(agreement ? getResources().getDrawable(R.drawable.shape_blue_btn) :
                getResources().getDrawable(R.drawable.shape_gray_btn));
    }

    //显示国家列表
    private void showCountryPop() {
        showProgressDialog();
        RetrofitUtils.getBaseAppInstance().getCountry().subscribe(new RxSubscriberCallBack<AddressResponse>(getMvpView()) {

            @Override
            public void onFailed(String message) {
                dismissProgressDialog();
            }

            @Override
            public void onSuccess(AddressResponse mResponse) {

                CityCodePicker.getInstance()
                        .setFragmentManager(getSupportFragmentManager())    //此方法必须调用
                        .setContainer(R.id.verify_container)
                        .setLocalCountry(countryBean)
                        .setCountries(mResponse.getData())
                        .setOnPickListener(new OnCodePickListener() {
                            @Override
                            public void onPick(int position, AddressDictionaryBean data) {
                                logincountry.setText(StringUtil.setStrText(data.getCountryCnName()));
                                logincountrycode.setText(StringUtil.setStrText(data.getPhoneCode()));
                                countryId = StringUtil.setStrText(data.getId());
                                countryName = StringUtil.setStrText(data.getCountryCnName());
                                verifyContainer.setVisibility(View.GONE);
                            }


                            @Override
                            public void onBack() {
                                verifyContainer.setVisibility(View.GONE);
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
        });
    }

    @Override
    public void bindPhoneSucc(LoginBean loginBean) {
        UserData.setUgcLoginInfo(loginBean);//用于pgc列表的add（0）
        UserData.setUgcToken(loginBean.getTokenInfo());//用于pgc列表的获取
        UserData.setNowToken(loginBean.getTokenInfo());//用于token头文件
        getPresenter().getUserInfo(StringUtil.setStrText(loginBean.getMediaId()));//用于用户信息的存储
//        String schoolName = null;
//        if (loginBean.getSchool() != null) {
//            schoolName = loginBean.getSchool().getSchoolName();
//        }
//        SensorsUtils.profileSet(loginBean.getGender(), loginBean.getPhone(), loginBean.getLongitude(), loginBean.getLatitude(), loginBean.getEmail(), schoolName, loginBean.getCreateTime());

    }

    @Override
    public void getUserInfoSucc(List<UserBean> mList) {
        refreshuser(mList.get(0));
    }

    @Override
    public void getCountryCode(CountryCodeBean countryCodeBean) {
        countryBean.setCountryName(StringUtil.setStrText(countryCodeBean.getCountryName()));
        countryBean.setCountryCode2(StringUtil.setStrText(countryCodeBean.getCountryCode2()));
        countryBean.setPhoneCode(StringUtil.setStrText(countryCodeBean.getPhoneCode()));
        showCountryPop();
    }

    //更新用户信息
    private void refreshuser(UserBean bean) {
        UserData.setUserInfo(bean);
        Calendar c = Calendar.getInstance();//
        int mYear = c.get(Calendar.YEAR); // 获取当前年份
        int age;
        if (TextUtils.isEmpty(bean.getAge())) {
            age = 0;
        } else {
            age = Integer.valueOf(bean.getAge());
        }
//        SensorsUtils.profileSet(bean.getMediaType(), bean.getName(), bean.getMediaId());
//
//        SensorsUtils.profileSet(mYear - age);
        showToast(getResources().getString(R.string.login_succ));
//        //登录成功后刷新首页的推荐页
//        EventBus.getDefault().post(new MessageEvent(MessageEvent.REFRE_REFRESH_RECOMMEND));
        //登录成功后刷新我的信息
        EventBus.getDefault().post(new MessageEvent(MessageEvent.LOGIN_SUCC_));

        finish();

    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        dismissProgressDialog();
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
