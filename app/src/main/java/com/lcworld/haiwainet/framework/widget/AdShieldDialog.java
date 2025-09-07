package com.lcworld.haiwainet.framework.widget;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;

import com.google.gson.Gson;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.bean.ReportRequestBean;
import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdBean;
import com.lcworld.haiwainet.ui.main.bean.ShieldItemDataBean;
import com.lcworld.haiwainet.ui.main.bean.ShieldItemDataResponse;
import com.lcworld.haiwainet.ui.nearby.listener.ShieldListener;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.zhy.view.flowlayout.FlowLayout;
import com.zhy.view.flowlayout.TagAdapter;
import com.zhy.view.flowlayout.TagFlowLayout;
import com.zhy.view.flowlayout.TagView;

import java.util.ArrayList;
import java.util.List;

import butterknife.ButterKnife;
import rx.Subscriber;

public class AdShieldDialog extends Dialog implements View.OnClickListener {
    private ShieldListener listener;
    private Context context;
    /**
     * 订单id  用来举报接口
     */
    private long orderId;
    /**
     * 物料id，用来不感兴趣接口
     */
    private int materialId;

    private int position;
    private View linUninterest, linReport, ivArrowTop, ivArrowBottom;
    private ReportDialog reportDialog;
    private AdBean adBean;

    public AdShieldDialog(Context context) {
        super(context, R.style.common_dialog);
        this.context = context;
        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View view = inflater.inflate(R.layout.dialog_ad_shield, null);
        setContentView(view);
        linUninterest = findViewById(R.id.lin_uninterest);
        linReport = findViewById(R.id.lin_report);
        ivArrowTop = findViewById(R.id.iv_arrow_top);
        ivArrowBottom = findViewById(R.id.iv_arrow_bottom);
        linUninterest.setOnClickListener(this);
        linReport.setOnClickListener(this);
    }


    public void isArrowTop(Boolean isArrowTop) {
        ivArrowTop.setVisibility(isArrowTop ? View.VISIBLE : View.GONE);
        ivArrowBottom.setVisibility(isArrowTop ? View.GONE : View.VISIBLE);
    }

    /**
     * 订单id是举报，物料id是不感兴趣
     *
     * @param orderId
     * @param materialId
     */
    public void setContentId(long orderId, int materialId, int position) {
        this.orderId = orderId;
        this.materialId = materialId;
        this.position = position;
    }

    public void setShieldListener(ShieldListener listener) {
        this.listener = listener;
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.lin_uninterest:
                newsUninterest();
                break;
            case R.id.lin_report:
                reportAd();
                break;
        }
    }

    /**
     * 举报使用广告的举报，和新闻的举报使用不同的接口
     */
    private void reportAd() {
        if (UserData.getNowToken() != null) {
            if (reportDialog == null) {
                reportDialog = new ReportDialog(context);
            }
            if (adBean != null) {
                ReportRequestBean reportRequestBean = ReportRequestBean.getInstance();
                reportRequestBean.setContentId(StringUtil.setIntText(adBean.getOrderId() + ""));
                reportRequestBean.setContentType(Constants.TYPE_AD);
                reportRequestBean.setMaterialType("advert");
                reportDialog.show(reportRequestBean);
            }
            dismiss();
        } else {
            TransitIntent.intentLoginActivity(context, Constants.TYPE_AD);
            dismiss();
        }
    }

    private void newsUninterest() {

        if (UserData.getNowToken() == null) {
            TransitIntent.intentLoginActivity(context, Constants.TYPE_AD);
            dismiss();
            return;
        }
        RetrofitUtils.getBaseAppInstance().newsUninterestAdvert(materialId+"").subscribe(new Subscriber<BaseResponse>() {
            @Override
            public void onCompleted() {
            }

            @Override
            public void onError(Throwable e) {
            }

            @Override
            public void onNext(BaseResponse mResponse) {
                if (mResponse == null) {
                    return;
                }
                if (!"200".equals(mResponse.getCode())) {
                    ToastUtil.showShort(mResponse.getMessage());
                    return;
                }
                if (listener != null) {
                    listener.shield(position);
                }
                dismiss();
            }
        });
    }

    public void show(AdBean adBean) {
        this.adBean = adBean;
        show();
    }
}

