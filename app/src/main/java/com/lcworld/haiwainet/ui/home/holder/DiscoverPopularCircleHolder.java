package com.lcworld.haiwainet.ui.home.holder;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.RoundAngleImageView;
import com.lcworld.haiwainet.ui.circle.activitiy.CircleDetailActivity;
import com.lcworld.haiwainet.ui.circle.bean.CircleBean;
import com.lcworld.haiwainet.ui.home.bean.WrapContent;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.List;

public class DiscoverPopularCircleHolder extends BaseViewHolder {
    private RoundAngleImageView riv_bg1, riv_bg2, riv_bg3;
    private TextView tv_more, tv_address1, tv_comment_num, tv_address2, tv_address3;
    private LinearLayout ll_circle;

    public DiscoverPopularCircleHolder(View itemView, Context context) {
        super(itemView);
        this.riv_bg1 = itemView.findViewById(R.id.riv_bg1);
        this.riv_bg2 = itemView.findViewById(R.id.riv_bg2);
        this.riv_bg3 = itemView.findViewById(R.id.riv_bg3);
        this.tv_more = itemView.findViewById(R.id.tv_more);
        this.ll_circle = itemView.findViewById(R.id.ll_circle);
        this.tv_address1 = itemView.findViewById(R.id.tv_address1);
        this.tv_comment_num = itemView.findViewById(R.id.tv_comment_num);
        this.tv_address2 = itemView.findViewById(R.id.tv_address2);
        this.tv_address3 = itemView.findViewById(R.id.tv_address3);
        TextView tvBold = itemView.findViewById(R.id.tv_bold);
        StringUtil.setTypeFaceBold(tv_address1, context);
        StringUtil.setTypeFaceBold(tv_address2, context);
        StringUtil.setTypeFaceBold(tv_address3, context);
        StringUtil.setTypeFaceBold(tvBold, context);
    }

    @Override
    public void setData(WrapContent content, int position) {

        ll_circle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                TransitIntent.intentFindCircleActivtiy(null, null, 0, false);
            }
        });

        if (content instanceof BaseSearchBean) {
            BaseSearchBean bean = (BaseSearchBean) content;
            if (bean == null || bean.getCircleBeanList() == null) {
                return;
            }
            int size = bean.getCircleBeanList().size();
            CircleBean circleBean = null;
            CircleBean circleBean1 = null;
            CircleBean circleBean2 = null;
            if (size >= 1) {
                circleBean = bean.getCircleBeanList().get(0);
            }
            if (size >= 2) {
                circleBean1 = bean.getCircleBeanList().get(1);
            }
            if (size >= 3) {
                circleBean2 = bean.getCircleBeanList().get(2);
            }
            if (circleBean != null) {
                GlideUtil.showImage(circleBean.getCover(), riv_bg1);
                tv_comment_num.setText(circleBean.getDiscussNum() + "讨论");
                tv_address1.setText(StringUtil.setStrText(circleBean.getCircleName()));

                CircleBean finalCircleBean2 = circleBean;
                riv_bg1.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        TransitIntent.intentCircleDetailActivtiy( StringUtil.setIntText(finalCircleBean2.getId()));
                    }
                });
            }
            if (circleBean1 != null) {
                GlideUtil.showImage(circleBean1.getCover(), riv_bg2);
                tv_address2.setText(StringUtil.setStrText(circleBean1.getCircleName()));
                CircleBean finalCircleBean1 = circleBean1;
                riv_bg2.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        TransitIntent.intentCircleDetailActivtiy(StringUtil.setIntText(finalCircleBean1.getId()));

                    }
                });
            }
            if (circleBean2 != null) {
                GlideUtil.showImage(circleBean2.getCover(), riv_bg3);
                tv_address3.setText(StringUtil.setStrText(circleBean2.getCircleName()));
                CircleBean finalCircleBean = circleBean2;
                riv_bg3.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        TransitIntent.intentCircleDetailActivtiy(StringUtil.setIntText(finalCircleBean.getId()));

                    }
                });
            }
        }
    }

    @Override
    public void setData(List<Object> payloads) {

    }
}
