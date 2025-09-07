package com.lcworld.haiwainet.ui.main.activity;

/**
 * Author      : <Dr_dong>
 * Date        : 2018/11/5
 * Description :
 */
public class MainRefreshEvent {

    public static final int PUBLISH_CODE = 530;
    public static final int HOME_CODE = 531;
    public static final int MINE_CODE = 532;

    public int mainRefreshType;

    public MainRefreshEvent(int mainRefreshType) {
        this.mainRefreshType = mainRefreshType;
    }
}
