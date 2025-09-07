package com.lcworld.haiwainet.ui.home.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.gson.Gson;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.DateUtil;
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

@Route(path = ConstantUtils.ACTIVITY_HOME_AUTHORIZEDINVITEACTIVITY)
public class AuthorizedInviteActivity extends BaseActivity<TestModel, TestView, TestPresenter> {
    @BindView(R.id.img_cancel)
    ImageView imgCancel;
    @BindView(R.id.img_invitaion)
    ImageView imgInvitaion;
    @BindView(R.id.tv_invitation_title)
    TextView tvInvitationTitle;
    @BindView(R.id.tv_notice)
    TextView tvNotice;
    @BindView(R.id.tv_name)
    TextView tvName;
    @BindView(R.id.tv_invitation)
    TextView tvInvitation;
    @BindView(R.id.tv_invitation_content)
    TextView tvInvitationContent;
    @BindView(R.id.tv_invitation_time)
    TextView tvInvitationTime;
    @BindView(R.id.tv_invitation_time_content)
    TextView tvInvitationTimeContent;
    @BindView(R.id.tv_ensure)
    TextView tvEnsure;
    @BindView(R.id.ll_info)
    LinearLayout llInfo;
    @BindView(R.id.space)
    Space space;
    private ScanResultBean scanResultBean;
    private String fromUserName;
    private String fromPgcName;
    private Long sendTime;
    private String fromPgcId;
    private String result;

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
        setContentView(R.layout.activity_authorized_invite);
        ButterKnife.bind(this);
        result = getIntent().getStringExtra("result");
        Gson gson = new Gson();
        scanResultBean = gson.fromJson(result, ScanResultBean.class);
        if (StringUtil.isNotNull(result) && (result.contains("QR002") || result.contains("QR003"))) {
            llInfo.setVisibility(View.GONE);
            space.setVisibility(View.VISIBLE);
            imgInvitaion.setImageResource(R.mipmap.icon_id_card);
            tvInvitationTitle.setText("海客号管理员身份确认");
            if (result.contains("QR003")) {
                tvNotice.setText("需确保扫码账户为当前海客号的管理员");
                tvEnsure.setText("确认");
            } else {
                tvNotice.setVisibility(View.GONE);
                tvEnsure.setText("确认以上信息");
            }
            tvInvitation.setText(R.string.registered_mail);
            tvInvitationTime.setText(R.string.id_card);

        } else if (getIntent().getExtras() != null) {
            Bundle bundle = getIntent().getExtras();
            fromUserName = bundle.getString("fromUserName");
            fromPgcId = bundle.getString("fromPgcId");
            fromPgcName = bundle.getString("fromPgcName");
            sendTime = bundle.getLong("sendTime");
            setInviteData();
        }
    }

    private void setInviteData() {
        tvNotice.setText("您好，请确认是否接受邀请成为海客号" + StringUtil.setStrText(fromPgcName) + "号的运营者，绑定后您将有权对其进行运营管理，是否接受该邀请");
        tvName.setText(StringUtil.setStrText(fromPgcName));
        tvInvitationContent.setText(StringUtil.setStrText(fromUserName));
        tvInvitationTimeContent.setText(StringUtil.setStrText(fromPgcName));
        tvInvitationTimeContent.setText(DateUtil.getStringTime(String.valueOf(sendTime), true));
    }

    @Override
    public void initView() {
        StringUtil.setTypeFaceBold(tvInvitationTitle, this);
        StringUtil.setTypeFaceBold(tvEnsure, this);
    }

    @Override
    public void dealLogicAfterInits() {

    }

    private void requstAuthentication() {
        showProgressDialog();
        if (UserData.getNowToken() == null) {
            TransitIntent.intentLoginActivity(this,null);
        } else {
            if (scanResultBean==null){
                return;
            }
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
                    bundle.putString("type", "authorize");
                    TransitIntent.intentAuthorizedFailureAty(bundle);
                }

                @Override
                public void onNext(ScanLoginBean scanLoginBean) {
                    dismissProgressDialog();
                    if (scanLoginBean == null) {
                        return;
                    }
                    if (scanLoginBean.getCode() == 200) {
                        ToastUtil.showShort("确认成功");
                    } else {

                        Bundle bundle = new Bundle();
                        if (result.contains("QR002")) {
                            bundle.putString("type", "scan");
                        }else {
                            bundle.putString("type", "authorize");
                            ToastUtil.showShort("身份验证失败");
                        }
                        TransitIntent.intentAuthorizedFailureAty(bundle);
                    }
                    finish();
                }
            });

        }

    }

    private void ensureRequest() {
        showProgressDialog();
        if (UserData.getNowToken() == null) {
            TransitIntent.intentLoginActivity(this,null);
        } else if (fromPgcId != null) {

            RetrofitUtils.getBaseAppInstance().ensureRequest(Long.parseLong(StringUtil.setIntText(fromPgcId))).subscribe(new RxSubscriberCallBack<BaseResponse>(this) {

                @Override
                public void onFailed(String message) {

                }

                @Override
                public void onSuccess(BaseResponse baseResponse) {
                    ToastUtil.showShort("接受成功");
                    finish();
                }
            });

        }

    }

    @OnClick({R.id.img_cancel, R.id.tv_ensure})
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.img_cancel:
                finish();
                break;
            case R.id.tv_ensure:
                if (sendTime != null && fromPgcId != null) {
                    ensureRequest();
                } else {
                    requstAuthentication();
                }
                break;
        }
    }
}
