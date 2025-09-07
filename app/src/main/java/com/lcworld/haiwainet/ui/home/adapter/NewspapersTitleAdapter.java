package com.lcworld.haiwainet.ui.home.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.adapter.MyBaseAdapter;
import com.lcworld.haiwainet.framework.widget.ShowListView;
import com.lcworld.haiwainet.ui.home.bean.newspapers.directory.DirectoryBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.layout.LayoutBean;


public class NewspapersTitleAdapter extends MyBaseAdapter<LayoutBean> {

    private NewspapersContentAdapter.OnItemClickListener listener;

    public NewspapersTitleAdapter(Context mContext) {
        super(mContext);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_newspaper_directory_title, null);
            holder = new ViewHolder(convertView);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        LayoutBean bean = getItem(position);
        holder.tvNum.setText(bean.getPageNum()+getContext().getResources().getText(R.string.news_catalog_page)+"/");
        holder.tvTitle.setText(bean.getPageName());
        if (bean.getItems()!=null && bean.getItems().size()>0){
            NewspapersContentAdapter mAdapter=new NewspapersContentAdapter(getContext(),bean.getItems());
            holder.lvContent.setAdapter(mAdapter);
            if (listener!=null){
                mAdapter.setOnItemClickListener(listener);
            }
        }
        return convertView;
    }

    class ViewHolder {
        public View rootView;
        public TextView tvNum;
        public TextView tvTitle;
        public ShowListView lvContent;

        public ViewHolder(View rootView) {
            this.rootView = rootView;
            this.tvNum = (TextView) rootView.findViewById(R.id.tv_num);
            this.tvTitle = (TextView) rootView.findViewById(R.id.tv_title);
            this.lvContent = (ShowListView) rootView.findViewById(R.id.lv_content);
        }

    }

    public void setOnItemClickListener(NewspapersContentAdapter.OnItemClickListener listener){
        this.listener=listener;
    }

}
