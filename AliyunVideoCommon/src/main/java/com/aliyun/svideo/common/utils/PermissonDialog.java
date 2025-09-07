package com.aliyun.svideo.common.utils;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.Gravity;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import com.aliyun.svideo.common.R;

public class PermissonDialog extends Dialog {

    /**
     * 权限
     */
    public static final String STORAGE_PERMISSION = "storage_permission";
    public static final String CAMERA_PERMISSION = "camera_permission";
    public static final String AUDIO_PERMISSION = "audio_permission";
    public static final String LOCATION_PERMISSION = "location_permission";
    public static final String STORAGE_AUDIO_PERMISSION= "storage_audio_permission";
    public static final String PERMISSION_CAMERA_AUDIO= "camera_audio_permission";


    private Context mContext;
    private String permissonType;
    private TextView mTvTitle;
    private TextView mTvSubTitle;

    private static PermissonDialog instance;

    private PermissonDialog(Context context, String permissonType) {
        super(context, R.style.TipDialog);
        this.mContext = context;
        this.permissonType = permissonType;
    }

    public static PermissonDialog getInstance(Context context, String permissonType) {
        if (instance == null) {
            instance = new PermissonDialog(context, permissonType);
        }
        return instance;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialog_permisson);
        Window window = getWindow();
        window.setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
        window.setGravity(Gravity.TOP);
        mTvTitle = findViewById(R.id.tv_title);
        mTvSubTitle = findViewById(R.id.tv_subtitle);
        setPermission();
    }

    private void setPermission() {
        switch (permissonType) {
            case STORAGE_PERMISSION:
                mTvTitle.setText("存储权限使用说明");
                mTvSubTitle.setText("海客新闻访问您的图片和视频，如不授权将无法发布内容及保存作品");
                break;
            case CAMERA_PERMISSION:
                mTvTitle.setText("相机权限使用说明");
                mTvSubTitle.setText("用于拍照、录制视频、修改个人信息、意见反馈及扫一扫等场景使用");
                break;
            case AUDIO_PERMISSION:
                mTvTitle.setText("录音及麦克风权限使用说明");
                mTvSubTitle.setText("用于拍摄、视频等发布内容的场景");
                break;
            case LOCATION_PERMISSION:
                mTvTitle.setText("定位权限使用说明");
                mTvSubTitle.setText("用于向你提供更精准的内容服务、发表评论、发布照片/视频作品等功能场景");
                break;
            case STORAGE_AUDIO_PERMISSION:
                mTvTitle.setText("存储、录音及麦克风权限使用说明");
                mTvSubTitle.setText("海客新闻访问您的图片和视频，如不授权将无法发布内容及保存作品，用于拍摄、视频等发布内容的场景");
                break;
            case PERMISSION_CAMERA_AUDIO:
                mTvTitle.setText("拍摄、录制、录音权限使用说明");
                mTvSubTitle.setText("用于拍摄、视频等发布内容的场景");
                break;
        }
    }


    public void show() {
        super.show();
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                releaseInstance();
            }
        }, 6000);
    }


    public static void releaseInstance() {
        if (instance != null) {
            instance.dismiss();
            instance = null;
        }
    }
}
