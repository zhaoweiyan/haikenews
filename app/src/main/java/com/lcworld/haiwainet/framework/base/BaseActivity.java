package com.lcworld.haiwainet.framework.base;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.PixelFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.ActionBar;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Observer;

import com.gyf.immersionbar.ImmersionBar;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.application.SoftApplication;
import com.lcworld.haiwainet.framework.livedata.BaseViewModel;
import com.lcworld.haiwainet.framework.livedata.ItemViewModel;
import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.framework.widget.dialog.CustomerDialog;
import com.lcworld.haiwainet.ui.login.activity.LoginRegisterActivity;
import com.lcworld.haiwainet.ui.login.activity.PasswordLoginActivity;
import com.lcworld.haiwainet.ui.main.activity.PublishActivity;
import com.lcworld.haiwainet.ui.main.activity.PublishVideoActivity;
import com.lcworld.haiwainet.ui.main.audio.PlayControlsFragment;
import com.lcworld.haiwainet.ui.utils.Utils;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.umeng.analytics.MobclickAgent;

import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

import butterknife.ButterKnife;
import mvp.cn.common.MvpView;
import mvp.cn.rx.MvpModel;
import mvp.cn.rx.MvpRxActivity;
import mvp.cn.rx.MvpRxPresenter;

public abstract class BaseActivity<M extends MvpModel, V extends MvpView, P extends MvpRxPresenter<M, V>>
        extends MvpRxActivity<M, V, P> implements Observer<List<BaseSearchBean>> {

    protected SoftApplication softApplication;
    private CustomerDialog progressDialog;
    public int barColor = R.color.sysbar_base;
    public ImmersionBar mImmersionBar;
    public Bundle savedInstanceState;
    private FragmentTransaction ft;
    public PlayControlsFragment mPlayFragment;
    protected boolean isFinishActivity;
    /********************夜间模式********************/
    private WindowManager mWindowManager = null;
    private View mNightView = null;
    private WindowManager.LayoutParams mNightViewParam;
    private boolean mIsAddedView;
    public SharedPrefHelper mPreference;
    /**
     * 夜间模式覆盖view 是否可用
     * true:可用 false:不可用
     */
    private boolean nightModeEnable = true;
    public static boolean isExit = false;
    protected ItemViewModel viewModel;

    /********************夜间模式********************/
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.savedInstanceState = savedInstanceState;
        mPreference = SharedPrefHelper.getInstance(this);
        onCreate();
        getPushMessage();
        updateLivaData();

        ButterKnife.bind(this);
        int readMode = mPreference.getDayNightMode();
        //是否是夜间模式
        if (readMode == 1&&Utils.isIsDayNight()) {
            changeToNight();
        }
        
        softApplication = (SoftApplication) getApplicationContext();
        softApplication.addActivity(this);
        if (isFinishActivity) {
            finish();
            return;
        }
        mImmersionBar = ImmersionBar.with(this);
        if (!(this instanceof PublishActivity)) {
            setStatusBar(barColor);
        }
        initView();
        ActionBar bar = getSupportActionBar();
        if (bar != null) {
            bar.hide();
        }

        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            getWindow().setNavigationBarColor(Color.parseColor("#FFFFFF"));
        }
        dealLogicAfterInits();
        /**
         * 全局灰度模式
         * setSaturation  //0 正常 1飘红  2置灰    但其实用不到1，因为彩色的话，直接注释这整段代码即可
         */
        if( SoftApplication.THEME_STYLE ==2){
            Paint paint = new Paint();
            ColorMatrix matrix = new ColorMatrix();
            matrix.setSaturation(0);
            paint.setColorFilter(new ColorMatrixColorFilter(matrix));
            getWindow().getDecorView().setLayerType(View.LAYER_TYPE_HARDWARE, paint);
        }

    }


    /**
     * 把状态栏设成透明
     */
    protected void setStatusBarTransparent() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            View decorView = getWindow().getDecorView();
            decorView.setOnApplyWindowInsetsListener((v, insets) -> {
                WindowInsets defaultInsets = v.onApplyWindowInsets(insets);
                return defaultInsets.replaceSystemWindowInsets(
                        defaultInsets.getSystemWindowInsetLeft(),
                        0,
                        defaultInsets.getSystemWindowInsetRight(),
                        defaultInsets.getSystemWindowInsetBottom());
            });
            ViewCompat.requestApplyInsets(decorView);
            getWindow().setStatusBarColor(ContextCompat.getColor(this, android.R.color.transparent));
        }
    }
    private void getPushMessage() {
        // 检查是否通过通知跳转过来的
        if (getIntent() != null && getIntent().getAction() != null && getIntent().getAction().equals("OPEN_FROM_NOTIFICATION")) {
            String messageId = getIntent().getStringExtra("messageId");
            RetrofitUtils.getBaseAppInstance().clickJPushMessage(this,StringUtil.setStrText(messageId)).subscribe(new RxSubscriberCallBack<BaseResponse>(null) {

                @Override
                public void onFailed(String message) {

                }

                @Override
                public void onSuccess(BaseResponse baseResponse) {
                    /**
                     * 不需要把跳转操作放这里，不管统计是否成功，都得让跳转
                     */
                }
            });
        }
    }

    public abstract void onCreate();


    /**
     * 初始化
     */
    public abstract void initView();

    /**
     * 在初始化之后处理的逻辑
     */
    public abstract void dealLogicAfterInits();

    public void setStatusBar(int color) {
        mImmersionBar.fitsSystemWindows(true)
                .statusBarColor(color)
                .statusBarDarkFont(true)
                .navigationBarColorInt(Color.parseColor("#F2F2F2"))
                .init();
    }

    /**
     * 短时间显示Toast
     *
     * @param info 显示的内容
     */
    public void showToast(String info) {
        Toast.makeText(this, info, Toast.LENGTH_SHORT).show();
    }

    /**
     * 长时间显示Toast
     *
     * @param info 显示的内容
     */
    public void showToastLong(String info) {
        Toast.makeText(this, info, Toast.LENGTH_LONG).show();
    }


    private void updateLivaData() {
        viewModel= BaseViewModel.getViewModel(getViewModelStore());
        viewModel.getListLiveData().observe(this,this);
    }
    @Override
    protected void onResume() {
        super.onResume();
        MobclickAgent.onResume(this);//统计时长
        if (mPlayFragment != null) {
            mPlayFragment.setShowPlayControl();
        }
    }

    @Override
    protected void onPause() {
        //overridePendingTransition(0,0);
        super.onPause();
        MobclickAgent.onPause(this);
        SoftApplication.object = this;

    }
    @Override
    protected void onDestroy() {
        dialogDismiss();
        super.onDestroy();
//        SoftApplication.unDestroyActivityList.remove(this);
        softApplication.removeActivity(this);
    }

    /**
     * 显示正在加载的进度条
     */
    public void showProgressDialog() {
        if (progressDialog != null && progressDialog.isShowing()) {
            progressDialog.dismiss();
            progressDialog = null;
        }
        progressDialog = new CustomerDialog(BaseActivity.this, R.style.dialog_style);
        progressDialog.setMessage("加载中...");
        try {
            progressDialog.show();
        } catch (WindowManager.BadTokenException exception) {
            exception.printStackTrace();
        }
    }

    public void showProgressDialog(String msg) {
        if (progressDialog != null && progressDialog.isShowing()) {
            progressDialog.dismiss();
            progressDialog = null;
        }
        progressDialog = new CustomerDialog(BaseActivity.this, R.style.dialog_style);
        progressDialog.setMessage(msg);
        try {
            progressDialog.show();
        } catch (WindowManager.BadTokenException exception) {
            exception.printStackTrace();
        }
    }

    /**
     * 隐藏正在加载的进度条
     */
    public void dismissProgressDialog() {
        if (null != progressDialog && progressDialog.isShowing() == true) {
            progressDialog.dismiss();
            progressDialog = null;
        }
    }

    @Override
    public boolean nbtstat() {
        boolean bln = AppUtils.hasNetwork(this);
        if (!bln) {
            showToast("请检查网络");
        }
        return bln;
    }

    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        if (newConfig.orientation == Configuration.ORIENTATION_PORTRAIT) {
            //竖屏
            if (Build.VERSION.SDK_INT >= 19) {
                getWindow().addFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
            }
        }
    }

    public void showMusicControl() {
        ft = getSupportFragmentManager().beginTransaction();
        int bottom_container = getAddPlayView();
        // 启动服务
        showControl(true, bottom_container);
    }

