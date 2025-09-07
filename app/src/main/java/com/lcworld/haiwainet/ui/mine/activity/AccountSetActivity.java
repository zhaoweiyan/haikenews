package com.lcworld.haiwainet.ui.mine.activity;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.aliyun.svideo.editor.util.ActivitiesAdd;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.receiver.WXCodeEvent;
import com.lcworld.haiwainet.ui.huodong.widget.CommonDialog;
import com.lcworld.haiwainet.ui.login.bean.LoginBean;
import com.lcworld.haiwainet.ui.login.bean.UserBean;
import com.lcworld.haiwainet.ui.mine.bean.MessageAllCountBean;
import com.lcworld.haiwainet.ui.mine.bean.ThirdBindingBean;
import com.lcworld.haiwainet.ui.mine.bean.ThirdBindingListBean;
import com.lcworld.haiwainet.ui.mine.model.MyPersonalModel;
import com.lcworld.haiwainet.ui.mine.modelimpl.MyPersonalimpl;
import com.lcworld.haiwainet.ui.mine.presenter.MyPersonalPresenter;
import com.lcworld.haiwainet.ui.mine.view.MyPersonalView;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.utils.Utils;
import com.tencent.mm.opensdk.modelmsg.SendAuth;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.HashMap;
import java.util.List;

import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.PlatformActionListener;
import cn.sharesdk.framework.ShareSDK;
import cn.sharesdk.sina.weibo.SinaWeibo;
import cn.sharesdk.tencent.qq.QQ;
import cn.sharesdk.wechat.friends.Wechat;

/**
 * Created by system on 21/04/01.
 * 账户与安全
 */
@Route(path = ConstantUtils.ACTIVITY_ACCOUNT_SECEURITY)
public class AccountSetActivity extends BaseActivity<MyPersonalModel, MyPersonalView, MyPersonalPresenter> implements MyPersonalView, View.OnClickListener, View.OnTouchListener {

    private SharedPrefHelper helper;
    private TextView tvTitle;
    private ImageView imgBack;
    private TextView tvphoneno;
    private RelativeLayout rlaccount;
    private CheckBox cbwechat;
    private CheckBox cbweibo;
    private CheckBox cbqq;
    private RelativeLayout rlPhoneno;
    private RelativeLayout rlWithdraw;

