package com.lcworld.haiwainet.framework.widget.video;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.DensityUtils;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.ui.home.adapter.BaseViewAdapter;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import org.jetbrains.annotations.NotNull;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

/**
 * @author 86156
 */
public class SpecialCardView extends LinearLayout {

    private Context mContext;
    private int currentPage = 0;
    @BindView(R.id.cover_special)
    ImageView coverSpecial;
    @BindView(R.id.special_name)
    TextView specialName;
    private BaseSearchBean specialSearchBean;
    private BaseViewAdapter adapter;

    public SpecialCardView(Context context) {
        this(context, null);
    }

    public SpecialCardView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public SpecialCardView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.mContext = context;
        initView(context, attrs);
    }


    private void initView(Context context, AttributeSet attrs) {
        handleTypedArray(context, attrs);
        View view = LayoutInflater.from(context).inflate(R.layout.special_view, this, true);
        ButterKnife.bind(this, view);
        initWidthHeight();
    }

    private void initWidthHeight() {
        int threeImageWidth = (AppUtils.getScreenWidth(mContext) - DensityUtils.dip2px(mContext, 48)) / 3;
        int threeImageHeight = threeImageWidth * 146 / 109;
        RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) coverSpecial.getLayoutParams();
        params.width = threeImageWidth;
        params.height = threeImageHeight;
        coverSpecial.setLayoutParams(params);
    }

    private void handleTypedArray(Context context, AttributeSet attrs) {
        if (attrs == null) {
            return;
        }
        TypedArray typedArray = context.obtainStyledAttributes(attrs, R.styleable.Behavior);
        typedArray.recycle();
    }


    @OnClick({R.id.cover_special, R.id.special_name})
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.cover_special:
            case R.id.special_name:
                if (specialSearchBean != null && adapter != null) {
                    adapter.intoSpecial(specialSearchBean);
                }
                break;
        }
    }

    public void setData(@NotNull BaseSearchBean baseSearchBean, BaseViewAdapter baseViewAdapter) {
        if (baseSearchBean == null) {
            return;
        }
        this.adapter = baseViewAdapter;
        specialSearchBean = baseSearchBean;
        specialName.setText(StringUtil.setStrText(baseSearchBean.getTitle()));
        if (baseSearchBean.getCover() != null && baseSearchBean.getCover().get(0) != null) {
            GlideUtil.showImage(baseSearchBean.getCover().get(0), coverSpecial);
        }
    }

}
