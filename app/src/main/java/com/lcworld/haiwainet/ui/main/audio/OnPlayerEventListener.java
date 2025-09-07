package com.lcworld.haiwainet.ui.main.audio;

import com.lcworld.haiwainet.ui.home.bean.AppAudioBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

public interface OnPlayerEventListener {

    /**
     * 切换歌曲
     */
    void onChange(BaseSearchBean baseSearchBean);

    /**
     * 暂停播放
     */
    void onPlayerPause();

    /**
     * 继续播放
     */
    void onPlayerResume();
}
