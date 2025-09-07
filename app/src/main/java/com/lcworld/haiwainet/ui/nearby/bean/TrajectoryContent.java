package com.lcworld.haiwainet.ui.nearby.bean;

import java.io.Serializable;

public class TrajectoryContent implements Serializable {

    private int status;
    private String message;
    private TrajectoryData data;

    public void setStatus(int status) {
        this.status = status;
    }

    public int getStatus() {
        return status;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setData(TrajectoryData data) {
        this.data = data;
    }

    public TrajectoryData getData() {
        return data;
    }

}