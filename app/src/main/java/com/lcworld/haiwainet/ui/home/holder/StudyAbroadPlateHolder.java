package com.lcworld.haiwainet.ui.home.holder;

import android.content.Context;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.SeekBar;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.ScreenUtil;
import com.lcworld.haiwainet.framework.widget.HorizontalScrollListenerView;
import com.lcworld.haiwainet.framework.widget.LessPlateLayout;
import com.lcworld.haiwainet.framework.widget.MediumPlateLayout;
import com.lcworld.haiwainet.framework.widget.MultiplePlateLayout;
import com.lcworld.haiwainet.ui.home.bean.ChildChannelBean;
import com.lcworld.haiwainet.ui.home.bean.WrapContent;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.List;

public class StudyAbroadPlateHolder extends BaseViewHolder {
    private HorizontalScrollListenerView horizontalScrollView;
    private SeekBar seekBar;
    private Context context;
    /**
     * 少于5个时
     */
    private LessPlateLayout lessPlateLayout;
    /**
     * 5~10个时
     */
    private MediumPlateLayout mediumPlateLayout;
    /**
     * 10个以上
     */
    private MultiplePlateLayout multiplePlateLayout;
    private int dp16,dp8;

    public StudyAbroadPlateHolder(View itemView, Context context) {
        super(itemView);
        this.context = context;
        dp16 = ScreenUtil.dip2px(context, 16);
        dp8 = ScreenUtil.dip2px(context, 8);
        horizontalScrollView = itemView.findViewById(R.id.scroll_view);
        seekBar = itemView.findViewById(R.id.sb);
        horizontalScrollView.setOnScrollChangeListener(l -> seekBar.setProgress(l));
    }

    private int lastCount;
    private List<ChildChannelBean> childChannelData;

    @Override
    public void setData(WrapContent content, int position) {
        if (!(content instanceof BaseSearchBean)) {
            return;
        }
        BaseSearchBean baseSearchBean = (BaseSearchBean) content;
        childChannelData = baseSearchBean.getChildChannelData();
        if (childChannelData != null && childChannelData.size() > 0) {
            int count = childChannelData.size();

            if (count < 5) {
                setStyle1();
            } else if (count <= 10) {
                setStyle2();
            } else {
                setStyle3();
            }
            lastCount = count;
        }
    }

    @Override
    public void setData(List<Object> payloads) {

    }

    /**
     * 少于5个频道
     */
    private void setStyle1() {
        seekBar.setVisibility(View.GONE);
        horizontalScrollView.setPadding(0, dp8, 0, dp16);
        if (lastCount >= 5 || lastCount == 0) {
            horizontalScrollView.removeAllViews();
            if (lessPlateLayout == null) {
                lessPlateLayout = new LessPlateLayout(context);
            }
            horizontalScrollView.addView(lessPlateLayout);
        }
        lessPlateLayout.updateView(childChannelData);
    }

    /**
     * 5~10个频道
     */
    private void setStyle2() {
        seekBar.setVisibility(View.GONE);
        horizontalScrollView.setPadding(0, dp8, 0, dp16);
        if (!(lastCount >= 5 && lastCount <= 10)) {
            horizontalScrollView.removeAllViews();
            if (mediumPlateLayout == null) {
                mediumPlateLayout = new MediumPlateLayout(context);
            }
            horizontalScrollView.addView(mediumPlateLayout);
        }
        mediumPlateLayout.updateView(childChannelData);
    }

    /**
     * 大于10个频道
     */
    private void setStyle3() {
        seekBar.setVisibility(View.VISIBLE);
        horizontalScrollView.setPadding(0, dp8, 0, 0);
        if (lastCount <= 10) {
            horizontalScrollView.removeAllViews();
            if (multiplePlateLayout == null) {
                multiplePlateLayout = new MultiplePlateLayout(context);
            }
            horizontalScrollView.addView(multiplePlateLayout);
        }
        multiplePlateLayout.updateView(childChannelData);
        multiplePlateLayout.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {
                multiplePlateLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                seekBar.setMax(multiplePlateLayout.getWidth() - ScreenUtil.getScreenWidth(context));
            }
        });
    }
}
