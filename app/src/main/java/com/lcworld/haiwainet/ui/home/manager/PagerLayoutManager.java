package com.lcworld.haiwainet.ui.home.manager;

import android.content.Context;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class PagerLayoutManager extends LinearLayoutManager {
    private RecyclerView mRecyclerView;
    private SmoothPagerSnapHelper mPagerSnapHelper;
    private OnPagerListener mOnViewPagerListener;
    /**
     * 位移，用来判断移动方向
     */
    private int mDrift;

    public PagerLayoutManager(Context context, int orientation) {
        super(context, orientation, false);
        init(context);
    }

    public PagerLayoutManager(Context context, int orientation, boolean reverseLayout) {
        super(context, orientation, reverseLayout);
        init(context);
    }

    /**
     * 初始化操作
     */
    private void init(Context context) {
        mPagerSnapHelper = new SmoothPagerSnapHelper();
    }

    @Override
    public void onAttachedToWindow(RecyclerView recyclerView) {
        if (recyclerView == null) {
            return;
        }
        super.onAttachedToWindow(recyclerView);
        this.mRecyclerView = recyclerView;
        mPagerSnapHelper.attachToRecyclerView(recyclerView);
        mRecyclerView.addOnChildAttachStateChangeListener(mChildAttachStateChangeListener);
    }

    /**
     * 销毁的时候调用该方法，需要移除监听事件
     *
     * @param view     view
     * @param recycler recycler
     */
    @Override
    public void onDetachedFromWindow(RecyclerView view, RecyclerView.Recycler recycler) {
        super.onDetachedFromWindow(view, recycler);
        if (mRecyclerView != null) {
            mRecyclerView.removeOnChildAttachStateChangeListener(mChildAttachStateChangeListener);
        }
    }

    @Override
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        super.onLayoutChildren(recycler, state);
    }

    /**
     * 滑动状态的改变
     * 缓慢拖拽-> SCROLL_STATE_DRAGGING
     * 快速滚动-> SCROLL_STATE_SETTLING
     * 空闲状态-> SCROLL_STATE_IDLE
     *
     * @param state 状态
     */
    @Override
    public void onScrollStateChanged(int state) {
        switch (state) {
            case RecyclerView.SCROLL_STATE_IDLE:
                View viewIdle = mPagerSnapHelper.findSnapView(this);
                if (viewIdle != null) {
                    int positionIdle = getPosition(viewIdle);
                    if (mOnViewPagerListener != null && getChildCount() == 1) {
                        mOnViewPagerListener.onPageSelected(positionIdle,
                                positionIdle == getItemCount() - 1, viewIdle);
                    }
                }
                break;
            case RecyclerView.SCROLL_STATE_DRAGGING:
                View viewDrag = mPagerSnapHelper.findSnapView(this);
                if (viewDrag != null) {
                    int positionDrag = getPosition(viewDrag);
                }
                break;
            case RecyclerView.SCROLL_STATE_SETTLING:
                View viewSettling = mPagerSnapHelper.findSnapView(this);
                if (viewSettling != null) {
                    int positionSettling = getPosition(viewSettling);
                }
                break;
            default:
                break;
        }
    }


    /**
     * 监听竖直方向的相对偏移量
     *
     * @param dy       y轴滚动值
     * @param recycler recycler
     * @param state    state滚动状态
     * @return int值
     */
    @Override
    public int scrollVerticallyBy(int dy, RecyclerView.Recycler recycler,
                                  RecyclerView.State state) {
        //需要判断子类的数量不能为0的情况
        if (getChildCount() == 0 || dy == 0) {
            return 0;
        }
        this.mDrift = dy;
        return super.scrollVerticallyBy(dy, recycler, state);
    }

    /**
     * 监听水平方向的相对偏移量
     *
     * @param dx       x轴滚动值
     * @param recycler recycler
     * @param state    state滚动状态
     * @return int值
     */
    @Override
    public int scrollHorizontallyBy(int dx, RecyclerView.Recycler recycler,
                                    RecyclerView.State state) {
        if (getChildCount() == 0 || dx == 0) {
            return 0;
        }
        this.mDrift = dx;
        return super.scrollHorizontallyBy(dx, recycler, state);
    }

    /**
     * 设置监听
     *
     * @param listener listener
     */
    public void setOnViewPagerListener(OnPagerListener listener) {
        this.mOnViewPagerListener = listener;
    }

    private RecyclerView.OnChildAttachStateChangeListener mChildAttachStateChangeListener =
            new RecyclerView.OnChildAttachStateChangeListener() {
                /**
                 * 第一次进入界面的监听，可以做初始化方面的操作
                 * @param view                      view
                 */
                @Override
                public void onChildViewAttachedToWindow(@NonNull View view) {
                    if (mOnViewPagerListener != null && getChildCount() == 1) {
                        mOnViewPagerListener.onInitComplete(view);
                    }
                }

                /**
                 * 页面销毁的时候调用该方法，可以做销毁方面的操作
                 * mDrift 移动方向
                 * @param view                      view
                 */
                @Override
                public void onChildViewDetachedFromWindow(@NonNull View view) {
                    if (mDrift >= 0) {
                        if (mOnViewPagerListener != null) {
                            mOnViewPagerListener.onPageRelease(true, getPosition(view), view);
                        }
                    } else {
                        if (mOnViewPagerListener != null) {
                            mOnViewPagerListener.onPageRelease(false, getPosition(view), view);
                        }
                    }
                }
            };
}
