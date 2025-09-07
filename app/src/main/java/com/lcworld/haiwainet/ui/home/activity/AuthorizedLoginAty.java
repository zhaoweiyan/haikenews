package com.lcworld.haiwainet.ui.home.activity;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.gson.Gson;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.ui.home.bean.ScanLoginBean;
import com.lcworld.haiwainet.ui.home.bean.ScanResultBean;
import com.lcworld.haiwainet.ui.main.model.TestModel;
import com.lcworld.haiwainet.ui.main.modelimpl.TestImpl;
import com.lcworld.haiwainet.ui.main.presenter.TestPresenter;
import com.lcworld.haiwainet.ui.main.view.TestView;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;
import com.lcworld.haiwainet.ui.utils.TransitIntent;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import rx.Subscriber;

@Route(path = ConstantUtils.ACTIVITY_HOME_AUTHORIZEDLOGINATY)
public class AuthorizedLoginAty extends BaseActivity<TestModel, TestView, TestPresenter> {
    @BindView(R.id.img_cancel)
    ImageView imgCancel;
    @BindView(R.id.img_mac)
    ImageView imgMac;
    @BindView(R.id.tv_notice)
    TextView tvNotice;
    @BindView(R.id.tv_cancel)
    TextView tvCancel;
    @BindView(R.id.tv_nickname)
    TextView tvNickname;
    @BindView(R.id.tv_login)
    TextView tvLogin;
    private ScanResultBean scanResultBean;

    @Override
    public void onCreate() {
        setContentView(R.layout.act_authorized_login);
        ButterKnife.bind(this);
        String result = getIntent().getStringExtra("result");
        Gson gson = new Gson();
        scanResultBean = gson.fromJson(result, ScanResultBean.class);
        String mediaName = scanResultBean.getMediaName();
        if (!TextUtils.isEmpty(mediaName)) {
            tvNickname.setText(mediaName);
        }
    }

    @Override
    public void initView() {

    }

    @Override
    public void dealLogicAfterInits() {

    }

    @Override
    public TestPresenter createPresenter() {
        return new TestPresenter();
    }

    @Override
    public TestModel createModel() {
        return new TestImpl();
    }

    @OnClick({R.id.img_cancel, R.id.tv_login, R.id.tv_cancel})
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.img_cancel:
            case R.id.tv_cancel:
                finish();
                break;
            case R.id.tv_login:
                requstLogin();
                break;
        }
    }

    private void requstLogin() {
        showProgressDialog();
        if (UserData.getNowToken() == null) {
            TransitIntent.intentLoginActivity(this,null);
        } else {
            String token = UserData.getNowToken().getToken();
            RetrofitUtils.getBaseAppInstance().scanAuthentication(StringUtil.setStrText(scanResultBean.getPgcId()), token, StringUtil.setStrText(scanResultBean.getQrCode()), StringUtil.setStrText(scanResultBean.getQrType())).subscribe(new Subscriber<ScanLoginBean>() {
                @Override
                public void onCompleted() {
                }

                @Override
                public void onError(Throwable e) {
                    dismissProgressDialog();
                    ToastUtil.showShort("登录失败");
                    Bundle bundle = new Bundle();
                    bundle.putString("type","authorize");
                    TransitIntent.getInstance().intentAuthorizedFailureAty(bundle);
                }

                @Override
                public void onNext(ScanLoginBean scanLoginBean) {
                    dismissProgressDialog();
                    if (scanLoginBean == null) {
                        return;
                    }
//                if (scanLoginBean.getStatus() != 200) {
//                    showToast(scanLoginBean.getMessage());
//                    return;
//                } else
                    if (scanLoginBean.getCode() == 200) {
                        ToastUtil.showShort("登录成功");
                    } else {
//                        showToast(scanLoginBean.getMessage());
                        ToastUtil.showShort("登录失败");
                        Bundle bundle = new Bundle();
                        bundle.putString("type","authorize");
                        TransitIntent.getInstance().intentAuthorizedFailureAty(bundle);
                    }
                    finish();
//                setData(scanLoginBean.getData());
                }
            });
        }

    }

//    private void setData(ScanLoginBean.DataBean data) {
//        if (data.getPgc()!=null||)
//    }

}
