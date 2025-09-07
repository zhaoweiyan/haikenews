package com.lcworld.haiwainet.ui.comment;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AbsListView;
import android.widget.ExpandableListAdapter;
import android.widget.ExpandableListView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.LogUtils;

/**
 * 支持下拉刷新和加载更多的ExpandaleListview
 * <p>
 */

public class CExpandableListView extends ExpandableListView implements AbsListView.OnScrollListener {
    /**
     * 是否支持下拉刷新
     */
    private boolean pullRefreshEnabled = false;
    /**
     * 是否支持加载更多
     */
    private boolean loadingMoreEnabled = true;
    private ArrowRefreshHeader mRefreshHeader;

    private LoadingListener mLoadingListener;
    private View loadMoreView;
    private int lastY;
    private boolean isNoMore;
    private LinearLayout ll_no_more_text;
    private LinearLayout ll_no_more;
    private LinearLayout ll_loading;
//    private ImageView img_no_more;
//    private TextView tv_no_comment;


    public CExpandableListView(Context context) {
        this(context, null);
    }

    public CExpandableListView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public CExpandableListView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initSE(context);
        setOnScrollListener(this);
    }

    private void initSE(Context context) {
        /**
         * 这里是footer的填充,注意指定他的父亲为当前的listview,
         * 这里footer不用指定layoutparem是因为footer 在填充的时候已经指定了他的父view
         */
        loadMoreView = LayoutInflater.from(context).inflate(R.layout.view_loading_more_footer, this, false);
        ll_no_more_text = (LinearLayout) loadMoreView.findViewById(R.id.ll_no_more_text);
        ll_no_more = (LinearLayout) loadMoreView.findViewById(R.id.ll_no_more);
        ll_loading = (LinearLayout) loadMoreView.findViewById(R.id.ll_loading);
//        img_no_more = (ImageView) loadMoreView.findViewById(R.id.img_no_more);
//        tv_no_comment = (TextView) loadMoreView.findViewById(R.id.tv_no_comment);
    }
    public void setNoMoreText(String noMoreText){
        TextView tvNotice = ll_no_more_text.findViewById(R.id.tv_notice);
        tvNotice.setText(noMoreText);
    }
    private View view;

    public void setNoComment(boolean isNoMore) {
        ll_loading.setVisibility(GONE);
        ll_no_more.setVisibility(VISIBLE);
        if (isNoMore) {
            ll_no_more_text.setVisibility(VISIBLE);
//            img_no_more.setImageResource(R.drawable.icon_empty_comment);
//            tv_no_comment.setVisibility(VISIBLE);
        } else {
            ll_no_more_text.setVisibility(GONE);
//            img_no_more.setImageResource(R.drawable.icon_no_more_bottom);
//            tv_no_comment.setVisibility(GONE);
        }
    }

    public void setNoreGone() {
        ll_loading.setVisibility(GONE);
    }
    public void setLoading() {
        ll_loading.setVisibility(VISIBLE);
    }

    public void setHeaderView(View view, boolean isAdd) {
        this.view = view;
        if (isAdd) {
            addHeaderView(view);
        }
    }

    @Override
    public void setAdapter(ExpandableListAdapter adapter) {
        if (pullRefreshEnabled) {
            mRefreshHeader = new ArrowRefreshHeader(getContext());
            /**
             * 注意一定要指定header的layoutparasm为 AbsListView,以为 header是 new出来的他默认的 layoutparm是当前header的类型,
             * 如果我们不修改的话会报错 类型转化异常,
             */
            mRefreshHeader.setLayoutParams(new LayoutParams(LayoutParams.MATCH_PARENT, AbsListView.LayoutParams.WRAP_CONTENT));
            addHeaderView(mRefreshHeader);
            addHeaderView(view);
        }
        if (loadingMoreEnabled) {
            addFooterView(loadMoreView);
        }
        super.setAdapter(adapter);
    }


    @Override
    public boolean onTouchEvent(MotionEvent ev) {
        switch (ev.getAction()) {
            case MotionEvent.ACTION_DOWN:
                lastY = (int) ev.getY();

                break;
            case MotionEvent.ACTION_MOVE:
                int deltaY = (int) (ev.getY() - lastY);
                lastY = (int) ev.getY();
                //下拉刷新的条件,可刷新 并且 可见的position是0
                if (pullRefreshEnabled && getFirstVisiblePosition() == 0) {
                    mRefreshHeader.onMove(deltaY / 3);
                    if (mRefreshHeader.getVisibleHeight() > 0 && mRefreshHeader.getState() < ArrowRefreshHeader.STATE_REFRESHING) {
                    }
                }

                break;
            case MotionEvent.ACTION_UP:
                reSetHeader();
                break;
            default:
                reSetHeader();
                break;


        }
        return super.onTouchEvent(ev);
    }

    /**
     * 重置header
     */
    private void reSetHeader() {
        lastY = -1; // reset
        if (pullRefreshEnabled) {
            if (mRefreshHeader.releaseAction()) {
                if (mLoadingListener != null) {
                    mLoadingListener.onRefresh();
                }
            }
        }
    }


    /**
     * 没有更多了
     *
     * @param noMore
     */
    public void setNoMore(boolean noMore) {
        this.isNoMore = noMore;
        noMoreAction();
    }

    private void noMoreAction() {
//        ll_loading.setVisibility(GONE);
//        loadMoreDesc.setText("没有更多数据了");

    }

    public void loadMoreComp() {
//        loadMorePb.setVisibility(GONE);
//        loadMoreDesc.setText("没有更多数据了");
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
    public void loadMoreAction() {
//        loadMorePb.setVisibility(VISIBLE);
//        loadMoreDesc.setText("正在加载...");
        if (mLoadingListener != null) {
            mLoadingListener.onLoadMore();
        }
    }

    @Override
    public void onScrollStateChanged(AbsListView view, int scrollState) {
        LogUtils.d("onScrollStateChanged1");
        switch (scrollState) {
            case OnScrollListener.SCROLL_STATE_IDLE:
                LogUtils.d("onScrollStateChanged1+"+getLastVisiblePosition()+" "+(getAdapter().getCount() - 1));
                if (loadingMoreEnabled && getLastVisiblePosition() == getAdapter().getCount() - 1) {
                    if (isNoMore) {
                        noMoreAction();
                    } else {
                        loadMoreAction();
                    }
                }
                break;
            case OnScrollListener.SCROLL_STATE_FLING:
                break;
            case OnScrollListener.SCROLL_STATE_TOUCH_SCROLL:
                break;
        }
    }

    @Override
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {

    }


    /**
     * 加载更多回调
     */
    public interface LoadingListener {
        void onLoadMore();

        void onRefresh();
    }


    public void setmLoadingListener(LoadingListener mLoadingListener) {
        this.mLoadingListener = mLoadingListener;
    }

    /**
     * 设置是否支持下拉刷新
     *
     * @param pullRefreshEnabled
     */
    public void setPullRefreshEnabled(boolean pullRefreshEnabled) {
        this.pullRefreshEnabled = pullRefreshEnabled;
    }

    /**
     * 设置是否支持加载更多
     *
     * @param loadingMoreEnabled
     */
    public void setLoadingMoreEnabled(boolean loadingMoreEnabled) {
        this.loadingMoreEnabled = loadingMoreEnabled;
    }

    public void refreshComplete() {
//        root_layout.setVisibility(GONE);
        mRefreshHeader.refreshComplete();
    }
    @Override
    /**
     * 重写该方法，达到使ListView适应ScrollView的效果
     */
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int expandSpec = MeasureSpec.makeMeasureSpec(Integer.MAX_VALUE >> 2,
                MeasureSpec.AT_MOST);
        super.onMeasure(widthMeasureSpec, expandSpec);
    }
}