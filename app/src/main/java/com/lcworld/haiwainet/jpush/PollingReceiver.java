package com.lcworld.haiwainet.jpush;

import android.Manifest;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;

import com.aliyun.svideo.common.utils.PermissionUtils;
import com.lcworld.haiwainet.framework.application.SoftApplication;
import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper;
import com.lcworld.haiwainet.framework.util.JpushNotifictionUtil;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.home.bean.PushData;

import org.greenrobot.eventbus.EventBus;

import java.util.List;

public class PollingReceiver extends BroadcastReceiver {

    static int pollingTime = 30;

    @Override
    public void onReceive(Context context, Intent intent) {
        if (JpushUtil.isNotificationEnabled(context)) {
            // 在这里执行轮询任务
            performPollingTask(context);
        }
        // 重新设置Alarm以确保周期性执行
        JpushUtil.pushPollingReceiver(context, pollingTime * 1000);
    }

    private void performPollingTask(Context context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && !PermissionUtils.checkPermission(context, Manifest.permission.POST_NOTIFICATIONS)
                && SharedPrefHelper.getInstance(context).getNotificationPermission()) {
            return;
        }
        long lastTime = SharedPrefHelper.getInstance(SoftApplication.softApplication).getJpushLasttime();
        RetrofitUtils.getBaseAppInstance().getJPushMessage(context,lastTime).subscribe(new RxSubscriberCallBack<BaseDataResponse<List<PushData>>>(null) {

            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(BaseDataResponse<List<PushData>> baseResponse) {
                if (baseResponse == null || baseResponse.getData() == null || baseResponse.getData().size() < 0) {
                    return;
                }
                List<PushData> pushDataList = baseResponse.getData();
                if (pushDataList.get(0) != null) {
                    SharedPrefHelper.getInstance(SoftApplication.softApplication).saveJpushLasttime(pushDataList.get(0).getSendTime());
                    pollingTime = pushDataList.get(0).getPollingTime();
                }
                /**这里是你的轮询逻辑，比如从服务器获取数据
                 注意：不要在onReceive中执行耗时的操作或启动Activity
                 如果需要，可以启动一个Service来处理耗时操作
                 */
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && !PermissionUtils.checkPermission(context, Manifest.permission.POST_NOTIFICATIONS)
                        && !SharedPrefHelper.getInstance(context).getNotificationPermission()) {
                    EventBus.getDefault().post(new MessageEvent(MessageEvent.JPUSH_SEND, pushDataList));
                } else {
                    for (int i = 0; i < pushDataList.size(); i++) {
                        PushData pushData = pushDataList.get(i);
                        JpushNotifictionUtil.sendNotification(context, StringUtil.setStrText(pushData.getTitle()), StringUtil.setStrText(pushData.getContent()), pushData);
                    }
                }

            }
        });
    }
}