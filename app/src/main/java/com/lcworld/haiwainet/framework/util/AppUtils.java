package com.lcworld.haiwainet.framework.util;

import static android.content.Context.ACTIVITY_SERVICE;

import android.Manifest;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Point;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;

import com.lcworld.haiwainet.contant.Constants;

import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;

/**
 * 作者 Wang
 * 日期 2017/11/1.
 * 描述
 */

public class AppUtils {
    // 两次点击按钮之间的点击间隔不能少于800毫秒
    private static final int MIN_CLICK_DELAY_TIME = 300;
    private static long lastClickTime;

    public static String getAppName(Context context) {
        try {
            PackageManager packageManager = context.getPackageManager();
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 0);
            return (String) packageManager.getApplicationLabel(applicationInfo);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "";
        }
    }
    /**
     * 得到系统的版本号
     */
    public String getOSVersion() {
        return android.os.Build.VERSION.RELEASE;
    }

    private String getAppName(Context context, int pID) {
        String processName = null;
        ActivityManager am = (ActivityManager) context.getSystemService(ACTIVITY_SERVICE);
        //获取软件安装列表信息,获得当前正在运行的所有应用程序的进程
        List l = am.getRunningAppProcesses();
        Iterator i = l.iterator();
        PackageManager pm = context.getPackageManager();
        while (i.hasNext()) {
            ActivityManager.RunningAppProcessInfo info = (ActivityManager.RunningAppProcessInfo) (i.next());
            try {
                if (info.pid == pID) {
                    processName = info.processName;
                    return processName;
                }
            } catch (Exception e) {
                // Log.d("Process", "Error>> :"+ e.toString());
            }
        }
        return processName;
    }


    /**
     * 得到应用的版本号
     */
    public static int getAppVersionCode(Context context) {
        PackageManager packageManager = context.getPackageManager();
        // getPackageName()是你当前类的包名，0代表是获取版本信息
        PackageInfo packInfo;
        int versionCode = 0;
        try {
            packInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
            versionCode = packInfo.versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        return versionCode;
    }

    /**
     * 得到应用的版本号
     *
     * @return
     */
    public static String getAppVersionName(Context context) {
        PackageManager packageManager = context.getPackageManager();
        // getPackageName()是你当前类的包名，0代表是获取版本信息
        PackageInfo packInfo;
        String versionCode = "";
        try {
            packInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
            versionCode = packInfo.versionName;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        return versionCode;
    }

    /**
     * 获取屏幕宽度
     */
    public static int getScreenWidth(Context context) {
        if(context==null) return 0;
        WindowManager vm = (WindowManager) context
                .getSystemService(context.WINDOW_SERVICE);
        int width = vm.getDefaultDisplay().getWidth();
        return width;
    }

    /**
     * 获取屏幕高度
     */
    public static int getScreenHeight(Context context) {
        WindowManager vm = (WindowManager) context
                .getSystemService(context.WINDOW_SERVICE);
        int height = vm.getDefaultDisplay().getHeight();
        return height;
    }


    /**
     * 隐藏软键盘
     */
    public static void hideKeyboard(Context context) {
        View view = ((Activity) context).getWindow().peekDecorView();
        if (view != null) {
            InputMethodManager inputmanger = (InputMethodManager) ((Activity) context)
                    .getSystemService(Context.INPUT_METHOD_SERVICE);
            inputmanger.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public static boolean isServiceRunning(Context context, String className) {

        boolean isRunning = false;
        ActivityManager activityManager =
                (ActivityManager) context.getSystemService(Context.ACTIVITY_SERVICE);
        List<ActivityManager.RunningServiceInfo> serviceList = activityManager
                .getRunningServices(Integer.MAX_VALUE);
        if (!(serviceList.size() > 0)) {
            return false;
        }
        for (int i = 0; i < serviceList.size(); i++) {
            if (serviceList.get(i).service.getClassName().equals(className) == true) {
                isRunning = true;
                break;
            }
        }
        return isRunning;

    }

    /**
     * 获取语言选项
     */
    public static Locale getLocaleLanguage(Context paramContext) {
        Locale curLocale = paramContext.getResources().getConfiguration().locale;
        if (curLocale != null) {
            return curLocale;
        } else {
            return null;
        }
    }

    /**
     * 获取语言选项
     */
    public static String getLocale(Context paramContext) {
        String locale = "";
        Locale curLocale = paramContext.getResources().getConfiguration().locale;
        locale = curLocale.getDefault().getLanguage();
        if (locale != null) {
            return locale;
        } else {
            return "";
        }

    }



    /**
     * 获取设备型号
     */
    public static String getUserAgent(Context context) {
        if (checkPermissions(context, Manifest.permission.READ_PHONE_STATE)) {
            return Build.MODEL;
        } else {
            return "";
        }
    }

    /**
     * 判断是否有网络
     */
    public static boolean hasNetwork(Context context) {
        if (checkPermissions(context, Manifest.permission.INTERNET)) {
            ConnectivityManager cManager = (ConnectivityManager) context
                    .getSystemService(Context.CONNECTIVITY_SERVICE);
            NetworkInfo info = cManager.getActiveNetworkInfo();
            if (info != null && info.isAvailable()) {
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    /**
     * 判断当前 网络类型 是否wifi连接
     */
    public static boolean isNetworkTypeWifi(Context context) {
        if (checkPermissions(context, Manifest.permission.INTERNET)) {
            ConnectivityManager cManager = (ConnectivityManager) context
                    .getSystemService(Context.CONNECTIVITY_SERVICE);
            NetworkInfo info = cManager.getActiveNetworkInfo();
            if (info != null && info.isAvailable()
                    && "WIFI".equals(info.getTypeName())) {
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    /**
     * 调节窗口的亮度
     */
    public static void setBackgroudDark(Context context, boolean isDark) {
        WindowManager.LayoutParams par = ((Activity) context).getWindow().getAttributes();
        if (isDark) {
            par.alpha = 0.5f;
        } else {
            par.alpha = 1f;
        }
        ((Activity) context).getWindow().addFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND);
        ((Activity) context).getWindow().setAttributes(par);
    }

    /**
     * 改变当前app内的主题
     */
    public static void changeTheme(Context context, String nightmode) {
        if (Constants.MODE_NIGHT.equals(nightmode)) {
            setBackgroudDark(context, true);
        } else {
            setBackgroudDark(context, false);
        }
    }

    /**
     * 检查是否存在虚拟按键栏
     */
    @TargetApi(Build.VERSION_CODES.ICE_CREAM_SANDWICH)
    public static boolean hasNavBar(Context context) {
        Resources res = context.getResources();
        int resourceId = res.getIdentifier("config_showNavigationBar", "bool", "android");
        if (resourceId != 0) {
            boolean hasNav = res.getBoolean(resourceId);
            // check override flag
            String sNavBarOverride = getNavBarOverride();
            if ("1".equals(sNavBarOverride)) {
                hasNav = false;
            } else if ("0".equals(sNavBarOverride)) {
                hasNav = true;
            }
            return hasNav;
        } else { // fallback
            return !ViewConfiguration.get(context).hasPermanentMenuKey();
        }
    }

    /**
     * 判断虚拟按键栏是否重写
     */
    private static String getNavBarOverride() {
        String sNavBarOverride = null;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
            try {
                Class c = Class.forName("android.os.SystemProperties");
                Method m = c.getDeclaredMethod("get", String.class);
                m.setAccessible(true);
                sNavBarOverride = (String) m.invoke(null, "qemu.hw.mainkeys");
            } catch (Throwable e) {
            }
        }
        return sNavBarOverride;
    }

    /**
     * 获取状态栏高度
     *
     * @param context
     * @return (单位 ： dp)
     */
    public static int getStatusBarHeight(Context context) {
        return ScreenUtil.getStatusBarHeight(context);
    }

    public static void setViewHeight(View view, int height) {
        LinearLayout.LayoutParams params_1 = (LinearLayout.LayoutParams) view.getLayoutParams();
        params_1.height = height;
        view.setLayoutParams(params_1);
    }

    /**
     * 判断是否具有权限
     */
    public static boolean checkPermissions(Context context, String permission) {
        PackageManager localPackageManager = context.getPackageManager();
        return localPackageManager.checkPermission(permission,
                context.getPackageName()) == PackageManager.PERMISSION_GRANTED;
    }

    public static final float PAPER_HW_SCALE = 1.43f;
    public static final int PAPER_PADDING = 10;

    /**
     * 获取报纸版面宽高
     */
    public static int[] getPaperMetrics(Activity context) {
        DisplayMetrics metric = new DisplayMetrics();
        context.getWindowManager().getDefaultDisplay().getMetrics(metric);
        int screenWidth = metric.widthPixels;
        int screenHeight = metric.heightPixels;

        //系统状态栏
        int statusBarHeight = AppUtils.getStatusBarHeight(context);
        //home标题栏
        int tabHeight = DensityUtils.dip2px(context, 45);
        //读报页面版面选择、时间选择、目录切换栏
        int titleHeight = DensityUtils.dip2px(context, 60);
        //底部导航栏
        int bottemHeight = DensityUtils.dip2px(context, 55);
        //上下的padding值
        int paddingHeight = DensityUtils.dip2px(context, 10);


        int imageWidth = screenWidth - DensityUtils.dip2px(context, PAPER_PADDING);
        int imageHeight = (int) (imageWidth * PAPER_HW_SCALE);
        // 适应手机宽度和高度
        if (imageHeight > screenHeight - statusBarHeight - tabHeight - paddingHeight - bottemHeight - titleHeight) {
            imageHeight = screenHeight - statusBarHeight - tabHeight - paddingHeight - bottemHeight - titleHeight;
            imageWidth = (int) (imageHeight / PAPER_HW_SCALE);
        }

        return new int[]{imageWidth, imageHeight};
    }

    /**
     * 获取报纸版面宽高
     */
    public static int[] getPaperListMetrics(Activity context) {
        DisplayMetrics metric = new DisplayMetrics();
        context.getWindowManager().getDefaultDisplay().getMetrics(metric);
        int screenWidth = metric.widthPixels;
        int screenHeight = metric.heightPixels;

        //系统状态栏
        int statusBarHeight = AppUtils.getStatusBarHeight(context);
        //读报页面版面选择、时间选择、目录切换栏
        int topHeight = DensityUtils.dip2px(context, 44) * 2;
        //padding
        int padHeight = DensityUtils.dip2px(context, 24) * 2;
        //底部距离
        int bottemHeight = DensityUtils.dip2px(context, 175);


        // 适应手机宽度和高度
        int imageHeight = screenHeight - statusBarHeight - bottemHeight - topHeight-padHeight;
        int imageWidth =screenWidth- DensityUtils.dip2px(context, 16)*4;//padding距离

        return new int[]{imageWidth, imageHeight};
    }

    public static String getStringRandom(int length) {

        String val = "";
        Random random = new Random();

        //参数length，表示生成几位随机数
        for (int i = 0; i < length; i++) {

            String charOrNum = random.nextInt(2) % 2 == 0 ? "char" : "num";
            //输出字母还是数字
            if ("char".equalsIgnoreCase(charOrNum)) {
                //输出是大写字母还是小写字母
                int temp = random.nextInt(2) % 2 == 0 ? 65 : 97;
                val += (char) (random.nextInt(26) + temp);
            } else if ("num".equalsIgnoreCase(charOrNum)) {
                val += String.valueOf(random.nextInt(10));
            }
        }
        return val;
    }

    //获取虚拟键高度
    public static int getVrtualBtnHeight(Context poCotext) {
        int location[] = getScreenWH(poCotext);
        int realHeiht = getDpi((Activity) poCotext);
        int virvalHeight = realHeiht - location[1];
        return virvalHeight;
    }

    //获取虚拟按键的高度  AppUtils.getNavigationBarHeight() 这个判断在三星S9手机上失效，部分手机虚拟导航条的切换会导致导航栏高度变换
    public static int getNavigationBarHeight(Context context) {
        int result = 0;
        if (hasNavBar(context)) {
            Resources res = context.getResources();
            int resourceId = res.getIdentifier("navigation_bar_height", "dimen", "android");
            if (resourceId > 0) {
                result = res.getDimensionPixelSize(resourceId);
            }
        }
        return result;
    }

    public static boolean isNavigationBarShow(Context context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
            Display display = ((Activity) context).getWindowManager().getDefaultDisplay();
            Point size = new Point();
            Point realSize = new Point();
            display.getSize(size);
            display.getRealSize(realSize);
            boolean result = realSize.y != size.y;
            return realSize.y != size.y;
        } else {
            boolean menu = ViewConfiguration.get((Activity) context).hasPermanentMenuKey();
            boolean back = KeyCharacterMap.deviceHasKey(KeyEvent.KEYCODE_BACK);
            if (menu || back) {
                return false;
            } else {
                return true;
            }
        }
    }

    public static int[] getScreenWH(Context poCotext) {
        WindowManager wm = (WindowManager) poCotext
                .getSystemService(Context.WINDOW_SERVICE);
        int width = wm.getDefaultDisplay().getWidth();
        int height = wm.getDefaultDisplay().getHeight();
        return new int[]{width, height};
    }

    public static int getDpi(Activity activity) {
        Display display = activity.getWindowManager().getDefaultDisplay();
        DisplayMetrics dm = new DisplayMetrics();
        int height = 0;
        @SuppressWarnings("rawtypes")
        Class c;
        try {
            c = Class.forName("android.view.Display");
            @SuppressWarnings("unchecked")
            Method method = c.getMethod("getRealMetrics", DisplayMetrics.class);
            method.invoke(display, dm);
            height = dm.heightPixels;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return height;
    }

    /**
     * 显示i虚拟按键，并且全屏
     */
    public static void showBottomUIMenu(Activity activity) {
        //隐藏虚拟按键，并且全屏
        int uiFlags = View.SYSTEM_UI_FLAG_VISIBLE
                | View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR; // hide status bar
        try {
            activity.getWindow().getDecorView().setSystemUiVisibility(uiFlags);
        } catch (Exception e) {
            // TODO: handle exception
        }
    }

    /**
     * 隐藏虚拟按键，并且全屏
     */
    public static void hideBottomUIMenu(Activity activity) {
        int uiFlags = View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION // hide nav bar
                | View.SYSTEM_UI_FLAG_FULLSCREEN; // hide status bar

        if (android.os.Build.VERSION.SDK_INT >= 19) {
            uiFlags |= View.SYSTEM_UI_FLAG_IMMERSIVE;//0x00001000; // SYSTEM_UI_FLAG_IMMERSIVE_STICKY: hide
        } else {
            uiFlags |= View.SYSTEM_UI_FLAG_LOW_PROFILE;
        }

        try {
            activity.getWindow().getDecorView().setSystemUiVisibility(uiFlags);
        } catch (Exception e) {
            // TODO: handle exception
        }
    }

    //获取控件高度
    public static int getMeasureHeight(View view) {
        int width = View.MeasureSpec.makeMeasureSpec(0,
                View.MeasureSpec.UNSPECIFIED);
        int height = View.MeasureSpec.makeMeasureSpec(0,
                View.MeasureSpec.UNSPECIFIED);
        view.measure(width, height);
        return view.getMeasuredHeight();
    }

    //获取控件宽度
    public static int getMeasureWidth(View view) {
        int width = View.MeasureSpec.makeMeasureSpec(0,
                View.MeasureSpec.UNSPECIFIED);
        int height = View.MeasureSpec.makeMeasureSpec(0,
                View.MeasureSpec.UNSPECIFIED);
        view.measure(width, height);
        return view.getMeasuredWidth();
    }

    public static String strFormat(Context context, int id, Object... args) {
        return String.format(context
                .getResources().getString(id), args);
    }

    public static boolean isFastClick() {
        boolean flag = false;
        long curClickTime = System.currentTimeMillis();
        if ((curClickTime - lastClickTime) >= MIN_CLICK_DELAY_TIME) {
            flag = true;
        }
        lastClickTime = curClickTime;
        if (flag == false) {
            ToastUtil.showShort("请勿频繁点击");
        }
        return flag;
    }


    public static boolean isFastClickNoToast() {
        boolean flag = false;
        long curClickTime = System.currentTimeMillis();
        if ((curClickTime - lastClickTime) >= MIN_CLICK_DELAY_TIME) {
            flag = true;
        }
        lastClickTime = curClickTime;
        return flag;
    }
    public static boolean isFastClickNoToastAd() {
        boolean flag = false;
        long curClickTime = System.currentTimeMillis();
        if ((curClickTime - lastClickTime) >= 1000) {
            flag = true;
        }
        lastClickTime = curClickTime;
        return flag;
    }
}
