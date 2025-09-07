package com.lcworld.haiwainet.ui.utils;

import android.graphics.Bitmap;

public class ImageTailerUtils {

    public static Bitmap centerSquareScaleBitmap(Bitmap bitmap) {
        if (null == bitmap) {
            return null;
        }
        Bitmap result = bitmap;
        int widthOrg = bitmap.getWidth();
        int heightOrg = bitmap.getHeight();
        int xTopLeft = widthOrg;
        int height = heightOrg*3 / 4;
        try {
            result = Bitmap.createBitmap(bitmap,//原图
                    0,//图片裁剪横坐标开始位置
                    height,//图片裁剪纵坐标开始位置
                    widthOrg,//要裁剪的宽度
                    heightOrg/4);//要裁剪的高度
        } catch (Exception e) {
            return null;
        }
        return result;
    }
}
