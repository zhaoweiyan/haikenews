package com.lcworld.haiwainet.ui.mine.activity;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationManagerCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.aliyun.svideo.base.widget.beauty.seekbar.IndicatorUtils;
import com.aliyun.svideo.editor.util.ActivitiesAdd;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.application.SoftApplication;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.manager.UIManager;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.BgThread;
import com.lcworld.haiwainet.framework.util.DataClearUtils;
import com.lcworld.haiwainet.framework.util.GlideCacheUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.framework.widget.ActionSheetDialog;
import com.lcworld.haiwainet.framework.widget.dialog.ContentDialog;
import com.lcworld.haiwainet.framework.widget.dialog.SelectDialog;
import com.lcworld.haiwainet.jpush.JpushUtil;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.huodong.widget.CommonDialog;
import com.lcworld.haiwainet.ui.login.activity.LoginRegisterActivity;
import com.lcworld.haiwainet.ui.main.audio.UiUtils;
import com.lcworld.haiwainet.ui.main.bean.AppUpdateResponse;
import com.lcworld.haiwainet.ui.main.model.TestModel;
import com.lcworld.haiwainet.ui.main.presenter.TestPresenter;
import com.lcworld.haiwainet.ui.main.view.TestView;
import com.lcworld.haiwainet.ui.mine.adapter.UpdateAppAdp;
import com.lcworld.haiwainet.ui.mine.view.HeightLimitRecyclerView;
import com.lcworld.haiwainet.ui.mine.view.PanelPopupWindow;
import com.lcworld.haiwainet.ui.update.DownLoadAppService;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.utils.Utils;
//import com.sensorsdata.analytics.android.sdk.SensorsDataAPI;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.Locale;

import butterknife.BindView;
import butterknife.ButterKnife;
import rx.Subscriber;


/**
 * 作者 Wang
 * 日期 2017/6/17.
 * 描述 系统设置
 */
public class SettingActivity extends BaseActivity<TestModel, TestView, TestPresenter> implements TestView, View.OnClickListener {

    @BindView(R.id.tv_protocol)
    TextView tvProtocol;
    @BindView(R.id.tv_privacy)
    TextView tvPrivacy;
    @BindView(R.id.tv_font_mode)
    TextView tvFontMode;
    @BindView(R.id.rl_font_size)
    RelativeLayout rlFontSize;
    @BindView(R.id.img_back)
    ImageView imgBack;
    @BindView(R.id.tv_title)
    TextView tvTitle;
    @BindView(R.id.img_update_point)
    ImageView imgUpdatePoint;
    @BindView(R.id.tv_update_version)
    TextView tvUpdateVersion;
    @BindView(R.id.rl_update)
    RelativeLayout rlUpdate;

    @BindView(R.id.tv_wifi)
    TextView tvWifi;
    @BindView(R.id.cb_wifi)
    CheckBox cbWifi;
    @BindView(R.id.tv_push)
    TextView tvPush;
    @BindView(R.id.tv_day_night)
    TextView tvDayNight;
    @BindView(R.id.cb_push)
    CheckBox cbPush;
    @BindView(R.id.cb_day_night)
    CheckBox cbDayNight;
    @BindView(R.id.tv_language_switch)
    TextView tvLanguageSwitch;
    @BindView(R.id.tv_language)
    TextView tvLanguage;

    @BindView(R.id.ll_language)
    LinearLayout llLanguage;
    @BindView(R.id.tv_clearCacheName)
    TextView tvClearCacheName;
    @BindView(R.id.tv_clearCache)
    TextView tvClearCache;

    @BindView(R.id.rl_clearCache)
    RelativeLayout rlClearCache;
    @BindView(R.id.tv_aboutUsName)
    TextView tvAboutUsName;
    @BindView(R.id.tv_aboutUs)
    TextView tvAboutUs;
    @BindView(R.id.rl_edit_user)
    RelativeLayout rl_edit_user;
    @BindView(R.id.lin_account)
    LinearLayout linAccount;
    @BindView(R.id.rl_account_secuerity)
    RelativeLayout rl_account_secuerity;

