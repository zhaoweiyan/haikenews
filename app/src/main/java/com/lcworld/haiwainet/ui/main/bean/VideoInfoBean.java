package com.lcworld.haiwainet.ui.main.bean;
/**
 * materialType 素材类型(1 缩略图 2 大图 3 图集 4 视频)
 * sourceType  SUT01  编辑平台  SUT02 客户端平台  SUT03 海客户平台
 * materialSize  视频时长
 */
public class VideoInfoBean {

    public String materialType;
    public String sourceType;
    public int height;
    public int width;
    public String materialUrl;
    /**
     * 发布视频时, 对应的音频地址规则:
     * 视频:  video/2023/3/20/rjps87qrz29.mp4
     * video -> audio  mp4 -> mp3
     * 音频:  audio/2023/3/20/rjps87qrz29.mp3
     */
    public String audioUrl;
    public String materialCode;
    public long materialSize;
}
