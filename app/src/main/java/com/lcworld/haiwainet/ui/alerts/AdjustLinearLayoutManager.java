package com.lcworld.haiwainet.ui.alerts;

import static com.lcworld.haiwainet.ui.alerts.AdjustLinearSmoothScroller.DEFAULT_MILLISECONDS_PER_INCH;

import android.content.Context;
import android.os.Handler;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


/**
 * Author:  andy.xwt
 * Date:    2018/6/20 16:28
 * Description:
 */

public class AdjustLinearLayoutManager extends LinearLayoutManager {

    private int scrollType;
    private float time = DEFAULT_MILLISECONDS_PER_INCH;
    private RecyclerView recyclerView;
    private Handler mHandler;
    private int position = -1;

    public AdjustLinearLayoutManager(Context context) {
        super(context);
    }

    public void setRecyclerView(RecyclerView recyclerView) {
        mHandler = new Handler();
        this.recyclerView = recyclerView;
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                super.onScrollStateChanged(recyclerView, newState);
                if (newState == 0 && position != -1) {
                    scrollToPositionWithOffset(position, 0);
                    position = -1;
                }
            }

            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
            }
        });
    }

    public void setMillisecondsPerInch(float time) {
        this.time = time;
    }


    @Override
    public void scrollToPosition(int position) {
        AdjustLinearSmoothScroller.setTime(time);
        AdjustLinearSmoothScroller scroller = new AdjustLinearSmoothScroller(recyclerView.getContext(), scrollType);
        scroller.setTargetPosition(position);
        startSmoothScroll(scroller);
        this.position = position;
        mHandler.postDelayed(new Runnable() {
            @Override
            public void run() {
                scrollToPositionWithOffset(position, 0);
            }
        }, 200);
    }

    public void removeHandler() {
        if (mHandler != null)
            mHandler.removeCallbacksAndMessages(null);
    }
}
