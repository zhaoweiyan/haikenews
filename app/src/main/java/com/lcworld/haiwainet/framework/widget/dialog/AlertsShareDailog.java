package com.lcworld.haiwainet.framework.widget.dialog;

import android.Manifest;
import android.app.Activity;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.RelativeLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.aliyun.svideo.common.utils.PermissionUtils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.framework.widget.RoundAngleImageView;
import com.lcworld.haiwainet.framework.widget.ScrollViewYhq;
import com.luck.picture.lib.tools.PictureFileUtils;

import java.util.HashMap;

import butterknife.ButterKnife;
import butterknife.OnClick;
import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.PlatformActionListener;
import cn.sharesdk.onekeyshare.OnekeyShare;
import cn.sharesdk.sina.weibo.SinaWeibo;
import cn.sharesdk.tencent.qq.QQ;
import cn.sharesdk.tencent.qzone.QZone;
import cn.sharesdk.wechat.friends.Wechat;
import cn.sharesdk.wechat.moments.WechatMoments;

/**
 * Created by zhao
 */
public class AlertsShareDailog extends Dialog {

    private Context mContext;
    private RoundAngleImageView roundAngleImageView;
    private RelativeLayout rlImg;
    private ScrollViewYhq scroll_view;
    private String imageUrl;
    private String copyLinkUrl;
    private Bitmap bitmapSrc;

    public AlertsShareDailog(@NonNull Context context) {
        super(context, R.style.dialog_update);
        this.mContext = context;
        initView();
    }

    private void initView() {
        LayoutInflater inflater = (LayoutInflater) mContext.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View view = inflater.inflate(R.layout.dialog_alters_haibao, null);
        ButterKnife.bind(this, view);
        StringUtil.setViewGray(view);
        roundAngleImageView = (RoundAngleImageView) view.findViewById(R.id.round_image);
        scroll_view = (ScrollViewYhq) view.findViewById(R.id.scroll_view);
        setContentView(view);
        setCanceledOnTouchOutside(true);// 设置点击屏幕Dialog不消失
        setCancelable(true);
        WindowManager windowManager = ((Activity) mContext).getWindowManager();
        Display display = windowManager.getDefaultDisplay();
        WindowManager.LayoutParams lp = getWindow().getAttributes();
        lp.width = (int) (display.getWidth()); //设置宽度
        getWindow().setAttributes(lp);
    }

    @OnClick({R.id.tv_more_cancel, R.id.tv_wb, R.id.tv_wx, R.id.tv_qq, R.id.tv_qq_zcon, R.id.tv_friend, R.id.tv_save, R.id.tv_copy_link})
    public void click(View v) {
        switch (v.getId()) {

            case R.id.tv_save:
                //android11 不再开放/Android/data/  访问权限，访问公共存储目录也需要权限-targetSdkVersion换成30
//                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R && !Environment.isExternalStorageManager()) {
//                    Intent intent = new Intent(Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION);
//                    ((Activity) mContext).startActivity(intent);
//                } else {

                if (PermissionUtils.checkPermissionImage((Activity) mContext, 0x111)) {
                    if (bitmapSrc != null) {
                        saveBitmap();
                    } else {
                        ToastUtil.showShort("获取海报失败");
                        dismiss();
                    }
                }
//                }

                break;

            case R.id.tv_wb:
                doshare(SinaWeibo.NAME);
                dismiss();
                break;
            case R.id.tv_wx:
                doshare(Wechat.NAME);
                dismiss();
                break;
            case R.id.tv_qq:
                doshare(QQ.NAME);
                dismiss();
                break;
            case R.id.tv_qq_zcon:
                doshare(QZone.NAME);
                dismiss();
                break;
            case R.id.tv_friend:
                doshare(WechatMoments.NAME);
                dismiss();
                break;
            case R.id.tv_copy_link:
                if (copyLinkUrl != null) {
                    //获取剪贴板管理器：
                    ClipboardManager cm = (ClipboardManager) mContext.getSystemService(Context.CLIPBOARD_SERVICE);
                    // 创建普通字符型ClipData
                    ClipData mClipData = ClipData.newPlainText("Label", copyLinkUrl);
                    // 将ClipData内容放到系统剪贴板里。
                    cm.setPrimaryClip(mClipData);
                    ToastUtil.showShort("复制成功");
                } else {
                    ToastUtil.showShort("链接地址为空");
                }

                break;
            case R.id.tv_more_cancel:
                dismiss();
                break;
        }
    }

    public void doshare(String platform) {
        if (imageUrl == null) {
            ToastUtil.showShort("海报为空");
            return;
        }
        final OnekeyShare oks = new OnekeyShare();
        String title = "";
        String titleUrl = "";

        String describe = "";//摘要
        //指定分享的平台，如果为空，还是会调用九宫格的平台列表界面
        if (platform != null) {
            oks.setPlatform(platform);
        }
        //关闭sso授权
        oks.disableSSOWhenAuthorize();
        if ("SinaWeibo".equals(platform)) {
            oks.setText(title + titleUrl);
        } else {
            oks.setText(describe);
            oks.setUrl(titleUrl);
            oks.setSiteUrl(titleUrl);
            oks.setTitleUrl(titleUrl);
            oks.setTitle(title);
        }
//        oks.setText(text);
        oks.setImageUrl(imageUrl);
        oks.setSite(mContext.getString(R.string.app_name));


        oks.setCallback(new PlatformActionListener() {
            @Override
            public void onComplete(Platform platform, int i, HashMap<String, Object> hashMap) {
//                ToastUtil.showShort("分享成功");注释掉，微信取消分享也跳到了这里
            }

            @Override
            public void onError(Platform platform, int i, Throwable throwable) {
                ToastUtil.showShort("分享失败");
            }

            @Override
            public void onCancel(Platform platform, int i) {
                ToastUtil.showShort("取消分享");
            }
        });

        oks.setCallback(new PlatformActionListener() {
            @Override
            public void onComplete(Platform platform, int i, HashMap<String, Object> hashMap) {
                LogUtils.d("platform=分享成功");
            }

            @Override
            public void onError(Platform platform, int i, Throwable throwable) {
                LogUtils.d("platform=分享失败==" + "  " + throwable.toString() + "   i==" + i);
            }

            @Override
            public void onCancel(Platform platform, int i) {
                LogUtils.d("platform=分享取消=i=" + i);
            }
        });
        //启动分享
        oks.show(mContext);
    }

    private void saveBitmap() {
        PictureFileUtils.saveBitmap(mContext, bitmapSrc, "jpg");
        dismiss();
    }

    public void show(String posterUrl, String copyLinkUrl) {
        this.copyLinkUrl = copyLinkUrl;
        if (posterUrl != null) {
            imageUrl = posterUrl;
            RequestOptions mNormalOptions = new RequestOptions()
                    .fitCenter()
                    .placeholder(R.mipmap.ic_video_rectangle)
                    .error(R.mipmap.ic_video_rectangle)
                    .priority(Priority.HIGH)
                    .diskCacheStrategy(DiskCacheStrategy.NONE);
            Glide.with(mContext).asBitmap().load(posterUrl).apply(mNormalOptions).into(new SimpleTarget<Bitmap>() {
                @Override
                public void onResourceReady(@NonNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                    bitmapSrc = resource;
                    if (resource != null) {
                        if (roundAngleImageView != null) {
                            roundAngleImageView.setImageBitmap(resource);
                        }
                    }
                }
            });
        }
        show();
    }
}
