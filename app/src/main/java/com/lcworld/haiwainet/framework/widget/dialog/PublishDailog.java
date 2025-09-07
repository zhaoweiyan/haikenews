package com.lcworld.haiwainet.framework.widget.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;

import androidx.annotation.NonNull;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.gaosiutil.UtilBitmap;
import com.lcworld.haiwainet.framework.widget.gaosiutil.UtilScreenCapture;

/**
 * Created by zhao
 */
public class PublishDailog extends Dialog implements View.OnClickListener {
    private Activity mContext;
    private RelativeLayout llCancle;
    private MyCallBack callBack;
    private ImageView ivPublish, ivActivity, ivPublishVideo;
    private RelativeLayout rlRoot;

    public PublishDailog(@NonNull Activity context, int themeResId, MyCallBack callBack) {
        super(context, themeResId);
        this.mContext = context;
        this.callBack = callBack;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initView();
    }

    private void initView() {
//        LayoutInflater inflater = (LayoutInflater) mContext.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
//        if(view==null){
//            view = inflater.inflate(R.layout.dialog_main, null);
//            view.setVisibility(View.VISIBLE);
//        }
        setContentView(R.layout.dialog_main);
        StringUtil.setViewGray(getWindow().getDecorView());
        ImageView ivBg = findViewById(R.id.iv_bg);
        ivPublish = findViewById(R.id.iv_publish);
        ivPublish.setOnClickListener(this);
        ivActivity = findViewById(R.id.iv_activity);
        ivActivity.setOnClickListener(this);
        ivPublishVideo = findViewById(R.id.iv_publish_video);
        ivPublishVideo.setOnClickListener(this);

        rlRoot = findViewById(R.id.rl_root);
        llCancle = findViewById(R.id.ll_cancle);
        llCancle.setOnClickListener(this);
        Bitmap bitmap = UtilScreenCapture.getDrawing(mContext);
        if (bitmap != null) {
            // 将截屏Bitma放入ImageView
            ivBg.setImageBitmap(bitmap);
            // 将ImageView进行高斯模糊【25是最高模糊等级】【0x77000000是蒙上一层颜色，此参数可不填】
//            UtilBitmap.blurImageView(mContext, ivBg, 25, 0xCCffffff);
            UtilBitmap.blurImageView(mContext, ivBg, 25, 0xCCffffff);
        } else {
            // 获取的Bitmap为null时，用半透明代替
            ivBg.setBackgroundColor(0xCCffffff);
        }
        Window window = getWindow();
        window.setType(WindowManager.LayoutParams.TYPE_APPLICATION_PANEL);
        window.setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        window.setGravity(Gravity.CENTER);
        setCanceledOnTouchOutside(false);// 设置点击屏幕Dialog不消失
        setCancelable(false);
        WindowManager windowManager = ((Activity) mContext).getWindowManager();
        Display display = windowManager.getDefaultDisplay();
        WindowManager.LayoutParams lp = getWindow().getAttributes();
        window.getDecorView().setPadding(0, 0, 0, 0);
        lp.width = display.getWidth();
        lp.height = display.getHeight();
        window.setAttributes(lp);

    }


    public void setActivityIsVisible(Boolean isVisible) {
        ivActivity.setVisibility(isVisible ? View.VISIBLE : View.GONE);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.iv_publish:
                callBack.novelty();
                dismiss();
                break;
            case R.id.iv_activity:
                callBack.huodong();
                dismiss();
                break;
            case R.id.iv_publish_video:
                callBack.video();
                dismiss();
                break;
            case R.id.ll_cancle:
                dismiss();
                break;
            default:
                break;
        }
    }

    @Override
    public void show() {
        super.show();
    }

    public interface MyCallBack {
        void novelty();

        void huodong();

        void video();

        void dismiss();
    }
}
