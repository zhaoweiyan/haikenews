package com.lcworld.haiwainet.ui.video.inteface;

import com.lcworld.haiwainet.ui.nearby.listener.ActionListener;

public interface AttentionListener extends ActionListener {
    /**
     * 点击关注或取消关注后成功的回调
     *
     * @param position
     */
    void attention(int position, String type);

}
