package com.lcworld.haiwainet.ui.home.holder;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.application.SoftApplication;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.RoundAngleImageView;
import com.lcworld.haiwainet.ui.home.adapter.BaseViewAdapter;
import com.lcworld.haiwainet.ui.home.bean.WrapContent;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.List;

public class SearchTopicHolder extends BaseViewHolder {

    private Context context;
    private LinearLayout llHuati;
    private TextView tvHuatiTitle;
    private TextView tvHuatiContent;
    private RoundAngleImageView ivHuati;
    private BaseViewAdapter adapter;

    public SearchTopicHolder(View itemView, Context context, BaseViewAdapter adapter) {
        super(itemView);
        this.adapter = adapter;
        llHuati = itemView.findViewById(R.id.ll_huati);
        tvHuatiTitle = itemView.findViewById(R.id.tv_huati_title);
        tvHuatiContent = itemView.findViewById(R.id.tv_huati_content);
        ivHuati = itemView.findViewById(R.id.iv_huati);
    }

    @Override
    public void setData(WrapContent content, int position) {
        if (content instanceof BaseSearchBean) {
            BaseSearchBean bean = (BaseSearchBean) content;
            if (bean != null) {
                tvHuatiTitle.setText(bean.getTitle());
                tvHuatiContent.setText(StringUtil.getAttentionCount(Integer.valueOf(StringUtil.setIntText(bean.getContentCount()))));
                ivHuati.setVisibility(View.VISIBLE);
                if (bean.getCover() != null && bean.getCover().size() > 0 && bean.getCover().get(0) != null) {
                    GlideUtil.showImage(bean.getCover().get(0), ivHuati);
                } else {
                    Glide.with(SoftApplication.softApplication).load(R.mipmap.huati_moren).into(ivHuati);
                }
                if (bean.getTitle() != null) {
                    adapter.setSearchTextLight(tvHuatiTitle, bean.getTitle());
                } else {
                    adapter.setSearchTextLight(tvHuatiTitle, "");
                }
                llHuati.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        adapter.intoTopic(bean);
                    }
                });
            }
        }
    }

    @Override
    public void setData(List<Object> payloads) {

    }
}
