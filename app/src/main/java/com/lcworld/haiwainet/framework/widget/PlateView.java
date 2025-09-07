package com.lcworld.haiwainet.framework.widget;

import android.Manifest;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.core.app.ActivityCompat;

import com.bumptech.glide.Glide;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.ScreenUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.ui.home.bean.ChildChannelBean;
import com.lcworld.haiwainet.ui.home.bean.TemplateTypeBean;
import com.lcworld.haiwainet.ui.utils.TransitIntent;

public class PlateView extends LinearLayout implements View.OnClickListener {
    private int size;
    private Context context;
    private ChildChannelBean bean;
    public static final int REQUEST_CALL_NUM = 10111; //拨号请求码

    public PlateView(Context context, int size) {
        super(context);
        this.context = context;
        this.size = size;
        init();
    }

    private CircleImageView imageView;
    private TextView tvPlateName;

    private void init() {
        setOnClickListener(this);
        setOrientation(VERTICAL);
        setGravity(Gravity.CENTER);
        imageView = new CircleImageView(context);
        addView(imageView, new LinearLayout.LayoutParams(size, size));
        tvPlateName = new TextView(context);
        tvPlateName.setGravity(Gravity.CENTER);
        tvPlateName.setTextSize(12f);
        tvPlateName.setTextColor(Color.parseColor("#434448"));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ScreenUtil.dip2px(context, 48), -2);
        layoutParams.topMargin = ScreenUtil.dip2px(context, 3);
        addView(tvPlateName, layoutParams);
    }

    public void setData(ChildChannelBean bean) {
        this.bean = bean;
        if (bean == null) {
            return;
        }
        tvPlateName.setText(bean.getColumnName());
        if (StringUtil.isNotNull(bean.getImg())) {
//            GlideUtil.showImage(GlideUtil.mDefaultplatOptions, urls, ivNewsImag);
            Glide.with(context).load(bean.getImg()).apply(GlideUtil.mDefaultplatOptions).into(imageView);
        } else {
            Glide.with(context).load(R.mipmap.studyabroad_defalut).into(imageView);
        }
    }

    @Override
    public void onClick(View v) {
        TemplateTypeBean templateTypeBean = bean.getTemplateTypeBean();
//        liuxueIndex海课留学
//       lvyouIndex海课旅游
        Bundle bundle = new Bundle();

        if (templateTypeBean != null && !TextUtils.isEmpty(templateTypeBean.getTemplateType())) {
            String templateType = StringUtil.setStrText(templateTypeBean.getTemplateType());
            String rootType = StringUtil.setStrText(templateTypeBean.getRootType());
            switch (rootType) {
                case Constants.JUMP_ROOT_HOME:
                case Constants.JUMP_ROOT_VIDEO:
                    TransitIntent.intentMainActivity(rootType, templateType, null);
                    break;
                case Constants.JUMP_ROOT_DETAIL:
                    TransitIntent.intentTemplteTypeDetail(templateTypeBean);
                    break;
                case Constants.JUMP_FIND_CIRCLE:
                    TransitIntent.intentFindCircleActivtiy(null, null, 0, false);
                    break;
                case Constants.JUMP_ROOT_LIST:
                    templateRootType(bundle, templateType);
                    break;
            }
        } else {
            bundle.putString("title", bean.getColumnName());
            bundle.putString("columnId", bean.getColumnId());
            TransitIntent.intentDiscoverDetailsAty(bundle);
        }
    }

    private void templateRootType(Bundle bundle, String templateType) {
        TemplateTypeBean templateTypeBean = bean.getTemplateTypeBean();
        switch (templateType) {
            case Constants.JUMP_ANQUANTIXING:
                if (templateTypeBean.getIsH5().equals("true")) {
                    bundle.putString("outLinkUrl", StringUtil.setStrText(templateTypeBean.getUrl()));
                    bundle.putString("title", StringUtil.setStrText(templateTypeBean.getTitle()));
                    bundle.putString("describe", StringUtil.setStrText(templateTypeBean.getSummary()));
                    bundle.putString("icon", StringUtil.setStrText(templateTypeBean.getIcon()));
                    TransitIntent.intentConsulWebViewActivity(bundle);
                }
                break;
            case Constants.JUMP_SOS:
                if (!TextUtils.isEmpty(templateTypeBean.getSosPhone())) {
                    call(templateTypeBean.getSosPhone());
                }
                break;
            default:
                bundle.putString("title", bean.getColumnName());
                bundle.putString("columnId", String.valueOf(bean.getColumnCode()));
                bundle.putString("templateType", templateTypeBean.getTemplateType());
                bundle.putString("contentType", StringUtil.setStrText(templateTypeBean.getContentType()));
                TransitIntent.intentDiscoverDetailsAty(bundle);
                break;
        }
    }

    private void call(String phoneNum) {
        Intent callIntent = new Intent(Intent.ACTION_CALL);
        callIntent.setData(Uri.parse("tel:" + phoneNum));
        if (ActivityCompat.checkSelfPermission(context, Manifest.permission.CALL_PHONE) != PackageManager.PERMISSION_GRANTED) {
            // 安卓6.0 需要动态授权
            ActivityCompat.requestPermissions((Activity) context, new String[]{Manifest.permission.CALL_PHONE}, REQUEST_CALL_NUM);
        }
        if (ActivityCompat.checkSelfPermission(context,
                Manifest.permission.CALL_PHONE)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions((Activity) context, new String[]{Manifest.permission.CALL_PHONE}, REQUEST_CALL_NUM);
        } else {
            try {
                context.startActivity(callIntent);
            } catch (SecurityException e) {
                e.printStackTrace();
            }
        }
    }
}