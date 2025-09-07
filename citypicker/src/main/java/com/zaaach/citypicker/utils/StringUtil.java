package com.zaaach.citypicker.utils;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.RadioButton;
import android.widget.TextView;


public class StringUtil {

    private static Typeface numberType;
    private static Typeface italicType;

    /**
     * 设置字体粗体
     *
     * @param mContext
     * @return
     */
    public static void setTypeFaceBold(TextView textView, Context mContext) {
        if(mContext==null){
            return;
        }
        if (textView != null ) {
            textView.setTypeface(Typeface.DEFAULT_BOLD);
        }
    }

    public static void setTypeNumberBoldItalic(TextView textView, Context mContext) {
        if (italicType == null) {
            italicType = Typeface.createFromAsset(mContext.getAssets(), "fonts/din_blackitalic.otf");
        }
        if (textView != null && italicType != textView.getTypeface()) {
            textView.setTypeface(italicType);
        }
    }

}
