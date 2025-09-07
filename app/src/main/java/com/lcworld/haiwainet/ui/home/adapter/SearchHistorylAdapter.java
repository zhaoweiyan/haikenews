package com.lcworld.haiwainet.ui.home.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.adapter.MyBaseAdapter;
import com.lcworld.haiwainet.ui.home.bean.SearchWordBean;

/**
 * 首页-搜索历史
 */
public class SearchHistorylAdapter extends MyBaseAdapter<SearchWordBean> {

    public SearchHistorylAdapter(Context mContext) {
        super(mContext);
    }

    @Override
    public int getCount() {
        return super.getCount()>5?5:super.getCount();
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

        SearchWordBean bean=getItem(position);
        holder.tv_name.setText(bean.getWord());

        return convertView;
    }

    class ViewHolder {
        public View rootView;
        public TextView tv_name;

        public ViewHolder(View rootView) {
            this.rootView = rootView;
            this.tv_name = (TextView) rootView.findViewById(R.id.tv_name);
        }

    }
}
