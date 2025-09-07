package com.lcworld.haiwainet.ui.home.adapter;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.manager.UIManager;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.RoundAngleImageView;
import com.lcworld.haiwainet.ui.home.activity.SpecialScrollingActivity;
import com.lcworld.haiwainet.ui.home.bean.ImgBean;
import com.lcworld.haiwainet.ui.main.activity.HuatiDetaisActivity;
import com.lcworld.haiwainet.ui.main.bean.HuatiDetailBean;
import com.lcworld.haiwainet.ui.nearbyNew.WebViewActivity;
import com.lcworld.haiwainet.ui.utils.TransitIntent;

import java.util.ArrayList;
import java.util.List;

public class SpecialAdapter extends RecyclerView.Adapter<SpecialAdapter.SpecialHolder> {
    private List<HuatiDetailBean> topics = new ArrayList<>();
    private Context context;

    @NonNull
    @Override
    public SpecialAdapter.SpecialHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (context == null) {
            this.context = parent.getContext();
        }
        return new SpecialHolder(LayoutInflater.from(context).inflate(R.layout.item_special_remen, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull SpecialAdapter.SpecialHolder holder, int position) {
        holder.setData(topics.get(position));
    }

    public void setTopicsData(List<HuatiDetailBean> topics) {
        if (topics != null) {
            this.topics.clear();
            this.topics.addAll(topics);
            notifyDataSetChanged();
        }
    }

    @Override
    public int getItemCount() {
        return topics.size();
    }

    class SpecialHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        private TextView tvTip;
        private TextView tvTitle;
        private TextView tvCount;
        private RoundAngleImageView rvImageView;
        private HuatiDetailBean bean;

        public SpecialHolder(View itemView) {
            super(itemView);
            itemView.setOnClickListener(this);
            tvTip = itemView.findViewById(R.id.tv_tip);
            tvCount = itemView.findViewById(R.id.tv_count);
            tvTitle = itemView.findViewById(R.id.tv_title);
            rvImageView = itemView.findViewById(R.id.rav_special);
        }

        void setData(HuatiDetailBean bean) {
            this.bean = bean;
            if (!TextUtils.isEmpty(bean.getTitle())) {
                tvTitle.setText(bean.getTitle());
            }
            if (bean.getContentType() == 5) {
                tvCount.setText(bean.getFreshCount() + "人参与");
                List<String> thumbUrlList = bean.getThumbUrlList();
                if (thumbUrlList != null && thumbUrlList.size() > 0) {
                    GlideUtil.showHkImage(thumbUrlList.get(0), rvImageView);
                }
            } else {
                tvCount.setText("");
                List<ImgBean> imgList = bean.getImgList();
                if (imgList != null && imgList.size() > 0) {
                    GlideUtil.showHkImage(imgList.get(0).getImgUrl(), rvImageView);
                }
            }
            if (!TextUtils.isEmpty(bean.getCornerLabel())) {
                tvTip.setText(bean.getCornerLabel());
            }
            String cornerLabelColor = bean.getCornerLabelColor();
            if (!TextUtils.isEmpty(cornerLabelColor)) {
                if ("red".equals(cornerLabelColor)) {
                    tvTip.setBackgroundResource(R.drawable.remen_bg_red);
                } else if ("blue".equals(cornerLabelColor)) {
                    tvTip.setBackgroundResource(R.drawable.remen_bg_blue);
                } else if ("orange".equals(cornerLabelColor)) {
                    tvTip.setBackgroundResource(R.drawable.remen_bg_orange);
                }
            }
        }

        @Override
        public void onClick(View v) {
            String topicId = bean.getId();
            boolean map = bean.isMap();
            Bundle bundle = new Bundle();
            int contentType = bean.getContentType();
            if (contentType == 6) {
                bundle.putString("specialId", bean.getId());
                UIManager.turnToAct(context, SpecialScrollingActivity.class, bundle);
            } else if (contentType == 5) {
                bundle.putString("topicId", topicId);
                UIManager.turnToAct(context, HuatiDetaisActivity.class, bundle);
            } else if (contentType == 100 && bean.getOutLink() != null) {
                String ctype = Uri.parse(bean.getOutLink()).getQueryParameter("ctype");
                if (!TextUtils.isEmpty(ctype) && "special".equals(ctype)) {
                    bundle.putString("outLinkUrl", StringUtil.setStrText(bean.getOutLink()));
                    bundle.putString("title", StringUtil.setStrText(bean.getTitle()));
                    bundle.putString("describe", StringUtil.setStrText(bean.getDescription()));
                    String shareIcon = null;
                    if (bean.getContentType() == 5) {
                        List<String> thumbUrlList = bean.getThumbUrlList();
                        if (thumbUrlList != null && thumbUrlList.size() > 0) {
                            shareIcon = thumbUrlList.get(0);
                        }
                    } else {
                        tvCount.setText("");
                        List<ImgBean> imgList = bean.getImgList();
                        if (imgList != null && imgList.size() > 0) {
                            shareIcon = imgList.get(0).getImgUrl();
                        }
                    }
                    bundle.putString("icon", StringUtil.setStrText(shareIcon));

                    TransitIntent.intentH5SpecialActivity(bundle);
                } else {
                    bundle.putString("outLinkUrl", bean.getOutLink());
                    bundle.putString("title", StringUtil.setStrText(bean.getTitle()));
                    bundle.putString("describe", StringUtil.setStrText(bean.getDescription()));
                    if (bean.getImgList() != null && bean.getImgList().size() > 0) {
                        bundle.putString("icon", StringUtil.setStrText(bean.getImgList().get(0).getImgUrl()));
                    } else {
                        bundle.putString("icon", "");
                    }
                    LogUtils.d("startActivity3");
                    UIManager.turnToAct(context, WebViewActivity.class, bundle);
                }
            }
        }
    }
}
