package com.lcworld.haiwainet.ui.mine.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

import androidx.annotation.Nullable;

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
import com.lcworld.haiwainet.ui.mine.adapter.MyAccountAdapter;
import com.lcworld.haiwainet.ui.mine.model.ChangeAccountModel;
import com.lcworld.haiwainet.ui.mine.modelimpl.ChangeAccountImpl;
import com.lcworld.haiwainet.ui.mine.presenter.ChangeAccountPresenter;
import com.lcworld.haiwainet.ui.mine.view.ChangeAccountView;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;
import com.lcworld.haiwainet.ui.utils.TransitIntent;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import butterknife.BindView;
import butterknife.ButterKnife;


@Route(path = ConstantUtils.ACTIVITY_CHANGE_ACCOUNT)
public class ChangeAcountActivity extends BaseActivity<ChangeAccountModel, ChangeAccountView, ChangeAccountPresenter> implements ChangeAccountView {

    private static final int CHANGECODE = 20001;
    @BindView(R.id.title_bar)
    TitleBarView titleBar;
    @BindView(R.id.lv_account)
    ListView lvAccount;
    private List<LoginBean> loginList;
    private MyAccountAdapter adapter;
    private SendDongTaiDialog sendDongTaiDialog;

    @Override
    public ChangeAccountModel createModel() {
        return new ChangeAccountImpl();
    }

    @Override
    public ChangeAccountPresenter createPresenter() {
        return new ChangeAccountPresenter();
    }


    @Override
    public void onCreate() {
        setContentView(R.layout.change_account_activity);
        showMusicControl();
    }

    @Override
    public void initView() {
        ButterKnife.bind(this);
        titleBar.setLeftListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        titleBar.setTitleName("切换账号");
        titleBar.setTitleBold();
    }

    @Override
    public void dealLogicAfterInits() {
        getPresenter().getPgcList();
    }

