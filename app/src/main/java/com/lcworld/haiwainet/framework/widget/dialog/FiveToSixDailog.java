package com.lcworld.haiwainet.framework.widget.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.ui.utils.TransitIntent;

import butterknife.ButterKnife;
import butterknife.OnClick;

/**
 * Created by zhao
 */
public class FiveToSixDailog extends Dialog {

    private Activity loginActivity;

    public FiveToSixDailog(@NonNull Activity loginActivity) {
        super(loginActivity, R.style.dialog_update);
        this.loginActivity = loginActivity;
        initView();
    }

    private void initView() {
        LayoutInflater inflater = (LayoutInflater) loginActivity.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View view = inflater.inflate(R.layout.dialog_five_six, null);
        ButterKnife.bind(this, view);
        TextView tv_text = (TextView) view.findViewById(R.id.tv_text);
        StringUtil.setTypeFaceBold(tv_text, loginActivity);

        setContentView(view);
        setCanceledOnTouchOutside(true);// 设置点击屏幕Dialog不消失
        setCancelable(true);
        Window window = getWindow();
        window.setType(WindowManager.LayoutParams.TYPE_APPLICATION_PANEL);
        window.setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);

        WindowManager windowManager = loginActivity.getWindowManager();
        Display display = windowManager.getDefaultDisplay();
        WindowManager.LayoutParams lp = getWindow().getAttributes();
        lp.width = (int) (display.getWidth()); //设置宽度
        getWindow().setAttributes(lp);

    }

    @OnClick({R.id.tv_tochange, R.id.iv_close})
    public void click(View v) {
        switch (v.getId()) {
            case R.id.iv_close:
                dismiss();
                break;
            case R.id.tv_tochange:
//                TransitIntent.getInstance().intentVerifyPhone(Constants.Verify_Modify_Pwd);
                TransitIntent.intentLoginRegister(-1);
                dismiss();
                loginActivity.finish();
                break;
        }
    }
}
