package com.lcworld.haiwainet.framework.widget;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.lcworld.haiwainet.R;


/**
 * Author      : <Dr_dong>
 * Date        : 2018/9/25
 * Description :
 */
public class MyProgressDialog extends Dialog {
    private TextView info;
    private Context context;

    public MyProgressDialog(Context context) {
        super(context, R.style.ProgressDia);
        this.context = context;
        initView();
    }

    private void initView() {
        setCanceledOnTouchOutside(false);
        View view = View.inflate(context, R.layout.dialog_progress, null);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                (int) (Resources.getSystem().getDisplayMetrics().density * 100),
                (int) (Resources.getSystem().getDisplayMetrics().density * 100));
        this.setContentView(view, params);
    }

}
