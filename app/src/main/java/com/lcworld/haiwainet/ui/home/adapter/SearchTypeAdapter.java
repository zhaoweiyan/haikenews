package com.lcworld.haiwainet.ui.home.adapter;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.adapter.MyBaseAdapter;
import com.lcworld.haiwainet.ui.home.bean.SearchBean;

/**
 * 首页-搜索类型
 */
public class SearchTypeAdapter extends MyBaseAdapter<SearchBean> {

    public SearchTypeAdapter(Context mContext) {
        super(mContext);
    }


    @Override
    public View getView(final int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_search_type, null);
            holder = new ViewHolder(convertView);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
       }

        SearchBean bean=getItem(position);
        holder.tvType.setText(bean.getName());
        if (bean.isCheck()){
//            holder.ivType.setVisibility(View.VISIBLE);
            holder.tvType.setTextColor(Color.parseColor("#44A8FE"));
        }else{
//            holder.ivType.setVisibility(View.GONE);
            holder.tvType.setTextColor(Color.parseColor("#98989C"));
        }

        return convertView;
    }

    class ViewHolder {
        public View rootView;
        public TextView tvType;
        public ImageView ivType;
        public RelativeLayout llType;

        public ViewHolder(View rootView) {
            this.rootView = rootView;
            this.tvType = (TextView) rootView.findViewById(R.id.tv_type);
            this.ivType = (ImageView) rootView.findViewById(R.id.iv_type);
            this.llType = (RelativeLayout) rootView.findViewById(R.id.ll_type);
        }

    }
}
