package com.lcworld.haiwainet.ui.mine.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.widget.mediainfoview.AttMediaInfoView;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;

import java.util.List;

/**
 * Created by zhao
 * 作用：
 */
public class MyAttAdapter extends BaseAdapter {
    private ContentServiceBusiness business;
    private List<Object> list;
    private Context context;
    private String searchText;
    private String searchType;
    private String type;
    private Boolean canClickBack = false;

    public MyAttAdapter(List<Object> list, ContentServiceBusiness business, Context context,String type) {
        this.list = list;
        this.business = business;
        this.context = context;
        this.type = type;
    }

    @Override
    public int getCount() {
        return list == null ? 0 : list.size();
    }

    @Override
    public Object getItem(int position) {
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
            convertView = LayoutInflater.from(context).inflate(R.layout.item_my_att, null);
            holder = new ViewHolder(convertView);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.attMediainfo.setKeyWord(searchText,position,type);
        holder.attMediainfo.setBusiness(business, this);
        holder.attMediainfo.setAtt(getItem(position), searchText);
        if (canClickBack) {
            //这里不能点击，是为了setOnItemClickListener可以点击
            holder.attMediainfo.lins_info.setClickable(false);
            holder.attMediainfo.setAttentionVisibility(View.GONE);
        } else {
            holder.attMediainfo.lins_info.setClickable(true);
            holder.attMediainfo.setAttentionVisibility(View.VISIBLE);
        }

        return convertView;
    }

    public void setSearchText(String searchText) {
        this.searchText = searchText;
    }

    public void setClickBack(Boolean canClickBack) {
        this.canClickBack = canClickBack;
    }

    class ViewHolder {
        private AttMediaInfoView attMediainfo;

        public ViewHolder(View rootView) {
            attMediainfo = rootView.findViewById(R.id.att_mediainfo);
        }
    }
}
