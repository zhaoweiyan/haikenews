package com.lcworld.haiwainet.framework.widget.edit;

import android.graphics.Rect;
import android.view.View;

import androidx.recyclerview.widget.RecyclerView;

/**
 * Created by 李振强 on 2019/6/19.
 * QQ:1294668228
 * 微信：lzq1294668228
 * 作用：
 */
public class MyItemDecoration extends RecyclerView.ItemDecoration {
        private int space;

        public MyItemDecoration(int space) {
            this.space = space;
        }

        @Override
        public void getItemOffsets(Rect outRect, View view,
                                   RecyclerView parent, RecyclerView.State state) {
            // Add top margin only for the first item to avoid double space between items
            if (parent.getChildPosition(view) != 0)
                outRect.left = space;
        }
    }
