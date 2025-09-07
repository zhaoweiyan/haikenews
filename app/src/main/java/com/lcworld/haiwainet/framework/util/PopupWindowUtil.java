package com.lcworld.haiwainet.framework.util;

import android.view.View;
import android.widget.ImageView;

import com.lcworld.haiwainet.framework.application.SoftApplication;

/**
 * Created by popfisher on 2016/8/19.
 */

public class PopupWindowUtil {

    /**
     * 计算出来的位置，y方向就在anchorView的上面和下面对齐显示，x方向就是与屏幕右边对齐显示
     * 如果anchorView的位置有变化，就可以适当自己额外加入偏移来修正
     *
     * @param anchorView  呼出window的view
     * @param contentView window的内容布局
     * @return window显示的左上角的xOff, yOff坐标
     */
    public static int[] calculatePopWindowPos(final View anchorView, final View contentView, ImageView vi, ImageView iv, int inde) {
        final int windowPos[] = new int[2];
        final int anchorLoc[] = new int[2];
        // 获取锚点View在屏幕上的左上角坐标位置
        anchorView.getLocationOnScreen(anchorLoc);
        final int anchorHeight = anchorView.getHeight();
        // 获取屏幕的高宽
        final int screenHeight = AppUtils.getScreenHeight(SoftApplication.softApplication);
        LogUtils.d("pop", "屏幕高度   " + screenHeight);
//        final int screenWidth = ScreenUtils.getScreenWidth(anchorView.getContext());
        final int screenWidth = AppUtils.getScreenWidth(SoftApplication.softApplication);
        // 测量contentView
        contentView.measure(View.MeasureSpec.UNSPECIFIED, View.MeasureSpec.UNSPECIFIED);
        // 计算contentView的高宽
        final int windowHeight = contentView.getMeasuredHeight();
        final int windowWidth = contentView.getMeasuredWidth();
        // 判断需要向上弹出还是向下弹出显示
        final boolean isNeedShowUp = (screenHeight - anchorLoc[1] - anchorHeight < windowHeight);
        //上
        if (isNeedShowUp) {
            if (inde == 1) {//关注
                windowPos[0] = screenWidth - windowWidth;
                windowPos[1] = anchorLoc[1] - windowHeight + anchorHeight * 2;
            } else if (inde == 2) {//关注详情
                windowPos[0] = screenWidth - windowWidth;
                windowPos[1] = anchorLoc[1] - windowHeight + anchorHeight;// * 3- 25
            }
            vi.setVisibility(View.GONE);
            iv.setVisibility(View.VISIBLE);
            //下
        } else {
            windowPos[0] = screenWidth - windowWidth;
            windowPos[1] = anchorLoc[1] + anchorHeight;
            vi.setVisibility(View.VISIBLE);
            iv.setVisibility(View.GONE);
        }
        return windowPos;
    }
}
