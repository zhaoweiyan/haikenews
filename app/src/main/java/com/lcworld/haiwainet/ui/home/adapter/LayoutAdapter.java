package com.lcworld.haiwainet.ui.home.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.adapter.MyBaseAdapter;

/**
 * 读报
 */
public class LayoutAdapter extends MyBaseAdapter<String> {

    private int index;  //当前页

    public LayoutAdapter(Context context, int index) {
        super(context);
        this.index=index;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_layout_info, null);
            holder = new ViewHolder(convertView);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.tvContent.setText(getItem(position));
        if (position==index){
            holder.ivContent.setVisibility(View.VISIBLE);
        }else{
            holder.ivContent.setVisibility(View.GONE);
        }
        if (position%4==0){
            holder.left.setVisibility(View.GONE);
        }else{
            holder.left.setVisibility(View.VISIBLE);
        }
        return convertView;
    }


    class ViewHolder {
        public View rootView;
        public View left;
        public TextView tvContent;
        public ImageView ivContent;
        public LinearLayout llContent;

        public ViewHolder(View rootView) {
            this.rootView = rootView;
            this.left = (View) rootView.findViewById(R.id.left);
            this.tvContent = (TextView) rootView.findViewById(R.id.tv_content);
            this.ivContent = (ImageView) rootView.findViewById(R.id.iv_content);
            this.llContent = (LinearLayout) rootView.findViewById(R.id.ll_content);
        }

    }
}
