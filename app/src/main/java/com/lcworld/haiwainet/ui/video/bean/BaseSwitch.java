package com.lcworld.haiwainet.ui.video.bean;

public class BaseSwitch {

    public Boolean isFollowSwitch = false;//返回媒体号是否关注开关
    public Boolean isBlackSwitch = false;//返回媒体号是否拉黑开关
    public Boolean countSwitch = false;//返回内容各种统计数量开关
    public Boolean upSwitch = false;//返回内容是否点赞开关
    public Boolean collectSwitch = false;//返回内容是否收藏开关
    public Boolean commentSwitch = false;//返回评论开关（包括详情下面评论列表）
    public Boolean replySwitch = false;//返回回复开关(回复列表)
    public Boolean breakingSwitch = false;//返回爆料开关(回复列表)
    public Boolean filterFollowSwitch = false;//过滤出关注的媒体号的内容
    public Boolean filterBlackSwitch = false;//过滤掉拉黑的媒体号的内容
    public Boolean remindSwitch = false;//返回内容是否提醒开关

    public void setAllTrue() {
        this.isFollowSwitch = true;
        this.isBlackSwitch = true;
        this.countSwitch = true;
        this.upSwitch = true;
        this.collectSwitch = true;
        this.commentSwitch = true;
        this.replySwitch = true;
        this.breakingSwitch = true;
        this.filterBlackSwitch = true;
        this.remindSwitch = true;
    }
}
