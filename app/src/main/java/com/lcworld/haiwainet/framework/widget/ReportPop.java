package com.lcworld.haiwainet.framework.widget;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.bean.ReportRequestBean;
import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.framework.util.ToastUtil;

import java.util.Timer;
import java.util.TimerTask;

/**
 * Created by gaoj on 2018/3/1.
 */

public class ReportPop extends PopupWindow implements View.OnClickListener {
    private EditText editText;
    private ImageView btnBack;
    private TextView tvCommit;
    private Context context;
    private LayoutInflater inflater;
    private View view;
    private String reportId;
    private int type;
    private String contentId;
    private ReportRequestBean reportRequestBean;

    public ReportPop(Context context) {
        this.context = context;
        inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        view = inflater.inflate(R.layout.report_pop_layout, null);
        initViews();
    }

    private void initViews() {
        editText = (EditText) view.findViewById(R.id.report_edit_input_content);
        btnBack = (ImageView) view.findViewById(R.id.report_pop_back);
        tvCommit = (TextView) view.findViewById(R.id.report_pop_submit);
        btnBack.setOnClickListener(this);
        tvCommit.setOnClickListener(this);


        setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);

        this.setContentView(view);
        this.setWidth(ViewGroup.LayoutParams.MATCH_PARENT);
        this.setHeight(ViewGroup.LayoutParams.WRAP_CONTENT);
        this.setFocusable(true);
        this.setAnimationStyle(R.style.AnimBottom);
        ColorDrawable dw = new ColorDrawable(0xb0000000);
        this.setBackgroundDrawable(dw);
        editText.setFocusable(true);
        editText.setFocusableInTouchMode(true);
    }

    @Override
    public void onClick(View v) {
        InputMethodManager imm = (InputMethodManager) context.getSystemService(Context.INPUT_METHOD_SERVICE);

        switch (v.getId()) {
            case R.id.report_pop_back:
                imm.hideSoftInputFromWindow(v.getWindowToken(), 0); //强制隐藏键盘
                dismiss();
                break;
            case R.id.report_pop_submit:
                if (TextUtils.isEmpty(editText.getText().toString())) {
                    ToastUtil.showShort("请填写举报内容");
                    return;
                }
//                imm.hideSoftInputFromWindow(v.getWindowToken(), 0); //强制隐藏键盘
                report(editText.getText().toString());
                dismiss();
                break;
        }

    }

    private Timer timer;

    public void show(ReportRequestBean reportRequestBean) {
        this.reportRequestBean = reportRequestBean;
        showAtLocation(view, Gravity.BOTTOM, 0, 0);
        if (!TextUtils.isEmpty(editText.getText().toString())) {
            editText.setText("");
        }
        if (timer == null) {
            timer = new Timer();
        }
        timer.schedule(new TimerTask() {

            public void run() {
                InputMethodManager inputManager = (InputMethodManager) editText.getContext().getSystemService(Context.INPUT_METHOD_SERVICE);
                inputManager.showSoftInput(editText, 0);
            }

        }, 300);
    }

    @Override
    public void dismiss() {
        if (timer != null) {
            timer = null;
        }
        super.dismiss();
    }

    private void report(String reason) {
        if (reportRequestBean != null) {
            reportRequestBean.setReportReason(reason);
            RetrofitUtils.getBaseAppInstance().report(reportRequestBean).subscribe(new RxSubscriberCallBack<BaseResponse>(null) {

                @Override
                public void onFailed(String message) {

                }

                @Override
                public void onSuccess(BaseResponse baseResponse) {
                    ToastUtil.showShort("举报成功");
                }

            });
        }

    }
}
