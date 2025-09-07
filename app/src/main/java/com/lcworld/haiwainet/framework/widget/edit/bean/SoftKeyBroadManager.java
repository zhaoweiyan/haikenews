package com.lcworld.haiwainet.framework.widget.edit.bean;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;

public class SoftKeyBroadManager implements ViewTreeObserver.OnGlobalLayoutListener {
    private final View activityRootView;
    private boolean isSoftKeyboardOpened;
    private SoftKeyboardStateListener listener;

    public SoftKeyBroadManager(View activityRootView) {
        this(activityRootView, false);
    }

    public SoftKeyBroadManager(View activityRootView, boolean isSoftKeyboardOpened) {
        this.activityRootView = activityRootView;
        this.isSoftKeyboardOpened = isSoftKeyboardOpened;
        activityRootView.getViewTreeObserver().addOnGlobalLayoutListener(this);
    }

    @Override
    public void onGlobalLayout() {
        // 获取底部navigationBar高度
        int navigationBarHeight = 0;
        int resourceId = activityRootView.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
        if (resourceId > 0) {
            navigationBarHeight = activityRootView.getResources().getDimensionPixelSize(resourceId);
        }

        // 获取顶部statusBar高度
        int statusBarHeight = 0;
        resourceId = activityRootView.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (resourceId > 0) {
            statusBarHeight = activityRootView.getResources().getDimensionPixelSize(resourceId);
        }

        // 获取当前窗口可视区域大小
        Rect rect = new Rect();
        activityRootView.getWindowVisibleDisplayFrame(rect);

        // screen height - (user app height + status + nav) ..... if non-zero, then there is a soft keyboard
        int keyboardHeight = activityRootView.getRootView().getHeight() - (statusBarHeight + navigationBarHeight + rect.height());
        if (listener != null) {
            if (isSoftKeyboardOpened && keyboardHeight <= 500) {
                isSoftKeyboardOpened = false;
                listener.onHideKeyboard(keyboardHeight);
            } else if (!isSoftKeyboardOpened && keyboardHeight > 500) {
                isSoftKeyboardOpened = true;
                listener.onOpenKeyboard(keyboardHeight);
            }
        }
    }

    public void addSoftKeyboardStateListener(SoftKeyboardStateListener listener) {
        this.listener = listener;
    }

    public interface SoftKeyboardStateListener {
        void onHideKeyboard(int keyboardHeight);

        void onOpenKeyboard(int keyboardHeight);
    }
}
