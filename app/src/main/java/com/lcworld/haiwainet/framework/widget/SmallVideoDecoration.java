package com.lcworld.haiwainet.framework.widget;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;

import androidx.recyclerview.widget.RecyclerView;

public class SmallVideoDecoration extends RecyclerView.ItemDecoration {
    @Override
    public void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
        super.onDraw(c, parent, state);
    }

    @Override
    public void onDrawOver(Canvas c, RecyclerView parent, RecyclerView.State state) {
        super.onDrawOver(c, parent, state);
    }

    @Override
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        super.getItemOffsets(outRect, view, parent, state);
        int position = parent.getChildAdapterPosition(view);
        int childCount = parent.getAdapter().getItemCount();
        int bottom = 2;
        if (childCount % 2 == 0) {
            if (position == childCount - 1 || position == childCount - 2) {
                bottom = 0;
            }
        } else {
            if (position == childCount - 1) {
                bottom = 0;
            }
        }
        if (position % 2 == 0) {
            outRect.set(0, 0, 1, bottom);
        } else {
            outRect.set(1, 0, 0, bottom);
        }

    }
}
