package com.lcworld.haiwainet.ali;

import java.util.List;

public class BaseAdBean {
    private String code;
    private String reason;
    private String server_time;
    private String sid;
    private List<SlotAdBean> slot_ad;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getServer_time() {
        return server_time;
    }

    public void setServer_time(String server_time) {
        this.server_time = server_time;
    }

    public String getSid() {
        return sid;
    }

    public void setSid(String sid) {
        this.sid = sid;
    }

    public List<SlotAdBean> getSlot_ad() {
        return slot_ad;
    }

    public void setSlot_ad(List<SlotAdBean> slot_ad) {
        this.slot_ad = slot_ad;
    }
}
