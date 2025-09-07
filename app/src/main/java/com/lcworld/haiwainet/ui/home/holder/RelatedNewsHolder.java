package com.lcworld.haiwainet.ui.home.holder;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.widget.RoundAngleImageView;
import com.lcworld.haiwainet.ui.home.bean.WrapContent;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.List;

public class RelatedNewsHolder extends BaseViewHolder {

    private Context context;
    private LinearLayout ll_related_news;
    private TextView tv_title;
    private RoundAngleImageView img_icon;
    private TextView tvOrigin;

    public RelatedNewsHolder(View itemView, Context context) {
        super(itemView);
        ll_related_news = itemView.findViewById(R.id.ll_related_news);
        tv_title = itemView.findViewById(R.id.tv_title);
        img_icon = itemView.findViewById(R.id.img_icon);
        tvOrigin = itemView.findViewById(R.id.tv_origin);
    }

    @Override
    public void setData(WrapContent content, int position) {
        if (content instanceof BaseSearchBean.RelatedNewsBean) {
            BaseSearchBean.RelatedNewsBean bean = (BaseSearchBean.RelatedNewsBean) content;

            if (bean != null) {
                tv_title.setText(bean.getTitle());
                if (bean.getCover() != null && bean.getCover().size() > 0 && bean.getCover().get(0) != null) {
                    GlideUtil.showImage(bean.getCover().get(0), img_icon);
                    img_icon.setVisibility(View.VISIBLE);
                } else {
                    img_icon.setVisibility(View.GONE);
                }
                ll_related_news.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Bundle bundle = new Bundle();
                        bundle.putString("id", bean.getId());
                        bundle.putString("outLinkUrl", bean.getOutLink());
                        bundle.putString("title", bean.getTitle());
                        bundle.putString("describe", bean.getSummary());
                        bundle.putString("publish_time", null);
                        if (bean.getCover() != null && bean.getCover().size() > 0) {
                            bundle.putString("icon", bean.getCover().get(0));
                        }
                        TransitIntent.intentDetails(bean.getContentType(), bundle);
                    }
                });
                String source = bean.getOriginMediaName();
                if (TextUtils.isEmpty(source)) {
                    source = bean.getMediaName();
                }
                if (TextUtils.isEmpty(source)) {
                    tvOrigin.setVisibility(View.GONE);
                } else {
                    tvOrigin.setText(source);
                    tvOrigin.setVisibility(View.VISIBLE);
                }
            }
        }
    }

    @Override
    public void setData(List<Object> payloads) {

    }
}
