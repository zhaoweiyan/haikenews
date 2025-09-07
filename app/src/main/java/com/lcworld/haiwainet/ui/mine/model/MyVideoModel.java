package com.lcworld.haiwainet.ui.mine.model;

import java.util.List;

import mvp.cn.rx.MvpModel;
import rx.Observable;

public interface MyVideoModel extends MvpModel {
    Observable myVideo(String media_id, int pageNum, String status, int pageSize);

    Observable deleteMyVideo(List<String> mids);
}
