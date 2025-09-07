package com.lcworld.haiwainet.framework.manager;


public class VideoEventManager {
    private static VideoEventManager videoEventManager;

    private VideoEventManager() {

    }

    public static VideoEventManager getInstance() {
        if (videoEventManager == null) {
            synchronized (VideoEventManager.class) {
                if (videoEventManager == null) {
                    videoEventManager = new VideoEventManager();
                }
            }
        }
        return videoEventManager;
    }

    private OnVideoEventListener onVideoEventListener;

    public void setOnVideoEventListener(OnVideoEventListener onVideoEventListener) {
        this.onVideoEventListener = onVideoEventListener;
    }

    public interface OnVideoEventListener {
        void enterFullScreen();

        void quitFullScreen();
    }
}
