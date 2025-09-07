package com.lcworld.haiwainet.ui.circle.adapter;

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
import com.lcworld.haiwainet.ui.circle.activitiy.FindCircleActivtiy;
import com.lcworld.haiwainet.ui.circle.bean.CircleBean;
import com.lcworld.haiwainet.ui.video.inteface.ICircleLisnter;

import java.util.List;

/**
 * Created by zhao
 * 作用：
 */
public class FindCircleAdapter extends BaseAdapter {
    private Context context;
    private List<CircleBean> circleBeanList;
    private ICircleLisnter iCircleLisnter;

    public FindCircleAdapter(List<CircleBean> list, Context context) {
        this.circleBeanList = list;
        this.context = context;
    }

    @Override
    public int getCount() {
        return circleBeanList == null ? 0 : circleBeanList.size();
    }

    @Override
    public CircleBean getItem(int position) {
        return circleBeanList == null ? null : circleBeanList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ItemHolder holder;
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_find_circle, null);
            holder = new ItemHolder(convertView);
            convertView.setTag(holder);
        } else {
            holder = (ItemHolder) convertView.getTag();
        }

        CircleBean circleBean = getItem(position);
        holder.tvName.setText(StringUtil.setStrText(circleBean.getCircleName()));
        GlideUtil.showHkImage(circleBean.getCover(), holder.ivIcon);
        holder.tvCount.setText(StringUtil.setIntText(circleBean.getDiscussNum()) + "讨论");

        if (circleBean.getIsLike() == 0) {
            holder.ivAttention.setImageResource(R.mipmap.icon_circle_unlike);
        } else {
            holder.ivAttention.setImageResource(R.mipmap.icon_circle_like);
        }
        /**
         * 20240528 和勇哥讨论，把关注放开，禅道14474
         */
//        if (context instanceof FindCircleActivtiy) {
            holder.ivAttention.setVisibility(View.VISIBLE);
//        } else {
//            holder.ivAttention.setVisibility(View.GONE);
//        }

        holder.ivAttention.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                iCircleLisnter.getCircleBean(position, circleBean);
            }
        });
        return convertView;
    }

    class ItemHolder {
        ImageView ivIcon, ivAttention;
        TextView tvName;
        TextView tvCount;

        public ItemHolder(View view) {
            ivIcon = view.findViewById(R.id.iv_icon);
            tvName = view.findViewById(R.id.tv_name);
            tvCount = view.findViewById(R.id.tv_count);
            ivAttention = view.findViewById(R.id.iv_attention);
        }
    }

    public void setCircleLisner(ICircleLisnter iCircleLisnter) {
        this.iCircleLisnter = iCircleLisnter;
    }

    public void setCircleBeanList(List<CircleBean> mList) {
        this.circleBeanList = mList;
        notifyDataSetChanged();
    }
}
