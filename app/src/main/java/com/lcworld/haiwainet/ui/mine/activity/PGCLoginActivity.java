package com.lcworld.haiwainet.ui.mine.activity;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.SensorsUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.framework.widget.TitleBarView;
import com.lcworld.haiwainet.framework.widget.bigpic.SendDongTaiDialog;
import com.lcworld.haiwainet.framework.widget.dialog.AppealDailog;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.login.bean.LoginBean;
import com.lcworld.haiwainet.ui.login.bean.TokenBean;
import com.lcworld.haiwainet.ui.login.bean.UserBean;
import com.lcworld.haiwainet.ui.mine.model.PGCLoginModel;
import com.lcworld.haiwainet.ui.mine.modelimpl.PGCLoginImpl;
import com.lcworld.haiwainet.ui.mine.presenter.PGCLoginPresenter;
import com.lcworld.haiwainet.ui.mine.view.PGCLoginView;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;

import org.greenrobot.eventbus.EventBus;

import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;


@Route(path = ConstantUtils.ACTIVITY_PGC_LOGIN)
public class PGCLoginActivity extends BaseActivity<PGCLoginModel, PGCLoginView, PGCLoginPresenter> implements PGCLoginView {

    @BindView(R.id.title_bar)
    TitleBarView titleBar;
    @BindView(R.id.et_email)
    EditText etEmail;
    @BindView(R.id.et_pwd)
    EditText etPwd;
    @BindView(R.id.tv_login_pgc)
    TextView tvLoginPgc;
    private SendDongTaiDialog sendDongTaiDialog;
    private String pgcId;


    @OnClick(R.id.tv_login_pgc)
    public void click(View view) {
        switch (view.getId()) {
            case R.id.tv_login_pgc:
                if (!StringUtil.isNotNull(etEmail.getText().toString())) {
                    ToastUtil.showShort("请输入邮箱地址");
                    return;
                }
                if (!StringUtil.isNotNull(etPwd.getText().toString())) {
                    ToastUtil.showShort("请输入密码");
                    return;
                }

                getPresenter().getPgcLogin(etEmail.getText().toString(), etPwd.getText().toString(),pgcId);

                break;
        }
    }

    @Override
    public PGCLoginModel createModel() {
        return new PGCLoginImpl();
    }

    @Override
    public PGCLoginPresenter createPresenter() {
        return new PGCLoginPresenter();
    }


    @Override
    public void onCreate() {
        setContentView(R.layout.pgc_login_activity);
    }

    @Override
    public void initView() {
        ButterKnife.bind(this);
        initPre();
        showMusicControl();
        titleBar.setTitleBold();
        StringUtil.setTypeFaceBold(tvLoginPgc, this);
        titleBar.setTitleName("账号登录");
        titleBar.setLeftListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setResult(Activity.RESULT_CANCELED);
                finish();
            }
        });
    }

    private void initPre() {
        Bundle bundle = getIntent() == null ? null : getIntent().getExtras();
        if(bundle!=null){
            pgcId= bundle.getString("pgcId");
        }

    }

    @Override
    public void dealLogicAfterInits() {

    }

    @Override
    public void getPgcLogin(LoginBean loginBean) {
        if (loginBean != null) {
            UserData.setNowToken(loginBean.getTokenInfo());
            Map<String, TokenBean> pgcTokenList = UserData.getPgcTokenList();
            if (pgcTokenList == null) {
                pgcTokenList = new HashMap<>();
            }
            pgcTokenList.put(loginBean.getPgcId(), loginBean.getTokenInfo());
            UserData.setPgcTokenList(pgcTokenList);
            getPresenter().getUserInfo(StringUtil.setStrText(loginBean.getPgcId()));//用于用户信息的存储
//            String schoolName = null;
//            if (loginBean.getSchool() != null) {
//                schoolName = loginBean.getSchool().getSchoolName();
//            }
//            SensorsUtils.profileSet(loginBean.getGender(), loginBean.getPhone(), loginBean.getLongitude(), loginBean.getLatitude(), loginBean.getEmail(), schoolName, loginBean.getCreateTime());
        }
    }

    @Override
    public void getPgcUserInfo(List<UserBean> mList) {
        refreshuser(mList.get(0));
    }

    @Override
    public void getPgcLoginError(String message) {
        if (StringUtil.setStrText(message).contains("1202@#%ABC")) {
            showAppealDialog(message.split("@#%ABC")[1]);
        }else if (StringUtil.setStrText(message).contains("1205@#%ABC")) {
            ToastUtil.showShort(message.split("@#%ABC")[1]);
        }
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
//        SensorsUtils.profileSet(mYear-age);
        showToast(getResources().getString(R.string.login_succ));
        //登录成功后刷新我的信息
        EventBus.getDefault().post(new MessageEvent(MessageEvent.LOGIN_SUCC_));
        setResult(Activity.RESULT_OK);
        finish();
    }

    private void showAppealDialog(String message) {
        AppealDailog appealDailog = new AppealDailog(this, message,false);
        appealDailog.show();
    }

}
