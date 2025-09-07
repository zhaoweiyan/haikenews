package com.lcworld.haiwainet.ui.home.view.nested;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AbsListView;
import android.widget.ExpandableListAdapter;
import android.widget.ExpandableListView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.view.NestedScrollingChild2;
import androidx.core.view.NestedScrollingChild3;
import androidx.core.view.NestedScrollingChildHelper;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;


public class NestListView extends ExpandableListView implements NestedScrollingChild2, NestedScrollingChild3, AbsListView.OnScrollListener {

    private NestedScrollingChildHelper mScrollingChildHelper;
    private Context mContext;
    private NestedParent mNestedParent;
    private View loadMoreView;
    private LinearLayout ll_no_more_text;
    private LinearLayout ll_no_more;
    private LinearLayout ll_loading;
    private View view;
    private LoadingListener mLoadingListener;

    public NestListView(Context context) {
        super(context);
        init(context);
    }

    public NestListView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    public NestListView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context);
    }

    public void init(Context context) {
        this.mContext = context;
        mScrollingChildHelper = new NestedScrollingChildHelper(this);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            setNestedScrollingEnabled(true);
        }

        setOnScrollListener(this);

        loadMoreView = LayoutInflater.from(context).inflate(R.layout.view_loading_more_footer, this, false);
        ll_no_more_text = (LinearLayout) loadMoreView.findViewById(R.id.ll_no_more_text);
        ll_no_more = (LinearLayout) loadMoreView.findViewById(R.id.ll_no_more);
        ll_loading = (LinearLayout) loadMoreView.findViewById(R.id.ll_loading);

        TextView tv_refresh_status = loadMoreView.findViewById(R.id.tv_refresh_status);
        TextView tv_notice = loadMoreView.findViewById(R.id.tv_notice);
        StringUtil.setTypeFaceBiao(tv_refresh_status, mContext);
        StringUtil.setTypeFaceBiao(tv_notice, mContext);
    }

    @Override
    public boolean onTouchEvent(MotionEvent ev) {
        boolean b = super.onTouchEvent(ev);
        switch (ev.getAction()) {
            case MotionEvent.ACTION_DOWN:
                if (mNestedParent != null) {
                    mNestedParent.actionDownInChildView();
                }
                break;
            case MotionEvent.ACTION_UP:
                if (mNestedParent != null) {
                    mNestedParent.actionUpInChildView();
                }
                break;
        }
        return b;
    }

    public void setNestedParent(NestedParent nestedParent) {
        mNestedParent = nestedParent;
    }


    @Override
    public boolean startNestedScroll(int axes, int type) {
        return mScrollingChildHelper.startNestedScroll(axes, type);
    }


    @Override
    public void stopNestedScroll(int type) {
        mScrollingChildHelper.stopNestedScroll(type);
    }


    @Override
    public boolean hasNestedScrollingParent(int type) {
        return mScrollingChildHelper.hasNestedScrollingParent(type);
    }

    @Override
    public boolean dispatchNestedScroll(int dxConsumed, int dyConsumed, int dxUnconsumed,
                                        int dyUnconsumed, int[] offsetInWindow) {
        return mScrollingChildHelper.dispatchNestedScroll(dxConsumed, dyConsumed,
                dxUnconsumed, dyUnconsumed, offsetInWindow);
    }

    @Override
    public boolean dispatchNestedScroll(int dxConsumed, int dyConsumed, int dxUnconsumed,
                                        int dyUnconsumed, int[] offsetInWindow, int type) {
        return mScrollingChildHelper.dispatchNestedScroll(dxConsumed, dyConsumed,
                dxUnconsumed, dyUnconsumed, offsetInWindow, type);
    }

    @Override
    public final void dispatchNestedScroll(int dxConsumed, int dyConsumed, int dxUnconsumed,
                                           int dyUnconsumed, int[] offsetInWindow, int type, @NonNull int[] consumed) {
        mScrollingChildHelper.dispatchNestedScroll(dxConsumed, dyConsumed,
                dxUnconsumed, dyUnconsumed, offsetInWindow, type, consumed);
    }

    @Override
    public boolean dispatchNestedPreScroll(int dx, int dy, int[] consumed, int[] offsetInWindow,
                                           int type) {
        return mScrollingChildHelper.dispatchNestedPreScroll(dx, dy, consumed, offsetInWindow,
                type);
    }


    @Override
    public void setNestedScrollingEnabled(boolean enabled) {
        mScrollingChildHelper.setNestedScrollingEnabled(enabled);
    }

    @Override
    public boolean isNestedScrollingEnabled() {
        return mScrollingChildHelper.isNestedScrollingEnabled();
    }

    @Override
    public boolean startNestedScroll(int axes) {
        return mScrollingChildHelper.startNestedScroll(axes);
    }

    @Override
    public void stopNestedScroll() {
        mScrollingChildHelper.stopNestedScroll();
    }

    @Override
    public boolean hasNestedScrollingParent() {
        return mScrollingChildHelper.hasNestedScrollingParent();
    }

    @Override
    public boolean dispatchNestedPreScroll(int dx, int dy, int[] consumed, int[] offsetInWindow) {
        return mScrollingChildHelper.dispatchNestedPreScroll(dx, dy, consumed, offsetInWindow);
    }

    @Override
    public boolean dispatchNestedFling(float velocityX, float velocityY, boolean consumed) {
        return mScrollingChildHelper.dispatchNestedFling(velocityX, velocityY, consumed);
    }

    @Override
    public boolean dispatchNestedPreFling(float velocityX, float velocityY) {
        return mScrollingChildHelper.dispatchNestedPreFling(velocityX, velocityY);
    }


    /**
     * 加载更多回调
     */
    public interface LoadingListener {
        void onLoadMore();
    }


    public void setmLoadingListener(LoadingListener mLoadingListener) {
        this.mLoadingListener = mLoadingListener;
    }

    public void loadMoreAction() {
//        loadMorePb.setVisibility(VISIBLE);
//        loadMoreDesc.setText("正在加载...");
        if (mLoadingListener != null) {
            mLoadingListener.onLoadMore();
        }
    }
    public void setNoreGone() {
        ll_loading.setVisibility(GONE);
    }
    public void loadNoMore() {
        ll_loading.setVisibility(GONE);
        ll_no_more.setVisibility(VISIBLE);
    }

    public void setGone() {
        ll_loading.setVisibility(GONE);
        ll_no_more.setVisibility(GONE);
        ll_no_more_text.setVisibility(GONE);
    }
    public void setLoading() {
        ll_loading.setVisibility(VISIBLE);
    }

    /**
     * 是否支持加载更多
     */
    private boolean loadingMoreEnabled = true;

    /**
     * 设置是否支持加载更多
     *
     * @param loadingMoreEnabled
     */
    public void setLoadingMoreEnabled(boolean loadingMoreEnabled) {
        this.loadingMoreEnabled = loadingMoreEnabled;
    }

    @Override
    public void onScrollStateChanged(AbsListView view, int scrollState) {
        Log.e("NestListView", "onScrollStateChanged=2=");
        switch (scrollState) {
            case OnScrollListener.SCROLL_STATE_IDLE:
                Log.e("NestListView", "getLastVisiblePosition()==" + getLastVisiblePosition() + " getAdapter().getCount()=" + getAdapter().getCount());
                if (loadingMoreEnabled && getLastVisiblePosition() == getAdapter().getCount() - 1) {
//                    if (isNoMore) {
//                        noMoreAction();
//                    } else {
                    LogUtils.d("onScrollStateChanged : ");
                    loadMoreAction();
//                    }
                }
                break;
        }
    }

    @Override
    public void onScroll(AbsListView absListView, int i, int i1, int i2) {

    }


    @Override
    public void setAdapter(ExpandableListAdapter adapter) {
        if (loadingMoreEnabled) {
            addFooterView(loadMoreView);
        }
        super.setAdapter(adapter);
    }

}
