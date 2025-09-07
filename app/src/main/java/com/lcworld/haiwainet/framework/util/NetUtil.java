package com.lcworld.haiwainet.framework.util;

import android.app.PendingIntent;
import android.app.PendingIntent.CanceledException;
import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.provider.Settings.Secure;
import android.telephony.TelephonyManager;
import android.util.Log;

public class NetUtil {

    private static final String TAG = "MobileUtils";

    /*
     * 判断网络连接是否已开
     * 2012-08-20
     *true 已打开� false 未打开�
     * */
    public static boolean isNetDeviceAvailable(Context context) {
        boolean bisConnFlag = false;
        ConnectivityManager conManager = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo network = conManager.getActiveNetworkInfo();
        if (network != null) {
            bisConnFlag = conManager.getActiveNetworkInfo().isAvailable();
        }
        return bisConnFlag;
    }

    public static boolean isNetAvailable(Context context) {
        ConnectivityManager cm = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo info = cm.getActiveNetworkInfo();

        if (info != null) {
            String typeName = info.getTypeName().toLowerCase(); // WIFI/MOBILE
            boolean isAvailable = false;
            if ("wifi".equals(typeName)) {
                isAvailable = true;
            } else {
                String apnName = info.getExtraInfo().toLowerCase();
                if (apnName.contains("net")) {
                    isAvailable = true;
                }
            }
            if (isAvailable && info.getDetailedState() == NetworkInfo.DetailedState.CONNECTED) {
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    public static enum ProviderName {
        chinaMobile("中国移动"), chinaUnicom("中国联通?"), chinaTelecom("中国电信"), chinaNetcom("中国网通"), other("未知");
        private String text;

        private ProviderName(String text) {
            this.text = text;
        }

        public String getText() {
            return this.text;
        }
    }


    /**
     * gps是否�?��
     *
     * @param context
     * @return
     */
    public static boolean isGPSEnable(Context context) {
        /*
         * 用Setting.System来读取也可以，只是这是更旧的用法 String str =
         * Settings.System.getString(getContentResolver(),
         * Settings.Secure.LOCATION_PROVIDERS_ALLOWED);
         */
        String str = Secure.getString(context.getContentResolver(), Secure.LOCATION_PROVIDERS_ALLOWED);
        Log.v("GPS", str);
        if (str != null) {
            return str.contains("gps");
        } else {
            return false;
        }
    }

    /**
     * 如果gps是开�?��就关�?如果是关�?��就打�?
     * private static final int BUTTON_WIFI = 0;
     * private static final int BUTTON_BRIGHTNESS = 1;
     * private static final int BUTTON_SYNC = 2;
     * private static final int BUTTON_GPS = 3;
     * private static final int BUTTON_BLUETOOTH = 4;
     *
     * @param contex
     */
    public static void toggleGPS(Context contex) {
        Intent gpsIntent = new Intent();
        gpsIntent.setClassName("com.android.settings", "com.android.settings.widget.SettingsAppWidgetProvider");
        gpsIntent.addCategory("android.intent.category.ALTERNATIVE");
        gpsIntent.setData(Uri.parse("custom:3"));
        try {
            PendingIntent.getBroadcast(contex, 0, gpsIntent, 0).send();
        } catch (CanceledException e) {
            e.printStackTrace();
        }
    }

    public static final int NO_NETWORK = 0;
    public static final int NETWORK_CLOSED = 1;
    public static final int NETWORK_ETHERNET = 2;
    public static final int NETWORK_WIFI = 3;
    public static final int NETWORK_MOBILE = 4;
    public static final int NETWORK_UNKNOWN = -1;

    public static String getNetworkTypeStr(Context context) {
        switch (getNetworkType(context)){
            case  NO_NETWORK:
            case  NETWORK_UNKNOWN:
            case  NETWORK_CLOSED:
            case  NETWORK_ETHERNET:
                return "Unknown";
            case NETWORK_WIFI:
                return "wifi";
            default:
                return "4g";
        }
    }
    /**
     * 判断当前网络类型
     */
    public static int getNetworkType(Context context) {
        //改为context.getApplicationContext()，防止在Android 6.0上发生内存泄漏
        ConnectivityManager connectMgr = (ConnectivityManager) context.getApplicationContext()
                .getSystemService(Context.CONNECTIVITY_SERVICE);

        if (connectMgr == null) {
            return NO_NETWORK;
        }

        NetworkInfo networkInfo = connectMgr.getActiveNetworkInfo();
        if (networkInfo == null) {
            // 没有任何网络
            return NO_NETWORK;
        }
        if (!networkInfo.isConnected()) {
            // 网络断开或关闭
            return NETWORK_CLOSED;
        }
        if (networkInfo.getType() == ConnectivityManager.TYPE_ETHERNET) {
            // 以太网网络
            return NETWORK_ETHERNET;
        } else if (networkInfo.getType() == ConnectivityManager.TYPE_WIFI) {
            // wifi网络，当激活时，默认情况下，所有的数据流量将使用此连接
            return NETWORK_WIFI;
        } else if (networkInfo.getType() == ConnectivityManager.TYPE_MOBILE) {
            // 移动数据连接,不能与连接共存,如果wifi打开，则自动关闭
            switch (networkInfo.getSubtype()) {
                // 2G
                case TelephonyManager.NETWORK_TYPE_GPRS:
                case TelephonyManager.NETWORK_TYPE_EDGE:
                case TelephonyManager.NETWORK_TYPE_CDMA:
                case TelephonyManager.NETWORK_TYPE_1xRTT:
                case TelephonyManager.NETWORK_TYPE_IDEN:
                    // 3G
                case TelephonyManager.NETWORK_TYPE_UMTS:
                case TelephonyManager.NETWORK_TYPE_EVDO_0:
                case TelephonyManager.NETWORK_TYPE_EVDO_A:
                case TelephonyManager.NETWORK_TYPE_HSDPA:
                case TelephonyManager.NETWORK_TYPE_HSUPA:
                case TelephonyManager.NETWORK_TYPE_HSPA:
                case TelephonyManager.NETWORK_TYPE_EVDO_B:
                case TelephonyManager.NETWORK_TYPE_EHRPD:
                case TelephonyManager.NETWORK_TYPE_HSPAP:
                    // 4G
                case TelephonyManager.NETWORK_TYPE_LTE:
                    // 5G
                case TelephonyManager.NETWORK_TYPE_NR:
                    return NETWORK_MOBILE;
            }
        }
        // 未知网络
        return NETWORK_UNKNOWN;
    }
    public boolean isOpenGps(Context contex) {
        LocationManager manager = (LocationManager) contex.getSystemService(Context.LOCATION_SERVICE);
        return manager.isProviderEnabled(LocationManager.GPS_PROVIDER);
    }

    public static void closeGps(Context contex) {
        if (isGPSEnable(contex)) {
            toggleGPS(contex);
        }
    }


    /**
     * android.permission.ACCESS_WIFI_STATE
     * android.permission.CHANGE_WIFI_STATE
     * android.permission.WAKE_LOCK
     * �?��wifi�?��使用异步
     */
    public static void toggleWifi(Context context) {
        WifiManager wifiManager = (WifiManager) context.getSystemService(Context.WIFI_SERVICE);

        if (wifiManager.isWifiEnabled()) {
            wifiManager.setWifiEnabled(false);
        } else {
            wifiManager.setWifiEnabled(true);
        }
    }

//    public static void getScanWifiResults(Context context) {
//        WifiManager wifiManager = (WifiManager) context.getSystemService(Context.WIFI_SERVICE);
//        List<ScanResult> wifiResults = wifiManager.getScanResults();
//        for (ScanResult wifi : wifiResults) {
//            LogUtils.d(wifi.toString());
//        }
//
//        TelephonyManager tm = (TelephonyManager) context.getSystemService(Context.TELEPHONY_SERVICE);
//
//
//        LogUtils.d( TelephonyManager.PHONE_TYPE_GSM + "----" + tm.getPhoneType());
//        List<NeighboringCellInfo> cellResults = tm.getNeighboringCellInfo();
//        for (NeighboringCellInfo cell : cellResults) {
//            LogUtils.d( cell.getCid() + "-" + cell.getLac() + "-" + cell.getRssi() + "-" + cell.getPsc() + "-" + cell.getNetworkType());
//        }
//
//        LogUtils.d( getProviderName(context).getText());
//    }

    public static boolean isNetworkProvider(Context context) {
        LocationManager lm = (LocationManager) context.getSystemService(Context.LOCATION_SERVICE);
        return lm.isProviderEnabled(LocationManager.NETWORK_PROVIDER);
    }

    public static boolean isGpsProvider(Context context) {
        LocationManager lm = (LocationManager) context.getSystemService(Context.LOCATION_SERVICE);
        return lm.isProviderEnabled(LocationManager.GPS_PROVIDER);
    }

}
