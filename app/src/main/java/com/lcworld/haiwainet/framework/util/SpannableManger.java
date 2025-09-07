package com.lcworld.haiwainet.framework.util;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.lcworld.haiwainet.framework.widget.TextViewTouchListener;

public class SpannableManger {
    private String content;
    CallBack callBack;
    private Context context;
    private static SpannableManger spannableManger;

    public SpannableManger(Context context) {

    }


    public static SpannableManger getInstance(Context context) {
        if (spannableManger == null) {
            spannableManger = new SpannableManger(context);
        }
        return spannableManger;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setShow(TextView textView) {
        SpannableString spannableString = new SpannableString(content);
        ClickableSpan clickableSpan1 = new ClickableSpan() {
            @Override
            public void onClick(@NonNull View widget) {
            }

            @Override
            public void updateDrawState(@NonNull TextPaint ds) {
                super.updateDrawState(ds);
                ds.setUnderlineText(false);
                ds.setColor(Color.parseColor("#44A8FE"));
            }
        };
        ClickableSpan clickableSpan2 = new ClickableSpan() {
            @Override
            public void onClick(@NonNull View widget) {
            }

            @Override
            public void updateDrawState(@NonNull TextPaint ds) {
                super.updateDrawState(ds);
                ds.setUnderlineText(false);
                ds.setColor(Color.parseColor("#44A8FE"));
            }
        };
        ForegroundColorSpan colorSpan = new ForegroundColorSpan(Color.parseColor("#44A8FE"));
        spannableString.setSpan(clickableSpan1, 0, 4, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
        spannableString.setSpan(clickableSpan2, 26, 29, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
        spannableString.setSpan(colorSpan, content.length() - 5, content.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
        textView.setText(spannableString);
        textView.setOnTouchListener(new TextViewTouchListener(spannableString));
    }

    public void setCallBack(CallBack callBack) {
        this.callBack = callBack;
    }

    public interface CallBack {

    }
}
