package com.lcworld.haiwainet.ui.circle.bean;

public class AttentionCircleBean {

//                             "circleId":3,
//                                     "createTime":1573630897916,
//                                     "id":6,
//                                     "mediaId":132906,
//                                     "mediaType":"ugc",
//                                     "pgcId":0,
//                                     "sourceType":"SUT02",
//                                     "updateTime":1573630897916
    /**
     * 上面这几个没用，暂时不解析，只使用关注结果状态
     */
    private String status;//": 1,  状态 0 取消关注 1 关注
    private String circleId;

    public String getCircleId() {
        return circleId;
    }

    public void setCircleId(String circleId) {
        this.circleId = circleId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
