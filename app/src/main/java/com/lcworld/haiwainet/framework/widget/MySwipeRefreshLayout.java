package com.lcworld.haiwainet.framework.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;

import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.LogUtils;

/**
 * 自定义带加载的SwipeRefreshLayout
 */

public class MySwipeRefreshLayout extends SwipeRefreshLayout {

    private ListView mListView;
    private float mDownY, mUpY;
    private boolean isLoading;
    private int mScaledTouchSlop=200;
    private OnLoadingListener mOnLoadListener;
    private View mFooterView;

    public MySwipeRefreshLayout(Context context) {
        super(context);
        init(context);
    }


    public MySwipeRefreshLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    public void init(Context context){
        mFooterView=View.inflate(context, R.layout.item_loading,null);
    }

    @Override
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        // 获取ListView,设置ListView的布局位置
        if (mListView == null) {
            // 判断容器有多少个孩子
            if (getChildCount() > 0) {
                // 判断第一个孩子是不是ListView
                if (getChildAt(0) instanceof ListView) {
                    // 创建ListView对象
                    mListView = (ListView) getChildAt(0);
                    // 设置ListView的滑动监听
                    setListViewOnScroll();
                }else if(getChildAt(0) instanceof LinearLayout){
                    LinearLayout layout= (LinearLayout) getChildAt(0);
                    for (int i = 0; i <layout.getChildCount() ; i++) {
                        if (layout.getChildAt(i) instanceof ListView) {
                            // 创建ListView对象
                            mListView = (ListView) layout.getChildAt(i);
                            // 设置ListView的滑动监听
                            setListViewOnScroll();
                        }
                    }
                }else if(getChildAt(0) instanceof RelativeLayout){
                    RelativeLayout layout= (RelativeLayout) getChildAt(0);
                    for (int i = 0; i <layout.getChildCount() ; i++) {
                        if (layout.getChildAt(i) instanceof ListView) {
                            // 创建ListView对象
                            mListView = (ListView) layout.getChildAt(i);
                            // 设置ListView的滑动监听
                            setListViewOnScroll();
                        }
                    }
                }
            }
        }

    }

    /**
     * 设置ListView的滑动监听
     */
    private void setListViewOnScroll() {
        mListView.setOnScrollListener(new AbsListView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(AbsListView view, int scrollState) {
                // 移动过程中判断时候能下拉加载更多
                if (canLoadMore()) {
                    // 加载数据
                    loadData();
                }
            }

            @Override
            public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {

            }
        });
    }

    /**
     * 在分发事件的时候处理子控件的触摸事件
     */
    @Override
    public boolean dispatchTouchEvent(MotionEvent ev) {
        switch (ev.getAction()) {
            case MotionEvent.ACTION_DOWN:
                // 移动的起点
                mDownY = ev.getY();
                break;
            case MotionEvent.ACTION_MOVE:
                // 移动过程中判断时候能下拉加载更多
                mUpY = ev.getY();
                break;
            case MotionEvent.ACTION_UP:
                // 移动的终点
                mUpY = ev.getY();
                if (canLoadMore()) {
                    // 加载数据
                    loadData();
                }
                break;
        }
        return super.dispatchTouchEvent(ev);
    }

    /**
     * 判断是否满足加载更多条件
     */
    private boolean canLoadMore() {
        if (mListView==null) {
            return false;
        }
        // 1. 是上拉状态
        boolean condition1 = (mDownY - mUpY) >= mScaledTouchSlop;
        if (condition1) {
            LogUtils.d("-----------是上拉状态-------------");
        }
        // 2. 当前页面可见的item是最后一个条目
        boolean condition2 = false;
        if (mListView != null && mListView.getAdapter() != null) {
            condition2 = mListView.getLastVisiblePosition() == (mListView.getAdapter().getCount() - 1);
        }

        if (condition2) {
            LogUtils.d("-----------是最后一个条目-------------");
        }
        // 3. 正在加载状态
        boolean condition3 = !isLoading;
        if (condition3) {
            LogUtils.d("-----------不是正在加载状态-------------");
        }
        return condition1 && condition2 && condition3;
    }

    /**
     * 处理加载数据的逻辑
     */
    private void loadData() {
        if (mOnLoadListener != null) {
            // 设置加载状态，让布局显示出来
            setLoading(true);
            mOnLoadListener.onLoading();
        }
    }

    /**
     * 设置加载状态，是否加载传入boolean值进行判断
     */
    public void setLoading(boolean loading) {
        if (mListView==null) {
            return;
        }
        // 修改当前的状态
        isLoading = loading;
        if (isLoading) {
            // 显示布局
            mListView.addFooterView(mFooterView);
        } else {
            // 隐藏布局
            mListView.removeFooterView(mFooterView);

            // 重置滑动的坐标
            mDownY = 0;
            mUpY = 0;
        }
    }

    @Override
    public void setOnRefreshListener(OnRefreshListener listener) {
        super.setOnRefreshListener(listener);
    }

    public void setOnLoadingListener(OnLoadingListener listener) {
        mOnLoadListener=listener;
    }

    public interface OnLoadingListener{

        void onLoading();

    }


}
