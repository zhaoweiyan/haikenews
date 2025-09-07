package com.lcworld.haiwainet.ui.huodong.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;

import androidx.appcompat.widget.AppCompatEditText;

public class EditTextUnBt extends AppCompatEditText {
    public EditTextUnBt(Context context) {
        super(context);
    }

    public EditTextUnBt(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public EditTextUnBt(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        return false;

    }
}
