package com.lcworld.haiwainet.ui.huodong.widget;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.ui.utils.Utils;
import com.sirit.android.support.lib.extention.ContextExtentionKt;

/**
 * @author kai.w
 * @des $des
 */
public class CommonDialog extends Dialog {
    private Context mContext;
    private String mTitle;
    private String mSubTitle;
    private String mDesc;
    private String mLeftBtnText;
    private String mRightBtnText;
    private View.OnClickListener mPositiveClickListener;
    private View.OnClickListener mNegativeClickListener;
    private TextView mTvTitle;
    private TextView mTvSubTitle;
    private TextView mTvDesc;
    private TextView mTvLeftBtn;
    private View mViewDivider;
    private TextView mTvRightBtn;
    private View mDialogRoot;
    private View mBottomBtn;
    @ColorInt
    private int desColor;
    private View viewDayNight;

    CommonDialog(@NonNull Context context, Builder builder) {
        super(context, R.style.common_dialog);
        this.mContext = context;
        this.mTitle = builder.mTitle;
        this.mSubTitle = builder.mSubTitle;
        this.mDesc = builder.mDesc;
        this.desColor = builder.desColor;
        this.mLeftBtnText = builder.mLeftBtnText;
        this.mRightBtnText = builder.mRightBtnText;
        this.mPositiveClickListener = builder.mPositiveClickListener;
        this.mNegativeClickListener = builder.mNegativeClickListener;
    }

    public CommonDialog(@NonNull Context context, int themeResId) {
        super(context, themeResId);
    }

    protected CommonDialog(@NonNull Context context, boolean cancelable, @Nullable OnCancelListener cancelListener) {
        super(context, cancelable, cancelListener);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.dialog_common);
        Window window = getWindow();
        window.setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
        window.setGravity(Gravity.CENTER);

        setCancelable(true);


        mDialogRoot = findViewById(R.id.dialogRoot);
        mTvTitle = findViewById(R.id.tvDialogTitle);
        StringUtil.setTypeFaceBold(mTvTitle, mContext);
        mTvSubTitle = findViewById(R.id.tvDialogSubTitle);
        mTvDesc = findViewById(R.id.tvDialogDesc);
        mTvLeftBtn = findViewById(R.id.tvDialogLeftBtn);
        StringUtil.setTypeFaceBiao(mTvLeftBtn, mContext);
        mViewDivider = findViewById(R.id.viewDivider);
        mTvRightBtn = findViewById(R.id.tvDialogRightBtn);
        mBottomBtn = findViewById(R.id.llBottomBtn);
        viewDayNight = findViewById(R.id.view_day_night);

        Drawable drawable01 = ContextExtentionKt.createShapeDrawable(mContext, ContextExtentionKt.dp2px(mContext, 2f), ContextExtentionKt.color(mContext, R.color.white));
        mDialogRoot.setBackground(drawable01);

        float[] floats = {
                0f,
                0f,
                0f,
                0f,
                ContextExtentionKt.dp2px(mContext, 2f),
                ContextExtentionKt.dp2px(mContext, 2f),
                ContextExtentionKt.dp2px(mContext, 2f),
                ContextExtentionKt.dp2px(mContext, 2f)
        };

        Drawable drawable02 = ContextExtentionKt.createShapeDrawable(mContext, floats, ContextExtentionKt.color(mContext, R.color.white));
        mBottomBtn.setBackground(drawable02);


        if (TextUtils.isEmpty(mTitle)) {
            mTvTitle.setVisibility(View.GONE);
        } else {
            mTvTitle.setVisibility(View.VISIBLE);
            mTvTitle.setText(mTitle);
        }

        if (TextUtils.isEmpty(mSubTitle)) {
            mTvSubTitle.setVisibility(View.GONE);
        } else {
            mTvSubTitle.setVisibility(View.VISIBLE);
            mTvSubTitle.setText(mSubTitle);
        }

        if (TextUtils.isEmpty(mDesc)) {
            mTvDesc.setVisibility(View.GONE);
        } else {
            mTvDesc.setVisibility(View.VISIBLE);
            mTvDesc.setText(mDesc);
            mTvDesc.setTextColor(desColor);
        }

        if (TextUtils.isEmpty(mLeftBtnText)) {
            mTvLeftBtn.setVisibility(View.GONE);
        } else {
            mTvLeftBtn.setVisibility(View.VISIBLE);
            mTvLeftBtn.setText(mLeftBtnText);
            mTvLeftBtn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dismiss();
                    if (mNegativeClickListener != null) {
                        mNegativeClickListener.onClick(v);
                    }
                }
            });
        }

        if (TextUtils.isEmpty(mRightBtnText)) {
            mViewDivider.setVisibility(View.GONE);
            mTvRightBtn.setVisibility(View.GONE);
        } else {
            mTvRightBtn.setVisibility(View.VISIBLE);
            mTvRightBtn.setText(mRightBtnText);
            mTvRightBtn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dismiss();
                    if (mPositiveClickListener != null) {
                        mPositiveClickListener.onClick(v);
                    }
                }
            });
        }

        setDayNight();
    }

    public void setDayNight() {
        SharedPrefHelper instance = SharedPrefHelper.getInstance(mContext);
        int dayNightMode = instance.getDayNightMode();
        //是否是夜间模式
        if (viewDayNight != null) {
            if (dayNightMode == 1 && Utils.isIsDayNight()) {
                viewDayNight.setVisibility(View.VISIBLE);
            } else {
                viewDayNight.setVisibility(View.GONE);
            }
        }

    }

    public static class Builder {
        private Context mContext;
        private String mTitle = "";
        private String mSubTitle = "";
        private String mDesc = "";
        private String mLeftBtnText = "";
        private String mRightBtnText = "";
        private View.OnClickListener mPositiveClickListener;
        private View.OnClickListener mNegativeClickListener;
        @ColorInt
        private int desColor;

        public Builder(Context context) {
            this.mContext = context;
            this.desColor = context.getResources().getColor(R.color.color_8D8E91);
        }

        public Builder setDesColor(@ColorInt int color) {
            this.desColor = color;
            return this;
        }

        public Builder setTitle(String mTitle) {
            this.mTitle = mTitle;
            return this;
        }

        public Builder setSubTitle(String mSubTitle) {
            this.mSubTitle = mSubTitle;
            return this;
        }

        public Builder setDesc(String mDesc) {
            this.mDesc = mDesc;
            return this;
        }

        public Builder setLeftBtnText(String mLeftBtnText) {
            this.mLeftBtnText = mLeftBtnText;
            return this;
        }

        public Builder setRightBtnText(String mRightBtnText) {
            this.mRightBtnText = mRightBtnText;
            return this;
        }

        public Builder setPositiveClickListener(View.OnClickListener positiveClickListener) {
            this.mPositiveClickListener = positiveClickListener;
            return this;
        }

        public Builder setNegativeClickListener(View.OnClickListener negativeClickListener) {
            this.mNegativeClickListener = negativeClickListener;
            return this;
        }

        public CommonDialog builder() {
            return new CommonDialog(mContext, this);
        }
    }
}
