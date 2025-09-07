package com.lcworld.haiwainet.framework.util;

import android.Manifest;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.widget.RemoteViews;

import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationCompat;

import com.aliyun.svideo.common.utils.PermissionUtils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.NotificationTarget;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.application.SoftApplication;
import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.home.bean.PushData;
import com.lcworld.haiwainet.ui.main.MainActivity;

import static android.content.Context.NOTIFICATION_SERVICE;

import org.greenrobot.eventbus.EventBus;

import java.util.List;

import me.leolin.shortcutbadger.ShortcutBadger;

public class JpushNotifictionUtil {

    private static NotificationChannel channel;
    private static int notificationId = 1;
    private static NotificationManager manager;
    public static int badgesCount = 0;

    /**
     * 各个机型 适配，详情查看
     * android13设置了动态通知权限，因为在我的页面和设置页面SettingActivity全部做了跳转打开通知栏的设置
     * POST_NOTIFICATIONS
     * <p>
     * 使用setCustomContentView就不显示角标。
     * 想要显示角标，必须使用 .setContentTitle("标题") .setContentText("内容") 暂时不知道这样的原因---20240805 多次实验才出现角标(主要是三星)
     * <p>
     * oppo显示不出来，主要是官网不允许
     * 新款的OPPO仅支持内置应用、微信和QQ显示角标，若要使用角标功能，必须提交申请，审核通过了才能开放，官方给的具体审核标准如下：
     * <p>
     * 申请角标接入规则（应用必须适配OPPO手机，保证角标功能测试通过）
     * <p>
     * a) 系统应用；
     * <p>
     * b) 国内外各区域用户量排名Top5的三方即时通讯类应用，且只允许显示即时通信消息类通知（如QQ、微信、facebook、line）；
     * <p>
     * c) OPPO公司内部费商业化及运营性质的办公类型即时通信应用（如Teamtalk）；
     * <p>
     * d) 国内外邮件类应用（各区域各属于用户量第一梯队的应用）。
     */
    public static void sendNotification(Context mContext, String title, String content, PushData pushData) {

        manager = (NotificationManager) mContext.getSystemService(NOTIFICATION_SERVICE);
        if (manager == null) {
            return;
        }
        notificationId++;

        //这里必须设置chanenelId,要不然该通知在8.0手机上，不能正常显示
        String channelId = "1";
        Notification mCustomNotification;
        NotificationCompat.Builder builder;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            builder = new NotificationCompat.Builder(mContext, channelId);
            createChannelId(channelId);
        } else {
            builder = new NotificationCompat.Builder(mContext);
        }
//
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
//            // 创建通知渠道（Android 8.0 及以上版本需要）
//            NotificationChannel channel = new NotificationChannel(channelId, "My Channel", NotificationManager.IMPORTANCE_DEFAULT);
//            manager.createNotificationChannel(channel);
//        }

        RemoteViews remoteViews = new RemoteViews(mContext.getPackageName(), R.layout.custom_push_notification);
        remoteViews.setTextViewText(R.id.custom_push_notification_title, title);
        remoteViews.setTextViewText(R.id.custom_push_notification_text, content);

        startActivityIntent(mContext, builder, pushData);

        mCustomNotification = builder.setSmallIcon(R.mipmap.ic_launcher)
                .setContentTitle(StringUtil.setStrText(title))
                .setContentText(StringUtil.setStrText(content))
                .build();

//        mCustomNotification = builder.setSmallIcon(R.mipmap.ic_launcher)
//                .setDefaults(Notification.DEFAULT_ALL)
//                .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
//                .setStyle(new NotificationCompat.DecoratedCustomViewStyle())
//                .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
//                .setPriority(NotificationCompat.PRIORITY_MAX)
//                .setCustomContentView(remoteViews)
//                .build();
        /**
         * 20240726 和宇鹏商量，这期先不加图片
         */
//        NotificationTarget notificationTarget = new NotificationTarget(mContext, R.id.iv_ad, remoteViews, mCustomNotification, notificationId);
//        if (pushData != null && !StringUtil.isNullOrEmpty(pushData.getCover())) {
//            Glide.with(mContext).asBitmap().load(pushData.getCover()).into(notificationTarget);
//        } else {
//            remoteViews.removeAllViews(R.id.rl_ad);
//        }

