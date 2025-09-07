package com.lcworld.haiwainet.framework.util

import android.content.Context
import android.os.Build
import android.provider.Settings
import com.google.zxing.UiUtil
import com.lcworld.haiwainet.BuildConfig
import com.lcworld.haiwainet.ali.AdvertOutBean
import java.nio.charset.Charset


object DeviceUtils {

    /**
     * 获取android_id失败的话，就获取Build类的一些信息，
     * 不管是getImei还是getDeviceId都需要READ_PHONE_STATE权限
     * uuid又不固定，所以使用如下的方式
     *
     */
    fun getDeviceId(mContext: Context): String {

        var deviceId: String

        deviceId = Settings.Secure.getString(mContext.contentResolver, Settings.Secure.ANDROID_ID)

        if (StringUtil.isNullOrEmpty(deviceId)) {
            deviceId =
                "Board: " + Build.BOARD + ", Device: " + Build.DEVICE + ", Brand: " + Build.BRAND
        }

        return deviceId

    }

    const val SA_AD_URL = BuildConfig.SA_AD_URL
    fun getAdAliUrl(): String {
        return SA_AD_URL
    }


    fun getAUCTION_ID(): String {
        return "2548"
    }

    /**
     * 正式环境 100027694
     * 测试环境 888008531
     */
    fun getAD_ID(): String {
        return "888008531"
    }
//    public static String getOAID(Context context) {
//        try {
//            AdvertisingIdClient.Info adInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
//            String OAID = adInfo.getId();
//            return OAID;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return null;
//        }
//    }

    fun getRequest(
        mContext: Context,
        advertOutId: String
    ): ByteArray {

//        "        \"imei\": \"351505050689510\", // 国际移动设备身份码，通常是15位数字  \n" +
//        "        \"caid\": \"CAID-EXAMPLE-12345\", // 连接器广告标识符，格式依赖于具体实现  \n" +
//                "        \"idfa\": \"IDFA-EXAMPLE-ABCDEFG\", // iOS广告标识符，对于iOS设备是唯一的  \n" +
        var oaid = "00000000-0000-0000-0000-000000000000"
        if (AdvertOutBean.oaid != null) {
            oaid = AdvertOutBean.oaid
        }
//        LogUtils.d("oaid===$oaid")
        val request = "{\n" +
                "    \"ad_device_info\": {\n" +

                "        \"oaid\": \"" + oaid + "\", // 开放匿名设备标识符，通常是UUID格式  \n" +

                "        \"device\": \"" + Build.MODEL + "\", // 设备型号，例如三星Galaxy S21 Ultra  \n" +
                "        \"os\": \"android\", // 操作系统，例如Android或iOS  \n" +
                "        \"osv\": \"" + Build.VERSION.RELEASE + "\", // 操作系统版本，例如Android 12或iOS 15  \n" +
                "        \"sw\": " + ScreenUtil.getScreenWidth(mContext) + ", // 屏幕宽度，以像素为单位  \n" +
                "        \"sh\": " + UiUtil.getScreenHeight(mContext) + ", // 屏幕高度，以像素为单位  \n" +
                "        \"access\": \"" + NetUtil.getNetworkTypeStr(mContext) + "\", // 网络接入方式，例如wifi、4g、5g等  \n" +
                "        \"dit\": \"2023-10-01T12:00:00Z\", // 设备首次安装时间，ISO 8601格式的时间戳  \n" +
                "        \"sut\": \"2023-10-01T13:00:00Z\", // 用户会话开始时间  \n" +
                "        \"sst\": \"2023-10-01T14:00:00Z\", // 用户会话结束时间  \n" +
                "        \"brand\": \"" + Build.BRAND + "\" // 设备品牌，例如Samsung、Apple等 \n" +
                "    },\n" +
                "    \"ad_gps_info\": {\n" +
                "    },\n" +
                "    \"ad_app_info\": {\n" +
                "        \"fr\": \"android\",\n" +
                "        \"pkg_name\": \"com.lcworld.haiwainet\",\n" +
                "        \"pkg_ver\": \"" + AppUtils.getAppVersionName(mContext) + "\",\n" +
                "        \"app_name\": \"" + AppUtils.getAppName(mContext) + "\",\n" +
                "        \"ua\": \"\",\n" +
                "        \"category\": [\n" +
                "            1002,\n" +
                "            1003,\n" +
                "            1004\n" +
                "        ]\n" +
                "    },\n" +
                "\"request_id\":\"${getAUCTION_ID()}\",\n" +
                "    \"ad_pos_info\": [\n" +
                "        {\n" +
                "            \"slot_type\": \"1\",\n" +
                "            \"slot_id\":\"" + advertOutId + "\",\n" +
                "            \"media_slot_id\":\"" + advertOutId + "\",\n" +
                "            \"req_cnt\": 1\n" +
                "        }\n" +
                "    ]\n" +
                "}"
        val utf8 = Charset.forName("UTF-8")
        val paramByte = request.toByteArray(utf8)
        val requestByte = ByteArray(paramByte.size + 16)
        requestByte[1] = 2
        System.arraycopy(paramByte, 0, requestByte, 16, paramByte.size)
        return requestByte
    }


}