package com.lcworld.haiwainet.ui.login.view;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;

import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.ScreenUtil;

import java.lang.ref.WeakReference;

public class KeyBoardListenerHelper {
    //constants
    //data
    private WeakReference<Activity> weakActivity = null;//避免内存泄漏，使用弱引用
    private Activity activity;
    private OnKeyBoardChangeListener onKeyBoardChangeListener;


    private final ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener =
            new ViewTreeObserver.OnGlobalLayoutListener() {
                @Override
                public void onGlobalLayout() {
                    if (!isActivityValid() || onKeyBoardChangeListener == null) {
                        return;
                    }
                    try {
                        Rect rect = new Rect();
                        weakActivity.get().getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
                        LogUtils.d("rect.bottom==" + rect.bottom);
                        int screenHeight = weakActivity.get().getWindow().getDecorView().getHeight();
                        int keyBoardHeight = screenHeight - rect.bottom;
                        LogUtils.d("keyBoardHeight==" + keyBoardHeight);
                        boolean visible = keyBoardHeight > ScreenUtil.getScreenHeight(activity) / 4;
                        if (visible) {
                            onKeyBoardChangeListener.OnKeyBoardShow();
                        } else {
                            onKeyBoardChangeListener.OnKeyBoardHide();
                        }

                    } catch (Exception e) {
                    }
                }
            };

    public KeyBoardListenerHelper(Activity activity) {
        if (activity == null) {
            return;
        }
        this.activity = activity;
        weakActivity = new WeakReference<>(activity);
        try {
            //设置后才可以监听到软键盘的弹出,此处不能设置SOFT_INPUT_ADJUST_UNSPECIFIED或者SOFT_INPUT_STATE_UNSPECIFIED，其他都可以.
            activity.getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);

            View content = weakActivity.get().findViewById(android.R.id.content);
            content.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
        } catch (Exception e) {
        }
    }

    //在不使用的时候需要及时销毁，避免内存泄漏或造成额外开销
    public void destroy() {
        if (!isActivityValid()) {
            return;
        }
        try {
            View content = weakActivity.get().findViewById(android.R.id.content);
            content.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
        } catch (Exception e) {
        }
    }

    public void setOnKeyBoardChangeListener(OnKeyBoardChangeListener listener) {
        this.onKeyBoardChangeListener = listener;
    }

    public interface OnKeyBoardChangeListener {

        void OnKeyBoardShow();

        void OnKeyBoardHide();
    }

    public boolean isActivityValid() {
        return weakActivity != null && weakActivity.get() != null;
    }
}
