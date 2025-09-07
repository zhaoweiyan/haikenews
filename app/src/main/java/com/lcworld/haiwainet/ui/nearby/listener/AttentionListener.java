package com.lcworld.haiwainet.ui.nearby.listener;

public interface AttentionListener extends ActionListener {

    /**
     * 点击关注或取消关注后成功的回调---后期删除他
     *
     * @param position
     */
    void attention(int position, int type);
}
