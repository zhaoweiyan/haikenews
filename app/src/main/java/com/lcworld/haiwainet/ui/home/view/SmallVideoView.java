package com.lcworld.haiwainet.ui.home.view;

import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.List;

public interface SmallVideoView extends CommentNoticeView {
    public void setSmallData(List<BaseSearchBean> data);
    public void deleteSucc(String videoId);
}