    public Handler mHandler = new Handler() {

        @Override
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case Constants.MSG_QQ_LOGIN_SUCCESS:
                    if (msg != null && msg.obj != null) {
                        Platform plat = (Platform) msg.obj;
                        getPresenter().getAuthorizationBinding(Constants.Login_QQ, null, plat.getDb().getToken());
                    }
                    break;
                case Constants.MSG_SINA_LOGIN_SUCCESS:
                    if (msg != null && msg.obj != null) {
                        Platform plat = (Platform) msg.obj;
                        getPresenter().getAuthorizationBinding(Constants.Login_WeiBo, plat.getDb().getUserId(), plat.getDb().getToken());
                    }
                    break;
                case Constants.MSG_WEIXIN_LOGIN_SUCCESS:
                    if (msg != null && msg.obj != null) {
                        Platform plat = (Platform) msg.obj;
                        getPresenter().getAuthorizationBinding(Constants.Login_Wechat, plat.getDb().getUserId(), plat.getDb().getToken());
                    }
                    break;
                case Constants.MSG_SHARE_CANCLE:
                    showToast(getResources().getString(R.string.login_cancle));
                    if (msg != null && msg.obj != null) {
                        showToast(getResources().getString(R.string.login_cancle));
                        Platform plat = (Platform) msg.obj;
                        resetcb(plat);
                    }
                    break;
                case Constants.MSG_SHARE_ERROR:
                    if (Constants.NO_CLIENT) {
                        Constants.NO_CLIENT = false;
                        showToast(getResources().getString(R.string.no_wechat_client));
                    } else {
                        showToast(getResources().getString(R.string.login_error));
                    }
                    if (msg != null && msg.obj != null) {
                        showToast(getResources().getString(R.string.login_cancle));
                        Platform plat = (Platform) msg.obj;
                        resetcb(plat);
                    }
                    break;
            }
        }
    };


    @Override
    public void onCreate() {
        setContentView(R.layout.acc_mime_accountset);
        if (StringUtil.isNotNull(UserData.getUgcLoginInfo().getPhone())) {
            Utils.setIsAccountSet(true);
        } else {
            Utils.setIsAccountSet(false);
        }
        showMusicControl();
    }

    @Override
    public MyPersonalModel createModel() {
        return new MyPersonalimpl();
    }

    @Override
    public MyPersonalPresenter createPresenter() {
        return new MyPersonalPresenter();
    }

    @Override
    public void initView() {
        if (!EventBus.getDefault().isRegistered(this))
            EventBus.getDefault().register(this);
        helper = SharedPrefHelper.getInstance(this);
        tvTitle = findViewById(R.id.tv_title);
        imgBack = findViewById(R.id.img_back);
        StringUtil.setTypeFaceBold(tvTitle, this);
        tvphoneno = (TextView) findViewById(R.id.tv_phoneno);
        rlPhoneno = findViewById(R.id.rl_phoneno);
        rlaccount = (RelativeLayout) findViewById(R.id.rl_account);
        rlWithdraw = (RelativeLayout) findViewById(R.id.rl_withdraw);
        cbwechat = (CheckBox) findViewById(R.id.cb_wechat);
        cbweibo = (CheckBox) findViewById(R.id.cb_weibo);
        cbqq = (CheckBox) findViewById(R.id.cb_qq);
        imgBack.setOnClickListener(this);
        rlaccount.setOnClickListener(this);
        rlWithdraw.setOnClickListener(this);
        rlPhoneno.setOnClickListener(this);

        cbwechat.setOnTouchListener(this);
        cbqq.setOnTouchListener(this);
        cbweibo.setOnTouchListener(this);
        getPresenter().getAuthorizationList();

        if (StringUtil.isNotNull(UserData.getUgcLoginInfo().getPhone())) {
            tvphoneno.setText(StringUtil.setStarMyPhone());
        } else {
            tvphoneno.setText("绑定手机号");
        }
    }

    @Override
    public void dealLogicAfterInits() {
        showProgressDialog();
        /**
         * 这里肯定是ugc，pgc进不来
         */
        getPresenter().getUserInfo(StringUtil.setStrText(UserData.getUgcLoginInfo().getMediaType()), StringUtil.setStrText(UserData.getUgcLoginInfo().getMediaId()));
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.img_back:
                finish();
                break;
            case R.id.rl_account:
                changePwd();
                break;
            case R.id.rl_withdraw:
                withDrawAccount();
                break;
            case R.id.rl_phoneno:
                if (StringUtil.isNotNull(UserData.getUgcLoginInfo().getPhone())) {
                    alertDialogPhone();
                } else {
                    TransitIntent.getInstance().intentLoginRegister(5);
                }
                break;
        }
    }


    private void changePwd() {
        if (StringUtil.isNotNull(UserData.getUgcLoginInfo().getPhone())) {
            alertDialogPwd();
        } else {
            TransitIntent.intentLoginRegister(5);
        }
    }

    private void withDrawAccount() {
        TransitIntent.intentWithDrawExplain();
        ActivitiesAdd.addActivity(this);
    }


    private void alertDialogPwd() {
        new CommonDialog.Builder(this)
                .setTitle("修改密码")
                .setDesc("将给手机号" + StringUtil.setStarMyPhone() + "发送验证码")
                .setLeftBtnText("取消")
                .setRightBtnText("确定")
                .setPositiveClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                        if (imm != null) {
                            imm.hideSoftInputFromWindow(tvphoneno.getWindowToken(), 0);
                        }

                        TransitIntent.getInstance()
                                .intentVerificationCode(
                                        UserData.getUgcLoginInfo().getPhone(),
                                        UserData.getUgcLoginInfo().getCountryCode(),
                                        Constants.Verify_Modify_Pwd, 4
                                );
                    }
                })
                .builder().show();
    }

    private void alertDialogPhone() {
        new CommonDialog.Builder(this)
                .setTitle("变更手机号")
                .setDesc("当前手机号：" + StringUtil.setStarMyPhone())
                .setLeftBtnText("取消")
                .setRightBtnText("变更")
                .setPositiveClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
//                        TransitIntent.getInstance().intentChangePhone(1);
                        TransitIntent.getInstance().intentLoginRegister(1);
                    }
                })
                .builder().show();
    }


    private void wechatlogin(boolean islogin) {
        if (islogin) {
            //解绑
            clearBind(Wechat.NAME);
        } else {
            IWXAPI api = WXAPIFactory.createWXAPI(AccountSetActivity.this, Constants.WECHAT_APP_ID, false);
            if (api.isWXAppInstalled()) {
                final SendAuth.Req req = new SendAuth.Req();
                req.scope = "snsapi_userinfo";
                req.state = "carjob_wx_login";
                api.sendReq(req);
            } else {
                ToastUtil.showShort("没有安装微信应用!");
            }
        }
    }

    private void weibologin(boolean islogin) {
        if (islogin) {
            clearBind(SinaWeibo.NAME);
        } else {
            Platform sina = ShareSDK.getPlatform(SinaWeibo.NAME);
            authorize(sina);
        }

    }

    private void qqlogin(boolean islogin) {
        if (islogin) {
            clearBind(QQ.NAME);
        } else {
            Platform qq = ShareSDK.getPlatform(QQ.NAME);
            authorize(qq);
        }
    }


    private void authorize(Platform plat) {
        if (plat == null) {
            return;
        }
        plat.removeAccount(true);
        // 使用SSO授权，通过客户单授权
        plat.setPlatformActionListener(new MyPlatformActionListener());
        // 关闭SSO授权
        plat.SSOSetting(false);
        plat.showUser(null);
    }


    private void resetcb(Platform platform) {
        if (platform.getName().equals(Wechat.NAME)) {
            cbwechat.setChecked(false);
        }
        if (platform.getName().equals(SinaWeibo.NAME)) {
            cbweibo.setChecked(false);
        }
        if (platform.getName().equals(QQ.NAME)) {
            cbqq.setChecked(false);
        }
    }


    private void clearBind(final String platname) {
        String name = "";
        if (platname.equals(QQ.NAME)) {
            name = "QQ";
        } else if (platname.equals(Wechat.NAME)) {
            name = "微信";
        } else if (platname.equals(SinaWeibo.NAME)) {
            name = "新浪微博";
        }
        new CommonDialog.Builder(this)
                .setTitle("确定要解除绑定" + name + "账号吗?")
                .setLeftBtnText("取消")
                .setRightBtnText("确定")
                .setPositiveClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Platform platform = ShareSDK.getPlatform(platname);
                        if (platform.isAuthValid()) {
                            platform.removeAccount(true);
                        }
                        if (platname.equals(QQ.NAME)) {
                            getPresenter().getAuthorizationRelieve(Constants.Login_QQ);

                        }
                        if (platname.equals(Wechat.NAME)) {
                            getPresenter().getAuthorizationRelieve(Constants.Login_Wechat);

                        }
                        if (platname.equals(SinaWeibo.NAME)) {
                            getPresenter().getAuthorizationRelieve(Constants.Login_WeiBo);

                        }
                    }
                })
                .builder().show();
    }

    @Override
    public boolean onTouch(View v, MotionEvent event) {
        if (event.getAction() == MotionEvent.ACTION_DOWN) {
            switch (v.getId()) {
                case R.id.cb_wechat:
                    //微信
                    wechatlogin(cbwechat.isChecked());
                    break;
                case R.id.cb_weibo:
                    //微博
                    weibologin(cbweibo.isChecked());
                    break;
                case R.id.cb_qq:
                    //QQ
                    qqlogin(cbqq.isChecked());
                    break;
            }
        }
        return true;
    }


    public class MyPlatformActionListener implements PlatformActionListener {

        @Override
        public void onComplete(Platform platform, int i, HashMap<String, Object> hashMap) {
            String thirdPartyType = platform.getName();
            LogUtils.d("i==" + i + "  thirdPartyType==" + thirdPartyType);
            Message msg = new Message();
            if (i == Platform.ACTION_USER_INFOR) {
                if (thirdPartyType.equals(Constants.LOGIN_DWECHAT)) {
                    msg.what = Constants.MSG_WEIXIN_LOGIN_SUCCESS;
                    msg.obj = platform;
                } else if (thirdPartyType.equals(Constants.LOGIN_QQ)) {
                    msg.what = Constants.MSG_QQ_LOGIN_SUCCESS;
                    msg.obj = platform;
                    Bundle b = new Bundle();
                    b.putSerializable("map", hashMap);
                    msg.setData(b);
                } else {
                    msg.what = Constants.MSG_SINA_LOGIN_SUCCESS;
                    msg.obj = platform;
                }
                mHandler.sendMessage(msg);
            }
        }

        @Override
        public void onError(Platform platform, int i, Throwable throwable) {
            // TODO Auto-generated method stub
            if (platform.getName().equals(Wechat.NAME)) {
                if (!platform.isClientValid()) {
                    Constants.NO_CLIENT = true;
                }
            }
            LogUtils.d("error i==" + i + "  thirdPartyType==" + platform.getName());
            Message msg = new Message();
            msg.what = Constants.MSG_SHARE_ERROR;
            msg.obj = platform;
            mHandler.sendMessage(msg);
        }

        @Override
        public void onCancel(Platform platform, int i) {
            Message msg = new Message();
            msg.what = Constants.MSG_SHARE_CANCLE;
            msg.obj = platform;
            mHandler.sendMessage(msg);
        }

    }

    @Subscribe
    public void getWXCode(WXCodeEvent event) {
        if (TextUtils.isEmpty(event.code)) {
            return;
        }
        getPresenter().getAuthorizationBinding(Constants.Login_Wechat, event.code, null);

    }


    @Override
    public void getthirdpartSucc(String weChatUuid, String weiBoUuid, String qqUuid) {
        if (!TextUtils.isEmpty(weChatUuid)) {
            cbwechat.setChecked(true);
            SharedPrefHelper.getInstance(this).saveWechatuuid(weChatUuid);
            showToast(getString(R.string.wechatauthorizsuccess));
        }
        if (!TextUtils.isEmpty(weiBoUuid)) {
            cbweibo.setChecked(true);
            SharedPrefHelper.getInstance(this).saveWeibouuid(weiBoUuid);
            showToast(getString(R.string.weiboauthorizsuccess));
        }
        if (!TextUtils.isEmpty(qqUuid)) {
            cbqq.setChecked(true);
            SharedPrefHelper.getInstance(this).saveQquuid(qqUuid);
            showToast(getString(R.string.qqauthorizsuccess));
        }
    }

    @Override
    public void unbindThirdPartSuccess(String platname) {
        if (platname.equals(QQ.NAME)) {
            SharedPrefHelper.getInstance(AccountSetActivity.this).saveQquuid("");
            cbqq.setChecked(false);
        }
        if (platname.equals(Wechat.NAME)) {
            cbwechat.setChecked(false);
            SharedPrefHelper.getInstance(AccountSetActivity.this).saveWechatuuid("");
        }
        if (platname.equals(SinaWeibo.NAME)) {
            cbweibo.setChecked(false);
            SharedPrefHelper.getInstance(AccountSetActivity.this).saveWeibouuid("");
        }
        ToastUtil.showShort(getString(R.string.unbindsuccess));
    }

    @Override
    public void message(MessageAllCountBean mResponse) {

    }

    @Override
    public void loginError(String message) {

    }

    @Override
    public void thirdpartloginSucc(LoginBean bean) {
        ToastUtil.showLong(bean.toString());
    }

    @Override
    public void thirdBindingSucc(ThirdBindingBean bean) {
        LogUtils.d("error thirdPartyType bean==" + bean);
        if (bean.getCode().equals("200")) {
            String loginType = bean.getData().getLoginType();
            if (TextUtils.isEmpty(loginType)) {
                return;
            }
            if (loginType.equals(Constants.Login_QQ)) {
                ToastUtil.showShort(getString(R.string.qqauthorizsuccess));
                cbqq.setChecked(true);
            }
            if (loginType.equals(Constants.Login_WeiBo)) {
                ToastUtil.showShort(getString(R.string.weiboauthorizsuccess));
                cbweibo.setChecked(true);
            }
            if (loginType.equals(Constants.Login_Wechat)) {
                ToastUtil.showShort(getString(R.string.wechatauthorizsuccess));
                cbwechat.setChecked(true);
            }
        } else {
            ToastUtil.showShort(bean.getMessage());
        }
    }

    @Override
    public void thirdUnbindingSucc(BaseResponse bean, String loginType) {
        if (bean.getCode().equals("200")) {
            ToastUtil.showShort(getString(R.string.unbindsuccess));
            if (loginType.equals(Constants.Login_QQ)) {
                cbqq.setChecked(false);
            }
            if (loginType.equals(Constants.Login_WeiBo)) {
                cbweibo.setChecked(false);
            }
            if (loginType.equals(Constants.Login_Wechat)) {
                cbwechat.setChecked(false);
            }
        } else {
            ToastUtil.showShort(bean.getMessage());
        }
    }

    @Override
    public void thirdBindingListSucc(ThirdBindingListBean bindingListBean) {
        List<ThirdBindingListBean.DataBean> data = bindingListBean.getData();
        int size = data.size();
        for (int i = 0; i < size; i++) {
            String loginType = data.get(i).getLoginType();
            if (loginType.equals(Constants.Login_QQ)) {
                cbqq.setChecked(true);
            }
            if (loginType.equals(Constants.Login_WeiBo)) {
                cbweibo.setChecked(true);
            }
            if (loginType.equals(Constants.Login_Wechat)) {
                cbwechat.setChecked(true);
            }
        }
    }

    @Override
    public void getUserInfoSucc(List<UserBean> mList) {

    }

    @Override
    public void thirdpartloginFail() {

    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessage(MessageEvent messageEvent) {
        if (messageEvent != null && messageEvent.getCode() == MessageEvent.CHHANGE_PHONE_SUCC && messageEvent.getParam1() != null) {
            String param1 = messageEvent.getParam1();
            int param3 = messageEvent.getParam3();
            tvphoneno.setText(StringUtil.setStarPhone(param1));
            switch (param3) {
                case 2:
                    ToastUtil.showShort("绑定手机号成功");
                    break;
                case 1:
                case 3:
                    ToastUtil.showShort("手机号变更成功");
                    break;
            }

        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Utils.setIsAccountSet(false);
        if (EventBus.getDefault().isRegistered(this))
            EventBus.getDefault().unregister(this);
    }
}
