package com.lcworld.haiwainet.ui.mine.activity;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.application.SoftApplication;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.ui.main.audio.UiUtils;
import com.lcworld.haiwainet.ui.main.bean.AppUpdateResponse;
import com.lcworld.haiwainet.ui.main.model.TestModel;
import com.lcworld.haiwainet.ui.main.modelimpl.TestImpl;
import com.lcworld.haiwainet.ui.main.presenter.TestPresenter;
import com.lcworld.haiwainet.ui.main.view.TestView;
import com.lcworld.haiwainet.ui.mine.adapter.UpdateAppAdp;
import com.lcworld.haiwainet.ui.mine.view.HeightLimitRecyclerView;
import com.lcworld.haiwainet.ui.update.DownLoadAppService;
import com.lcworld.haiwainet.ui.utils.TransitIntent;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import rx.Subscriber;

/**
 * 关于海客
 */
public class AboutActivity extends BaseActivity<TestModel, TestView, TestPresenter> implements TestView {

    @BindView(R.id.img_back)
    ImageView imgBack;

    @BindView(R.id.tv_title)
    TextView tvTitle;
    @BindView(R.id.tv_current_version)
    TextView tvCurrentVersion;
    @BindView(R.id.tv_new_version)
    TextView tvNewVersion;
    @BindView(R.id.tv_protocol)
    TextView tvProtocol;
    @BindView(R.id.tv_privacy)
    TextView tvPrivacy;
    @BindView(R.id.bottom_container)
    FrameLayout bottomContainer;
    private TextView tv_update;
    private TextView tv_content;
    private ImageView iv_cncel;
    private TextView tv_update_google;
    private AppUpdateResponse.AppVersionCheckBean mResponseCheckBean;

    @Override
    public void onCreate() {
        setContentView(R.layout.act_about);
        ButterKnife.bind(this);
        StringUtil.setTypeFaceBold(tvTitle, this);
        showMusicControl();
    }

    @Override
    public TestPresenter createPresenter() {
        return new TestPresenter();
    }

    @Override
    public TestModel createModel() {
        return new TestImpl();
    }

    @Override
    public void initView() {
    }

    @Override
    public void dealLogicAfterInits() {
        checkVer();
        tvCurrentVersion.setText("当前版本 " + AppUtils.getAppVersionName(this));
    }

    @OnClick({R.id.img_back, R.id.tv_new_version, R.id.tv_protocol, R.id.tv_privacy})
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.img_back:
                finish();
                break;
            case R.id.tv_new_version:
                if (mResponseCheckBean != null) {
                    showUpdateDialog(AboutActivity.this, mResponseCheckBean);
                }
                break;
            case R.id.tv_protocol:
                Bundle bundle = new Bundle();
                bundle.putString("protocol", "protocol");
                TransitIntent.intentProtocolActivity(bundle);
                break;
            case R.id.tv_privacy:
                Bundle bun = new Bundle();
                bun.putString("privacy", "privacy");
                TransitIntent.intentProtocolActivity(bun);
                break;
        }
    }

    private void checkVer() {
        RetrofitUtils.getBaseAppInstance().appUpdate().subscribe(new Subscriber<AppUpdateResponse>() {
            @Override
            public void onCompleted() {
            }

            @Override
            public void onError(Throwable e) {
                //数据库没有记录时回走这里，是正常的
                e.printStackTrace();
            }

            @Override
            public void onNext(AppUpdateResponse mResponse) {
                if (mResponse != null && mResponse.getData() != null) {
                    if (!mResponse.getData().isHaveUpdated()) {
                        mResponseCheckBean = mResponse.getData();
                        tvNewVersion.setVisibility(View.VISIBLE);
                    }
                }
            }
        });
    }

    private void showUpdateDialog(final Context context, final AppUpdateResponse.AppVersionCheckBean mResponse) {
        String umeng_channel = StringUtil.getChannelName(context);
        final Dialog dialog = new Dialog(this, R.style.dialog_update);
        LayoutInflater inflater = (LayoutInflater) getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View diaView = inflater.inflate(R.layout.dialog_update, null);
        tv_update = diaView.findViewById(R.id.tv_update);
//        tv_update_google = diaView.findViewById(R.id.tv_update_google);
        iv_cncel = diaView.findViewById(R.id.iv_cancel);
        HeightLimitRecyclerView rv_content = diaView.findViewById(R.id.rv_content);
        rv_content.setLayoutManager(new LinearLayoutManager(this));
        UpdateAppAdp updateAppAdp = new UpdateAppAdp(this, mResponse.getChangeLogList());
        rv_content.setAdapter(updateAppAdp);
        dialog.setContentView(diaView);
        dialog.setCanceledOnTouchOutside(false);// 设置点击屏幕Dialog不消失
        dialog.setCancelable(false);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.TOP);
        int matchParent = ViewGroup.LayoutParams.MATCH_PARENT;//父布局的宽度
        Window dialogWindow = dialog.getWindow();
        dialogWindow.setGravity(Gravity.CENTER);
        WindowManager.LayoutParams lp = dialogWindow.getAttributes();
        lp.width = matchParent;
        lp.height = matchParent;
        lp.x = matchParent;
        lp.y = -UiUtils.dpToPx(this, 12);  //设置出现的高度，距离顶部
        window.setAttributes(lp);
        window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        dialog.show();
//        tv_content = diaView.findViewById(R.id.tv_content);
//        if (umeng_channel != null && umeng_channel.contains("Google")) {
//            tv_update_google.setVisibility(View.VISIBLE);
//            tv_update.setVisibility(View.GONE);
//        } else {
//            tv_update_google.setVisibility(View.GONE);
//            tv_update.setVisibility(View.VISIBLE);
//        }
//        tv_content.setText(Html.fromHtml(mResponse.getChangeLog()));
        tv_update.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPrefHelper.getInstance(AboutActivity.this).saveNotificationOpen(false);
                String umeng_channel = StringUtil.getChannelName(context);
                if (umeng_channel != null && umeng_channel.contains("Google")) {
                    Intent intent = new Intent();
                    intent.setAction(Intent.ACTION_VIEW);
                    intent.setData(Uri.parse("https://play.google.com/store/apps/details?id=com.lcworld.haiwainet"));
                    startActivity(intent);
                } else {
//                    兼容8.0
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                        boolean hasInstallPermission = AboutActivity.this.getPackageManager().canRequestPackageInstalls();
                        if (!hasInstallPermission) {
                            startInstallPermissionSettingActivity();
                            return;
                        }
                    }
                    DownLoadAppService.startDownLoadAppService(AboutActivity.this, "haike.apk", mResponse.getAppUrl());
                    tv_update.setText("下载中...");
                    tvNewVersion.setVisibility(View.GONE);
                }
            }
        });
        iv_cncel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
                if (mResponse.isForceUpgrade()) {
                    String umeng_channel = StringUtil.getChannelName(context);
                    if (umeng_channel != null && umeng_channel.contains("Google")) {
                    } else {
                        if (!SoftApplication.SURROUND_DEBUG) {
                            finish();
                        }
                    }
                }
            }
        });
    }

    /**
     * 跳转到设置-允许安装未知来源-页面
     */
    @RequiresApi(api = Build.VERSION_CODES.O)
    private void startInstallPermissionSettingActivity() {
        //注意这个是8.0新API
        Intent intent = new Intent(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
    }
}
