package com.lcworld.haiwainet.ui.main.bean;

public class ImageAuthInfo {
    /**
     * 因为字段基本一致，所以，图片凭证和视频凭证bean都用ImageAuthInfo
     */
    private String videoId;

    private String fileURL;//": "https://outin-3e1c32719bd711e98cd300163e1c60dc.oss-cn-shanghai.aliyuncs.com/image/default/D697622E3DD440B99B6D74A61527B282-6-2.jpeg",
    private String imageId;//": "a7f1356d7a0b409ab8c86f5369c69856",
    private String imageURL;//": "https://outin-3e1c32719bd711e98cd300163e1c60dc.oss-cn-shanghai.aliyuncs.com/image/default/D697622E3DD440B99B6D74A61527B282-6-2.jpeg?Expires=1562576886&OSSAccessKeyId=LTAIrkwb21KyGjJl&Signature=pRQ7N6Ex3fqtS5YaqKVifmEAXOA%3D",
    private String requestId;//": "681F1CC6-E28D-4857-9C87-77B996A587F1",
    private String uploadAddress;//": "eyJFbmRwb2ludCI6Imh0dHBzOi8vb3NzLWNuLXNoYW5naGFpLmFsaXl1bmNzLmNvbSIsIkJ1Y2tldCI6Im91dGluLTNlMWMzMjcxOWJkNzExZTk4Y2QzMDAxNjNlMWM2MGRjIiwiRmlsZU5hbWUiOiJpbWFnZS9kZWZhdWx0L0Q2OTc2MjJFM0RENDQwQjk5QjZENzRBNjE1MjdCMjgyLTYtMi5qcGVnIn0=",
    private String uploadAuth;//": "eyJTZWN1cml0eVRva2VuIjoiQ0FJUzB3UjFxNkZ0NUIyeWZTaklyNHZFQ1kzRG02OXRqclduUnhMbnZUUUhhZDRkcTZ2QXBUejJJSDlJZEhWb0FPOGZ2dlUwbTJ0WTdQc1psclVxRWNjZUdoS2NQWmN0dDg0R29GM3dKcGZadjh1ODRZQURpNUNqUWJ0SXYvQXVtWjI4V2Y3d2FmK0FVQkxHQ1RtZDVNQVlvOWJUY1RHbFFDWnVXLy90b0pWN2I5TVJjeENsWkQ1ZGZybC9MUmRqcjhsbzF4R3pVUEcyS1V6U24zYjNCa2hsc1JZZTcyUms4dmFIeGRhQXpSRGNnVmJtcUpjU3ZKK2pDNEM4WXM5Z0c1MTlYdHlwdm9weGJiR1Q4Q05aNXo5QTlxcDlrTTQ5L2l6YzdQNlFIMzViNFJpTkw4L1o3dFFOWHdoaWZmb2JIYTlZcmZIZ21OaGx2dkRTajQzdDF5dFZPZVpjWDBha1E1dTdrdTdaSFArb0x0OGphWXZqUDNQRTNyTHBNWUx1NFQ0OFpYVVNPRHREWWNaRFVIaHJFazRSVWpYZEk2T2Y4VXJXU1FDN1dzcjIxN290ZzdGeXlrM3M4TWFIQWtXTFg3U0IyRHdFQjRjNGFFb2tWVzRSeG5lelc2VUJhUkJwYmxkN0JxNmNWNWxPZEJSWm9LK0t6UXJKVFg5RXoycExtdUQ2ZS9MT3M3b0RWSjM3V1p0S3l1aDRZNDlkNFU4clZFalBRcWl5a1Qwa0ZncGZUSzFSemJQbU5MS205YmFCMjUvelcrUGREZTBkc1Znb0pWS0RwaUdXRzNSTE5uK3p0Sjl4YmtlRStzS1VsNkdWK01nNlQxSi83TndBVkZpSUlJWm1vd2MrdS9Mc3RCbksrN0c3WG52dC8yOHg5ZFNmdmFzM3NCbzZMcWI4M3JYTjVHV0Y0U2ZJT0pOVXdwbUhCRGRkSmoyc1lHRjh6ZnlvZ1hZS21nc01pV25jT1d4RXRBakJpVDdwSTVSTGc2ZlVuU01lWC94SjVjM2NTaWE5K0Z0bkJlbUE2cTB3UmZoWWUrUkRRbHRqWDdQV2VDcU1Hb0FCYUhaWDNmQVdUVmVGanE4TmFEalhMT0pVeU10LzlWVVROUFUxMm1vK3dyUUR2dFB5YWwzT3VDcTg3eDdHamVsc0RaQjhuVXYrU2hhWE9yand5blI2SUdyMy9EKzRSdFZnclJmZmJQTVJwUUxLTmViNGRXOFJpWXlNT09VM21tQTVrVkI4TUNncjNnWlcxbk51Y0VpKzcwQWZiN081S3pheEtPeDdyWVRaNHlNPSIsIkFjY2Vzc0tleUlkIjoiU1RTLk5IcUI3d3ZwTDl3TEU0Vlk0UmVRMURua0ciLCJFeHBpcmVVVENUaW1lIjoiMjAxOS0wNy0wOFQwOTowODowNloiLCJBY2Nlc3NLZXlTZWNyZXQiOiIzdTRwcFpTZDJ0SllTWHJKeUxWbktOV2pWWG5zQzZDVGQzNTZ2b1J6TmZZUCIsIkV4cGlyYXRpb24iOiIzNjAwIiwiUmVnaW9uIjoiY24tc2hhbmdoYWkifQ=="

    public String getVideoId() {
        return videoId;
    }

    public void setVideoId(String videoId) {
        this.videoId = videoId;
    }

    public String getFileURL() {
        return fileURL;
    }

    public void setFileURL(String fileURL) {
        this.fileURL = fileURL;
    }

    public String getImageId() {
        return imageId;
    }

    public void setImageId(String imageId) {
        this.imageId = imageId;
    }

    public String getImageURL() {
        return imageURL;
    }

    public void setImageURL(String imageURL) {
        this.imageURL = imageURL;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getUploadAddress() {
        return uploadAddress;
    }

    public void setUploadAddress(String uploadAddress) {
        this.uploadAddress = uploadAddress;
    }

    public String getUploadAuth() {
        return uploadAuth;
    }

    public void setUploadAuth(String uploadAuth) {
        this.uploadAuth = uploadAuth;
    }
}
