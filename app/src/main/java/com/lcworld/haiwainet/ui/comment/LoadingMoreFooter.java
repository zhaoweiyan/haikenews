package com.lcworld.haiwainet.ui.comment;

import android.content.Context;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.lcworld.haiwainet.R;

public class LoadingMoreFooter extends LinearLayout {

    public final static int STATE_LOADING = 0;
    public final static int STATE_COMPLETE = 1;
    public final static int STATE_NOMORE = 2;
    public static final int STATE_HIDE = 3;
    private View loadMore;
    private LinearLayout ll_no_more;
    private LinearLayout ll_no_more_text;
    private LinearLayout ll_loading;
    private TextView tv_notice;

    public LoadingMoreFooter(Context context) {
        super(context);
        initView(context);
    }

    /**
     * @param context
     * @param attrs
     */
    public LoadingMoreFooter(Context context, AttributeSet attrs) {
        super(context, attrs);
        initView(context);
    }


    public void initView(Context context) {
        setGravity(Gravity.CENTER);
        setLayoutParams(new RecyclerView.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        loadMore = LayoutInflater.from(context).inflate(
                R.layout.view_loading_more_footer, null);
        ll_no_more = (LinearLayout) loadMore.findViewById(R.id.ll_no_more);
        ll_no_more_text = (LinearLayout) loadMore.findViewById(R.id.ll_no_more_text);
        tv_notice = (TextView) loadMore.findViewById(R.id.tv_notice);
        ll_loading = (LinearLayout) loadMore.findViewById(R.id.ll_loading);
        addView(loadMore);
    }

    public void setLoadNoMore(String notice) {
        tv_notice.setText(notice);
        ll_loading.setVisibility(GONE);
        ll_no_more.setVisibility(VISIBLE);
    }

    public void setLoadNoMoreVisiableCat() {
        ll_loading.setVisibility(GONE);
        ll_no_more.setVisibility(VISIBLE);
        ll_no_more_text.setVisibility(GONE);
    }

    public void setState(int state) {
        switch (state) {
            case STATE_LOADING:
                ll_loading.setVisibility(VISIBLE);
                ll_no_more.setVisibility(GONE);
                this.setVisibility(View.VISIBLE);
                break;
            case STATE_COMPLETE:
                ll_no_more.setVisibility(GONE);
                ll_loading.setVisibility(GONE);
                this.setVisibility(View.VISIBLE);
                break;
            case STATE_NOMORE:
                ll_no_more.setVisibility(VISIBLE);
                ll_loading.setVisibility(GONE);
                this.setVisibility(View.VISIBLE);
                break;
            case STATE_HIDE:
                ll_no_more.setVisibility(GONE);
                this.setVisibility(View.GONE);
                break;
        }
    }
}
