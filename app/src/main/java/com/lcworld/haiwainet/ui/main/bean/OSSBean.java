package com.lcworld.haiwainet.ui.main.bean;

public class OSSBean {

    /**
     *ox-meta-*填写自定义的后缀：原上传视频接口自带的(参数带下划线非法)
     * title
     * mediaid
     * mediatype
     * oskey
     * plt
     * type
     * vodregion
     * 这些字段和现接口新增的vodregion字段（传值regionId）
     *
     * 2
     * 视频的objectName以"haike/"作为前缀, 并保证objectName唯一. 其他类型不加前缀.
     * （为保证唯一，使用base64编码title+时间戳，例  "haike/"+Base64("我是标题"+System.currenTime())）
     */
    private String id;//": 6,
    private String name;//": "美国西部",
    private String region;//": "us-west-1",
    private String longitude;//": null,
    private String latitude;//": null,
    private String distance;//": 5344.721908980364,
    private String bucketName;//": hkshipin-upload-oss-us-west-1,
    private String uploadType;//": "oss",    oss时用oss对象上传，vod用点播上传
    private String domain;//": hkshipin-upload-oss-us-west-1.oss-us-west-1.aliyuncs.com,   bucket全域名
    private String endpoint;//": oss-us-west-1.aliyuncs.com,
    private String vodRegion;//": eu-central-1

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }

    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    public String getDistance() {
        return distance;
    }

    public void setDistance(String distance) {
        this.distance = distance;
    }

    public String getBucketName() {
        return bucketName;
    }

    public void setBucketName(String bucketName) {
        this.bucketName = bucketName;
    }

    public String getUploadType() {
        return uploadType;
    }

    public void setUploadType(String uploadType) {
        this.uploadType = uploadType;
    }

    public String getDomain() {
        return domain;
    }

    public void setDomain(String domain) {
        this.domain = domain;
    }

    public String getEndpoint() {
        return endpoint;
    }

    public void setEndpoint(String endpoint) {
        this.endpoint = endpoint;
    }

    public String getVodRegion() {
        return vodRegion;
    }

    public void setVodRegion(String vodRegion) {
        this.vodRegion = vodRegion;
    }
}
