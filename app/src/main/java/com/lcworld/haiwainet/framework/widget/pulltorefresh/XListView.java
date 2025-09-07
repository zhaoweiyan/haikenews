package com.lcworld.haiwainet.framework.widget.pulltorefresh;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.widget.smartrefreash.CustomRefreshHeader;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.footer.ClassicsFooter;
import com.scwang.smartrefresh.layout.listener.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.listener.OnRefreshListener;

public class XListView extends SmartRefreshLayout implements AbsListView.OnScrollListener {
    private IXListViewListener mListViewListener;
    private ListView listView;
    private View noMoreTip;
    private TextView tvNotice;

    public XListView(Context context) {
        this(context, null);
    }

    public XListView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public XListView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        addView(new CustomRefreshHeader(context));
        listView = new ListView(context);
        listView.setDivider(null);
        listView.setDividerHeight(0);
        noMoreTip = LayoutInflater.from(context).inflate(R.layout.layout_no_more_tip, null);
        tvNotice = noMoreTip.findViewById(R.id.tv_notice);
        listView.addFooterView(noMoreTip);
        addView(listView);
        addView(new ClassicsFooter(context));
        initListener();
    }

    @SuppressLint("ClickableViewAccessibility")
    private void initListener() {
        listView.setOnScrollListener(this);
        listView.setOnTouchListener(new OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                if (mLastY == -1) {
                    mLastY = event.getRawY();
                }
                switch (event.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                        mLastY = event.getRawY();
                        break;
                    case MotionEvent.ACTION_MOVE:
                        isTouch = true;
                        final float deltaY = event.getRawY() - mLastY;
                        mLastY = event.getRawY();
                        break;
                    default:
                        isTouch = false;
                        mLastY = -1; // reset
                        break;
                }
                return false;
            }
        });
    }

    public int getHeaderViewsCount() {
        return listView.getHeaderViewsCount();
    }

    public void addHeaderView(View v) {
        listView.addHeaderView(v);
    }

    public void setAdapter(ListAdapter adapter) {
        listView.setAdapter(adapter);
    }

    public void setPullRefreshEnable(boolean enable) {
        setEnableRefresh(enable);
    }

    public void setPullLoadEnable(boolean enable) {
        setEnableLoadMore(enable);
    }

    public void setXListViewListener(IXListViewListener l) {
        mListViewListener = l;
        setOnRefreshListener(new OnRefreshListener() {
            @Override
            public void onRefresh(RefreshLayout refreshLayout) {
                if (mListViewListener != null) {
                    mListViewListener.onRefresh();
                }
            }
        });
        setOnLoadMoreListener(new OnLoadMoreListener() {
            @Override
            public void onLoadMore(RefreshLayout refreshLayout) {
                if (mListViewListener != null) {
                    tvNotice.setText("加载更多");
                    mListViewListener.onLoadMore();
                }
            }
        });
    }

    @Override
    public void onScrollStateChanged(AbsListView view, int scrollState) {
        if (view.getCount() == 0) {
            return;
        }
        switch (scrollState) {
            case SCROLL_STATE_IDLE: {
                mListScrollStarted = false;
                break;
            }
            case SCROLL_STATE_TOUCH_SCROLL: {
                final View firstChild = view.getChildAt(0);
                mFirstVisibleItem = view.getFirstVisiblePosition();
                mFirstVisibleTop = firstChild.getTop();
                mFirstVisibleBottom = firstChild.getBottom();
                mFirstVisibleHeight = firstChild.getHeight();
                mListScrollStarted = true;
                mTotalScrollDistance = 0;
                break;
            }
        }
    }

    @Override
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        firstItem = firstVisibleItem;
        if (totalItemCount == 0 || !mListScrollStarted) {
            return;
        }
        final View firstChild = view.getChildAt(0);
        final int firstVisibleTop = firstChild.getTop(), firstVisibleBottom = firstChild.getBottom();
        final int firstVisibleHeight = firstChild.getHeight();
        final int delta;
        if (firstVisibleItem > mFirstVisibleItem) {
            mFirstVisibleTop += mFirstVisibleHeight;
            delta = firstVisibleTop - mFirstVisibleTop;
        } else if (firstVisibleItem < mFirstVisibleItem) {
            mFirstVisibleBottom -= mFirstVisibleHeight;
            delta = firstVisibleBottom - mFirstVisibleBottom;
        } else {
            delta = firstVisibleBottom - mFirstVisibleBottom;
        }
        mTotalScrollDistance += delta;
        mFirstVisibleTop = firstVisibleTop;
        mFirstVisibleBottom = firstVisibleBottom;
        mFirstVisibleHeight = firstVisibleHeight;
        mFirstVisibleItem = firstVisibleItem;
    }

    public void setSelectionFromTop(int positi, int i) {
        listView.setSelectionFromTop(positi, i);
    }

    public void setDividerHeight(int dividerHeight) {
        listView.setDividerHeight(dividerHeight);
    }

    public void smoothScrollToPosition(int i) {
        listView.smoothScrollToPosition(i);
    }

    public void setSelection(int i) {
        listView.setSelection(i);
    }

    public int getFirstVisiblePosition() {
        return listView.getFirstVisiblePosition();
    }

    public void setCacheColorHint(int i) {
        listView.setCacheColorHint(i);
    }

    public interface IXListViewListener {
        void onRefresh();

        void onLoadMore();
    }

    public void setOnScrollListener(AbsListView.OnScrollListener l) {
        listView.setOnScrollListener(l);
    }

    public int getLastVisiblePosition() {
        return listView.getLastVisiblePosition();
    }

    private float mLastY = -1;
    private int firstItem;


    private boolean isTouch;
    private int mFirstVisibleItem;
    private int mFirstVisibleHeight;
    private int mFirstVisibleTop, mFirstVisibleBottom;
    private int mTotalScrollDistance;
    private boolean mListScrollStarted;


    public void stop() {
        if (isRefreshing()) {
            finishRefresh();
        }
        if (isLoading()) {
            finishLoadMore();
        }
    }

    public void noMore() {
        tvNotice.setText("已显示全部内容");
        noMoreTip.setVisibility(VISIBLE);

    }

    public void setGone() {
        noMoreTip.setVisibility(GONE);
    }

    public void refresh() {
        autoRefresh();
    }
}
