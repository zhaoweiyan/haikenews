package com.lcworld.haiwainet.receiver;

/**
 * 黏性事件
 * Created by Administrator on 2018/1/12.
 */

public class StickyEvent {
    private int code;
    //定位成功
    public static final int LOCAL_SUCCEED = 10001;
    public StickyEvent() {

    }
    public  StickyEvent(int code){
        this.code = code;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }
}