    @BindView(R.id.rl_aboutUs)
    RelativeLayout rlAboutUs;
    @BindView(R.id.tv_exit)
    TextView tvExit;
    @BindView(R.id.tv_withdraw)
    TextView tvWithdraw;
    @BindView(R.id.ll_all)
    LinearLayout llAll;
    @BindView(R.id.rl_wifi)
    RelativeLayout rlWifi;
    @BindView(R.id.rl_push)
    RelativeLayout rlPush;
    @BindView(R.id.cb_close_recommend)
    TextView cbCloseRecommend;
    @BindView(R.id.rl_language_switch)
    RelativeLayout rlLanguageSwitch;
    @BindView(R.id.rl_surround)
    RelativeLayout rlSurround;
    @BindView(R.id.view_edit_user)
    View viewEditUser;
    @BindView(R.id.view_account_secuerity)
    View viewAccountSecuerity;
    private PanelPopupWindow menuWindow;
    public SharedPrefHelper mPreference;
    private ActionSheetDialog languageDialog;
    private ContentDialog contentDialog;
    private static final int FONTSETTING = 1008;
    private TextView tv_update;
    private HeightLimitRecyclerView rv_content;
    private ImageView iv_cncel;
    private TextView tv_update_google;
    private AppUpdateResponse.AppVersionCheckBean mResponseCheckBean;
    private int itemHeight;

    @Override
    public void onCreate() {
        setContentView(R.layout.act_mime_setting);
        ButterKnife.bind(this);
        showMusicControl();
        EventBus.getDefault().register(this);
        itemHeight = IndicatorUtils.dp2px(this, 25);
        checkVer();
    }

    @Override
    public TestModel createModel() {
        return null;
    }

    @Override
    public TestPresenter createPresenter() {
        return new TestPresenter();
    }

    @Override
    public void initView() {
        initLisnter();
        initData();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (!JpushUtil.isNotificationEnabled(SettingActivity.this)) {
            if (cbPush != null) {
                cbPush.setChecked(false);
            }
        }
    }

