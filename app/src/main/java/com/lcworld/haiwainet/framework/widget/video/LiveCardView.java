package com.lcworld.haiwainet.framework.widget.video;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.RoundAngleImageView;
import com.lcworld.haiwainet.framework.widget.TextSwitcherView;
import com.lcworld.haiwainet.ui.circle.bean.CircleBean;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import org.jetbrains.annotations.NotNull;

import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

/**
 * @author 86156
 */
public class LiveCardView extends LinearLayout implements View.OnClickListener {

    @BindView(R.id.tv_switcher)
    TextSwitcherView tvSwitcher;

    private CircleBean myCircleBean;

    public LiveCardView(Context context) {
        this(context, null);
    }

    public LiveCardView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public LiveCardView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        initView(context, attrs);
    }


    private void initView(Context context, AttributeSet attrs) {
        handleTypedArray(context, attrs);
        View view = LayoutInflater.from(context).inflate(R.layout.live_card_view, this, true);
        ButterKnife.bind(this, view);
    }


    private void handleTypedArray(Context context, AttributeSet attrs) {
        if (attrs == null) {
            return;
        }
        TypedArray typedArray = context.obtainStyledAttributes(attrs, R.styleable.Behavior);
        typedArray.recycle();
    }


    @OnClick({})
    public void onClick(View v) {
    }

    public void setData(List<BaseSearchBean> liveList) {
        if (liveList != null && liveList.size() > 0) {
            tvSwitcher.setResources(liveList);
        }
    }
}
