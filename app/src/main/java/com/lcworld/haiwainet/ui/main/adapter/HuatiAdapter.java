package com.lcworld.haiwainet.ui.main.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.application.SoftApplication;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.RoundAngleImageView;
import com.lcworld.haiwainet.ui.main.bean.HuatiBean;

import java.util.List;

/**
 * Created by zhao
 * 作用：
 */
public class HuatiAdapter extends BaseAdapter {
    private List<HuatiBean> list;
    private Context context;

    public HuatiAdapter(List<HuatiBean> list, Context context) {
        this.list = list;
        this.context = context;
    }

    @Override
    public int getCount() {
        return list == null ? 0 : list.size();
    }

    @Override
    public HuatiBean getItem(int position) {
        return list == null ? null : list.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_huati, null);
            holder = new ViewHolder(convertView);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        holder.tvHuatiContent.setText(list.get(position).getContentCount() + "人讨论");
        holder.tvHuatiTitle.setText(list.get(position).getTitle());
        StringUtil.setTypeFaceBold(holder.tvHuatiTitle,context);
        if (!TextUtils.isEmpty(list.get(position).getCover())) {
            GlideUtil.showImage(list.get(position).getCover(), holder.ivHuati);
        } else {
            Glide.with(SoftApplication.softApplication).load(R.mipmap.huati_moren).into(holder.ivHuati);
        }

        return convertView;
    }

    class ViewHolder {
        private TextView tvHuatiTitle;
        private TextView tvHuatiContent;
        private RoundAngleImageView ivHuati;

        public ViewHolder(View rootView) {
            tvHuatiTitle = rootView.findViewById(R.id.tv_huati_title);
            tvHuatiContent = rootView.findViewById(R.id.tv_huati_content);
            ivHuati = rootView.findViewById(R.id.iv_huati);
        }
    }
}
