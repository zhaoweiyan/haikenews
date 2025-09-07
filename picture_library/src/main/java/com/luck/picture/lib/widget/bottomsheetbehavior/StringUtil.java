package com.luck.picture.lib.widget.bottomsheetbehavior;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.RadioButton;
import android.widget.TextView;


public class StringUtil {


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

}
