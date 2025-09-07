package com.lcworld.haiwainet.framework.widget;

import android.content.Context;
import android.util.AttributeSet;

import androidx.appcompat.widget.AppCompatTextView;

/**
 * Author      : <Dr_dong>
 * Date        : 2018/9/26
 * Description : 带字体的TextView
 */
public class MyFontTextView extends AppCompatTextView {
    public static final String TAG = "MyFontTextView";

    public MyFontTextView(Context context) {
        super(context);
        setMyFont();
    }

    public MyFontTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        setMyFont();
    }

    public MyFontTextView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        setMyFont();
    }

    /**
     * 重置字体
     */
    public MyFontTextView setMyFont() {
        float size = getTextSize() / getContext().getResources().getDisplayMetrics().density;
        if (size > 20) {
//            setTypeface(AppManager.typeface85);
        } else if (size <= 20 && size > 12) {
//            setTypeface(AppManager.typeface55);
        } else {
//            setTypeface(AppManager.typeface35);
        }
        return this;
    }

    @Override
    public void setTextSize(float size) {
        super.setTextSize(size);
        setMyFont();
    }
}