        ShortcutBadger.applyCount(mContext, ++badgesCount);
        manager.notify(notificationId, mCustomNotification);
    }

    /**
     * 点击通知栏消息，用于统计点击数
     */
    private static void startActivityIntent(Context mContext, NotificationCompat.Builder builder, PushData pushData) {
        if (pushData == null) {
            return;
        }

        //创建一个pendingIntent对象用于点击notification之后跳转
        Intent transferIntent;
        if (pushData != null && pushData.getContentCode() != null && pushData.getContentType() != null) {
            transferIntent = StringUtil.getDetailIntent(mContext, pushData);
        } else {
            transferIntent = new Intent(mContext, MainActivity.class);
            transferIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        }
        // 设置Action
        transferIntent.setAction("OPEN_FROM_NOTIFICATION");
        transferIntent.putExtra("messageId",pushData.getMessageId());
        PendingIntent intent1;
        /**
         * 解决异常
         * Targeting S+ (version 31 and above) requires that one of FLAG_IMMUTABLE or FLAG_MUTABLE be specified when creating a PendingIntent
         */
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.S) {
            intent1 = PendingIntent.getActivity(mContext, (int) System.currentTimeMillis(), transferIntent, PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT);
        } else {
            intent1 = PendingIntent.getActivity(mContext, (int) System.currentTimeMillis(), transferIntent, PendingIntent.FLAG_UPDATE_CURRENT);
        }

        builder.setContentIntent(intent1);
        //设置点击之后notification消失
        builder.setAutoCancel(true);
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    private static void createChannelId(String channelId) {
        //ChannelId为"1",ChannelName为"Channel1"
        if (channel == null) {
            channel = new NotificationChannel(channelId, "Channel_News", NotificationManager.IMPORTANCE_DEFAULT);
            channel.enableLights(true); //是否在桌面icon右上角展示小红点
            channel.setLightColor(Color.GREEN); //小红点颜色
            channel.setShowBadge(true); //是否在久按桌面图标时显示此渠道的通知
        }
        manager.createNotificationChannel(channel);
    }


    //    /**
//     * 自定义通知栏
//     *
//     * @param context
//     * @param number     自定义样式编号
//     * @param layoutId   布局Id
//     * @param iconTipId  指定最顶层状态栏小图标
//     * @param iconShowId 指定下拉状态栏时显示的通知图标
//     */
//    public static CustomPushNotificationBuilder customPushNotification(Context context, int number,
//                                                                    int layoutId, int iconTipId, int iconShowId) {
////        NotificationManager manager = (NotificationManager) context.getSystemService(NOTIFICATION_SERVICE);
////        NotificationCompat.Builder builder1 = new NotificationCompat.Builder(context, "subscribe")
////                //.setCustomContentView(remoteView)
////                .setContentTitle("").
////                        setContentText("")
////                // .setWhen(System.currentTimeMillis())
////                .setSmallIcon(R.mipmap.ic_launcher)
////                 .setLargeIcon(BitmapFactory.decodeResource(context.getResources(), R.mipmap.ic_launcher))
////                .setAutoCancel(true);
//        //创建大文本样式
////        NotificationCompat.BigTextStyle bigTextStyle = new NotificationCompat.BigTextStyle();
////        bigTextStyle.setBigContentTitle("")
////                .setSummaryText("")
////                .bigText("");
////        builder1.setStyle(bigTextStyle);
////        builder1.setStyle(new NotificationCompat.BigPictureStyle().bigPicture(BitmapFactory.decodeResource(context.getResources(),R.mipmap.ic_launcher))).build();
//        //设置大文本样式
////        Notification notification = builder1.build();
////        manager.notify(100, notification);
//
//
//        // 指定定制的 Notification Layout----隐藏，使用这个展示不友好
//        CustomPushNotificationBuilder builder = new CustomPushNotificationBuilder(
//                context, layoutId, R.id.custom_push_notification_icon,
//                R.id.custom_push_notification_title,
//                R.id.custom_push_notification_text);
//
//
//        // 指定最顶层状态栏小图标
//        builder.statusBarDrawable = iconTipId;
//
//        // 指定下拉状态栏时显示的通知图标
//        builder.layoutIconDrawable = iconShowId;
//        JPushInterface.setPushNotificationBuilder(number, builder);
//        return builder;
//    }

}
