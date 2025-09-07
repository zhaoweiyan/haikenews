package com.lcworld.haiwainet.ui.utils;

import android.content.Context;
import android.graphics.Typeface;

import com.lcworld.haiwainet.framework.util.LogUtils;

import java.lang.reflect.Field;

public class FontsManger {

    public static void setDefaultFont(Context context,
                                      String staticTypefaceFieldName, String fontAssetName) {
        final Typeface regular = Typeface.createFromAsset(context.getAssets(),
                fontAssetName);
        replaceFont(staticTypefaceFieldName, regular);
    }

    /**
     * 使用购买的字体以后，想再变回默认发现无法改变，所以这里使用默认来作用全局
     * @param staticTypefaceFieldName
     * @param newTypeface
     */
    protected static void replaceFont(String staticTypefaceFieldName,
                                      final Typeface newTypeface) {
        try {
            final Field staticField = Typeface.class
                    .getDeclaredField("SERIF");
            staticField.setAccessible(true);
            staticField.set(null, Typeface.DEFAULT);
        } catch (Exception e) {
            LogUtils.d("这里是字体异常区");
            e.printStackTrace();
        }
    }


}

