package com.lcworld.haiwainet.cache.bean;

import org.litepal.crud.DataSupport;

import java.io.Serializable;

/**
 * Created by Administrator on 2018/1/15.
 */

public class DownLoadStatus extends DataSupport implements Serializable{
    private String periodnum;

    public String getPeriodnum() {
        return periodnum;
    }

    public void setPeriodnum(String periodnum) {
        this.periodnum = periodnum;
    }
}