    private void initLisnter() {
        llLanguage.setOnClickListener(this);
        rlClearCache.setOnClickListener(this);
        rl_edit_user.setOnClickListener(this);
        rl_account_secuerity.setOnClickListener(this);
        rlAboutUs.setOnClickListener(this);
        tvExit.setOnClickListener(this);
        rlFontSize.setOnClickListener(this);
        tvPrivacy.setOnClickListener(this);
        tvProtocol.setOnClickListener(this);
        imgBack.setOnClickListener(this);
        rlUpdate.setOnClickListener(this);
        rlSurround.setOnClickListener(this);
        tvWithdraw.setOnClickListener(this);
        cbCloseRecommend.setOnClickListener(this);
        if (UserData.getUserInfo() != null) {
            String mediaType = UserData.getUserInfo().getMediaType();
            if (!TextUtils.isEmpty(mediaType) && mediaType.equals("pgc")) {
                rl_edit_user.setVisibility(View.GONE);
                rl_account_secuerity.setVisibility(View.GONE);
                viewAccountSecuerity.setVisibility(View.GONE);
                viewEditUser.setVisibility(View.GONE);
            }
        }
        cbWifi.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    mPreference.saveWifiMode(Constants.MODE_WIFI_ON);
                } else {
                    mPreference.saveWifiMode(Constants.MODE_WIFI_OFF);
                }
            }
        });

        cbPush.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    if (!JpushUtil.isNotificationEnabled(SettingActivity.this)) {
                        gotoSet();
                    }
                    mPreference.savePushMode(Constants.MODE_PUSH_ON);
                } else {
                    mPreference.savePushMode(Constants.MODE_PUSH_OFF);
                }
            }
        });
        cbDayNight.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                Utils.setIsUpdateDayNight(true);
                if (isChecked) {
                    mPreference.saveDayNightMode(1);
                    changeToNight();
                } else {
                    mPreference.saveDayNightMode(0);
                    changeToDay();
                }
            }
        });

    }


    private void initData() {


        if (UserData.getNowToken() != null) {
            tvExit.setVisibility(View.VISIBLE);
        } else {
            tvExit.setVisibility(View.GONE);
        }
        mPreference = SharedPrefHelper.getInstance(this);


        setLanguage();

        if (UserData.getNowToken() != null) {
            linAccount.setVisibility(View.VISIBLE);
        } else {
            linAccount.setVisibility(View.GONE);
        }
        tvUpdateVersion.setText("V" + Utils.getVersionName(this));
        StringUtil.setTypeFaceBold(tvTitle, this);


        try {
            tvClearCache.setText(GlideCacheUtil.getInstance().getCacheSize(SettingActivity.this));
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (Constants.MODE_WIFI_ON.equals(SharedPrefHelper.getInstance(SoftApplication.softApplication).getWifiMode())) {
            cbWifi.setChecked(true);
        } else {
            cbWifi.setChecked(false);
        }


        if (Constants.MODE_PUSH_ON.equals(SharedPrefHelper.getInstance(SoftApplication.softApplication).getPushMode())) {
            if (JpushUtil.isNotificationEnabled(this)) {
                cbPush.setChecked(true);
            } else {
                cbPush.setChecked(false);
            }
        } else {
            cbPush.setChecked(false);
        }
        if (mPreference.getDayNightMode() == 1) {
            cbDayNight.setChecked(true);
        } else {
            cbDayNight.setChecked(false);
        }

        cbCloseRecommend.setSelected(mPreference.getRecommendMode());

        if (SoftApplication.SURROUND_DEBUG) {
            rlSurround.setVisibility(View.VISIBLE);
        } else {
            rlSurround.setVisibility(View.GONE);
        }
        if (!TextUtils.isEmpty(SharedPrefHelper.getInstance(this).getFontMode())) {
            if (SharedPrefHelper.getInstance(this).getFontMode().equals(Constants.MODE_FONT_LARGE)) {
                tvFontMode.setText("大");
            } else if (SharedPrefHelper.getInstance(this).getFontMode().equals(
                    Constants.MODE_FONT_MIDDLE)) {
                tvFontMode.setText("标准");
            } else if (SharedPrefHelper.getInstance(this).getFontMode().equals(
                    Constants.MODE_FONT_SMALL)) {
                tvFontMode.setText("小");
            } else if (SharedPrefHelper.getInstance(this).getFontMode().equals(
                    Constants.MODE_FONT_LARGEST)) {
                tvFontMode.setText("超大");
            }
        } else {
            tvFontMode.setText("标准");
        }
    }


    @Override
    public void dealLogicAfterInits() {
    }

    public void setLanguage() {
        if (Constants.MODE_LANGUAGE_EN.equals(mPreference.getLanguageMode())) {
            tvLanguage.setText("English");
        } else if (Constants.MODE_LANGUAGE_CH.equals(mPreference.getLanguageMode())) {
            tvLanguage.setText("简体中文");
        } else if (Constants.MODE_LANGUAGE_TW.equals(mPreference.getLanguageMode())) {
            tvLanguage.setText("繁體中文");
        } else {
            tvLanguage.setText("简体中文");
        }

    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.img_back:
                finish();
                break;
            case R.id.rl_font_size:
                TransitIntent.intentFontSeetingActivity(this, FONTSETTING);
                break;
            case R.id.rl_clearCache:
                new CommonDialog.Builder(this)
                        .setTitle(getResources().getString(R.string.confirm_clear))
                        .setLeftBtnText("取消")
                        .setRightBtnText("确定")
                        .setPositiveClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                doClearCache();
                            }
                        })
                        .builder().show();
                break;
            case R.id.cb_close_recommend:
                if (!cbCloseRecommend.isSelected()) {
                    cbCloseRecommend.setSelected(true);
                    mPreference.saveRecommendMode(true);
                } else {
                    new CommonDialog.Builder(this)
                            .setTitle("关闭后将无法看到个性化推荐内容")
                            .setLeftBtnText("取消")
                            .setRightBtnText("确定")
                            .setPositiveClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    cbCloseRecommend.setSelected(false);
                                    mPreference.saveRecommendMode(false);
                                }
                            })
                            .builder().show();
                }

                break;
            case R.id.ll_language:
                if (languageDialog == null) {
                    languageDialog = new ActionSheetDialog(SettingActivity.this).builder().setCancelable(false)
                            .setCanceledOnTouchOutside(false)
                            .setTitle(getString(R.string.language_switch))
                            .addSheetItem(getString(R.string.language_s), ActionSheetDialog.SheetItemColor.Blue, new ActionSheetDialog.OnSheetItemClickListener() {

                                @Override
                                public void onClick(int which) {
                                    boolean needChange = false;
                                    if (TextUtils.isEmpty(mPreference.getLanguageMode())) {
                                        needChange = true;
                                    } else {
                                        if (mPreference.getLanguageMode().equals(Constants.MODE_LANGUAGE_CH)) {
                                            needChange = false;
                                        } else {
                                            needChange = true;
                                        }
                                    }
                                    if (needChange) {
                                        Configuration config = getResources().getConfiguration();
                                        config.locale = Locale.SIMPLIFIED_CHINESE;
                                        mPreference.saveLanguageMode(Constants.MODE_LANGUAGE_CH);
                                        getResources().updateConfiguration(config, getResources().getDisplayMetrics());
                                        changeLanguage();
                                        setLanguage();
                                        EventBus.getDefault().post(new MessageEvent(MessageEvent.LANGUAGE_SWITH));
                                    }
                                }
                            })
                            .addSheetItem(getString(R.string.language_t), ActionSheetDialog.SheetItemColor.Blue, new ActionSheetDialog.OnSheetItemClickListener() {

                                @Override
                                public void onClick(int which) {
                                    boolean needChange = false;
                                    if (TextUtils.isEmpty(mPreference.getLanguageMode())) {
                                        needChange = true;
                                    } else {
                                        if (mPreference.getLanguageMode().equals(Constants.MODE_LANGUAGE_TW)) {
                                            needChange = false;
                                        } else {
                                            needChange = true;
                                        }
                                    }
                                    if (needChange) {
                                        Configuration config = getResources().getConfiguration();
                                        config.locale = Locale.TRADITIONAL_CHINESE;
                                        mPreference.saveLanguageMode(Constants.MODE_LANGUAGE_TW);
                                        getResources().updateConfiguration(config, getResources().getDisplayMetrics());
                                        changeLanguage();
                                        setLanguage();
                                        EventBus.getDefault().post(new MessageEvent(MessageEvent.LANGUAGE_SWITH));
                                    }
                                }
                            })
                            .addSheetItem(getString(R.string.language_e), ActionSheetDialog.SheetItemColor.Blue, new ActionSheetDialog.OnSheetItemClickListener() {

                                @Override
                                public void onClick(int which) {

                                    boolean needChange = false;
                                    if (TextUtils.isEmpty(mPreference.getLanguageMode())) {
                                        needChange = true;
                                    } else {
                                        if (mPreference.getLanguageMode().equals(Constants.MODE_LANGUAGE_EN)) {
                                            needChange = false;
                                        } else {
                                            needChange = true;
                                        }
                                    }
                                    if (needChange) {
                                        Configuration config = getResources().getConfiguration();
                                        config.locale = Locale.ENGLISH;
                                        mPreference.saveLanguageMode(Constants.MODE_LANGUAGE_EN);
                                        getResources().updateConfiguration(config, getResources().getDisplayMetrics());
                                        changeLanguage();
                                        setLanguage();
                                        EventBus.getDefault().post(new MessageEvent(MessageEvent.LANGUAGE_SWITH));
                                    }

                                }
                            });
                }
                if (languageDialog != null) {
                    languageDialog.show();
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
            case R.id.rl_edit_user:
                if (UserData.getNowToken() != null) {
                    UIManager.turnToAct(this, MyInfoActivity.class);
                } else {
                    TransitIntent.intentLoginActivity(this, null);
                }
                break;
            case R.id.rl_account_secuerity:
                if (UserData.getNowToken() != null) {
                    UIManager.turnToAct(this, AccountSetActivity.class);
                    ActivitiesAdd.addActivity(this);
                } else {
                    TransitIntent.intentLoginActivity(this, null);
                }
                break;
            case R.id.rl_aboutUs:
                UIManager.turnToAct(this, AboutActivity.class);
                break;
            case R.id.rl_update:
                if (mResponseCheckBean != null) {
                    showUpdateDialog(SettingActivity.this, mResponseCheckBean);
                } else {
                    ToastUtil.showShort("当前已是最新版本");
                }
                break;
            case R.id.tv_exit:
                logout();
                break;
            case R.id.tv_withdraw:
                showWithDrawFragment();
                break;
            case R.id.rl_surround:
                final AlertDialog.Builder builder = new AlertDialog.Builder(this);
                View view = LayoutInflater.from(this).inflate(R.layout.dialog_surround, null);
                TextView tvCurrentSurround = view.findViewById(R.id.tv_current_surround);
                tvCurrentSurround.setText("当前环境：" + SharedPrefHelper.getInstance(this).getBaseUrl());
                final EditText etNewSurround = view.findViewById(R.id.et_new_surround);
                Button btnSave = view.findViewById(R.id.btn_save);
                Button btnProduceSurround = view.findViewById(R.id.btn_product_surround);
                Button btnSurround1 = view.findViewById(R.id.btn_surround1);
                Button btnSurround2 = view.findViewById(R.id.btn_surround2);
                final AlertDialog dialog = builder.setView(view).create();
                dialog.show();
                btnProduceSurround.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        SharedPrefHelper.getInstance(SettingActivity.this).saveBaseUrl("http://haikenews.haiwainet.cn/");
                        dialog.dismiss();
                    }
                });
                btnSurround1.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        SharedPrefHelper.getInstance(SettingActivity.this).saveBaseUrl("http://dev.api.haiwainet.com.cn:9000/");
                        dialog.dismiss();
                    }
                });
                btnSurround2.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        SharedPrefHelper.getInstance(SettingActivity.this).saveBaseUrl("http://haike.test.haiwainet.cn/");
                        dialog.dismiss();
                    }
                });
                btnSave.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        String newSurround = etNewSurround.getText().toString().trim();
                        if (!TextUtils.isEmpty(newSurround)) {
                            SharedPrefHelper.getInstance(SettingActivity.this).saveBaseUrl(newSurround);
                            dialog.dismiss();
                        } else {
                            ToastUtil.showShort("环境不能为空");
                        }
                    }
                });
                break;
            default:
                break;
        }
    }

    private void showWithDrawFragment() {
        SelectDialog.newInstance(this, "注销账号提示", "知道了", true).show(getSupportFragmentManager(), "WithDraw");
    }


    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessage(MessageEvent event) {
        if (event != null) {
            if (event.getCode() == MessageEvent.CLEAR_CACHE) {
                try {
                    dismissProgressDialog();
                    String size = DataClearUtils.getAllCacheSize(SettingActivity.this);
                    tvClearCache.setText(GlideCacheUtil.getInstance().getCacheSize(SettingActivity.this));
                } catch (Exception e) {

                }
            }
        }
    }

    /**
     * @author WangNengjie
     * @Description 清除缓存
     */
    private void doClearCache() {
        showProgressDialog();
        new BgThread() {
            @Override
            public void doTask() {
                GlideCacheUtil.getInstance().clearImageAllCache(SettingActivity.this);
                EventBus.getDefault().post(new MessageEvent(MessageEvent.CLEAR_CACHE));
            }
        }.start();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (contentDialog != null) {
            contentDialog.dismiss();
            contentDialog = null;
        }
        EventBus.getDefault().unregister(this);
    }

    public void logout() {
        new CommonDialog.Builder(this)
                .setTitle(getResources().getString(R.string.confirm_exit))
                .setLeftBtnText("取消")
                .setRightBtnText("确定")
                .setPositiveClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        //将保存的用户id置空
//                        SensorsDataAPI.sharedInstance().logout();
//                UserData.setUgcLoginInfo(null);
                        UserData.setUserInfo(null);
                        UserData.setUgcToken(null);
                        UserData.setNowToken(null);
                        UserData.setPgcTokenList(null);
                        //退出登录后刷新附近的人
                        EventBus.getDefault().post(new MessageEvent(MessageEvent.LOGIN_LOGOUT));

                        TransitIntent.intentMainActivity(Constants.JUMP_ROOT_HOME, Constants.JUMP_HOME_RECOMMEND, null);
                        finish();
                    }
                })
                .builder().show();
    }

    /**
     * 弹出框的切换语言点击事件
     */
    private class CoverOnClick implements View.OnClickListener {

        public void onClick(View v) {
            menuWindow.dismiss();
            Configuration config = getResources().getConfiguration();
            switch (v.getId()) {
                case R.id.ll_e:
                    config.locale = Locale.ENGLISH;
                    mPreference.saveLanguageMode(Constants.MODE_LANGUAGE_EN);
                    break;
                case R.id.ll_t:
                    config.locale = Locale.TRADITIONAL_CHINESE;
                    mPreference.saveLanguageMode(Constants.MODE_LANGUAGE_TW);
                    break;
                case R.id.ll_s:
                    config.locale = Locale.SIMPLIFIED_CHINESE;
                    mPreference.saveLanguageMode(Constants.MODE_LANGUAGE_CH);
                    break;
            }
            getResources().updateConfiguration(config, getResources().getDisplayMetrics());
            changeLanguage();
            setLanguage();
            EventBus.getDefault().post(new MessageEvent(MessageEvent.LANGUAGE_SWITH));
        }
    }

    public void changeLanguage() {
        tvWifi.setText(R.string.Only_under_the_WIFI_display_images);
        tvPush.setText(R.string.news_push);
        /*        tvNightMode.setText(R.string.night_mode);*/
        tvLanguageSwitch.setText(R.string.language_switch);
        tvClearCacheName.setText(R.string.clear_cache);
        tvAboutUsName.setText(R.string.about_haike);
        tvExit.setText(R.string.exit);
    }

    /**
     * 改变当前app内的主题
     */
  /*  public void changeTheme() {
        if (Constants.MODE_NIGHT.equals(mPreference.getNightMode())) {
            setTheme(R.style.ThemeNight);
            EventBus.getDefault().post(new MessageEvent(MessageEvent.NIGHT_SWITH, Constants.MODE_NIGHT));
            AppUtils.setBackgroudDark(this, true);
            setNightModeTheme(0);
        } else {
            setTheme(R.style.ThemeDay);
            AppUtils.setBackgroudDark(this, false);
            EventBus.getDefault().post(new MessageEvent(MessageEvent.NIGHT_SWITH, Constants.MODE_DAY));
            setNightModeTheme(1);
        }
    }
*/

    /**
     * 设置夜间属性
     */
    public void setNightModeTheme(int mode) {
        // 0:夜间模式；1:日间模式
        if (mode == 0) {
            llAll.setBackgroundColor(getResources().getColor(R.color.night_page_base));
            rlWifi.setBackgroundColor(getResources().getColor(R.color.night_bg_content));
            rlPush.setBackgroundColor(getResources().getColor(R.color.night_bg_content));
            /* rlNightMode.setBackgroundColor(getResources().getColor(R.color.night_bg_content));*/
            rlLanguageSwitch.setBackgroundColor(getResources().getColor(R.color.night_bg_content));
            rlClearCache.setBackgroundColor(getResources().getColor(R.color.night_bg_content));
            rlAboutUs.setBackgroundColor(getResources().getColor(R.color.night_bg_content));
        } else {
            llAll.setBackgroundColor(getResources().getColor(R.color.day_page_base));
            rlWifi.setBackgroundColor(getResources().getColor(R.color.day_bg_content));
            rlPush.setBackgroundColor(getResources().getColor(R.color.day_bg_content));
            /*  rlNightMode.setBackgroundColor(getResources().getColor(R.color.day_bg_content));*/
            rlLanguageSwitch.setBackgroundColor(getResources().getColor(R.color.day_bg_content));
            rlClearCache.setBackgroundColor(getResources().getColor(R.color.day_bg_content));
            rlAboutUs.setBackgroundColor(getResources().getColor(R.color.day_bg_content));
        }

    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        //此处可以根据两个Code进行判断，本页面和结果页面跳过来的值
        if (requestCode == FONTSETTING && resultCode == Activity.RESULT_OK) {
            if (data != null) {
                String font_mode = data.getStringExtra("font_mode");
                tvFontMode.setText(font_mode);
            }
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
                        imgUpdatePoint.setVisibility(View.VISIBLE);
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
        rv_content = diaView.findViewById(R.id.rv_content);
        dialog.setContentView(diaView);
        dialog.setCanceledOnTouchOutside(false);// 设置点击屏幕Dialog不消失
        dialog.setCancelable(false);
        dialog.show();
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
        rv_content.setLayoutManager(new LinearLayoutManager(this));
//        if (umeng_channel != null && umeng_channel.contains("Google")) {
////            tv_update_google.setVisibility(View.VISIBLE);
//            tv_update.setVisibility(View.GONE);
//        } else {
////            tv_update_google.setVisibility(View.GONE);
//            tv_update.setVisibility(View.VISIBLE);
//        }
        UpdateAppAdp updateAppAdp = new UpdateAppAdp(this, mResponse.getChangeLogList());
        rv_content.setAdapter(updateAppAdp);
        tv_update.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPrefHelper.getInstance(SettingActivity.this).saveNotificationOpen(false);
                String umeng_channel = StringUtil.getChannelName(context);
                if (umeng_channel != null && umeng_channel.contains("Google")) {
                    Intent intent = new Intent();
                    intent.setAction(Intent.ACTION_VIEW);
                    intent.setData(Uri.parse("https://play.google.com/store/apps/details?id=com.lcworld.haiwainet"));
                    startActivity(intent);
                } else {
                    //兼容8.0
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                        boolean hasInstallPermission = SettingActivity.this.getPackageManager().canRequestPackageInstalls();
                        if (!hasInstallPermission) {
                            startInstallPermissionSettingActivity();
                            return;
                        }
                    }
                    DownLoadAppService.startDownLoadAppService(SettingActivity.this, "haike.apk", mResponse.getAppUrl());
                    tv_update.setText("下载中...");
                    imgUpdatePoint.setVisibility(View.GONE);
                    rlUpdate.setEnabled(false);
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

    private void gotoSet() {
        Intent intent = new Intent();
        if (Build.VERSION.SDK_INT >= 26) {
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("android.provider.extra.APP_PACKAGE", getPackageName());
        } else if (Build.VERSION.SDK_INT >= 21) {
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("app_package", getPackageName());
            intent.putExtra("app_uid", getApplicationInfo().uid);
        } else {
            // 其他
            intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts("package", getPackageName(), null));
        }
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
    }
}