//    public void showBottomMusicControl() {
//        ft = getSupportFragmentManager().beginTransaction();
//        int bottom_container = getAddPlayView();
//        // 启动服务
//        boolean isShowPlayControl = SharedPrefHelper.getInstance(this).getIsShowPlayControl();
//        showControl(isShowPlayControl, bottom_container, true);
//    }

    protected int getAddPlayView() {
        return R.id.bottom_container;
    }

    protected void showControl(boolean show, int idView) {
        if (idView != 0 && null != ft) {
            if (show) {
                if (mPlayFragment == null) {
                    mPlayFragment = PlayControlsFragment.newInstance();
                }
                ft.add(idView, mPlayFragment)
                        .show(mPlayFragment)
                        .commitAllowingStateLoss();
            } else {
                if (mPlayFragment != null) {
                    ft.remove(mPlayFragment);
                    mPlayFragment = null;
                }
            }
        }
    }

    public void dialogDismiss() {
        if (mPlayFragment != null) {
            mPlayFragment.dialogDismiss();
        }
    }

    public void delayedDismiss() {
        if (mPlayFragment != null) {
            mPlayFragment.delayedDismiss();
        }
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent ev) {
        if (ev.getAction() == MotionEvent.ACTION_DOWN) {
            if (mPlayFragment != null) {
                mPlayFragment.packUp();
            }
            View v = getCurrentFocus();      //得到当前页面的焦点,ps:有输入框的页面焦点一般会被输入框占据
            //发布新鲜事-顶起软键盘点击控件失效，所以将点击空白处隐藏软键盘这个功能取消
            if (!(this instanceof PublishActivity) && !(this instanceof PublishVideoActivity)&& !(this instanceof PasswordLoginActivity)&& !(this instanceof LoginRegisterActivity) &&isShouldHideKeyboard(v, ev)) { //判断用户点击的是否是输入框以外的区域
                hideKeyboard(v.getWindowToken());   //收起键盘---隐藏软键盘
            }

        }
        return super.dispatchTouchEvent(ev);
    }

    private boolean isShouldHideKeyboard(View v, MotionEvent event) {
        if (v != null && (v instanceof EditText)) {  //判断得到的焦点控件是否包含EditText
            int[] l = {0, 0};
            v.getLocationInWindow(l);
            int left = l[0],    //得到输入框在屏幕中上下左右的位置
                    top = l[1],
                    bottom = top + v.getHeight(),
                    right = left + v.getWidth();
            if (event.getX() > left && event.getX() < right
                    && event.getY() > top && event.getY() < bottom) {
                // 点击位置如果是EditText的区域，忽略它，不收起键盘。
                return false;
            } else {
                return true;
            }
        }
        // 如果焦点不是EditText则忽略
        return false;
    }

    public void hideKeyboard(IBinder token) {
        if (token != null) {
            InputMethodManager im = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
            im.hideSoftInputFromWindow(token, InputMethodManager.HIDE_NOT_ALWAYS);
        }
    }

    /**
     * 禁止系统放大字体
     *
     * @return
     */
    @Override
    public Resources getResources() {
        Resources res = super.getResources();
        Configuration config = new Configuration();
        config.setToDefaults();
        res.updateConfiguration(config, res.getDisplayMetrics());
        return res;

    }

    /**
     * 设置夜间模式
     */
    public void changeToNight() {
        if (mIsAddedView == true)
            return;

        mNightViewParam = new WindowManager.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT,
                WindowManager.LayoutParams.TYPE_APPLICATION,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE | WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE
                | WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS|WindowManager.LayoutParams.FLAG_TRANSLUCENT_NAVIGATION
                |WindowManager.LayoutParams.TYPE_STATUS_BAR,
                PixelFormat.TRANSPARENT);
        mNightViewParam.y = 1;
        mWindowManager = getWindowManager();
        mNightView = new View(this);
        mNightView.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                if (keyCode == KeyEvent.KEYCODE_BACK && event.getAction() == KeyEvent.ACTION_UP) {
                    if (Utils.getIsMain()) {
                        exitBy2Click();
                    } else {
                        finish();
                    }
                    return true;
                }
                return false;
            }
        });
        mNightView.setBackgroundResource(R.color.day_night);
        mWindowManager.addView(mNightView, mNightViewParam);
        mIsAddedView = true;
    }

    /**
     * 设置白天模式
     */
    public void changeToDay() {

        if (mIsAddedView && mNightView != null) {
            mWindowManager.removeViewImmediate(mNightView);
            mWindowManager = null;
            mNightView = null;
            mIsAddedView = false;
        }
    }

    /**
     * 设置夜间模式 添加view是否可用
     * 必须在super.onCreate(savedInstanceState);之前调用
     */
    public void setChangeModeUnEnable() {
        nightModeEnable = false;
    }

    /**
     * 双击退出函数
     */
    public void exitBy2Click() {
        //如果当前全屏模式需要先退出全屏并拦截返回
        if (Constants.isfullscreen) {
            if (this.getResources().getConfiguration().orientation == Configuration.ORIENTATION_LANDSCAPE) {
                setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
                return;
            }
        }
        Timer tExit = null;
        if (isExit == false) {
            isExit = true; // 准备退出
            ToastUtil.showShort(getResources().getString(R.string.zdjtcyy));
            tExit = new Timer();
            tExit.schedule(new TimerTask() {
                @Override
                public void run() {
                    isExit = false; // 取消退出
                }
            }, 2000); // 如果2秒钟内没有按下返回键，则启动定时器取消掉刚才执行的任务
        } else {
            softApplication.finishAll();
//            System.exit(0);
        }
    }

    @Override
    public void onChanged(List<BaseSearchBean> baseSearchBeans) {

    }


}
