package com.lcworld.haiwainet.framework.util;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowManager;

import androidx.annotation.RequiresApi;
import androidx.core.content.ContextCompat;

import com.lcworld.haiwainet.R;


/**
 * @function 屏幕工具
 * @auther: Created by yinglan
 * @time: 16/3/16
 */
public class ScreenUtil {

    /**
     * 获取屏幕的真实高度，包含导航栏、状态栏
     *
     * @param context 上下文
     * @return int, 单位px
     */
    public static int getRealHeight(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService(Context.WINDOW_SERVICE);
        Display display = windowManager.getDefaultDisplay();
        DisplayMetrics dm = new DisplayMetrics();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
            display.getRealMetrics(dm);
        } else {
            display.getMetrics(dm);
        }
        return dm.heightPixels;
    }

    /**
     * 获取屏幕内容高度
     * 图集那怎么取屏高都不对，虚拟导航栏和全面屏判断总是有手机匹配
     *
     *
     *
     * ner(new ViewTreeObserver.OnGlobalLayoutListener() {}
     * 来获取内容高度了
     * 这个方法弃用
     *
     * @param activity
     * @return
     */
    public static int getScreenHeight(Activity activity) {
        /**
         * 只有图集在用，图集的状态栏已经被取消了
         */
        //获取屏幕宽高
        DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
        //底部导航栏高度（部分手机有底部虚拟导航栏） AppUtils.getNavigationBarHeight() 这个判断在三星S9手机上失效，部分手机虚拟导航条的切换会导致导航栏高度变换
        int naviBarHeight1 = getNavigationBarHeight(activity);
        int naviBarHeight2 = AppUtils.getNavigationBarHeight(activity);
        int screenHeight;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
            if (isNavBarShow(activity)) {
                screenHeight = getRealHeight(activity) - naviBarHeight2;
            } else {
                screenHeight = getRealHeight(activity);
            }
        } else {
            screenHeight = getRealHeight(activity);
        }
        return screenHeight;
    }

    /**
     * 获取屏幕高度
     */
    public static int getScreenHeight(Context context) {
        return context.getResources().getDisplayMetrics().heightPixels;
    }
    /**
     * 获取屏幕高度
     * 如果果想要获取不包含状态栏和导航栏的内容区域高度
     */
    public static int getScreenHeightUse(Activity activity) {
//        return context.getResources().getDisplayMetrics().heightPixels;
        Rect rect = new Rect();
        activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        int contentHeight = rect.bottom - rect.top;
        return contentHeight;
    }

    /**
     * 获得屏幕宽度
     *
     * @param context
     * @return
     */
    public static int getScreenWidth(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService(Context.WINDOW_SERVICE);
        Display display = windowManager.getDefaultDisplay();
        DisplayMetrics dm = new DisplayMetrics();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
            display.getRealMetrics(dm);
        } else {
            display.getMetrics(dm);
        }
        return dm.widthPixels;
    }

    /**
     * 是否隐藏了导航键
     *
     * @param activity
     * @return
     */
    @RequiresApi(api = Build.VERSION_CODES.JELLY_BEAN_MR1)
    public static boolean isNavBarHideKey(Activity activity) {
        try {
            String brand = Build.BRAND;
            LogUtils.d("dm.heightPixels =" + brand);
            // 这里做判断主要是不同的厂商注册的表不一样
            if (StringUtil.isNotNull(brand) && (brand.equalsIgnoreCase("VIVO") || brand.equalsIgnoreCase("OPPO"))) {
                return Settings.Secure.getInt(activity.getContentResolver(), getDeviceForceName(), 0) != 0;
            } else if (StringUtil.isNotNull(brand) && brand.equalsIgnoreCase("Nokia")) {
                //甚至 nokia 不同版本注册的表不一样， key 还不一样。。。
                return Settings.Secure.getInt(activity.getContentResolver(), "swipe_up_to_switch_apps_enabled", 0) == 1
                        || Settings.System.getInt(activity.getContentResolver(), "navigation_bar_can_hiden", 0) != 0;
            } else
                return Settings.Global.getInt(activity.getContentResolver(), getDeviceForceName(), 0) != 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @RequiresApi(api = Build.VERSION_CODES.JELLY_BEAN_MR1)
    public static boolean isNavBarShow(Activity activity) {
        LogUtils.d("heightPixels =" + isNavBarHideKey(activity));
        if (!isNavBarHideKey(activity)) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
                Display display = activity.getWindowManager().getDefaultDisplay();
                Point size = new Point();
                Point realSize = new Point();
                display.getSize(size);
                display.getRealSize(realSize);
                LogUtils.d("heightPixels realSize.y=" + realSize.y + "  size.y" + size.y + "  realHeight=" + getRealHeight(activity) + " getNavigationBarHeight=" + AppUtils.getNavigationBarHeight(activity));
                return realSize.y != size.y;
            } else {
                boolean menu = ViewConfiguration.get(activity).hasPermanentMenuKey();
                boolean back = KeyCharacterMap.deviceHasKey(KeyEvent.KEYCODE_BACK);
                if (menu || back) {
                    return false;
                } else {
                    return true;
                }
            }
        } else {
            return false;
        }

    }

    public static int getNavigationBarHeight(Activity activity) {
        WindowManager windowManager = activity.getWindowManager();
        Display d = windowManager.getDefaultDisplay();

        DisplayMetrics realDisplayMetrics = new DisplayMetrics();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
            d.getRealMetrics(realDisplayMetrics);
        }

        int realHeight = realDisplayMetrics.heightPixels;

        DisplayMetrics displayMetrics = new DisplayMetrics();
        d.getMetrics(displayMetrics);

        int displayHeight = displayMetrics.heightPixels;
        LogUtils.d("realHeight=" + realHeight + " displayHeight=" + displayHeight);
        return realHeight - displayHeight;
    }

    /**
     * 各个手机厂商注册导航键相关的 key
     *
     * @return
     */
    public static String getDeviceForceName() {
        String brand = Build.BRAND;
        if (StringUtil.isNotNull(brand)) return "navigationbar_is_min";
        if (brand.equalsIgnoreCase("HUAWEI") || "HONOR".equals(brand)) {
            return "navigationbar_is_min";
        } else if (brand.equalsIgnoreCase("XIAOMI")) {
            return "force_fsg_nav_bar";
        } else if (brand.equalsIgnoreCase("VIVO")) {
            return "navigation_gesture_on";
        } else if (brand.equalsIgnoreCase("OPPO")) {
            return "hide_navigationbar_enable";
        } else if (brand.equalsIgnoreCase("samsung")) {
            return "navigationbar_hide_bar_enabled";
        } else if (brand.equalsIgnoreCase("Nokia")) {
            if (Build.VERSION.SDK_INT < Build.VERSION_CODES.P) {
                return "navigation_bar_can_hiden";
            } else {
                return "swipe_up_to_switch_apps_enabled";
            }
        } else {
            return "navigationbar_is_min";
        }
    }

    /**
     * dp转px
     *
     * @param context
     * @param dipValue
     * @return
     */
    public static int dip2px(Context context, float dipValue) {
        final float scale = context.getResources().getDisplayMetrics().density;
        return (int) (dipValue * scale + 0.5f);
    }

    //属性动画
    public static void startAnimalTime(final View view, int startHeight, int endHeight) {
        ValueAnimator valueAnimator = ValueAnimator.ofInt(startHeight, endHeight);
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public void onAnimationUpdate(ValueAnimator animator) {
                int animatedValue = (Integer) animator.getAnimatedValue();
                view.getLayoutParams().height = animatedValue;
                view.requestLayout();//让view的布局params生效
            }
        });
        // valueAnimator.addListener(new SafeDesAnimListener());   动画监听，暂未设置
        valueAnimator.setDuration(1000);   //动画时间
        valueAnimator.start();
    }

    // 获取顶部statusBar高度
    public static int getStatusBarHeight(Context mContext) {
        int statusBarHeight = 0;
        int resourceId = mContext.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (resourceId > 0) {
            statusBarHeight = mContext.getResources().getDimensionPixelSize(resourceId);
        }
        return statusBarHeight;
    }

    //控件高
    public static int getViewHeight(View view) {
        if (view == null) {
            return 0;
        }
        view.measure(0, 0);
        return view.getMeasuredHeight();
    }

    //控件高
    public static int getWindowVisibleHeight(Activity activity) {
        Rect rect = new Rect();
        activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        return rect.height();
    }

    //控件宽高
    public static void setViewWidthHeight(Context mContext, View view, int width, int height) {
        view.measure(0, 0);
        if (height != 0) {
            view.getLayoutParams().height = dip2px(mContext, height);
        }
        if (width != 0) {
            view.getLayoutParams().width = dip2px(mContext, width);
        }
        view.requestLayout();
    }

    /**
     * 沉浸式工具类
     *
     * @author fengzhen
     * @version v1.0, 2018/5/7
     */

    public static void setFullScreen(Context context, boolean full) {
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (full) {
                if (Build.VERSION.SDK_INT >= 21) {
                    View decorView = activity.getWindow().getDecorView();
                    decorView.setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN | View.SYSTEM_UI_FLAG_LAYOUT_STABLE);
                    activity.getWindow().setStatusBarColor(Color.TRANSPARENT);
                } else {
                    activity.getWindow().setFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS, WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
                }
            } else {
                //隐藏
                if (Build.VERSION.SDK_INT >= 21) {
                    View decorView = activity.getWindow().getDecorView();
                    decorView.setSystemUiVisibility(View.SYSTEM_UI_FLAG_VISIBLE | View.SYSTEM_UI_FLAG_VISIBLE);
                    activity.getWindow().setStatusBarColor(ContextCompat.getColor(context, R.color.transparent));
                } else {
                    activity.getWindow().setFlags(View.SYSTEM_UI_FLAG_VISIBLE, View.SYSTEM_UI_FLAG_VISIBLE);
                }
            }
        }
    }


}
