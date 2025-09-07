package com.lcworld.haiwainet.ui.main.bean;

import java.util.List;

/**
 * Created by yangxeu on 18/2/5.
 */

public class OSSResponse {

    private List<OSSBean> regionList;
    private String accessServer;

    public List<OSSBean> getRegionList() {
        return regionList;
    }

    public void setRegionList(List<OSSBean> regionList) {
        this.regionList = regionList;
    }

    public String getAccessServer() {
        return accessServer;
    }

    public void setAccessServer(String accessServer) {
        this.accessServer = accessServer;
    }
}
