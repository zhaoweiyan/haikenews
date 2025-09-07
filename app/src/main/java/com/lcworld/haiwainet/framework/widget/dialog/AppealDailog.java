package com.lcworld.haiwainet.framework.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.widget.itface.IResult;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.bigpic.SendDongTaiDialog;
import com.lcworld.haiwainet.ui.mine.view.textalign.JustTextView;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.sirit.android.support.lib.extention.ContextExtentionKt;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

public class AppealDailog extends Dialog {

    private Boolean isUgc = true;
    @BindView(R.id.rk_background)
    RelativeLayout rkBackeground;
    @BindView(R.id.tv_appeal_message)
    JustTextView tvAppealMessage;
    @BindView(R.id.tv_appeal)
    TextView tvAppeal;
    @BindView(R.id.tv_title)
    TextView tvTitle;

    private Context mContext;
    private IResult iResult;

    public AppealDailog(@NonNull Context context, String message, Boolean isUgc) {
        super(context, R.style.dialog_update);
        this.mContext = context;
        this.isUgc = isUgc;
        initView(message);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


    }

    private void initView(String message) {
        View view = LayoutInflater.from(mContext).inflate(R.layout.dialog_appeal, null);
        ButterKnife.bind(this, view);
        setContentView(view);
        StringUtil.setViewGray(view);
        Drawable drawable01 = ContextExtentionKt.createShapeDrawable(mContext, ContextExtentionKt.dp2px(mContext, 2f), ContextExtentionKt.color(mContext, R.color.white));
        rkBackeground.setBackground(drawable01);

        StringUtil.setTypeFaceBold(tvTitle, mContext);
        setCanceledOnTouchOutside(false);// 设置点击屏幕Dialog不消失
        setCancelable(false);
        String str = "当前账户因“" + StringUtil.setStrText(message) + "”已被禁用，无法登录，如有疑问点击下方“我要申诉”进行反馈，我们会尽快处理。";
        StringUtil.setTextChange(mContext, tvAppealMessage, str, message);
//
        Window dialogWindow = getWindow();
        WindowManager.LayoutParams params = dialogWindow.getAttributes();
        int statusBarHeight = AppUtils.getStatusBarHeight(mContext);
        int NavigationBarHeight = AppUtils.getNavigationBarHeight(mContext);
        LogUtils.d("getStatusBarHeight=="+statusBarHeight+"  "+NavigationBarHeight);
        params.y = -(statusBarHeight/2 );
        dialogWindow.setAttributes(params);
        dialogWindow.setGravity(Gravity.CENTER);
    }

    @OnClick({R.id.tv_giveup, R.id.tv_appeal})
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.tv_giveup:
                dismiss();
                break;
            case R.id.tv_appeal:
                IntentProtocolActivity();
                dismiss();
                break;
        }
    }

    public void IntentProtocolActivity() {
        if (!isUgc) {
            TransitIntent.intentAppeal(false);
        } else {
            TransitIntent.intentAppeal(true);
        }
        if (iResult != null) {
            iResult.sucess();
        }
//        if (mContext instanceof LoginRegisterActivity) {
//            ((LoginRegisterActivity) mContext).showAppeal();
//        } else if (mContext instanceof PasswordLoginActivity) {
//            ((PasswordLoginActivity) mContext).showAppeal();
//        } else {
//            showAppeal();
//        }
    }

    public void setOnResult(IResult iResult) {
        this.iResult = iResult;
    }

    /**
     * 去申诉
     */
    public void showAppeal() {
        SendDongTaiDialog sendDongTaiDialog = new SendDongTaiDialog(mContext);
        sendDongTaiDialog.setButtonTextShow("个人账号", "海客号", "取消");
        sendDongTaiDialog.setmDialogClickListener(new SendDongTaiDialog.DialogClickListener() {
            @Override
            public void onClick(int id) {
                if (id == R.id.btn_take_photo) {
                    TransitIntent.intentAppeal(true);
                } else if (id == R.id.btn_pick_photo) {
                    TransitIntent.intentAppeal(false);
                }
                sendDongTaiDialog.dismiss();
            }
        });
        sendDongTaiDialog.show();
    }
}