    @Override
    public void getPgcSucc(List<LoginBean> mList) {
        List<LoginBean> mmList = new ArrayList<>();
        if (mList == null || mList.size() <= 0) {
            mList = mmList;
        }
        mList.add(0, UserData.getUgcLoginInfo());
        this.loginList = mList;
        adapter = new MyAccountAdapter(mList, this);
        lvAccount.setAdapter(adapter);
        setSelect();
        List<LoginBean> finalMList = mList;
        lvAccount.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                LoginBean loginBean = finalMList.get(position);
                if (UserData.getUserInfo() == null) {
                    return;
                }
                if (loginBean != null) {
                    if (StringUtil.setStrText(loginBean.getMediaType()).equals("pgc") && StringUtil.setStrText(UserData.getUserInfo().getMediaType()).equals("pgc")) {
                        if (StringUtil.setStrText(loginBean.getPgcId()).equals(StringUtil.setStrText(UserData.getUserInfo().getMediaId()))) {
                            return;
                        }
                    } else if (StringUtil.setStrText(loginBean.getMediaType()).equals("ugc") && StringUtil.setStrText(UserData.getUserInfo().getMediaType()).equals("ugc")) {
                        if (StringUtil.setStrText(loginBean.getMediaId()).equals(StringUtil.setStrText(UserData.getUserInfo().getMediaId()))) {
                            return;
                        }
                    }

                    if ("2".equals(StringUtil.setStrText(loginBean.getStatus()))) {
                        if (TextUtils.isEmpty(loginBean.getPgcId())) {
                            showAppealDialog(StringUtil.setStrText(loginBean.getProhibitReason()), true);
                        } else {
                            showAppealDialog(StringUtil.setStrText(loginBean.getProhibitReason()), false);
                        }
                    } else {
                        if (TextUtils.isEmpty(loginBean.getPgcId())) {
                            getPresenter().refreshToken(UserData.getUgcToken().getRefreshToken(), loginBean);
                        } else {
                            if (UserData.getPgcTokenList() != null && UserData.getPgcTokenList().size() > 0) {
                                Map<String, TokenBean> pgcTokenList = UserData.getPgcTokenList();
                                if (loginBean.getPgcId() != null && pgcTokenList.get(loginBean.getPgcId()) != null) {
                                    getPresenter().refreshToken(pgcTokenList.get(loginBean.getPgcId()).getRefreshToken(), loginBean);
                                } else {
                                    Bundle bundle = new Bundle();
                                    bundle.putString("pgcId", StringUtil.setStrText(loginBean.getPgcId()));
                                    TransitIntent.intentPgcLogin(ChangeAcountActivity.this, bundle, CHANGECODE);
                                }
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putString("pgcId", StringUtil.setStrText(loginBean.getPgcId()));
                                TransitIntent.intentPgcLogin(ChangeAcountActivity.this, bundle, CHANGECODE);
                            }
                        }
                    }

                }
            }
        });
    }


    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == CHANGECODE && resultCode == RESULT_OK) {
            ToastUtil.showShort("切换账号成功");
            setSelect();
        }
    }

    @Override
    public void setUserData(List<UserBean> list) {
        if (list != null && list.size() > 0) {
            ToastUtil.showShort("切换账号成功");
            UserBean userBean = list.get(0);
            if (userBean.getMediaType().equals("ugc")) {
                UserData.setNowToken(UserData.getUgcToken());//用于token头文件
            } else {
                Map<String, TokenBean> pgcTokenList = UserData.getPgcTokenList();
                TokenBean tokenBean = pgcTokenList.get(userBean.getMediaId());
                UserData.setNowToken(tokenBean);//用于token头文件
            }
            UserBean userBean1 = list.get(0);
//            SensorsUtils.profileSet(userBean1.getMediaType(), userBean1.getName(), userBean1.getMediaId());
            UserData.setUserInfo(userBean1);
            setSelect();
        } else {
            UserData.setUserInfo(null);
        }
        //登录成功后刷新我的信息
        EventBus.getDefault().post(new MessageEvent(MessageEvent.LOGIN_SUCC_));
    }

    @Override
    public void setNewToken(TokenBean token, LoginBean loginBean) {
        if (TextUtils.isEmpty(loginBean.getPgcId())) {
            UserData.setUgcToken(token);
            getPresenter().searchMediainfo("ugc", loginBean.getMediaId());
        } else {
            if (UserData.getPgcTokenList() != null && UserData.getPgcTokenList().size() > 0) {
                Map<String, TokenBean> pgcTokenList = UserData.getPgcTokenList();
                pgcTokenList.put(loginBean.getPgcId(), token);
                UserData.setPgcTokenList(pgcTokenList);
                if (loginBean.getPgcId() != null) {
                    /**
                     * 当前id的token存在时，先请求用户信息，后放置nowToken，是为了token和用户信息保持一致（防止token放完了，用户信息没请求下来）
                     */
                    getPresenter().searchMediainfo("pgc", loginBean.getPgcId());
                }
            }
        }
    }

    @Override
    public void setNewTokenFial(String message) {
        if (StringUtil.setStrText(message).contains("1202@#%ABC")) {
            TransitIntent.intentLoginActivity("1202", message.split("@#%ABC")[1]);
        } else if (StringUtil.setStrText(message).contains("1205@#%ABC")) {
            TransitIntent.intentLoginActivity("1205", message.split("@#%ABC")[1]);
        }
        finish();
    }

    private void setSelect() {
        int position = 0;
        if (loginList != null && loginList.size() > 0) {
            for (int i = 0; i < loginList.size(); i++) {
                String loginPgcId = StringUtil.setStrText(loginList.get(i).getPgcId());
                String loginMediaId = StringUtil.setStrText(loginList.get(i).getMediaId());
                String loginMediaType = StringUtil.setStrText(loginList.get(i).getMediaType());
                if (UserData.getUserInfo() == null) {
                    return;
                }
                String userMediaId = StringUtil.setStrText(UserData.getUserInfo().getMediaId());
                String userMediaType = StringUtil.setStrText(UserData.getUserInfo().getMediaType());
                if (loginMediaType.equals(userMediaType)) {
//                    if (userMediaType.equals("ugc") && loginMediaId.equals(userMediaId)) {
//
//                        SensorsUtils.profileSet(userMediaType, loginList.get(i).getMediaName(), userMediaId);
//                        String schoolName = null;
//                        if (loginList.get(i).getSchool() != null) {
//                            schoolName = loginList.get(i).getSchool().getSchoolName();
//                        }
//                        SensorsUtils.profileSet(loginList.get(i).getGender(), loginList.get(i).getPhone(), loginList.get(i).getLongitude(), loginList.get(i).getLatitude(), loginList.get(i).getEmail(), schoolName, loginList.get(i).getCreateTime());
//                        position = i;
//                        break;
//                    }
//                    if (userMediaType.equals("pgc") && loginPgcId.equals(userMediaId)) {
//                        SensorsUtils.profileSet(userMediaType, loginList.get(i).getMediaName(), loginPgcId);
//                        String schoolName = null;
//                        if (loginList.get(i).getSchool() != null) {
//                            schoolName = loginList.get(i).getSchool().getSchoolName();
//                        }
//                        SensorsUtils.profileSet(loginList.get(i).getGender(), loginList.get(i).getPhone(), loginList.get(i).getLongitude(), loginList.get(i).getLatitude(), loginList.get(i).getEmail(), schoolName, loginList.get(i).getCreateTime());
//                        position = i;
//                        break;
//                    }

                }
            }
            if (adapter != null) {
                adapter.setPosition(position);
            }
        }
    }


    private void showAppealDialog(String message, Boolean isUgc) {
        AppealDailog appealDailog = new AppealDailog(this, message, isUgc);
        appealDailog.show();
    }


    @Override
    protected void onDestroy() {
        super.onDestroy();
        dismissProgressDialog();
    }
}
