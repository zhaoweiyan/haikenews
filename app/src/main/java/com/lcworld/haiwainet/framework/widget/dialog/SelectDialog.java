package com.lcworld.haiwainet.framework.widget.dialog;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

import com.lcworld.haiwainet.R;

import butterknife.BindView;
import butterknife.ButterKnife;

/**
 * Description : 提示弹框
 */
public class SelectDialog extends DialogFragment {

    @BindView(R.id.tv_dialog_title)
    TextView titleTextView;
    @BindView(R.id.tv_dialog_middle)
    TextView middleTextView;
    @BindView(R.id.tv_google)
    TextView tv_google;
    @BindView(R.id.ll_dialog_select)
    LinearLayout selectLayout;
    @BindView(R.id.tv_dialog_left)
    TextView leftTextView;
    @BindView(R.id.tv_dialog_right)
    TextView rightTextView;
    private Context mContext;
    private String titleStr;
    private String middleStr;
    private Boolean isWithDraw = false;


    public static SelectDialog newInstance(Context Context, String titleStr, String middleStrStr, Boolean isWithDraw) {
        SelectDialog fragment = new SelectDialog();
        fragment.setCancelable(false);
        fragment.titleStr = titleStr;
        fragment.middleStr = middleStrStr;
        fragment.isWithDraw = isWithDraw;
        fragment.mContext = Context;
        return fragment;
    }

    @Override
    public void onActivityCreated(Bundle savedInstanceState) {
        getDialog().getWindow().requestFeature(Window.FEATURE_NO_TITLE);
        super.onActivityCreated(savedInstanceState);
        getDialog().getWindow().setBackgroundDrawableResource(R.color.transparent);
        getDialog().getWindow().setGravity(Gravity.CENTER);
        getDialog().getWindow().setLayout(WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT);
    }


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.dialog_select, container, false);
        return view;
    }


    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        ButterKnife.bind(this, view);
        initView();
        setListener();
    }

    protected void initView() {
        titleTextView.setText(titleStr);
        if (TextUtils.isEmpty(middleStr)) {
            middleTextView.setVisibility(View.GONE);
            selectLayout.setVisibility(View.VISIBLE);
            tv_google.setVisibility(View.GONE);
        } else {
            middleTextView.setVisibility(View.VISIBLE);
            selectLayout.setVisibility(View.GONE);
            middleTextView.setText(middleStr);
            if ("确定".equals(middleStr)) {
                tv_google.setVisibility(View.VISIBLE);
            } else {
                tv_google.setVisibility(View.GONE);
            }

        }

        if (isWithDraw) {
            tv_google.setVisibility(View.VISIBLE);
            if (tv_google != null) {
                tv_google.setText("账号注销后,将自动清空该账号在包括海客新闻、海客视频、海客号上的所有数据,如已确认要注销账号,请发送邮件至zbs@haiwainet.cn,我们会有专人48小时内与您联系,并在一周内完成账号注销.");
                titleTextView.setTextColor(mContext.getResources().getColor(R.color.c_292D32));
            }
            if (titleTextView != null) {
                titleTextView.setTextSize(16);
                titleTextView.setTypeface(Typeface.SANS_SERIF, Typeface.BOLD);
                titleTextView.setTextColor(mContext.getResources().getColor(R.color.a111010));
            }
        }
    }

    protected void setListener() {
        leftTextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissAllowingStateLoss();
            }
        });
        middleTextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissAllowingStateLoss();
            }
        });
        rightTextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissAllowingStateLoss();
            }
        });
    }

}
