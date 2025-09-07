package com.lcworld.haiwainet.ui.home.adapter;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.adapter.MyBaseAdapter;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.ui.home.bean.SearchWordBean;
import com.lcworld.haiwainet.ui.main.view.EllipsizeText;

/**
 * 首页-搜索热词
 */
public class SearchWordAdapter extends MyBaseAdapter<SearchWordBean> {

    public SearchWordAdapter(Context mContext) {
        super(mContext);
    }


    @Override
    public View getView(final int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_search_history, null);
            holder = new ViewHolder(convertView);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        SearchWordBean bean = getItem(position);
        if (position == 0) {
            holder.tv_index.setTextColor(Color.parseColor("#FF3E35"));
        } else if (position == 1) {
            holder.tv_index.setTextColor(Color.parseColor("#FFA500"));
        } else if (position == 2) {
            holder.tv_index.setTextColor(Color.parseColor("#44A8FE"));
        }
        StringUtil.setTypeNumberBoldItalic(holder.tv_index, mContext);
        holder.tv_index.setText(String.format("%s ", String.valueOf(position + 1)));
        holder.tv_name.setText(bean.getWord());
        holder.tv_name.setMaxLines(1);
        holder.tv_name.setEllipsize(TextUtils.TruncateAt.valueOf("END"));
        return convertView;
    }

    class ViewHolder {
        public View rootView;
        public EllipsizeText tv_name;
        public TextView tv_index;

        public ViewHolder(View rootView) {
            this.rootView = rootView;
            this.tv_name = (EllipsizeText) rootView.findViewById(R.id.tv_name);
            this.tv_index = (TextView) rootView.findViewById(R.id.tv_index);
        }

    }
}
