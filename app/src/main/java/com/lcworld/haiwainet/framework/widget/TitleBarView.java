package com.lcworld.haiwainet.framework.widget;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.ColorInt;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.StringUtil;


/**
 * 标题栏
 */
public class TitleBarView extends RelativeLayout {

    private float rightTextSize;
    private int bgcolor;   // 背景颜色
    private String name;    // 标题名称
    private int leftImage;    // 左侧图片
    private int leftCircleImage;    // 左侧圆图片
    private int rightImage;    // 右侧图片
    private String rightText;    // 右侧文本
    private int rightTextColor;        //右侧文本颜色

    private View titlebar_view;
    private TextView titlebar_name;
    private RelativeLayout titlebar_left;
    private ImageView titlebar_leftImage;
    private RelativeLayout titlebar_right;
    private ImageView titlebar_rightImage;
    private TextView titlebar_rightText;
    private int textColor;

    private Context context;
    private View view_line;

    public TitleBarView(Context context, AttributeSet attrs) {
        super(context, attrs);
        View.inflate(context, R.layout.titlebar_view, this);
        this.context = context;
        TypedArray typedArray = context.obtainStyledAttributes(attrs, R.styleable.TitleBarView);
        bgcolor = typedArray.getColor(R.styleable.TitleBarView_bgcolor, 0xFFFFFFFF);
        name = typedArray.getString(R.styleable.TitleBarView_name);
        textColor = typedArray.getColor(R.styleable.TitleBarView_myTextColor, 0xFF333333);
        leftImage = typedArray.getResourceId(R.styleable.TitleBarView_leftImage, 0);
        leftCircleImage = typedArray.getResourceId(R.styleable.TitleBarView_leftCircleImage, 0);
        rightImage = typedArray.getResourceId(R.styleable.TitleBarView_rightImage, 0);
        rightText = typedArray.getString(R.styleable.TitleBarView_rightText);
        rightTextColor = typedArray.getColor(R.styleable.TitleBarView_rightTextColor, 0xFF222222);
        rightTextSize = typedArray.getFloat(R.styleable.TitleBarView_rightTextSize, 13);
        typedArray.recycle();
        initViews();
        setTitleStyle();
    }

    public void initViews() {
        titlebar_view = findViewById(R.id.titlebar_view);
        titlebar_name = (TextView) findViewById(R.id.titlebar_name);
        titlebar_left = (RelativeLayout) findViewById(R.id.titlebar_left);
        titlebar_leftImage = (ImageView) findViewById(R.id.titlebar_leftImage);
        titlebar_right = (RelativeLayout) findViewById(R.id.titlebar_right);
        titlebar_rightImage = (ImageView) findViewById(R.id.iv_rightImage);
        titlebar_rightText = (TextView) findViewById(R.id.titlebar_rightText);
        view_line = (View) findViewById(R.id.view_line);

        StringUtil.setTypeFaceBold(titlebar_name, context);
        titlebar_left.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                InputMethodManager imm = (InputMethodManager)
                        context.getSystemService(Context.INPUT_METHOD_SERVICE);
                imm.hideSoftInputFromWindow(getWindowToken(), 0);
                if (context instanceof Activity) {
                    ((Activity) context).finish();
                }
            }
        });

    }

    public void setLeftListener(OnClickListener listener) {
        titlebar_left.setOnClickListener(listener);
    }

    public void setRightListener(OnClickListener listener) {
        titlebar_right.setOnClickListener(listener);
    }

    public void setLineVisible(int visible) {
        view_line.setVisibility(visible);
    }

    private void setTitleStyle() {
        titlebar_view.setBackgroundColor(bgcolor);
        titlebar_name.setTextColor(textColor);
        if (!TextUtils.isEmpty(name)) {
            titlebar_name.setText(name);
        }
        if (leftImage != 0) {
            titlebar_left.setVisibility(View.VISIBLE);
            titlebar_leftImage.setVisibility(View.VISIBLE);
            titlebar_leftImage.setImageResource(leftImage);
        }
        if (leftCircleImage != 0) {
            titlebar_left.setVisibility(View.VISIBLE);
        }
        if (rightImage != 0) {
            titlebar_right.setVisibility(View.VISIBLE);
            titlebar_rightImage.setImageResource(rightImage);
        }

        if (!TextUtils.isEmpty(rightText)) {
            titlebar_right.setVisibility(View.VISIBLE);
            titlebar_rightText.setVisibility(View.VISIBLE);
            titlebar_rightText.setText(rightText);
            titlebar_rightText.setTextColor(rightTextColor);
            titlebar_rightText.setTextSize(rightTextSize);
        }
    }

    public void setBgcolor(int bgcolor) {
        titlebar_view.setBackgroundColor(bgcolor);
    }

    public void setTitleName(String titleName) {
        if (!TextUtils.isEmpty(titleName)) {
            titlebar_name.setText(titleName);
        }
    }

    public void setTitleNameSize(float size) {
        if (titlebar_name != null) {
            titlebar_name.setTextSize(TypedValue.COMPLEX_UNIT_SP, size);
        }
    }

    public void setTitleNameColor(@ColorInt int color) {
        if (titlebar_name != null) {
            titlebar_name.setTextColor(color);
        }
    }

    public void setTitleBold() {
        if (titlebar_name != null) {
            StringUtil.setTypeFaceBold(titlebar_name, context);
        }
    }

    public void setRightText(String rightText) {
        if (!TextUtils.isEmpty(rightText)) {
            titlebar_right.setVisibility(View.VISIBLE);
            titlebar_rightText.setVisibility(View.VISIBLE);
            titlebar_rightText.setText(rightText);
        }
    }

    public String getRightText() {
        String rightText = titlebar_rightText.getText().toString();
        return rightText;
    }

    public void setRightTextSize() {
        titlebar_rightText.setTextSize(rightTextSize);
    }

    public void setRightTextSize(float size) {
        if (titlebar_rightText != null) {
            titlebar_rightText.setTextSize(TypedValue.COMPLEX_UNIT_SP, size);
        }
    }

    public void setRightTextColor(@ColorInt int color) {
        if (titlebar_rightText != null) {
            titlebar_rightText.setTextColor(color);
        }
    }

    public void setLiftImg(int leftImage) {
        titlebar_left.setVisibility(View.VISIBLE);
        titlebar_leftImage.setImageResource(leftImage);
    }

    public void setRightImg(int rightImage) {
        titlebar_right.setVisibility(View.VISIBLE);
        titlebar_rightImage.setImageResource(rightImage);
        titlebar_rightImage.setVisibility(View.VISIBLE);
        titlebar_rightText.setVisibility(View.GONE);
    }

    public ImageView getImageView() {
        return titlebar_leftImage;
    }

    public void setRightHidden() {
        titlebar_right.setVisibility(View.INVISIBLE);
    }

}
