package com.lcworld.haiwainet.jpush;

import android.Manifest;
import android.app.ActivityManager;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;

import androidx.annotation.RequiresApi;

import com.alibaba.fastjson.JSONObject;
import com.aliyun.svideo.common.utils.PermissionUtils;
import com.aliyun.svideo.common.utils.ToastUtils;
import com.lcworld.haiwainet.framework.util.JpushNotifictionUtil;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.home.activity.NewsDetailsActivity;
import com.lcworld.haiwainet.ui.home.bean.PushData;
import com.lcworld.haiwainet.ui.main.MainActivity;

import org.greenrobot.eventbus.EventBus;

import java.util.List;



/**
 * 自定义接收器
 * <p>
 * 如果不定义这个 Receiver，则： 1) 默认用户会打开主界面 2) 接收不到自定义消息
 *
 * 20240726  极光推送不再使用，所以这里注释掉，以后用的话再加回来
 */
public class MyReceiver extends BroadcastReceiver {
    private static final String TAG = "JPush";
    private Context ct;
    PushData pushdata;
    private NotificationManager manager;

    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    public void onReceive(Context context, Intent intent) {
//        String regId = JPushInterface.getRegistrationID(context);
//        LogUtils.d("pushdata=="+regId);
//        Bundle bundle = intent.getExtras();
//        if (!TextUtils.isEmpty(bundle.getString(JPushInterface.EXTRA_EXTRA))) {
//            pushdata = JSONObject.parseObject(bundle.getString(JPushInterface.EXTRA_EXTRA), PushData.class);
//        }
//
//        if (JPushInterface.ACTION_NOTIFICATION_OPENED.equals(intent.getAction())) {
//            //判断app进程是否存活
//            if (isBackground(context)) {
//                if (pushdata != null && pushdata.getId() != null && pushdata.getContentType() != null) {
//                    Intent detailIntent = StringUtil.getDetailIntent(context, pushdata);
//                    context.startActivity(detailIntent);
//                } else {
//                    Intent mainIntent = new Intent(context, MainActivity.class);
//                    mainIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
//                    context.startActivity(mainIntent);
//                }
//            } else {
//                //如果app进程已经被杀死，先重新启动app，将DetailActivity的启动参数传入Intent中，参数经过
//                //SplashActivity传入MainActivity，此时app的初始化已经完成，在MainActivity中就可以根据传入
//                // 参数跳转到DetailActivity中去了
//                Intent launchIntent = new Intent(context, MainActivity.class);
//                launchIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
//                launchIntent.putExtra(NewsDetailsActivity.TAG, bundle.getString(JPushInterface.EXTRA_EXTRA));
//                if (pushdata != null && pushdata.getId() != null && pushdata.getContentType() != null) {
//                    Intent detailIntent = StringUtil.getDetailIntent(context, pushdata);
//                    Intent[] intents = new Intent[]{launchIntent, detailIntent};
//                    context.startActivities(intents);
//                } else {
//                    context.startActivity(launchIntent);
//                }
//            }
//        } else if (JPushInterface.ACTION_MESSAGE_RECEIVED.equals(intent.getAction())) {
//            String title = bundle.getString(JPushInterface.EXTRA_TITLE);
//            String content = bundle.getString(JPushInterface.EXTRA_MESSAGE);
//            if (StringUtil.isNullOrEmpty(title)) {
//                title = "海客新闻";
//            }
//            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
//                    !PermissionUtils.checkPermission(context, Manifest.permission.POST_NOTIFICATIONS)) {
//                pushdata.setTitle(title);
//                pushdata.setSummary(content);
//                EventBus.getDefault().post(new MessageEvent(MessageEvent.JPUSH_SEND, pushdata));
//            } else {
//                JpushNotifictionUtil.sendNotification(context, title, content, pushdata);
//            }
//        }
    }


    public static boolean isBackground(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService(Context.ACTIVITY_SERVICE);
        //获取软件安装列表信息,获得当前正在运行的所有应用程序的进程
        List<ActivityManager.RunningAppProcessInfo> appProcesses = activityManager.getRunningAppProcesses();
        for (ActivityManager.RunningAppProcessInfo appProcess : appProcesses) {
            if (appProcess.processName.equals(context.getPackageName())) {
                if (appProcess.importance == ActivityManager.RunningAppProcessInfo.IMPORTANCE_BACKGROUND) {
                    Log.i("后台", appProcess.processName);
                    return true;
                } else {
                    Log.i("前台", appProcess.processName);
                    return false;
                }
            }
        }
        return false;
    }


}
