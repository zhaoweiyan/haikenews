package com.lcworld.haiwainet.ui.nearbyNew;

/**
 * Created by 李振强 on 2019/1/7.
 * QQ:1294668228
 * 微信：lzq1294668228
 * 作用：
 */
public class NearbyType {
    private static NearbyType nearbyType = new NearbyType();

    public int type =0;
    public String currLat ;
    public String currLng;
    public double leftTopLat;
    public double leftTopLng;
    public double rightBottomLat;
    public double rightBottomLng;

    public static NearbyType getInstance(){return nearbyType;}
}
