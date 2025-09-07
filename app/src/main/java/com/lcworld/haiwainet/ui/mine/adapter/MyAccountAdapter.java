package com.lcworld.haiwainet.ui.mine.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.CircleImageView;
import com.lcworld.haiwainet.ui.login.bean.LoginBean;

import java.util.List;

/**
 * Created by zhao
 * 作用：
 */
public class MyAccountAdapter extends BaseAdapter {
    private List<LoginBean> list;
    private Context context;
    private int position = -1;

    public MyAccountAdapter(List<LoginBean> list, Context context) {
        this.list = list;
        this.context = context;
    }

    @Override
    public int getCount() {
        return list == null ? 0 : list.size();
    }

    @Override
    public LoginBean getItem(int position) {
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
            convertView = LayoutInflater.from(context).inflate(R.layout.item_my_account, null);
            holder = new ViewHolder(convertView);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        LoginBean userBean = getItem(position);

        GlideUtil.showHkCircleImage(StringUtil.setStrText(userBean.getIcon()), holder.ivMedia);
        if (StringUtil.isNotNull(userBean.getPgcId())) {
            holder.ivVip.setVisibility(View.VISIBLE);
        } else {
            holder.ivVip.setVisibility(View.GONE);
        }

        if (this.position == position) {
            holder.ivSelect.setVisibility(View.VISIBLE);
        } else {
            holder.ivSelect.setVisibility(View.GONE);
        }

        holder.tvMediaName.setText(StringUtil.setStrText(userBean.getMediaName()));
        StringUtil.setTypeFaceBold(holder.tvMediaName, context);
        holder.tvContent.setText(StringUtil.setStrText(userBean.getAboutAuthor()));

        if ("2".equals(StringUtil.setStrText(userBean.getStatus()))) {
            holder.tvDisable.setVisibility(View.VISIBLE);
        } else {
            holder.tvDisable.setVisibility(View.GONE);
        }
        return convertView;
    }


    public void setPosition(int position) {
        this.position = position;
        notifyDataSetChanged();
    }

    class ViewHolder {
        private CircleImageView ivMedia;
        private ImageView ivVip, ivSelect;
        private TextView tvMediaName, tvContent, tvDisable;

        public ViewHolder(View rootView) {
            ivMedia = rootView.findViewById(R.id.iv_media);
            ivVip = rootView.findViewById(R.id.iv_vip);
            tvMediaName = rootView.findViewById(R.id.tv_media_name);
            tvDisable = rootView.findViewById(R.id.tv_disable);
            tvContent = rootView.findViewById(R.id.tv_content);
            ivSelect = rootView.findViewById(R.id.iv_commit);
        }
    }
}
