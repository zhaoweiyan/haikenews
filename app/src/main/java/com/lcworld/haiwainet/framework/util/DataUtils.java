package com.lcworld.haiwainet.framework.util;

import java.text.DecimalFormat;

public class DataUtils {
    /**
     * TODO 除法运算，保留小数
     *
     */
//    public static String txfloat(int a,int b) {
//
//        DecimalFormat df=new DecimalFormat("0.00");//设置保留位数
//
//        return df.format((float)a/b);
//
//    }

    public static float txfloat(int a,int b) {

        DecimalFormat df=new DecimalFormat("0.00");//设置保留位数

        return (float) a/b;

    }
    /**
     * TODO 除法运算，保留小数
     *
     */
    public static double txDouble(int a,int b) {

        DecimalFormat df=new DecimalFormat("0.00");//设置保留位数

        return (double) a/b;

    }
}
