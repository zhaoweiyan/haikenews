package com.aliyun.apsara.alivclittlevideo.view.video.videolist;


/**
 * @author zsy_18 data:2018/11/29
 */
public interface IVideoSourceModel {
    /**
     * 获取资源播放方式
     * @return
     */
    VideoSourceType getSourceType();


    /**
     * 获取首帧路径
     * @return
     */
    String getFirstFrame();

    /**
     * 获取视频的唯一标示
     * @return
     */
    String getUUID();

}
